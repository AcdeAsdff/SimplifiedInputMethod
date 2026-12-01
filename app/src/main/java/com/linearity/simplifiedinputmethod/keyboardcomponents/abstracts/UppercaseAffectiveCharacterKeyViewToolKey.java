package com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts;

import static com.linearity.simplifiedinputmethod.keyboards.InputMethodKeyboardProvider.KEYBOARD_PROVIDER_DEFAULT_WEAK_REF;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.R;
import com.linearity.simplifiedinputmethod.keyboards.InputMethodKeyboardProvider;

import java.lang.ref.WeakReference;

public abstract class UppercaseAffectiveCharacterKeyViewToolKey extends UppercaseAffectiveCharacterKeyView implements IKeyboardProviderRequiredView {

    public UppercaseAffectiveCharacterKeyViewToolKey(Context context) {
        super(context);
    }

    public UppercaseAffectiveCharacterKeyViewToolKey(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public UppercaseAffectiveCharacterKeyViewToolKey(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public UppercaseAffectiveCharacterKeyViewToolKey(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    protected int getLayoutID(){
        return R.layout.uppercase_affective_character_key_view_tool_key;
    }
    protected WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef = KEYBOARD_PROVIDER_DEFAULT_WEAK_REF;
    @Override
    public void setKeyboardProviderRef(@NonNull WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef){
        this.keyboardProviderRef = keyboardProviderRef;
    }
}
