package in.swiggy.android.widget.grid.compose;

import in.swiggy.android.tejas.commons.listing.grid.model.AssetPosition;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f71778a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ThemeType.values().length];
        try {
            iArr[ThemeType.THEME_TYPE_DARK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ThemeType.THEME_TYPE_LIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f71778a = iArr;
        int[] iArr2 = new int[AssetPosition.values().length];
        try {
            iArr2[AssetPosition.POSITION_TOP.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[AssetPosition.POSITION_BOTTOM.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}
