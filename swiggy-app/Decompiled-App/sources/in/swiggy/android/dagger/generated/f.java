package in.swiggy.android.dagger.generated;

import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.SearchAutoSuggestRoute;
import in.swiggy.android.compose.screen.host.SearchPreSearchRoute;
import in.swiggy.android.compose.screen.host.SearchResultRoute;
import in.swiggy.android.compose.screen.host.c2;
import in.swiggy.android.compose.screen.host.d2;
import in.swiggy.android.compose.screen.host.g2;
import in.swiggy.android.composer.feature.referral.ui.n;
import in.swiggy.android.mndutils.m;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements d2, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39689a;
    public final /* synthetic */ c2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ComposeHostRoute f39690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f39691d;

    public /* synthetic */ f(c2 c2Var, ComposeHostRoute composeHostRoute, Object obj, int i2) {
        this.f39689a = i2;
        this.b = c2Var;
        this.f39690c = composeHostRoute;
        this.f39691d = obj;
    }

    public final g2 a(ComposeHostRoute composeHostRoute) {
        int i2 = this.f39689a;
        Object obj = this.f39691d;
        ComposeHostRoute composeHostRoute2 = this.f39690c;
        c2 c2Var = this.b;
        switch (i2) {
            case 0:
                SearchAutoSuggestRoute searchAutoSuggestRoute = (SearchAutoSuggestRoute) composeHostRoute;
                searchAutoSuggestRoute.getClass();
                return c2Var.a(searchAutoSuggestRoute.f34567d, composeHostRoute2.getF34558e(), new n(18, (m) obj, searchAutoSuggestRoute));
            case 1:
                SearchPreSearchRoute searchPreSearchRoute = (SearchPreSearchRoute) composeHostRoute;
                searchPreSearchRoute.getClass();
                return c2Var.a(searchPreSearchRoute.f34569c, composeHostRoute2.getF34558e(), new n(19, (io.ktor.client.plugins.api.c) obj, searchPreSearchRoute));
            default:
                SearchResultRoute searchResultRoute = (SearchResultRoute) composeHostRoute;
                searchResultRoute.getClass();
                return c2Var.a(searchResultRoute.f34584d, composeHostRoute2.getF34558e(), new n(20, (org.jose4j.jwa.e) obj, searchResultRoute));
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f39689a) {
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
            default:
                if ((obj instanceof d2) && (obj instanceof j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        switch (this.f39689a) {
            case 0:
                return new FunctionReferenceImpl(1, kotlin.jvm.internal.m.class, "entryInstance", "provideSearchAutoSuggestRouteInstaller_51f4ab4c$entryInstance(Lin/swiggy/android/compose/screen/host/ComposeHostEntryComponentStore;Lin/swiggy/android/compose/screen/host/ComposeHostRoute;Lin/swiggy/android/dagger/generated/GeneratedSearchAutoSuggestComposeHostEntryRegistrationNestedEntryComponent_987accca$Factory;Lin/swiggy/android/compose/screen/host/SearchAutoSuggestRoute;)Lin/swiggy/android/compose/screen/host/ComposeHostEntryInstance;", 0);
            case 1:
                return new FunctionReferenceImpl(1, kotlin.jvm.internal.m.class, "entryInstance", "provideSearchPreSearchRouteInstaller_fad69fb6$entryInstance(Lin/swiggy/android/compose/screen/host/ComposeHostEntryComponentStore;Lin/swiggy/android/compose/screen/host/ComposeHostRoute;Lin/swiggy/android/dagger/generated/GeneratedSearchPreSearchComposeHostEntryRegistrationNestedEntryComponent_ca915820$Factory;Lin/swiggy/android/compose/screen/host/SearchPreSearchRoute;)Lin/swiggy/android/compose/screen/host/ComposeHostEntryInstance;", 0);
            default:
                return new FunctionReferenceImpl(1, kotlin.jvm.internal.m.class, "entryInstance", "provideSearchResultRouteInstaller_ea46fa54$entryInstance(Lin/swiggy/android/compose/screen/host/ComposeHostEntryComponentStore;Lin/swiggy/android/compose/screen/host/ComposeHostRoute;Lin/swiggy/android/dagger/generated/GeneratedSearchResultComposeHostEntryRegistrationNestedEntryComponent_e33c8f0a$Factory;Lin/swiggy/android/compose/screen/host/SearchResultRoute;)Lin/swiggy/android/compose/screen/host/ComposeHostEntryInstance;", 0);
        }
    }

    public final int hashCode() {
        switch (this.f39689a) {
            case 0:
                break;
            case 1:
                break;
        }
        return getFunctionDelegate().hashCode();
    }
}
