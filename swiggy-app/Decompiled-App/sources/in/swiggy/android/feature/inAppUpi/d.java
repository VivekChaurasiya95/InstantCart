package in.swiggy.android.feature.inAppUpi;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f49199a;

    static {
        int[] iArr = new int[AppType.values().length];
        try {
            iArr[AppType.Instamart.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AppType.Swiggy.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AppType.Toing.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AppType.DineoutShell.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f49199a = iArr;
    }
}
