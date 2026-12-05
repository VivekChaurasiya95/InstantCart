package in.swiggy.android.compose.search.result.filters;

import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetChipType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f36789a;

    static {
        int[] iArr = new int[DiscoveryFacetChipType.values().length];
        try {
            iArr[DiscoveryFacetChipType.InlineFacet.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DiscoveryFacetChipType.SortMenu.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DiscoveryFacetChipType.SortOption.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f36789a = iArr;
    }
}
