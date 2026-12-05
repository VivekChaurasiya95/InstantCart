package in.swiggy.android.dlsutils;

import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f45339a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ThemeType.values().length];
        try {
            iArr[ThemeType.THEME_TYPE_LIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ThemeType.THEME_TYPE_DARK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f45339a = iArr;
        int[] iArr2 = new int[in.swiggy.android.dls.theme.ThemeType.values().length];
        try {
            iArr2[in.swiggy.android.dls.theme.ThemeType.DARK.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[in.swiggy.android.dls.theme.ThemeType.DINEOUT_LIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[in.swiggy.android.dls.theme.ThemeType.DINEOUT_DARK.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
    }
}
