package com.linearity.simplifiedinputmethod.keyboardcomponents;

import static com.linearity.simplifiedinputmethod.keyboards.InputMethodKeyboardProvider.KEYBOARD_PROVIDER_DEFAULT_WEAK_REF;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts.UppercaseAffectiveCharacterKeyView;
import com.linearity.simplifiedinputmethod.keyboards.InputMethodKeyboardProvider;

import org.jetbrains.annotations.NotNull;

import java.lang.ref.WeakReference;
import java.util.Locale;

public class EnglishCharacterKey extends UppercaseAffectiveCharacterKeyView {
    public static final String[] CHARACTERS_LINE_1 = {
            "q","w","e","r","t","y","u","i","o","p"
    };
    public static final String[] CHARACTERS_LINE_2 = {
            "a","s","d","f","g","h","j","k","l"
    };
    public static final String[] CHARACTERS_LINE_3 = {
            "z","x","c","v","b","n","m"
    };
    protected @NotNull String character = "";
    protected @NotNull String characterUpper = "";

    public EnglishCharacterKey(Context context) {
        super(context);
    }

    public EnglishCharacterKey(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public EnglishCharacterKey(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public EnglishCharacterKey(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    protected WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef = KEYBOARD_PROVIDER_DEFAULT_WEAK_REF;
    public void setKeyboardProviderRef(WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef){
        this.keyboardProviderRef = keyboardProviderRef;

        this.setOnClickListener(EnglishCharacterKeyOnClickListener.INSTANCE);
        this.setOnLongClickListener(EnglishCharacterKeyOnLongClickListener.INSTANCE);
        this.setOnUppercaseChangedListener(EnglishCharacterKeyOnUppercaseChangedListener.INSTANCE);
        var provider = keyboardProviderRef.get();
        if (provider != null){
            this.getOnUppercaseChangedListener().onUppercaseChanged(this,provider.getUppercaseState());
        }
    }
    public void setCharacter(@NotNull String character){
        this.character = character;
        this.characterUpper = character.toUpperCase(Locale.ROOT);
    }

    public static class EnglishCharacterKeyOnClickListener implements View.OnClickListener{
        public static final EnglishCharacterKeyOnClickListener INSTANCE = new EnglishCharacterKeyOnClickListener();
        protected EnglishCharacterKeyOnClickListener(){}
        @Override
        public void onClick(View v) {
            var view = (EnglishCharacterKey) v;
            var provider = view.keyboardProviderRef.get();
            if (provider != null){
                provider.handleSubmittedString(provider.getUppercaseStateWithUppercaseKeyPressedState() ? view.characterUpper : view.character);
            }
        }
    }
    public static class EnglishCharacterKeyOnLongClickListener implements View.OnLongClickListener {
        public static final EnglishCharacterKeyOnLongClickListener INSTANCE = new EnglishCharacterKeyOnLongClickListener();
        protected EnglishCharacterKeyOnLongClickListener(){}

        @Override
        public boolean onLongClick(View v) {
            var view = (EnglishCharacterKey) v;
            var provider = view.keyboardProviderRef.get();
            if (provider != null){
                provider.handleSubmittedString(!provider.getUppercaseStateWithUppercaseKeyPressedState() ? view.characterUpper : view.character);
            }
            return true;
        }
    }
    public static class EnglishCharacterKeyOnUppercaseChangedListener implements OnUppercaseChangedListener {
        public static final EnglishCharacterKeyOnUppercaseChangedListener INSTANCE = new EnglishCharacterKeyOnUppercaseChangedListener();
        protected EnglishCharacterKeyOnUppercaseChangedListener(){}

        @Override
        public void onUppercaseChanged(UppercaseAffectiveCharacterKeyView v, boolean isUppercase) {
            var view = ((EnglishCharacterKey)v);
            view.setText(isUppercase ? view.characterUpper : view.character);
        }
    }
}
