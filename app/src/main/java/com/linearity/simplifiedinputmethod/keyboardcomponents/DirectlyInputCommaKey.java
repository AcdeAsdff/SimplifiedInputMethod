package com.linearity.simplifiedinputmethod.keyboardcomponents;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts.DirectlyInputKey;

public class DirectlyInputCommaKey extends DirectlyInputKey {
    public DirectlyInputCommaKey(Context context) {
        super(context);
    }

    public DirectlyInputCommaKey(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public DirectlyInputCommaKey(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public DirectlyInputCommaKey(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override
    public String getDirectlyInput() {
        return ",";
    }
}
