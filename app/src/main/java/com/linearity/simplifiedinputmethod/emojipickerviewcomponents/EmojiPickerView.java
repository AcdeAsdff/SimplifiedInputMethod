package com.linearity.simplifiedinputmethod.emojipickerviewcomponents;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.R;

public class EmojiPickerView extends LinearLayout {
    public EmojiPickerView(Context context) {
        super(context);
        init(context);
    }

    public EmojiPickerView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public EmojiPickerView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    public EmojiPickerView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init(context);
    }

    protected void init(Context context){
        LayoutInflater.from(context).inflate(getLayoutID(),this,true);
    }

    protected int getLayoutID(){
        return R.layout.emoji_picker_view;
    }
}
