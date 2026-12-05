package in.swiggy.android.customisationsheets.sheets.ui;

import in.swiggy.android.dls.theme.ThemeType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f39222a;

    static {
        int[] iArr = new int[ThemeType.values().length];
        try {
            iArr[ThemeType.DARK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ThemeType.GOURMET_DARK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ThemeType.INSTAMART_DARK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f39222a = iArr;
    }
}
