package in.swiggy.android.commonapp.search.compose.result.filters;

import in.swiggy.android.tejas.feature.listing.facets.model.MultiLevelFacetType;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31509a;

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
        f31509a = iArr;
    }
}
