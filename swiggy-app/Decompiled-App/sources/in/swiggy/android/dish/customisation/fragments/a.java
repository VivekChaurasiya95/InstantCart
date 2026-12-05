package in.swiggy.android.dish.customisation.fragments;

import in.swiggy.android.dls.theme.ThemeType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f43393a;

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
        f43393a = iArr;
    }
}
