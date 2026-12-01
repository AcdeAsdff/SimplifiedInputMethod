package com.linearity.simplifiedinputmethod.keyboards;


import static com.linearity.simplifiedinputmethod.keyboardcomponents.Utils.getEmptyWeakRef;

import android.view.KeyEvent;
import android.view.ViewGroup;

import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.InputService;
import com.linearity.simplifiedinputmethod.KeyboardLayout;

import org.jetbrains.annotations.NotNull;

import java.lang.ref.WeakReference;

public abstract class InputMethodKeyboardProvider {

    protected boolean isUpper = false;

    public boolean isUpper() {
        return isUpper;
    }

    public void setUpper(boolean upper) {
        isUpper = upper;
    }

    public static final WeakReference<InputMethodKeyboardProvider> KEYBOARD_PROVIDER_DEFAULT_WEAK_REF = getEmptyWeakRef();
    public abstract KeyboardLayout getKeyboardLayout(ViewGroup containerView);
    public abstract boolean getUppercaseState();
    public abstract boolean getUppercaseStateWithUppercaseKeyPressedState();
    public abstract void setUppercaseState(boolean uppercaseState);
    protected WeakReference<InputService> serviceRef = getEmptyWeakRef();
    public void setInputService(InputService inputService) {
        this.serviceRef = new WeakReference<>(inputService);
    }
    @Nullable
    public InputService getInputService() {
        return serviceRef.get();
    }

    protected final StringBuilder composingBuffer = new StringBuilder();
    public void handleSubmittedString(@NotNull String s){
        var service = getInputService();
        if (service == null) {
            return;
        }
        if (s.isEmpty()){return;}
        var conn = service.getCurrentInputConnection();
        composingBuffer.append(s);
        var currentString = composingBuffer.toString();
        conn.setComposingText(currentString, 1);
        updateCandidateSuggestions(currentString);
    };
    public void handleBackspace(){
        var service = getInputService();
        if (service == null) {
            return;
        }
        var conn = service.getCurrentInputConnection();
        if (composingBuffer.length() <= 0){

            service.sendDownUpKeyEvents(KeyEvent.KEYCODE_DEL);
            return;
        }
        composingBuffer.deleteCharAt(composingBuffer.length() - 1);
        if (composingBuffer.length() > 0) {
            conn.setComposingText(composingBuffer.toString(), 1);
            updateCandidateSuggestions(composingBuffer.toString());
        } else {
            conn.setComposingText("", 1);
            conn.finishComposingText();
            updateCandidateSuggestions("");
        }
    }
    public void handlePickedComposingWord(CharSequence word){
        if (word.length() == 0){
            return;
        }
        var service = getInputService();
        if (service == null) {
            return;
        }
        var conn = service.getCurrentInputConnection();
        conn.setComposingText("", 1);
        conn.finishComposingText();
        conn.commitText(word,1);
        updateCandidateSuggestions("");
    }

    public abstract void updateCandidateSuggestions(@NotNull String s);

    public abstract void onUppercaseStateChanged();
}
