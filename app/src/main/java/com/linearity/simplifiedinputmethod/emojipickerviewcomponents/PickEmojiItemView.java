package com.linearity.simplifiedinputmethod.emojipickerviewcomponents;

import static com.linearity.simplifiedinputmethod.keyboardcomponents.Utils.getEmptyWeakRef;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.InputService;
import com.linearity.simplifiedinputmethod.R;

import java.lang.ref.WeakReference;

public class PickEmojiItemView extends LinearLayout {
    public PickEmojiItemView(Context context) {
        super(context);
        init(context);
    }

    public PickEmojiItemView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public PickEmojiItemView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    public PickEmojiItemView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init(context);
    }
    protected void init(Context context){
        LayoutInflater.from(context).inflate(getLayoutID(),this,true);
        emojiTextView = findViewById(R.id.picking_emoji_item_text_view);
        emojiTextView.setText("");
        setOnClickListener(ON_CLICK_LISTENER);
    }

    protected int getLayoutID(){
        return R.layout.emoji_picking_view_element;
    }

    protected TextView emojiTextView;

    public void setText(String s) {
        emojiTextView.setText(s);
    }

    public String getText() {
        return emojiTextView.getText().toString();
    }

    public WeakReference<? extends InputService> serviceRef = getEmptyWeakRef();

    public static final OnClickListener ON_CLICK_LISTENER = parent -> {
        var view = (PickEmojiItemView)parent;
        var service = view.serviceRef.get();
        if (service == null){
            return;
        }
        var commitEmoji = view.getText();
        if (commitEmoji != null){
            service.commitEmoji(commitEmoji);
        }
    };
}
