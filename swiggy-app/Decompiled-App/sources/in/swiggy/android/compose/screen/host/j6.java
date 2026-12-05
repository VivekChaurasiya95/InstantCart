package in.swiggy.android.compose.screen.host;

import androidx.lifecycle.Lifecycle;
import in.swiggy.android.widget.compose.kit.UiEvent$DiscoveryFacetPopupType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class j6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f35105a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[Lifecycle.Event.values().length];
        try {
            iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f35105a = iArr;
        int[] iArr2 = new int[UiEvent$DiscoveryFacetPopupType.values().length];
        try {
            iArr2[UiEvent$DiscoveryFacetPopupType.AllFilters.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[UiEvent$DiscoveryFacetPopupType.FacetGroup.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}
