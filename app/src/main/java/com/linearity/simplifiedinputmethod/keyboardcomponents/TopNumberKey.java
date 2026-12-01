package com.linearity.simplifiedinputmethod.keyboardcomponents;

import static com.linearity.simplifiedinputmethod.keyboards.InputMethodKeyboardProvider.KEYBOARD_PROVIDER_DEFAULT_WEAK_REF;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts.IKeyboardProviderRequiredView;
import com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts.UppercaseAffectiveCharacterKeyView;
import com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts.UppercaseAffectiveCharacterKeyViewWithUpperText;
import com.linearity.simplifiedinputmethod.keyboards.InputMethodKeyboardProvider;

import java.lang.ref.WeakReference;

public class TopNumberKey extends UppercaseAffectiveCharacterKeyViewWithUpperText implements IKeyboardProviderRequiredView {
    public static final String[][] TOP_KEY_CHARACTERS = {
            {"`","~"},{"1","!"},{"2","@"}, {"3","#"},{"4","$"},
            {"5","%"}, {"6","^"}, {"7","&"}, {"8","*"}, {"9","("}, {"0",")"}
    };
    protected final String[] bottomAndTopCharacters = {"",""};

    public TopNumberKey(Context context) {
        super(context);
    }

    public TopNumberKey(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public TopNumberKey(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public TopNumberKey(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    protected WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef = KEYBOARD_PROVIDER_DEFAULT_WEAK_REF;
    @Override
    public void setKeyboardProviderRef(@NonNull WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef){
        this.keyboardProviderRef = keyboardProviderRef;

        this.setOnUppercaseChangedListener(TopNumberKeyOnUppercaseChangedListener.INSTANCE);
        this.setOnClickListener(TopNumberKeyOnClickListener.INSTANCE);
        this.setOnLongClickListener(TopNumberKeyOnLongClickListener.INSTANCE);
        var provider = keyboardProviderRef.get();
        if (provider != null){
            this.getOnUppercaseChangedListener().onUppercaseChanged(this,provider.getUppercaseState());
        }
    }
    public void setBottomAndTopCharacters(String bottom,String top){
        this.bottomAndTopCharacters[0] = bottom;
        this.bottomAndTopCharacters[1] = top;
    }

    public static class TopNumberKeyOnClickListener implements View.OnClickListener{
        public static final TopNumberKeyOnClickListener INSTANCE = new TopNumberKeyOnClickListener();
        protected TopNumberKeyOnClickListener(){}
        @Override
        public void onClick(View v) {
            var view = (TopNumberKey) v;
            var provider = view.keyboardProviderRef.get();
            if (provider != null){
                provider.handleSubmittedString(provider.getUppercaseStateWithUppercaseKeyPressedState() ? view.bottomAndTopCharacters[1] : view.bottomAndTopCharacters[0]);
            }
        }
    }
    public static class TopNumberKeyOnLongClickListener implements View.OnLongClickListener {
        public static final TopNumberKeyOnLongClickListener INSTANCE = new TopNumberKeyOnLongClickListener();
        protected TopNumberKeyOnLongClickListener(){}

        @Override
        public boolean onLongClick(View v) {
            var view = (TopNumberKey) v;
            var provider = view.keyboardProviderRef.get();
            if (provider != null){
                provider.handleSubmittedString(!provider.getUppercaseStateWithUppercaseKeyPressedState() ? view.bottomAndTopCharacters[1] : view.bottomAndTopCharacters[0]);
            }
            return true;
        }
    }
    public static class TopNumberKeyOnUppercaseChangedListener implements OnUppercaseChangedListener {
        public static final TopNumberKeyOnUppercaseChangedListener INSTANCE = new TopNumberKeyOnUppercaseChangedListener();
        protected TopNumberKeyOnUppercaseChangedListener(){}

        @Override
        public void onUppercaseChanged(UppercaseAffectiveCharacterKeyView v, boolean isUppercase) {
            var view = ((TopNumberKey)v);
            view.setText(view.bottomAndTopCharacters[isUppercase? 1:0]);
            view.setUpperText(view.bottomAndTopCharacters[isUppercase? 0:1]);
        }
    }

}
