package in.swiggy.android.customisationsheets.utils;

import in.swiggy.android.dls.theme.ThemeType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f39275a;

    static {
        int[] iArr = new int[ThemeType.values().length];
        try {
            iArr[ThemeType.DO_DIGITAL_MENU_BRAND_BLUE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ThemeType.DO_DIGITAL_MENU_BRAND_BLACK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ThemeType.DO_DIGITAL_MENU_BRAND_GREEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ThemeType.DO_DIGITAL_MENU_BRAND_ORANGE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f39275a = iArr;
    }
}
