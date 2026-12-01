package com.linearity.simplifiedinputmethod.keyboardcomponents;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.R;

public class ComposingUpdateAffectiveView extends LinearLayout {
    public ComposingUpdateAffectiveView(Context context) {
        super(context);
        init(context);
    }

    public ComposingUpdateAffectiveView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public ComposingUpdateAffectiveView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    public ComposingUpdateAffectiveView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init(context);
    }
    protected void init(Context context) {
        setOrientation(HORIZONTAL);
        LayoutInflater.from(context).inflate(getLayoutID(), this, true);
        composingTextView = findViewById(R.id.show_composing_text);
    }
    protected TextView composingTextView;
    protected int getLayoutID(){
        return R.layout.text_composing_view;
    }
    protected OnComposingChangedListener composingChangedListener = OnComposingChangedListener.INSTANCE;
    public void setComposingChangedListener(OnComposingChangedListener listener){
        this.composingChangedListener = listener;
    }

    public OnComposingChangedListener getComposingChangedListener() {
        return composingChangedListener;
    }

    public void setText(CharSequence charSequence){
        if (composingTextView == null){return;}
        composingTextView.setText(charSequence);
    }

    public interface OnComposingChangedListener {
        void onComposingChanged(ComposingUpdateAffectiveView v, String composingTextToShow);
        OnComposingChangedListener INSTANCE = ComposingUpdateAffectiveView::setText;
    }
}
