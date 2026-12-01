package com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts;

import static com.linearity.simplifiedinputmethod.keyboards.InputMethodKeyboardProvider.KEYBOARD_PROVIDER_DEFAULT_WEAK_REF;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.R;
import com.linearity.simplifiedinputmethod.keyboards.InputMethodKeyboardProvider;

import java.lang.ref.WeakReference;

public abstract class DirectlyInputKey extends LinearLayout implements IKeyboardProviderRequiredView {
    public DirectlyInputKey(Context context) {
        super(context);
        init(context);
    }

    public DirectlyInputKey(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public DirectlyInputKey(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    public DirectlyInputKey(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init(context);
    }

    protected TextView hintView;
    protected void init(Context context) {
        LayoutInflater.from(context).inflate(getLayoutID(), this, true);
        hintView = findViewById(R.id.directly_input_hint);
        hintView.setText(getHintText());
    }
    public void setTextHint(CharSequence charSequence){
        hintView.setText(charSequence);
    }
    protected int getLayoutID(){
        return R.layout.directly_input_default_layout;
    }

    public abstract String getDirectlyInput();
    public String getHintText(){
        return getDirectlyInput();
    }

    protected WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef = KEYBOARD_PROVIDER_DEFAULT_WEAK_REF;
    @Override
    public void setKeyboardProviderRef(WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef){
        this.keyboardProviderRef = keyboardProviderRef;
        this.setOnClickListener(DEFAULT_DIRECTLY_INPUT_ON_CLICK_LISTENER);
    }
    public static final OnClickListener DEFAULT_DIRECTLY_INPUT_ON_CLICK_LISTENER = v -> {
        var view = (DirectlyInputKey) v;
        var provider = view.keyboardProviderRef.get();
        if (provider == null){
            return;
        }
        provider.commitCurrentString();
        provider.directSubmitString(view.getDirectlyInput());
    };
}
