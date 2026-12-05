package in.swiggy.android.feature.listing.factories;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.mxn.grid.nativemxn.GridLiteMode;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f49491a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f49492c;

    static {
        int[] iArr = new int[BusinessLine.values().length];
        try {
            iArr[BusinessLine.Instamart.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BusinessLine.Food.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BusinessLine.Dineout.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f49491a = iArr;
        int[] iArr2 = new int[GridLiteMode.values().length];
        try {
            iArr2[GridLiteMode.LIST.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[GridLiteMode.SINGLE_ITEM.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[GridLiteMode.FULL.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
        int[] iArr3 = new int[ThemeCategories.values().length];
        try {
            iArr3[ThemeCategories.THEME_GOURMET.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[ThemeCategories.THEME_DINEOUT_DARK.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        f49492c = iArr3;
    }
}
