package com.linearity.simplifiedinputmethod.keyboardcomponents;

import static com.linearity.simplifiedinputmethod.keyboardcomponents.Utils.getEmptyWeakRef;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.InputService;
import com.linearity.simplifiedinputmethod.R;
import com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts.UppercaseAffectiveCharacterKeyViewToolKey;
import com.linearity.simplifiedinputmethod.keyboards.InputMethodKeyboardProvider;

import java.lang.ref.WeakReference;

public class BackspaceKey extends UppercaseAffectiveCharacterKeyViewToolKey {
    public BackspaceKey(Context context) {
        super(context);
    }

    public BackspaceKey(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public BackspaceKey(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public BackspaceKey(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    protected int getLayoutID(){
        return R.layout.uppercase_affective_character_key_view_tool_backspace_key;
    }
    protected final Handler repeatHandler = new Handler(Looper.getMainLooper());
    protected WeakReference<BackspaceKey> backspaceKeyRef = new WeakReference<>(this);
    protected WeakReference<InputService> serviceRef = getEmptyWeakRef();
    protected final Runnable repeatDeleteRunnable = new Runnable() {
        @Override
        public void run() {
            var key = backspaceKeyRef.get();
            if (key == null) {
                return;
            }
            if (!key.isPressed()){return;}
            var provider = keyboardProviderRef.get();
            if (provider != null) {
                provider.handleBackspace();
                repeatHandler.postDelayed(this, 50L);
            }else {
                var service = serviceRef.get();
                if (service != null){
                    service.sendDownUpKeyEvents(KeyEvent.KEYCODE_DEL);
                }
                repeatHandler.postDelayed(this, 50L);
            }
        }
    };
    @Override
    public void setKeyboardProviderRef(@NonNull WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef) {
        super.setKeyboardProviderRef(keyboardProviderRef);
        setOnClickListener(BACKSPACE_CLICK_LISTENER);
        setOnLongClickListener(BACKSPACE_LONG_CLICK_LISTENER);
        setText("<-");
    }
    public static final OnClickListener BACKSPACE_CLICK_LISTENER = v -> {
        var view = (BackspaceKey) v;
        var keyboardProvider = view.keyboardProviderRef.get();
        if (keyboardProvider != null) {
            keyboardProvider.handleBackspace();
        }else {
            var service = view.serviceRef.get();
            if (service != null){
                service.sendDownUpKeyEvents(KeyEvent.KEYCODE_DEL);
            }
        }
    };
    public static final OnLongClickListener BACKSPACE_LONG_CLICK_LISTENER = v -> {
        var view = (BackspaceKey) v;
        view.repeatHandler.postDelayed(view.repeatDeleteRunnable,70);
        return true;
    };
}
