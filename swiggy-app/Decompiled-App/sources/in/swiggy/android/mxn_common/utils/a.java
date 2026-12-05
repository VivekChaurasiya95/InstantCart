package in.swiggy.android.mxn_common.utils;

import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f60172a;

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
        f60172a = iArr;
    }
}
