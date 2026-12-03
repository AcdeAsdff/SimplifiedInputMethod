package com.linearity.simplifiedinputmethod.emojipickerviewcomponents;

import java.util.List;

public class EmojiPickingTabInfo {
    public final String name;
    public final List<String> emojiCanPick;
//    public static final Object2IntMap<String> emojiFrequency = new Object2IntOpenHashMap<>();
//    public static int getEmojiFrequency(String emoji){
//
//    }

    public EmojiPickingTabInfo(String name, List<String> emojiCanPick) {
        this.name = name;
        this.emojiCanPick = emojiCanPick;
    }
}
