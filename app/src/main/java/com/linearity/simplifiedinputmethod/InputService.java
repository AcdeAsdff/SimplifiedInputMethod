package com.linearity.simplifiedinputmethod;

import android.inputmethodservice.InputMethodService;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;

import com.linearity.simplifiedinputmethod.keyboards.EnglishInputMethodKeyboardProvider;
import com.linearity.simplifiedinputmethod.keyboards.InputMethodKeyboardProvider;

import java.util.ArrayList;
import java.util.List;

public class InputService extends InputMethodService {
    protected int currentKeyboardIndex = 0;
    protected List<InputMethodKeyboardProvider> keyboards = new ArrayList<>();

    {
        keyboards.add(new EnglishInputMethodKeyboardProvider());
    }

    protected InputMethodKeyboardProvider getKeyboardProviderCurrent(){
        fixKeyboardIndex();
        return keyboards.get(currentKeyboardIndex);
    }

    protected void fixKeyboardIndex() {
        currentKeyboardIndex &= Integer.MAX_VALUE;
        currentKeyboardIndex %= keyboards.size();
    }

    @Override
    public View onCreateInputView() {
        var layout = LayoutInflater.from(this).inflate(R.layout.keyboard_view, null);
        initKeyboardContainer(layout);
        return layout;
    }

    protected void initKeyboardContainer(View layout) {
        var keyboardContainer = (LinearLayout) layout.findViewById(R.id.keyboard_container);
        keyboardContainer.removeAllViews();
        var provider = getKeyboardProviderCurrent();
        provider.setInputService(this);
        keyboardContainer.addView(provider.getKeyboardLayout(keyboardContainer));
    }

//    public void handleSubmitString(String s){
//        var conn = getCurrentInputConnection();
//        conn.commitText(s,1);
//    }
//
//    public void handleBackspace() {
//        var conn = getCurrentInputConnection();
//        conn.deleteSurroundingText(1,0);
//    }
}
