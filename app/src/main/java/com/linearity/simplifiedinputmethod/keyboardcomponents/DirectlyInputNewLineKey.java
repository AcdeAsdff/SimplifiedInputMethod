package com.linearity.simplifiedinputmethod.keyboardcomponents;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts.DirectlyInputKey;

public class DirectlyInputNewLineKey extends DirectlyInputKey {
    public DirectlyInputNewLineKey(Context context) {
        super(context);
    }

    public DirectlyInputNewLineKey(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public DirectlyInputNewLineKey(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public DirectlyInputNewLineKey(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override
    public String getDirectlyInput() {
        return "\n";
    }

    @Override
    public String getHintText() {
        return "↵";
    }
}
