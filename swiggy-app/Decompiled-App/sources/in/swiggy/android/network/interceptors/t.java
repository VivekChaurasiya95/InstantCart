package in.swiggy.android.network.interceptors;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f60255a;

    static {
        int[] iArr = new int[AppType.values().length];
        try {
            iArr[AppType.Instamart.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AppType.DineoutShell.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AppType.Toing.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f60255a = iArr;
    }
}
