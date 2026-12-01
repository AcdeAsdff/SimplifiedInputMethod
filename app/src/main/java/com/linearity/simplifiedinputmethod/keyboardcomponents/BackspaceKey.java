package com.linearity.simplifiedinputmethod.keyboardcomponents;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts.UppercaseAffectiveCharacterKeyViewToolKey;
import com.linearity.simplifiedinputmethod.keyboards.InputMethodKeyboardProvider;

import java.lang.ref.WeakReference;

public class BackspaceKey extends UppercaseAffectiveCharacterKeyViewToolKey {
    public BackspaceKey(Context context) {
        super(context);
    }

    public BackspaceKey(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public BackspaceKey(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public BackspaceKey(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    protected final Handler repeatHandler = new Handler(Looper.getMainLooper());
    protected WeakReference<BackspaceKey> backspaceKeyRef = new WeakReference<>(this);
    protected final Runnable repeatDeleteRunnable = new Runnable() {
        @Override
        public void run() {
            var key = backspaceKeyRef.get();
            if (key == null) {
                return;
            }
            if (!key.isPressed()){return;}
            var provider = keyboardProviderRef.get();
            if (provider != null) {
                provider.handleBackspace();
                repeatHandler.postDelayed(this, 50L);
            }
        }
    };
    @Override
    public void setKeyboardProviderRef(@NonNull WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef) {
        super.setKeyboardProviderRef(keyboardProviderRef);
        setOnClickListener(BACKSPACE_CLICK_LISTENER);
        setOnLongClickListener(BACKSPACE_LONG_CLICK_LISTENER);
        setText("<-");
    }
    public static final OnClickListener BACKSPACE_CLICK_LISTENER = v -> {
        var view = (BackspaceKey) v;
        var keyboardProvider = view.keyboardProviderRef.get();
        if (keyboardProvider != null) {
            keyboardProvider.handleBackspace();
        }
    };
    public static final OnLongClickListener BACKSPACE_LONG_CLICK_LISTENER = v -> {
        var view = (BackspaceKey) v;
        view.repeatHandler.postDelayed(view.repeatDeleteRunnable,70);
        return true;
    };
}
