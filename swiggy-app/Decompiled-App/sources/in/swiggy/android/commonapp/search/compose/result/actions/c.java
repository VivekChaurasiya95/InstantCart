package in.swiggy.android.commonapp.search.compose.result.actions;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.search.navigation.t;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f31452a;
    public final IMroCartService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f31453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f31454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f31455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f31456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f31457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f31458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LocationChangeFragment f31459i;

    public c(AppCompatActivity appCompatActivity, SearchRoute searchRoute, IMroCartService iMroCartService, in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2) {
        appCompatActivity.getClass();
        searchRoute.getClass();
        iMroCartService.getClass();
        bVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        bVar2.getClass();
        this.f31452a = appCompatActivity;
        this.b = iMroCartService;
        this.f31453c = bVar;
        this.f31454d = aVar;
        this.f31455e = aVar2;
        this.f31456f = bVar2;
        this.f31457g = Intrinsics.e(searchRoute.b, "food");
    }

    public final boolean a(t tVar) {
        if (this.f31458h || !this.f31457g || !((Boolean) tVar.invoke()).booleanValue()) {
            return false;
        }
        AppCompatActivity appCompatActivity = this.f31452a;
        return in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity) && appCompatActivity.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f31458h) {
            return;
        }
        this.f31458h = true;
        LocationChangeFragment locationChangeFragment = this.f31459i;
        if (locationChangeFragment == null) {
            return;
        }
        this.f31459i = null;
        locationChangeFragment.dismissAllowingStateLoss();
    }
}
