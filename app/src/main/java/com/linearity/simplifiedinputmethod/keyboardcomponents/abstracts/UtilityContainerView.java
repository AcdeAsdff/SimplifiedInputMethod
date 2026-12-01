package com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;

public class UtilityContainerView extends LinearLayout {
    public UtilityContainerView(Context context) {
        super(context);
    }

    public UtilityContainerView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public UtilityContainerView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public UtilityContainerView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }
}
