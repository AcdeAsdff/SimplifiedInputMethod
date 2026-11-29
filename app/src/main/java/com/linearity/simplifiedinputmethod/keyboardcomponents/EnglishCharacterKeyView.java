package com.linearity.simplifiedinputmethod.keyboardcomponents;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.R;

public class EnglishCharacterKeyView extends LinearLayout {

    private TextView textHints;
    private TextView textHintsUpper;

    public EnglishCharacterKeyView(Context context) {
        super(context);
        init(context);
    }

    public EnglishCharacterKeyView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public EnglishCharacterKeyView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    public EnglishCharacterKeyView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init(context);
    }

    private void init(Context context) {
        setOrientation(HORIZONTAL);
        LayoutInflater.from(context).inflate(R.layout.english_keyboard_character_key_view, this, true);
        textHints = findViewById(R.id.text_hints);
        textHintsUpper = findViewById(R.id.text_hints_upper);
    }

    public void setText(CharSequence text) {
        if (textHints != null) {
            textHints.setText(text);
        }
    }

    public void setUpperText(CharSequence text){
        if (textHintsUpper != null){
            textHintsUpper.setText(text);
        }
    }

    public CharSequence getText() {
        return textHints != null ? textHints.getText() : null;
    }

    public CharSequence getTextUpper() {
        return textHintsUpper != null ? textHintsUpper.getText() : null;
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
        void onUppercaseChanged(EnglishCharacterKeyView v,boolean isUppercase);
    }
}
