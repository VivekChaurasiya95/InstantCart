package in.swiggy.android.widget.discovery.facets.compose.factory;

import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetChipType;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f70562a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[DiscoveryFacetChipType.values().length];
        try {
            iArr[DiscoveryFacetChipType.InlineFacet.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DiscoveryFacetChipType.SortOption.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DiscoveryFacetChipType.RangeGroup.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[DiscoveryFacetChipType.Filter.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[DiscoveryFacetChipType.ActiveGroup.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[DiscoveryFacetChipType.Dropdown.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[DiscoveryFacetChipType.SortMenu.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[DiscoveryFacetChipType.More.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        f70562a = iArr;
        int[] iArr2 = new int[DiscoveryFacetsRowType.values().length];
        try {
            iArr2[DiscoveryFacetsRowType.Fixed.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[DiscoveryFacetsRowType.Main.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        b = iArr2;
    }
}
