package in.swiggy.android.instamart.discovery.landing.compose.screen;

import in.swiggy.android.widget.compose.kit.UiEvent$DiscoveryFacetPopupType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f53674a;

    static {
        int[] iArr = new int[UiEvent$DiscoveryFacetPopupType.values().length];
        try {
            iArr[UiEvent$DiscoveryFacetPopupType.AllFilters.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[UiEvent$DiscoveryFacetPopupType.FacetGroup.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f53674a = iArr;
    }
}
