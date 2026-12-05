package in.swiggy.android.dagger.generated;

import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.GiftCardOrdersRoute;
import in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingRoute;
import in.swiggy.android.compose.screen.host.InstamartPrintPreviewRoute;
import in.swiggy.android.compose.screen.host.InstamartPrintUploadRoute;
import in.swiggy.android.compose.screen.host.LandingCollectionRoute;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.compose.screen.host.RatingRoute;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.c2;
import in.swiggy.android.compose.screen.host.d2;
import in.swiggy.android.compose.screen.host.g2;
import in.swiggy.android.composer.feature.referral.ui.n;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements d2, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39684a;
    public final /* synthetic */ c2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39685c;

    public /* synthetic */ d(c2 c2Var, Object obj, int i2) {
        this.f39684a = i2;
        this.b = c2Var;
        this.f39685c = obj;
    }

    public final g2 a(ComposeHostRoute composeHostRoute) {
        int i2 = this.f39684a;
        Object obj = this.f39685c;
        c2 c2Var = this.b;
        switch (i2) {
            case 0:
                GiftCardOrdersRoute giftCardOrdersRoute = (GiftCardOrdersRoute) composeHostRoute;
                giftCardOrdersRoute.getClass();
                return c2Var.a(giftCardOrdersRoute.f33929c, null, new n(15, (in.swiggy.android.web.intentChooser.b) obj, giftCardOrdersRoute));
            case 1:
                InstamartDiscoveryLandingRoute instamartDiscoveryLandingRoute = (InstamartDiscoveryLandingRoute) composeHostRoute;
                instamartDiscoveryLandingRoute.getClass();
                return c2Var.a(instamartDiscoveryLandingRoute.f33952c, null, new n(13, (in.swiggy.android.widget.compact.item.compose.factory.j) obj, instamartDiscoveryLandingRoute));
            case 2:
                LandingCollectionRoute landingCollectionRoute = (LandingCollectionRoute) composeHostRoute;
                landingCollectionRoute.getClass();
                return c2Var.a(landingCollectionRoute.N, null, new n(11, (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) obj, landingCollectionRoute));
            case 3:
                MenuRoute menuRoute = (MenuRoute) composeHostRoute;
                menuRoute.getClass();
                return c2Var.a(menuRoute.C0, null, new n(12, (com.airbnb.lottie.network.f) obj, menuRoute));
            case 4:
                RatingRoute ratingRoute = (RatingRoute) composeHostRoute;
                ratingRoute.getClass();
                return c2Var.a(ratingRoute.f34558e, null, new n(14, (com.google.net.cronet.okhttptransport.b) obj, ratingRoute));
            case 5:
                SearchRoute searchRoute = (SearchRoute) composeHostRoute;
                searchRoute.getClass();
                return c2Var.a(searchRoute.f34591h, null, new n(10, (in.swiggy.android.mndutils.n) obj, searchRoute));
            case 6:
                InstamartPrintUploadRoute instamartPrintUploadRoute = (InstamartPrintUploadRoute) composeHostRoute;
                instamartPrintUploadRoute.getClass();
                return c2Var.a(instamartPrintUploadRoute.f33965g, null, new n(16, (in.swiggy.android.widget.compact.item.v2.compose.factory.j) obj, instamartPrintUploadRoute));
            default:
                InstamartPrintPreviewRoute instamartPrintPreviewRoute = (InstamartPrintPreviewRoute) composeHostRoute;
                instamartPrintPreviewRoute.getClass();
                return c2Var.a(instamartPrintPreviewRoute.f33958f, null, new n(17, (in.swiggy.android.widget.horizontal.menu.item.compose.factory.a) obj, instamartPrintPreviewRoute));
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f39684a) {
            case 0:
                if ((obj instanceof d2) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 1:
                if ((obj instanceof d2) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 2:
                if ((obj instanceof d2) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 3:
                if ((obj instanceof d2) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 4:
                if ((obj instanceof d2) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 5:
                if ((obj instanceof d2) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            case 6:
                if ((obj instanceof d2) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof d2) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        switch (this.f39684a) {
            case 0:
                return new FunctionReferenceImpl(1, m.class, "entryInstance", "provideGeneratedGiftCardOrdersComposeHostEntryRegistrationRootEntryComponent_c8e84d8aInstaller$entryInstance(Lin/swiggy/android/compose/screen/host/ComposeHostEntryComponentStore;Lin/swiggy/android/dagger/generated/GeneratedGiftCardOrdersComposeHostEntryRegistrationRootEntryComponent_c8e84d8a$Factory;Lin/swiggy/android/compose/screen/host/GiftCardOrdersRoute;)Lin/swiggy/android/compose/screen/host/ComposeHostEntryInstance;", 0);
            case 1:
                return new FunctionReferenceImpl(1, m.class, "entryInstance", "provideGeneratedInstamartDiscoveryLandingComposeHostEntryRegistrationRootEntryComponent_9a18fed5Installer$entryInstance(Lin/swiggy/android/compose/screen/host/ComposeHostEntryComponentStore;Lin/swiggy/android/dagger/generated/GeneratedInstamartDiscoveryLandingComposeHostEntryRegistrationRootEntryComponent_9a18fed5$Factory;Lin/swiggy/android/compose/screen/host/InstamartDiscoveryLandingRoute;)Lin/swiggy/android/compose/screen/host/ComposeHostEntryInstance;", 0);
            case 2:
                return new FunctionReferenceImpl(1, m.class, "entryInstance", "provideGeneratedLandingCollectionComposeHostEntryRegistrationRootEntryComponent_7ff364d2Installer$entryInstance(Lin/swiggy/android/compose/screen/host/ComposeHostEntryComponentStore;Lin/swiggy/android/dagger/generated/GeneratedLandingCollectionComposeHostEntryRegistrationRootEntryComponent_7ff364d2$Factory;Lin/swiggy/android/compose/screen/host/LandingCollectionRoute;)Lin/swiggy/android/compose/screen/host/ComposeHostEntryInstance;", 0);
            case 3:
                return new FunctionReferenceImpl(1, m.class, "entryInstance", "provideGeneratedMenuComposeHostEntryRegistrationRootEntryComponent_70018184Installer$entryInstance(Lin/swiggy/android/compose/screen/host/ComposeHostEntryComponentStore;Lin/swiggy/android/dagger/generated/GeneratedMenuComposeHostEntryRegistrationRootEntryComponent_70018184$Factory;Lin/swiggy/android/compose/screen/host/MenuRoute;)Lin/swiggy/android/compose/screen/host/ComposeHostEntryInstance;", 0);
            case 4:
                return new FunctionReferenceImpl(1, m.class, "entryInstance", "provideGeneratedRatingComposeHostEntryRegistrationRootEntryComponent_b6e7e7c2Installer$entryInstance(Lin/swiggy/android/compose/screen/host/ComposeHostEntryComponentStore;Lin/swiggy/android/dagger/generated/GeneratedRatingComposeHostEntryRegistrationRootEntryComponent_b6e7e7c2$Factory;Lin/swiggy/android/compose/screen/host/RatingRoute;)Lin/swiggy/android/compose/screen/host/ComposeHostEntryInstance;", 0);
            case 5:
                return new FunctionReferenceImpl(1, m.class, "entryInstance", "provideGeneratedSearchComposeHostEntryRegistrationRootEntryComponent_ade56d4dInstaller$entryInstance(Lin/swiggy/android/compose/screen/host/ComposeHostEntryComponentStore;Lin/swiggy/android/dagger/generated/GeneratedSearchComposeHostEntryRegistrationRootEntryComponent_ade56d4d$Factory;Lin/swiggy/android/compose/screen/host/SearchRoute;)Lin/swiggy/android/compose/screen/host/ComposeHostEntryInstance;", 0);
            case 6:
                return new FunctionReferenceImpl(1, m.class, "entryInstance", "provideGeneratedInstamartPrintComposeHostEntryRegistrationRootEntryComponent_4a6102a1Installer$entryInstance(Lin/swiggy/android/compose/screen/host/ComposeHostEntryComponentStore;Lin/swiggy/android/dagger/generated/GeneratedInstamartPrintComposeHostEntryRegistrationRootEntryComponent_4a6102a1$Factory;Lin/swiggy/android/compose/screen/host/InstamartPrintUploadRoute;)Lin/swiggy/android/compose/screen/host/ComposeHostEntryInstance;", 0);
            default:
                return new FunctionReferenceImpl(1, m.class, "entryInstance", "provideGeneratedInstamartPrintPreviewComposeHostEntryRegistrationRootEntryComponent_2a50a569Installer$entryInstance(Lin/swiggy/android/compose/screen/host/ComposeHostEntryComponentStore;Lin/swiggy/android/dagger/generated/GeneratedInstamartPrintPreviewComposeHostEntryRegistrationRootEntryComponent_2a50a569$Factory;Lin/swiggy/android/compose/screen/host/InstamartPrintPreviewRoute;)Lin/swiggy/android/compose/screen/host/ComposeHostEntryInstance;", 0);
        }
    }

    public final int hashCode() {
        switch (this.f39684a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
        }
        return getFunctionDelegate().hashCode();
    }
}
