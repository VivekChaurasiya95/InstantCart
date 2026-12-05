package in.swiggy.android.commonsui.utils;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32693a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[BusinessLine.values().length];
        try {
            iArr[BusinessLine.Instamart.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BusinessLine.Gifting.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BusinessLine.Dineout.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[BusinessLine.Food.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f32693a = iArr;
        int[] iArr2 = new int[ThemeCategories.values().length];
        try {
            iArr2[ThemeCategories.THEME_GOURMET.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[ThemeCategories.THEME_DINEOUT_DARK.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
    }
}
