package com.linearity.simplifiedinputmethod.emojipickerviewcomponents;

import static com.linearity.simplifiedinputmethod.keyboardcomponents.Utils.getEmptyWeakRef;

import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.linearity.simplifiedinputmethod.InputService;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class EmojiPickingTabAdapter extends RecyclerView.Adapter<EmojiPickingTabAdapter.ViewHolder> {
    public List<EmojiPickingTabInfo> tabInfos = new ArrayList<>();
    public WeakReference<InputService> serviceRef = getEmptyWeakRef();
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        EmojiPickingTabElementView v = new EmojiPickingTabElementView(parent.getContext());
        v.inputServiceRef = serviceRef;
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        var tabInfo = tabInfos.get(position);
        holder.view.setInfo(tabInfo);
    }

    @Override
    public int getItemCount() {
        return tabInfos.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        protected EmojiPickingTabElementView view;
        public ViewHolder(@NonNull EmojiPickingTabElementView itemView) {
            super(itemView);
            this.view = itemView;
        }
    }
}
