package com.linearity.simplifiedinputmethod.keyboardcomponents;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.R;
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

    @Override
    protected void init(Context context) {
        super.init(context);
        setOnLongClickListener(LONG_CLICK_LISTENER);
    }

    @Override
    protected int getLayoutID() {
        return R.layout.uppercase_affective_character_key_view_tool_comma_key;
    }

    public static final OnLongClickListener LONG_CLICK_LISTENER = v -> {
        var view = (DirectlyInputCommaKey) v;
        var provider = view.keyboardProviderRef.get();
        if (provider != null){
            var service = provider.getInputService();
            if (service != null){
                provider.commitCurrentString();
                service.showEmojiPicker();
            }
        }
        return true;
    };
}
