package com.linearity.simplifiedinputmethod;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import static com.linearity.simplifiedinputmethod.keyboardcomponents.Utils.getEmptyWeakRef;

import android.content.res.AssetManager;
import android.inputmethodservice.InputMethodService;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.recyclerview.widget.RecyclerView;

import com.linearity.simplifiedinputmethod.emojipickerviewcomponents.EmojiPickingTabAdapter;
import com.linearity.simplifiedinputmethod.emojipickerviewcomponents.EmojiPickingTabElementView;
import com.linearity.simplifiedinputmethod.emojipickerviewcomponents.EmojiPickingTabInfo;
import com.linearity.simplifiedinputmethod.emojipickerviewcomponents.ReturnFromEmojiPickerKey;
import com.linearity.simplifiedinputmethod.keyboards.EnglishInputMethodKeyboardProvider;
import com.linearity.simplifiedinputmethod.keyboards.InputMethodKeyboardProvider;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InputService extends InputMethodService {
    protected int currentKeyboardIndex = 0;
    protected List<InputMethodKeyboardProvider> keyboards = new ArrayList<>();

    {
        keyboards.add(new EnglishInputMethodKeyboardProvider());
    }

    protected InputMethodKeyboardProvider getKeyboardProviderCurrent(){
        fixKeyboardIndex();
        return keyboards.get(currentKeyboardIndex);
    }

    protected void fixKeyboardIndex() {
        currentKeyboardIndex &= Integer.MAX_VALUE;
        currentKeyboardIndex %= keyboards.size();
    }

    public WeakReference<View> keyboardViewRef = getEmptyWeakRef();
    public WeakReference<EmojiPickingTabElementView> currentPickingEmojiTab = getEmptyWeakRef();
    public WeakReference<InputService> selfWeakRef = new WeakReference<>(this);
    @Override
    public View onCreateInputView() {
        var layout = LayoutInflater.from(this).inflate(R.layout.keyboard_view, null);
        keyboardViewRef = new WeakReference<>(layout);
        initKeyboard(layout);
        initEmojiPicker(layout);
        showKeyboard();
        return layout;
    }
    public void showKeyboard(){
        var layout = keyboardViewRef.get();
        if (layout == null){return;}
        var keyboardContainer = (LinearLayout) layout.findViewById(R.id.keyboard_container);
        var emojiPickerContainer = (LinearLayout) layout.findViewById(R.id.emoji_picker);
        keyboardContainer.setVisibility(VISIBLE);
        emojiPickerContainer.setVisibility(GONE);
    }
    public void showEmojiPicker(){
        var layout = keyboardViewRef.get();
        if (layout == null){return;}
        var keyboardContainer = (LinearLayout) layout.findViewById(R.id.keyboard_container);
        var emojiPickerContainer = (LinearLayout) layout.findViewById(R.id.emoji_picker);
        keyboardContainer.setVisibility(GONE);
        emojiPickerContainer.setVisibility(VISIBLE);
    }
    protected void initKeyboard(View layout) {
        if (layout == null){return;}
        var provider = getKeyboardProviderCurrent();
        provider.setInputService(this);
        var keyboardContainer = (LinearLayout) layout.findViewById(R.id.keyboard_container);
        keyboardContainer.removeAllViews();
        keyboardContainer.addView(provider.getKeyboardLayout(keyboardContainer));
    }
    protected void initEmojiPicker(View layout) {
        if (layout == null){return;}
        loadEmojiPickingTabs();
        var emojiPickerView = (LinearLayout) layout.findViewById(R.id.emoji_picker);

        var returnKey = (ReturnFromEmojiPickerKey)emojiPickerView.findViewById(R.id.back_key);
        returnKey.serviceWeakRef = selfWeakRef;
        var tabContainer = (RecyclerView)emojiPickerView.findViewById(R.id.emoji_picker_tabs_container);
        var adapter = new EmojiPickingTabAdapter();
        adapter.serviceRef = selfWeakRef;
        adapter.tabInfos = allEmojiInfo;
        tabContainer.setAdapter(adapter);
    }

    public void initToolBarLineInto(ViewGroup addViewInto){
        //TODO
    }

    public void commitEmoji(String s){
        var conn = this.getCurrentInputConnection();
        if (conn == null){
            return;
        }
        conn.commitText(s,1);
        //TODO:static and sort
    }

//    public void handleSubmitString(String s){
//        var conn = getCurrentInputConnection();
//        conn.commitText(s,1);
//    }
//
//    public void handleBackspace() {
//        var conn = getCurrentInputConnection();
//        conn.deleteSurroundingText(1,0);
//    }




    public final List<EmojiPickingTabInfo> allEmojiInfo = new ArrayList<>();
    public void loadEmojiPickingTabs() {
        Map<String, List<String>> tabMap = new HashMap<>();

        loadEmojiFromExternalInto(tabMap);
        loadEmojiFromAssetsInto(tabMap);

        allEmojiInfo.clear();
        for (Map.Entry<String, List<String>> entry : tabMap.entrySet()) {
            List<String> emojiCanPick = entry.getValue();
            if (!emojiCanPick.isEmpty()) {
                allEmojiInfo.add(new EmojiPickingTabInfo(entry.getKey(), emojiCanPick));
            }
        }
        allEmojiInfo.sort(Comparator.comparing(emojiPickingTabInfo -> emojiPickingTabInfo.name));
    }

    private void loadEmojiFromExternalInto(Map<String, List<String>> tabMap) {
        File externalEmojisDir = this.getExternalFilesDir("emojis");
        if (externalEmojisDir != null){
            File[] externalFiles = externalEmojisDir.listFiles();
            if (externalFiles != null) {
                for (File file : externalFiles) {
                    if (file == null || !file.isFile()) {
                        continue;
                    }
                    String fileName = file.getName();
                    if (!fileName.endsWith(".txt")) {
                        continue;
                    }
                    String tabName = fileName.substring(0, fileName.length() - 4);
                    try (InputStream is = new FileInputStream(file)) {
                        List<String> emojiCanPick = parseEmojiLines(is);
                        tabMap.put(tabName, emojiCanPick);
                    } catch (IOException ignored) {
                    }
                }
            }
        }
    }

    protected void loadEmojiFromAssetsInto(Map<String, List<String>> tabMap) {
        AssetManager assetManager = this.getAssets();
        try {
            String[] assetFiles = assetManager.list("emojis");
            if (assetFiles != null) {
                for (String fileName : assetFiles) {
                    if (fileName == null || !fileName.endsWith(".txt")) {
                        continue;
                    }
                    String tabName = fileName.substring(0, fileName.length() - 4);
                    if (tabMap.containsKey(tabName)){
                        continue;
                    }
                    try (InputStream is = assetManager.open("emojis/" + fileName)) {
                        List<String> emojiCanPick = parseEmojiLines(is);
                        tabMap.put(tabName, emojiCanPick);
                    } catch (IOException ignored) {

                    }
                }
            }
        } catch (IOException ignored) {
        }
    }

    private static List<String> parseEmojiLines(InputStream inputStream) throws IOException {
        List<String> result = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isEmpty()) {
                    result.add(line);
                }
            }
        }
        return result;
    }
}
