package com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.R;

public abstract class UppercaseAffectiveCharacterKeyView extends LinearLayout {

    protected @Nullable TextView textHints;

    public UppercaseAffectiveCharacterKeyView(Context context) {
        super(context);
        init(context);
    }

    public UppercaseAffectiveCharacterKeyView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    protected void init(Context context) {
        setOrientation(HORIZONTAL);
        LayoutInflater.from(context).inflate(getLayoutID(), this, true);
        textHints = findViewById(R.id.text_hints);
    }

    public UppercaseAffectiveCharacterKeyView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    public UppercaseAffectiveCharacterKeyView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init(context);
    }

    protected int getLayoutID(){
        return R.layout.uppercase_affective_character_key_view;
    }

    public void setText(CharSequence text) {
        if (textHints != null){
            textHints.setText(text);
        }
    }


    public CharSequence getText() {
        return textHints == null ? "" :textHints.getText();
    }


    @Override
    public boolean performClick() {
        return super.performClick();
    }

    public void setOnUppercaseChangedListener(OnUppercaseChangedListener listener){
        this.uppercaseChangedListener = listener;

    }
    protected OnUppercaseChangedListener uppercaseChangedListener;
    public OnUppercaseChangedListener getOnUppercaseChangedListener(){
        return uppercaseChangedListener;
    }
    public interface OnUppercaseChangedListener{
        void onUppercaseChanged(UppercaseAffectiveCharacterKeyView v, boolean isUppercase);
    }
}
