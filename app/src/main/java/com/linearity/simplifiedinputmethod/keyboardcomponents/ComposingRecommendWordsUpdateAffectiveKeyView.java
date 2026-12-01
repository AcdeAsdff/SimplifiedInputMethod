package com.linearity.simplifiedinputmethod.keyboardcomponents;

import static com.linearity.simplifiedinputmethod.keyboards.InputMethodKeyboardProvider.KEYBOARD_PROVIDER_DEFAULT_WEAK_REF;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.linearity.simplifiedinputmethod.R;
import com.linearity.simplifiedinputmethod.keyboardcomponents.abstracts.IKeyboardProviderRequiredView;
import com.linearity.simplifiedinputmethod.keyboards.InputMethodKeyboardProvider;

import java.lang.ref.WeakReference;
import java.util.List;

public class ComposingRecommendWordsUpdateAffectiveKeyView extends ScrollView implements IKeyboardProviderRequiredView {
    protected RecyclerView wordsCanPickView;

    public ComposingRecommendWordsUpdateAffectiveKeyView(Context context) {
        super(context);
        init(context);
    }

    public ComposingRecommendWordsUpdateAffectiveKeyView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public ComposingRecommendWordsUpdateAffectiveKeyView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    public ComposingRecommendWordsUpdateAffectiveKeyView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init(context);
    }

    protected void init(Context context) {
        LayoutInflater.from(context).inflate(getLayoutID(), this, true);
        wordsCanPickView = findViewById(R.id.picking_word_items);
//        var layoutManager = new LinearLayoutManager(context,HORIZONTAL,false);
//        wordsCanPickView.setLayoutManager(layoutManager);
//        wordsCanPickView.addItemDecoration(new DividerItemDecoration(context,DividerItemDecoration.HORIZONTAL));
//        wordsCanPickView.setItemAnimator(new DefaultItemAnimator());
    }

    protected int getLayoutID() {
        return R.layout.text_composing_picking_view;
    }

    protected OnComposingRecommendWordsChangedListener composingChangedListener = OnComposingRecommendWordsChangedListener.INSTANCE;

    public void setComposingChangedListener(OnComposingRecommendWordsChangedListener listener) {
        this.composingChangedListener = listener;
    }

    public OnComposingRecommendWordsChangedListener getComposingChangedListener() {
        return composingChangedListener;
    }

    public void setPickableWords(List<? extends CharSequence> words) {
        adapter.setDataSource(words);
        wordsCanPickView.setAdapter(adapter);
    }

    @Override
    public void setKeyboardProviderRef(@NonNull WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef) {
        this.adapter.setKeyboardProviderRef(keyboardProviderRef);
        wordsCanPickView.setAdapter(adapter);
    }

    protected PickableWordsAdapter adapter = new PickableWordsAdapter(List.of(),KEYBOARD_PROVIDER_DEFAULT_WEAK_REF);

    public interface OnComposingRecommendWordsChangedListener {
        void onComposingRecommendedWordsChanged(ComposingRecommendWordsUpdateAffectiveKeyView v, List<? extends CharSequence> recommendWords);

        OnComposingRecommendWordsChangedListener INSTANCE = (v, recommendWords) -> {
            if (recommendWords.isEmpty()) {
                v.setVisibility(GONE);
                v.setPickableWords(List.of());
            } else {
                v.setVisibility(VISIBLE);
                v.setPickableWords(recommendWords);
            }
        };
    }

    public static class PickableWordsAdapter extends RecyclerView.Adapter<PickableWordsAdapter.ViewHolder> {
        protected List<? extends CharSequence> dataSource;

        public void setDataSource(List<? extends CharSequence> mDataSource) {
            this.dataSource = mDataSource;
        }


        public void setKeyboardProviderRef(WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef) {
            this.keyboardProviderRef = keyboardProviderRef;
        }

        protected WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef;

        public PickableWordsAdapter(List<? extends CharSequence> data,WeakReference<? extends InputMethodKeyboardProvider> keyboardProviderRef) {
            this.dataSource = data;
            this.keyboardProviderRef = keyboardProviderRef;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(
                    R.layout.text_composing_picking_view_element,
                    parent, false
            );
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            var s = dataSource.get(position);
            holder.pickWordTextView.setText(s);
            holder.pickWordTextView.setOnClickListener(pickTextView -> {
                var keyboardProvider = keyboardProviderRef.get();
                if (keyboardProvider == null){
                    return;
                }
                keyboardProvider.handlePickedComposingWord(s);
            });
        }

        @Override
        public int getItemCount() {
            return dataSource.size();
        }

        public static class ViewHolder extends RecyclerView.ViewHolder {
            public final TextView pickWordTextView;

            public ViewHolder(View v) {
                super(v);
                pickWordTextView = v.findViewById(R.id.picking_word_item_text_view);
            }
        }
    }
}
