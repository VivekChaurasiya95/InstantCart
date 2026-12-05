package in.swiggy.android.apputils;

import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.utils.ThemeCategories;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f30287a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[AppType.values().length];
        try {
            iArr[AppType.Instamart.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AppType.Toing.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f30287a = iArr;
        int[] iArr2 = new int[ThemeCategories.values().length];
        try {
            iArr2[ThemeCategories.THEME_DINEOUT_DARK.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[ThemeCategories.THEME_GOURMET.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}
