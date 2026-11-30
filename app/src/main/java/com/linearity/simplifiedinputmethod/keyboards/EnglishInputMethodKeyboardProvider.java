package com.linearity.simplifiedinputmethod.keyboards;

import static com.linearity.simplifiedinputmethod.keyboardcomponents.EnglishCharacterKey.CHARACTERS_LINE_1;
import static com.linearity.simplifiedinputmethod.keyboardcomponents.EnglishCharacterKey.CHARACTERS_LINE_2;
import static com.linearity.simplifiedinputmethod.keyboardcomponents.EnglishCharacterKey.CHARACTERS_LINE_3;
import static com.linearity.simplifiedinputmethod.keyboardcomponents.TopNumberKey.TOP_KEY_CHARACTERS;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.linearity.simplifiedinputmethod.KeyboardLayout;
import com.linearity.simplifiedinputmethod.R;
import com.linearity.simplifiedinputmethod.keyboardcomponents.EnglishCharacterKey;
import com.linearity.simplifiedinputmethod.keyboardcomponents.TopNumberKey;
import com.linearity.simplifiedinputmethod.keyboardcomponents.UppercaseAffectiveCharacterKeyView;

import org.jetbrains.annotations.NotNull;

import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;

public class EnglishInputMethodKeyboardProvider extends InputMethodKeyboardProvider {

    protected Set<UppercaseAffectiveCharacterKeyView> needUpdateCaseKeys = Collections.newSetFromMap(new WeakHashMap<>());
    @Override
    public KeyboardLayout getKeyboardLayout(ViewGroup containerView) {
        var view = LayoutInflater.from(containerView.getContext())
                .inflate(R.layout.english_26_characters_keyboard_layout, containerView,false)
                ;
        needUpdateCaseKeys.clear();
        var allKeysView = view.findViewById(R.id.all_keys);
        {
            var layoutZeroLine = (LinearLayout) allKeysView.findViewById(R.id.characters_zero_line);
            for (var s:TOP_KEY_CHARACTERS){
                var keyView = new TopNumberKey(layoutZeroLine.getContext());
                keyView.setBottomAndTopCharacters(s[0],s[1]);
                keyView.setKeyboardProviderRef(selfWeakRef);
                keyView.getOnUppercaseChangedListener().onUppercaseChanged(keyView,isUpper);
                layoutZeroLine.addView(keyView);
                needUpdateCaseKeys.add(keyView);
            }
        }
        {
            var layoutFirstLine = (LinearLayout) allKeysView.findViewById(R.id.characters_first_line);
            for (var s : CHARACTERS_LINE_1) {
                var keyView = new EnglishCharacterKey(layoutFirstLine.getContext());
                keyView.setCharacter(s);
                keyView.setKeyboardProviderRef(selfWeakRef);
                layoutFirstLine.addView(keyView);
                needUpdateCaseKeys.add(keyView);
            }
        }
        {
            var layoutSecondLine = (LinearLayout) allKeysView.findViewById(R.id.characters_second_line);
            for (var s : CHARACTERS_LINE_2) {
                var keyView = new EnglishCharacterKey(layoutSecondLine.getContext());
                keyView.setCharacter(s);
                keyView.setKeyboardProviderRef(selfWeakRef);
                layoutSecondLine.addView(keyView);
                needUpdateCaseKeys.add(keyView);
            }
        }
        {
            var layoutThirdLine = (LinearLayout) allKeysView.findViewById(R.id.characters_third_line);
            addUppercaseKey(layoutThirdLine);
            for (var s : CHARACTERS_LINE_3) {
                var keyView = new EnglishCharacterKey(layoutThirdLine.getContext());
                keyView.setCharacter(s);
                keyView.setKeyboardProviderRef(selfWeakRef);
                layoutThirdLine.addView(keyView);
                needUpdateCaseKeys.add(keyView);
            }
            addBackspaceKey(layoutThirdLine);
        }
        return (KeyboardLayout)view;
    }

    private void addBackspaceKey(LinearLayout layoutThirdLine) {
        var backspaceView = new UppercaseAffectiveCharacterKeyView(layoutThirdLine.getContext());
        backspaceView.setText("←");
        backspaceView.setOnClickListener(backspaceListener);
        layoutThirdLine.addView(backspaceView);
    }

    private void addUppercaseKey(LinearLayout layoutThirdLine) {
        var uppercaseView = new UppercaseAffectiveCharacterKeyView(layoutThirdLine.getContext());
        uppercaseView.setText(isUpper ? "↑" : "↓");
        uppercaseView.setOnClickListener(uppercaseListener);
        layoutThirdLine.addView(uppercaseView);
    }

    protected WeakReference<EnglishInputMethodKeyboardProvider> selfWeakRef = new WeakReference<>(this);
    protected View.OnClickListener generateHandleSubmitStringListenerForCharacter(String s){
        return v -> {
            var self = selfWeakRef.get();
            if (self != null){
                self.handleSubmittedString(s);
            }
        };
    }
    protected @NotNull View.OnClickListener uppercaseListener = v -> {
        var self = selfWeakRef.get();
        if (self != null){
            self.isUpper = !self.isUpper;
            boolean isUpper = self.isUpper;
            ((UppercaseAffectiveCharacterKeyView)v).setText(isUpper ? "↑" : "↓");
            self.onUppercaseStateChanged();
        }
    };
    protected @NotNull View.OnClickListener backspaceListener = v -> {
        var self = selfWeakRef.get();
        if (self != null){
            self.handleBackspace();
        }
    };

    protected void onUppercaseStateChanged(){
        for (var view:needUpdateCaseKeys){
            view.getOnUppercaseChangedListener().onUppercaseChanged(view,isUpper);
        }

    }
    @Override
    public void handleSubmittedString(String s) {
        var service = getInputService();
        if (service == null){
            return;
        }
        s = !isUpper ? s.toLowerCase(Locale.ROOT) : s.toUpperCase(Locale.ROOT);
        service.handleSubmitString(s);
    }

    @Override
    public void handleBackspace() {
        var service = getInputService();
        if (service == null){
            return;
        }
        service.handleBackspace();
    }

    protected boolean isUpper = false;

    @Override
    public boolean getUppercaseState() {
        return isUpper;
    }

    @Override
    public void setUppercaseState(boolean uppercaseState) {
        this.isUpper = uppercaseState;
    }
}
