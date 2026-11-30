package com.linearity.simplifiedinputmethod.keyboardcomponents;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.R;

import org.jetbrains.annotations.NotNull;

public class UppercaseAffectiveCharacterKeyViewWithUpperText extends UppercaseAffectiveCharacterKeyView{
    protected @Nullable TextView textHintsUpper;

    public UppercaseAffectiveCharacterKeyViewWithUpperText(Context context) {
        super(context);
    }

    public UppercaseAffectiveCharacterKeyViewWithUpperText(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }


    public UppercaseAffectiveCharacterKeyViewWithUpperText(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public UppercaseAffectiveCharacterKeyViewWithUpperText(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }
    @Override
    protected void init(Context context) {
        super.init(context);
        textHintsUpper = findViewById(R.id.text_hints_upper);
    }

    @Override
    protected int getLayoutID() {
        return R.layout.uppercase_affective_character_key_view_with_top_text;
    }

    public void setUpperText(CharSequence text){
        if (textHintsUpper != null){
            textHintsUpper.setText(text);
        }
    }
    public CharSequence getTextUpper() {
        return textHintsUpper == null ? "" : textHintsUpper.getText();
    }
}
