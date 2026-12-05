package in.swiggy.address.v5.utils;

import in.swiggy.android.dls.theme.ThemeType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f29211a;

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
        try {
            iArr[ThemeType.POP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ThemeType.DINEOUT_DARK.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ThemeType.DINEOUT_LIGHT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f29211a = iArr;
    }
}
