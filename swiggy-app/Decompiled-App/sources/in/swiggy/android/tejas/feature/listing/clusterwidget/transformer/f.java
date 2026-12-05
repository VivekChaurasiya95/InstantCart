package in.swiggy.android.tejas.feature.listing.clusterwidget.transformer;

import in.swiggy.android.tejas.commons.listing.grid.model.ClusterThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class f {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;

    static {
        int[] iArr = new int[ClusterThemeType.values().length];
        try {
            iArr[ClusterThemeType.THEME_TYPE_ACTIVE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ClusterThemeType.THEME_TYPE_INACTIVE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
        int[] iArr2 = new int[DimensionType.values().length];
        try {
            iArr2[DimensionType.TYPE_RELATIVE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[DimensionType.TYPE_ABSOLUTE.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$1 = iArr2;
    }
}
