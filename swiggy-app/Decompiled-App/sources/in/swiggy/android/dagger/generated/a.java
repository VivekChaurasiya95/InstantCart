package in.swiggy.android.dagger.generated;

import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.GiftCardOrdersRoute;
import in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingRoute;
import in.swiggy.android.compose.screen.host.InstamartPrintPreviewRoute;
import in.swiggy.android.compose.screen.host.InstamartPrintUploadRoute;
import in.swiggy.android.compose.screen.host.LandingCollectionRoute;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.compose.screen.host.RatingRoute;
import in.swiggy.android.compose.screen.host.SearchAutoSuggestRoute;
import in.swiggy.android.compose.screen.host.SearchPreSearchRoute;
import in.swiggy.android.compose.screen.host.SearchResultRoute;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.a3;
import in.swiggy.android.compose.screen.host.b3;
import in.swiggy.android.compose.screen.host.x2;
import in.swiggy.android.compose.screen.host.y2;
import in.swiggy.android.compose.screen.host.z2;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39680a;

    public /* synthetic */ a(int i2) {
        this.f39680a = i2;
    }

    @Override // in.swiggy.android.compose.screen.host.b3
    public final a3 a(ComposeHostRoute composeHostRoute) {
        int i2 = this.f39680a;
        z2 z2Var = z2.f35960a;
        switch (i2) {
            case 0:
                composeHostRoute.getClass();
                if ((composeHostRoute instanceof GiftCardOrdersRoute) || (composeHostRoute instanceof InstamartDiscoveryLandingRoute) || (composeHostRoute instanceof LandingCollectionRoute) || (composeHostRoute instanceof MenuRoute) || (composeHostRoute instanceof RatingRoute)) {
                    return z2Var;
                }
                if (composeHostRoute instanceof SearchRoute) {
                    return y2.f35927a;
                }
                if (composeHostRoute instanceof SearchAutoSuggestRoute) {
                    return new x2(new in.swiggy.android.composer.feature.remindNudge.c(28));
                }
                if (composeHostRoute instanceof SearchPreSearchRoute) {
                    return new x2(new in.swiggy.android.composer.feature.remindNudge.c(29));
                }
                if (composeHostRoute instanceof SearchResultRoute) {
                    return new x2(new c(0));
                }
                return null;
            default:
                composeHostRoute.getClass();
                if ((composeHostRoute instanceof InstamartPrintPreviewRoute) || (composeHostRoute instanceof InstamartPrintUploadRoute)) {
                    return z2Var;
                }
                return null;
        }
    }
}
