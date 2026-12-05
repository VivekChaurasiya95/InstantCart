package in.swiggy.android.differentialapps;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f41485a;

    static {
        try {
            new int[ThemeType.values().length][ThemeType.THEME_TYPE_DARK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        int[] iArr = new int[BusinessLine.values().length];
        try {
            iArr[BusinessLine.Instamart.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BusinessLine.Dineout.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        f41485a = iArr;
    }
}
