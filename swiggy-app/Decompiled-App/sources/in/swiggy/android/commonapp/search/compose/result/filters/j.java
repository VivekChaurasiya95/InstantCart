package in.swiggy.android.commonapp.search.compose.result.filters;

import in.swiggy.android.compose.search.result.filters.SearchResultFacetType;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31535a;

    static {
        int[] iArr = new int[SearchResultFacetType.values().length];
        try {
            iArr[SearchResultFacetType.Fixed.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SearchResultFacetType.Quick.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f31535a = iArr;
    }
}
