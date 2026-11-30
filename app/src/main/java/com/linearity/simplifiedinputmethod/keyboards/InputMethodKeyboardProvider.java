package com.linearity.simplifiedinputmethod.keyboards;


import android.view.ViewGroup;

import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.InputService;
import com.linearity.simplifiedinputmethod.KeyboardLayout;

import java.lang.ref.WeakReference;

public abstract class InputMethodKeyboardProvider {
    public static final WeakReference<InputMethodKeyboardProvider> KEYBOARD_PROVIDER_DEFAULT_WEAK_REF = new WeakReference<>(null);
    public abstract KeyboardLayout getKeyboardLayout(ViewGroup containerView);
    public abstract void handleSubmittedString(String s);
    public abstract void handleBackspace();
    public abstract boolean getUppercaseState();
    public abstract void setUppercaseState(boolean uppercaseState);
    protected WeakReference<InputService> serviceRef = new WeakReference<>(null);
    public void setInputService(InputService inputService) {
        this.serviceRef = new WeakReference<>(inputService);
    }
    @Nullable
    public InputService getInputService() {
        return serviceRef.get();
    }
}
