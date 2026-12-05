package com.google.common.base;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f22905a;

    static {
        int[] iArr = new int[AbstractIterator$State.values().length];
        f22905a = iArr;
        try {
            iArr[AbstractIterator$State.DONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f22905a[AbstractIterator$State.READY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
