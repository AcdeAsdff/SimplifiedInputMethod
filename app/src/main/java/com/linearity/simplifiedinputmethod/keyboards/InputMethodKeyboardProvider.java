package com.linearity.simplifiedinputmethod.keyboards;


import static com.linearity.simplifiedinputmethod.keyboardcomponents.Utils.getEmptyWeakRef;

import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.InputService;
import com.linearity.simplifiedinputmethod.KeyboardLayout;
import com.linearity.simplifiedinputmethod.R;
import com.linearity.simplifiedinputmethod.keyboardcomponents.DirectlyInputSpaceKey;
import com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts.DirectlyInputKey;
import com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts.UtilityContainerView;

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
    public KeyboardLayout getKeyboardLayout(ViewGroup containerView){
        var keyboardLayout = (KeyboardLayout)LayoutInflater.from(containerView.getContext())
                .inflate(getKeyboardLayoutID(), containerView, false);
        initKeyboardLayoutMain(containerView,keyboardLayout);
        var utilityContainerView = (UtilityContainerView)LayoutInflater.from(keyboardLayout.getContext()).inflate(getUtilityContainerLayoutID(),keyboardLayout,false);
        initUtilityContainer(containerView,utilityContainerView);
        keyboardLayout.addView(utilityContainerView);
        return keyboardLayout;
    };
    public abstract void initKeyboardLayoutMain(ViewGroup containerView, KeyboardLayout keyboardLayout);
    public void initUtilityContainer(ViewGroup containerView, UtilityContainerView utilityContainerView){
        {
            var space = ((DirectlyInputSpaceKey) utilityContainerView.findViewById(R.id.space_key));
            space.setKeyboardProviderRef(selfWeakRef);
            space.setTextHint(getInputMethodHint());
        }
        {
            var key = ((DirectlyInputKey) utilityContainerView.findViewById(R.id.comma_key));
            key.setKeyboardProviderRef(selfWeakRef);
        }
        {
            var key = ((DirectlyInputKey) utilityContainerView.findViewById(R.id.period_key));
            key.setKeyboardProviderRef(selfWeakRef);
        }
        {
            var key = ((DirectlyInputKey) utilityContainerView.findViewById(R.id.enter_key));
            key.setKeyboardProviderRef(selfWeakRef);
        }
    }

    protected WeakReference<? extends InputMethodKeyboardProvider> selfWeakRef = new WeakReference<>(this);

    public abstract int getKeyboardLayoutID();
    public abstract String getInputMethodHint();
    public int getUtilityContainerLayoutID(){
        return R.layout.utility_container_default;
    };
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
    //TODO:Handle space in special case
    public void commitCurrentString(){
        var service = getInputService();
        if (service == null) {
            return;
        }
        var conn = service.getCurrentInputConnection();
        var currentString = composingBuffer.toString();
        composingBuffer.delete(0,composingBuffer.length());
        conn.setComposingText("", 1);
        conn.commitText(currentString,1);
        updateCandidateSuggestions("");
    }
    public void directSubmitString(CharSequence str){
        var service = getInputService();
        if (service == null) {
            return;
        }
        service.getCurrentInputConnection().commitText(str,1);
    }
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
    public void handlePickedComposingWord(CharSequence wordPicked){
        if (wordPicked.length() == 0){
            return;
        }
        var service = getInputService();
        if (service == null) {
            return;
        }
        var conn = service.getCurrentInputConnection();
        conn.setComposingText("", 1);
        conn.finishComposingText();
        conn.commitText(wordPicked,1);
        composingBuffer.delete(0,composingBuffer.length());
        updateCandidateSuggestions("");
    }

    public abstract void updateCandidateSuggestions(@NotNull String s);

    public abstract void onUppercaseStateChanged();

}
