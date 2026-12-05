package in.swiggy.android.feature.collection;

import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48046a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ThemeType.values().length];
        try {
            iArr[ThemeType.THEME_TYPE_DARK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f48046a = iArr;
        int[] iArr2 = new int[FacetSelectionType.values().length];
        try {
            iArr2[FacetSelectionType.SINGLE_SELECT.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[FacetSelectionType.MULTI_SELECT.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[FacetSelectionType.RANGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}
