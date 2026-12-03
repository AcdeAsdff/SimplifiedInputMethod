package com.linearity.simplifiedinputmethod.emojipickerviewcomponents;

import static com.linearity.simplifiedinputmethod.keyboardcomponents.Utils.getEmptyWeakRef;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorStateListDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.linearity.simplifiedinputmethod.InputService;
import com.linearity.simplifiedinputmethod.R;

import java.lang.ref.WeakReference;
import java.util.List;

public class EmojiPickingView extends RecyclerView {
    protected int gridSpanCount = 3;
    public EmojiPickingView(@NonNull Context context) {
        super(context);
        init(context);
    }

    public EmojiPickingView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public EmojiPickingView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    protected void init(Context context){
        var inflated = LayoutInflater.from(context).inflate(getLayoutID(),this,true);
//        setLayoutManager(new GridLayoutManager(inflated.getContext(),gridSpanCount));
        setGridSpanCount(gridSpanCount);
        setAdapter(adapter);
    }
    public void setGridSpanCount(int count){
        if (gridSpanCount != count){
            gridSpanCount = count;
            setLayoutManager(new GridLayoutManager(getContext(),count));
        }
    }
    @SuppressLint("NotifyDataSetChanged")
    public void setElementsTo(List<String> elements){
        setLayoutManager(new GridLayoutManager(getContext(),gridSpanCount, LinearLayoutManager.VERTICAL,false));
        adapter.gridSpanCount = gridSpanCount;
        adapter.setServiceRef(serviceRef);
        adapter.setDataSource(elements);
        adapter.notifyDataSetChanged();
//        setAdapter(adapter);
    }
    protected int getLayoutID(){
        return R.layout.emoji_picking_view;
    }
    public WeakReference<InputService> serviceRef = getEmptyWeakRef();
    protected PickableEmojiAdapter adapter = new PickableEmojiAdapter(List.of(),serviceRef);
    public static class PickableEmojiAdapter extends RecyclerView.Adapter<PickableEmojiAdapter.ViewHolder> {
        public int gridSpanCount = 3;
        protected List<String> dataSource;

        public void setDataSource(List<String> mDataSource) {
            this.dataSource = mDataSource;
        }


        public void setServiceRef(WeakReference<? extends InputService> serviceRef) {
            this.serviceRef = serviceRef;
        }

        protected WeakReference<? extends InputService> serviceRef;

        public PickableEmojiAdapter(List<String> data,WeakReference<? extends InputService> serviceRef) {
            this.dataSource = data;
            this.serviceRef = serviceRef;
        }

        @NonNull
        @Override
        public PickableEmojiAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = new PickEmojiItemView(parent.getContext());
            return new PickableEmojiAdapter.ViewHolder(v);
        }

        protected ColorStateList color;
        protected ColorStateList reversedColor;
        protected void initColorStateList(Context context){
            if (color != null && reversedColor != null){return;}
            color = ContextCompat.getColorStateList(context,R.color.click_and_not_click_text_color_emoji_tab);
            reversedColor = ContextCompat.getColorStateList(context, R.color.click_and_not_click_text_color_emoji_tab_2);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
//            var commitEmoji = dataSource.get(position);
            var pickWordView = (PickEmojiItemView)holder.itemView;
            initColorStateList(pickWordView.getContext());
            assert reversedColor != null;
            pickWordView.setBackground(new ColorStateListDrawable(position/gridSpanCount%2==0 ? reversedColor :color));
            pickWordView.emojiTextView.setTextColor(
                    position/gridSpanCount%2==0 ? color :reversedColor
            );
            pickWordView.setText(dataSource.get(position));
            pickWordView.serviceRef = serviceRef;
        }

        @Override
        public int getItemCount() {
            return dataSource.size();
        }

        public static class ViewHolder extends RecyclerView.ViewHolder {
            public ViewHolder(View v) {
                super(v);
            }
        }
    }
}
