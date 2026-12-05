package in.swiggy.android.nux.utils;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f61015a;

    static {
        int[] iArr = new int[AppType.values().length];
        try {
            iArr[AppType.Swiggy.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f61015a = iArr;
    }
}
