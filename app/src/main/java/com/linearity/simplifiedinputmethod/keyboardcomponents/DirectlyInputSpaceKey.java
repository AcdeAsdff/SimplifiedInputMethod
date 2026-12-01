package com.linearity.simplifiedinputmethod.keyboardcomponents;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts.DirectlyInputKey;

public class DirectlyInputSpaceKey extends DirectlyInputKey {
    public DirectlyInputSpaceKey(Context context) {
        super(context);
    }

    public DirectlyInputSpaceKey(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public DirectlyInputSpaceKey(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public DirectlyInputSpaceKey(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override
    public String getDirectlyInput() {
        return " ";
    }
}
