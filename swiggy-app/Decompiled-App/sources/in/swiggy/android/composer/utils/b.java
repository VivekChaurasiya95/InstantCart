package in.swiggy.android.composer.utils;

import in.swiggy.android.dls.theme.ThemeType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f39026a;

    static {
        int[] iArr = new int[ThemeType.values().length];
        try {
            iArr[ThemeType.INSTAMART_LIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ThemeType.TOING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f39026a = iArr;
    }
}
