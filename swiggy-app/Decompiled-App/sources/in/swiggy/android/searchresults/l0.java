package in.swiggy.android.searchresults;

import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionType;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f64069a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[WidgetVariant.values().length];
        try {
            iArr[WidgetVariant.VARIANT_IM_SHIMMER_WITH_FILTERS_COMPACT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WidgetVariant.VARIANT_IM_SHIMMER_WITHOUT_FILTERS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f64069a = iArr;
        int[] iArr2 = new int[FacetSelectionType.values().length];
        try {
            iArr2[FacetSelectionType.SINGLE_SELECT.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[FacetSelectionType.MULTI_SELECT.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[FacetSelectionType.RANGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
    }
}
