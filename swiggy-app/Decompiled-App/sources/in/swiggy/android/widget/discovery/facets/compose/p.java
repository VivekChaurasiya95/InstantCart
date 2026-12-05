package in.swiggy.android.widget.discovery.facets.compose;

import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetChipType;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsTheme;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f70722a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[DiscoveryFacetChipType.values().length];
        try {
            iArr[DiscoveryFacetChipType.Filter.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DiscoveryFacetChipType.ActiveGroup.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DiscoveryFacetChipType.RangeGroup.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[DiscoveryFacetChipType.Dropdown.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[DiscoveryFacetChipType.SortMenu.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[DiscoveryFacetChipType.More.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[DiscoveryFacetChipType.SortOption.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[DiscoveryFacetChipType.InlineFacet.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        f70722a = iArr;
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
        int[] iArr3 = new int[DiscoveryFacetsTheme.values().length];
        try {
            iArr3[DiscoveryFacetsTheme.Light.ordinal()] = 1;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[DiscoveryFacetsTheme.Dark.ordinal()] = 2;
        } catch (NoSuchFieldError unused12) {
        }
    }
}
