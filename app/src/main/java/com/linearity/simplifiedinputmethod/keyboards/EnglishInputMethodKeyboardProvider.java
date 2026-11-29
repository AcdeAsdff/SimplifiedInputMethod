package com.linearity.simplifiedinputmethod.keyboards;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.linearity.simplifiedinputmethod.KeyboardLayout;
import com.linearity.simplifiedinputmethod.R;
import com.linearity.simplifiedinputmethod.keyboardcomponents.EnglishCharacterKeyView;

import org.jetbrains.annotations.NotNull;

import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class EnglishInputMethodKeyboardProvider extends InputMethodKeyboardProvider {
    public static final String[][] KEY_HINTS_LINE_0 = {
            {"`","~"},{"1","!"},{"2","@"}, {"3","#"},{"4","$"},
            {"5","%"}, {"6","^"}, {"7","&"}, {"8","*"}, {"9","("}, {"0",")"}
    };
    public static final String[] KEY_HINTS_LINE_1 = {
            "q","w","e","r","t","y","u","i","o","p"
    };
    public static final String[] KEY_HINTS_LINE_2 = {
            "a","s","d","f","g","h","j","k","l"
    };
    public static final String[] KEY_HINTS_LINE_3 = {
            "z","x","c","v","b","n","m"
    };

    protected Set<EnglishCharacterKeyView> needUpdateCaseKeys = Collections.newSetFromMap(new WeakHashMap<>());
    @Override
    public KeyboardLayout getKeyboardLayout(ViewGroup containerView) {
        var view = LayoutInflater.from(containerView.getContext())
                .inflate(R.layout.english_26_characters_keyboard_layout, containerView,false)
                ;
        needUpdateCaseKeys.clear();
        var allKeysView = view.findViewById(R.id.all_keys);
        {
            var layoutFirstLine = (LinearLayout) allKeysView.findViewById(R.id.characters_zero_line);
            for (var s : KEY_HINTS_LINE_0) {
                var keyView = new EnglishCharacterKeyView(layoutFirstLine.getContext());
                keyView.setText(s[0]);
                keyView.setUpperText(s[1]);
                keyView.setOnClickListener(
                        v -> {
                            var self = selfWeakRef.get();
                            if (self != null){
                                self.handleSubmittedString(String.valueOf(((EnglishCharacterKeyView)v).getText()));
                            }
                        }
                );
                keyView.setOnLongClickListener(v -> {
                    var self = selfWeakRef.get();
                    if (self != null){self.handleSubmittedString(String.valueOf(((EnglishCharacterKeyView)v).getTextUpper()));
                    }
                    return true;
                });
                keyView.setOnUppercaseChangedListener(
                        (v,upper) -> {
                            if (!upper){
                                v.setText(s[0]);
                                v.setUpperText(s[1]);
                            }else {
                                v.setText(s[1]);
                                v.setUpperText(s[0]);
                            }
                        }
                );
                layoutFirstLine.addView(keyView);
                needUpdateCaseKeys.add(keyView);
            }
        }
        {
            var layoutFirstLine = (LinearLayout) allKeysView.findViewById(R.id.characters_first_line);
            for (var s : KEY_HINTS_LINE_1) {
                var keyView = new EnglishCharacterKeyView(layoutFirstLine.getContext());
                keyView.setText(s);
                keyView.setOnClickListener(generateHandleSubmitStringListenerForCharacter(s));
                layoutFirstLine.addView(keyView);
                keyView.setOnUppercaseChangedListener(
                        (v,upper) -> {
                            if (!upper){
                                v.setText(s);
                            }else {
                                v.setText(s.toUpperCase(Locale.ROOT));
                            }
                        }
                );
                needUpdateCaseKeys.add(keyView);
            }
        }
        {
            var layoutSecondLine = (LinearLayout) allKeysView.findViewById(R.id.characters_second_line);
            for (var s : KEY_HINTS_LINE_2) {
                var keyView = new EnglishCharacterKeyView(layoutSecondLine.getContext());
                keyView.setText(s);
                keyView.setOnClickListener(generateHandleSubmitStringListenerForCharacter(s));
                layoutSecondLine.addView(keyView);
                needUpdateCaseKeys.add(keyView);
                keyView.setOnUppercaseChangedListener(
                        (v,upper) -> {
                            if (!upper){
                                v.setText(s);
                            }else {
                                v.setText(s.toUpperCase(Locale.ROOT));
                            }
                        }
                );
            }
        }
        {
            var layoutThirdLine = (LinearLayout) allKeysView.findViewById(R.id.characters_third_line);
            addUppercaseKey(layoutThirdLine);
            for (var s : KEY_HINTS_LINE_3) {
                var keyView = new EnglishCharacterKeyView(layoutThirdLine.getContext());
                keyView.setText(s);
                keyView.setOnClickListener(generateHandleSubmitStringListenerForCharacter(s));
                layoutThirdLine.addView(keyView);
                needUpdateCaseKeys.add(keyView);
                keyView.setOnUppercaseChangedListener(
                        (v,upper) -> {
                            if (!upper){
                                v.setText(s);
                            }else {
                                v.setText(s.toUpperCase(Locale.ROOT));
                            }
                        }
                );
            }
            addBackspaceKey(layoutThirdLine);
        }
        return (KeyboardLayout)view;
    }

    private void addBackspaceKey(LinearLayout layoutThirdLine) {
        var backspaceView = new EnglishCharacterKeyView(layoutThirdLine.getContext());
        backspaceView.setText("←");
        backspaceView.setOnClickListener(backspaceListener);
        layoutThirdLine.addView(backspaceView);
    }

    private void addUppercaseKey(LinearLayout layoutThirdLine) {
        var uppercaseView = new EnglishCharacterKeyView(layoutThirdLine.getContext());
        uppercaseView.setText(isUpper.get()%2==1 ? "↑" : "↓");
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
            boolean isUpper = self.isUpper.incrementAndGet()%2==1;
            ((EnglishCharacterKeyView)v).setText(isUpper ? "↑" : "↓");
            self.onUppercaseStateChanged();
        }
    };
    protected @NotNull View.OnClickListener backspaceListener = v -> {
        var self = selfWeakRef.get();
        if (self != null){
            self.handleBackspace();
        }
    };
    public AtomicInteger isUpper = new AtomicInteger();

    protected void onUppercaseStateChanged(){
        boolean uppercaseFlag = isUpper.get()%2==1;
        for (var view:needUpdateCaseKeys){
            view.getOnUppercaseChangedListener().onUppercaseChanged(view,uppercaseFlag);
        }

    }
    @Override
    public void handleSubmittedString(String s) {
        var service = getInputService();
        if (service == null){
            return;
        }
        s = isUpper.get() % 2 == 0 ? s.toLowerCase(Locale.ROOT) : s.toUpperCase(Locale.ROOT);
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
}
