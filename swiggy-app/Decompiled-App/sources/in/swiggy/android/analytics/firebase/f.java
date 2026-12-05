package in.swiggy.android.analytics.firebase;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f30005a;

    static {
        int[] iArr = new int[AppType.values().length];
        try {
            iArr[AppType.Toing.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f30005a = iArr;
    }
}
