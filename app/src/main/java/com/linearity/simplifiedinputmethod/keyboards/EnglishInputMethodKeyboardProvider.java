package com.linearity.simplifiedinputmethod.keyboards;

import static com.linearity.simplifiedinputmethod.keyboardcomponents.EnglishCharacterKey.CHARACTERS_LINE_1;
import static com.linearity.simplifiedinputmethod.keyboardcomponents.EnglishCharacterKey.CHARACTERS_LINE_2;
import static com.linearity.simplifiedinputmethod.keyboardcomponents.EnglishCharacterKey.CHARACTERS_LINE_3;
import static com.linearity.simplifiedinputmethod.keyboardcomponents.TopNumberKey.TOP_KEY_CHARACTERS;
import static com.linearity.simplifiedinputmethod.keyboardcomponents.Utils.getEmptyWeakRef;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.linearity.simplifiedinputmethod.KeyboardLayout;
import com.linearity.simplifiedinputmethod.R;
import com.linearity.simplifiedinputmethod.keyboardcomponents.BackspaceKey;
import com.linearity.simplifiedinputmethod.keyboardcomponents.ComposingRecommendWordsUpdateAffectiveKeyView;
import com.linearity.simplifiedinputmethod.keyboardcomponents.ComposingUpdateAffectiveView;
import com.linearity.simplifiedinputmethod.keyboardcomponents.EnglishCharacterKey;
import com.linearity.simplifiedinputmethod.keyboardcomponents.TopNumberKey;
import com.linearity.simplifiedinputmethod.keyboardcomponents.UppercaseKey;
import com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts.UppercaseAffectiveCharacterKeyView;

import org.jetbrains.annotations.NotNull;

import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

public class EnglishInputMethodKeyboardProvider extends InputMethodKeyboardProvider {

    protected Set<UppercaseAffectiveCharacterKeyView> needUpdateCaseKeys = Collections.newSetFromMap(new WeakHashMap<>());
    protected Set<ComposingUpdateAffectiveView> needUpdateComposingViews = Collections.newSetFromMap(new WeakHashMap<>());
    protected Set<ComposingRecommendWordsUpdateAffectiveKeyView> needUpdateRecommendComposingViews = Collections.newSetFromMap(new WeakHashMap<>());

    @Override
    public KeyboardLayout getKeyboardLayout(ViewGroup containerView) {
        var keyboardLayout = LayoutInflater.from(containerView.getContext())
                .inflate(R.layout.english_26_characters_keyboard_layout, containerView, false);
        initKeys(keyboardLayout);
        needUpdateComposingViews.clear();
        {
            var composingLine = (LinearLayout) keyboardLayout.findViewById(R.id.show_composing_line);
            var composingUpdateAffectiveView = new ComposingUpdateAffectiveView(keyboardLayout.getContext());
            needUpdateComposingViews.add(composingUpdateAffectiveView);
            composingLine.addView(composingUpdateAffectiveView);
        }
        needUpdateRecommendComposingViews.clear();
        {
            var toolbar_or_text_line = (LinearLayout) keyboardLayout.findViewById(R.id.toolbar_or_text_hint_line);
            var composingRecommendedWordsUpdateAffectiveView = new ComposingRecommendWordsUpdateAffectiveKeyView(keyboardLayout.getContext());
            composingRecommendedWordsUpdateAffectiveView.setKeyboardProviderRef(selfWeakRef);
            needUpdateRecommendComposingViews.add(composingRecommendedWordsUpdateAffectiveView);
            toolbar_or_text_line.addView(composingRecommendedWordsUpdateAffectiveView);
        }
        return (KeyboardLayout) keyboardLayout;
    }

    protected void initKeys(View view) {
        needUpdateCaseKeys.clear();
        var allKeysView = view.findViewById(R.id.all_keys);
        {
            var layoutZeroLine = (LinearLayout) allKeysView.findViewById(R.id.characters_zero_line);
            for (var s : TOP_KEY_CHARACTERS) {
                var keyView = new TopNumberKey(layoutZeroLine.getContext());
                keyView.setBottomAndTopCharacters(s[0], s[1]);
                keyView.setKeyboardProviderRef(selfWeakRef);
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
    }

    private void addBackspaceKey(LinearLayout layoutThirdLine) {
        var backspaceView = new BackspaceKey(layoutThirdLine.getContext());
        backspaceView.setKeyboardProviderRef(selfWeakRef);
        layoutThirdLine.addView(backspaceView);
    }

    private void addUppercaseKey(LinearLayout layoutThirdLine) {
        var uppercaseView = new UppercaseKey(layoutThirdLine.getContext());
        uppercaseKeyRef = new WeakReference<>(uppercaseView);
        uppercaseView.setKeyboardProviderRef(selfWeakRef);
        layoutThirdLine.addView(uppercaseView);
    }

    protected WeakReference<UppercaseKey> uppercaseKeyRef = getEmptyWeakRef();

    protected WeakReference<EnglishInputMethodKeyboardProvider> selfWeakRef = new WeakReference<>(this);

    public void onUppercaseStateChanged() {
        for (var view : needUpdateCaseKeys) {
            view.getOnUppercaseChangedListener().onUppercaseChanged(view, isUpper);
        }
    }

    @Override
    public boolean getUppercaseState() {
        return isUpper;
    }

    @Override
    public boolean getUppercaseStateWithUppercaseKeyPressedState(){
        var upperKey = uppercaseKeyRef.get();
        var upperKeyPressed = upperKey != null && upperKey.isPressed();
        return upperKeyPressed != isUpper;
    }

    @Override
    public void setUppercaseState(boolean uppercaseState) {
        this.isUpper = uppercaseState;
    }

    @Override
    public void updateCandidateSuggestions(@NotNull String s) {
        for (var needUpdateComposing:needUpdateComposingViews){
            needUpdateComposing.getComposingChangedListener().onComposingChanged(needUpdateComposing,s);
        }
        List<? extends CharSequence> recommends = List.of(s,"just","for","example");//TODO
        if (s.isEmpty()){
            recommends = List.of();
        }
        for (var needRecommends:needUpdateRecommendComposingViews){
            needRecommends.getComposingChangedListener().onComposingRecommendedWordsChanged(needRecommends,recommends);
        }
    }
}
