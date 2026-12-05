package in.swiggy.android.splashrevamped.fragment;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f64621a;

    static {
        int[] iArr = new int[AppType.values().length];
        try {
            iArr[AppType.Toing.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AppType.Instamart.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AppType.DineoutShell.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AppType.Swiggy.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f64621a = iArr;
    }
}
