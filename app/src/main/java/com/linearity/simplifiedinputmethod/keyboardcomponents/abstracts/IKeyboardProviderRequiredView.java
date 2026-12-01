package com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts;

import com.linearity.simplifiedinputmethod.keyboards.InputMethodKeyboardProvider;

import org.jetbrains.annotations.NotNull;

import java.lang.ref.WeakReference;

public interface IKeyboardProviderRequiredView {
    void setKeyboardProviderRef(@NotNull WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef);
    /*
     protected WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef = KEYBOARD_PROVIDER_DEFAULT_WEAK_REF;
     @Override
     public void setKeyboardProviderRef(WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef){
         this.keyboardProviderRef = keyboardProviderRef;
         //and some things here
     }
    * */
}
