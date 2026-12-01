package com.linearity.simplifiedinputmethod.keyboardcomponents;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts.UppercaseAffectiveCharacterKeyViewToolKey;
import com.linearity.simplifiedinputmethod.keyboards.InputMethodKeyboardProvider;

import java.lang.ref.WeakReference;

public class UppercaseKey extends UppercaseAffectiveCharacterKeyViewToolKey {
    public UppercaseKey(Context context) {
        super(context);
    }

    public UppercaseKey(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public UppercaseKey(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public UppercaseKey(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override
    public void setKeyboardProviderRef(@NonNull WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef) {
        super.setKeyboardProviderRef(keyboardProviderRef);
        setOnClickListener(UPPERCASE_KEY_ON_CLICK_LISTENER);
        setOnLongClickListener(v -> true);
        var provider = keyboardProviderRef.get();
        if (provider != null){
            setText(provider.isUpper() ? "↑" : "↓");
        }
    }
    public static final OnClickListener UPPERCASE_KEY_ON_CLICK_LISTENER = v -> {
        var view = (UppercaseKey) v;
        var keyboardProvider = view.keyboardProviderRef.get();

        if (keyboardProvider != null) {
            keyboardProvider.setUpper(!keyboardProvider.isUpper());
            boolean isUpper = keyboardProvider.isUpper();
            view.setText(isUpper ? "↑" : "↓");
            keyboardProvider.onUppercaseStateChanged();
        }
    };
}
