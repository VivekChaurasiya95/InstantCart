package in.swiggy.android.utils;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f68083a;

    static {
        int[] iArr = new int[AppType.values().length];
        try {
            iArr[AppType.Toing.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f68083a = iArr;
    }
}
