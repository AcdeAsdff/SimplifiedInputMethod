package com.linearity.simplifiedinputmethod.emojipickerviewcomponents;

import static com.linearity.simplifiedinputmethod.keyboardcomponents.Utils.getEmptyWeakRef;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.linearity.simplifiedinputmethod.InputService;
import com.linearity.simplifiedinputmethod.R;

import java.lang.ref.WeakReference;

public class EmojiPickingTabElementView extends LinearLayout {
    protected WeakReference<EmojiPickingTabElementView> selfWeakRef = new WeakReference<>(this);
    public EmojiPickingTabElementView(Context context) {
        super(context);
        init(context);
    }

    public EmojiPickingTabElementView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public EmojiPickingTabElementView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    public EmojiPickingTabElementView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init(context);
    }

    protected void init(Context context) {
        LayoutInflater.from(context).inflate(getLayoutID(), this, true);
        textHints = findViewById(R.id.picking_emoji_tab_element_text_view);
        setOnClickListener(ON_CLICK_LISTENER);
    }

    public WeakReference<InputService> inputServiceRef = getEmptyWeakRef();

    protected @Nullable TextView textHints;

    protected int getLayoutID(){
        return R.layout.emoji_picking_view_tab_element;
    }
    public void setText(CharSequence text) {
        if (textHints != null){
            textHints.setText(text);
        }
    }

    public static final OnClickListener ON_CLICK_LISTENER = v -> {
        var view = (EmojiPickingTabElementView)v;
        var service = view.inputServiceRef.get();
        if (service != null) {
            var lastTab = service.currentPickingEmojiTab.get();
            if (lastTab == view){
                return;
            }
            service.currentPickingEmojiTab = view.selfWeakRef;
            if (view.tabInfo != null){
                var layout = service.keyboardViewRef.get();
                if (layout != null) {
                    var emojiPickingView = (EmojiPickingView) layout.findViewById(R.id.emoji_picker).findViewById(R.id.emoji_picking_view);
                    emojiPickingView.serviceRef = service.selfWeakRef;
                    emojiPickingView.setElementsTo(view.tabInfo.emojiCanPick);
                }
            }
        }
    };
//    public static final Comparator<String> EMOJI_SORTER = Comparator.comparingInt(EmojiPickingTabInfo.emojiFrequency::getInt);

    protected @Nullable EmojiPickingTabInfo tabInfo = null;
    public void setInfo(EmojiPickingTabInfo tabInfo) {
        setText(tabInfo.name);
        this.tabInfo = tabInfo;
    }
}
