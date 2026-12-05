package in.swiggy.android.cappingsdk.core;

import in.swiggy.android.cappingsdk.ILogger$Level;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f30859a;

    static {
        int[] iArr = new int[ILogger$Level.values().length];
        try {
            iArr[ILogger$Level.BASIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f30859a = iArr;
    }
}
