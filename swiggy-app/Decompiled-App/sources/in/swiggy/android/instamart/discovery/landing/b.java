package in.swiggy.android.instamart.discovery.landing;

import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f53533a;

    static {
        int[] iArr = new int[FacetSelectionType.values().length];
        try {
            iArr[FacetSelectionType.SINGLE_SELECT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FacetSelectionType.MULTI_SELECT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FacetSelectionType.RANGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f53533a = iArr;
    }
}
