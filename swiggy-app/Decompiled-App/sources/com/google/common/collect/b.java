package com.google.common.collect;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f23020a;

    static {
        int[] iArr = new int[AbstractIterator$State.values().length];
        f23020a = iArr;
        try {
            iArr[AbstractIterator$State.DONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f23020a[AbstractIterator$State.READY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
