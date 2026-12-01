package com.linearity.simplifiedinputmethod.keyboardcomponents;

import java.lang.ref.WeakReference;

public class Utils {
    public static final WeakReference<?> EMPTY_WEAK_REF = new WeakReference<>(null);
    @SuppressWarnings("unchecked")
    public static <T>WeakReference<T> getEmptyWeakRef(){
        return (WeakReference<T>) EMPTY_WEAK_REF;
    }
}
