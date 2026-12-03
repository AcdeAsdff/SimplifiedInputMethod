package com.linearity.simplifiedinputmethod.emojipickerviewcomponents;

import static com.linearity.simplifiedinputmethod.keyboardcomponents.Utils.getEmptyWeakRef;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.InputService;
import com.linearity.simplifiedinputmethod.R;

import java.lang.ref.WeakReference;

public class ReturnFromEmojiPickerKey extends LinearLayout {
    public ReturnFromEmojiPickerKey(Context context) {
        super(context);
        init(context);
    }

    public ReturnFromEmojiPickerKey(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public ReturnFromEmojiPickerKey(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    public ReturnFromEmojiPickerKey(Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init(context);
    }

    protected void init(Context context){
        LayoutInflater.from(context).inflate(getLayoutID(), this, true);
        setOnClickListener(ON_CLICK_LISTENER);
    }
    protected int getLayoutID(){
        return R.layout.return_from_emoji_picker_key;
    }

    public WeakReference<InputService> serviceWeakRef = getEmptyWeakRef();

    public static final OnClickListener ON_CLICK_LISTENER = v -> {
        var view = (ReturnFromEmojiPickerKey) v;
        var service = view.serviceWeakRef.get();
        if (service != null){
            service.showKeyboard();
        }
    };
}
