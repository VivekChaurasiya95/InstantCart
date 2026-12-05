package in.swiggy.android.commonapp.search.compose.result.filters;

import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionType;
import in.swiggy.android.tejas.feature.listing.facets.model.MultiLevelFacetType;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31527a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[MultiLevelFacetType.values().length];
        try {
            iArr[MultiLevelFacetType.FACET_TYPE_FIXED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MultiLevelFacetType.FACET_TYPE_QUICK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f31527a = iArr;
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
