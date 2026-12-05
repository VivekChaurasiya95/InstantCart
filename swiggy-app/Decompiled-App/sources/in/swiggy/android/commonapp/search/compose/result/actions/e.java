package in.swiggy.android.commonapp.search.compose.result.actions;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.restaurantlistingpage.RestaurantListingFragment;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements in.swiggy.android.compose.search.result.actions.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f31461a;
    public final in.swiggy.android.restaurantlistingpage.navigator.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RestaurantListingFragment f31463d;

    public e(AppCompatActivity appCompatActivity, in.swiggy.android.restaurantlistingpage.navigator.a aVar, SearchRoute searchRoute) {
        appCompatActivity.getClass();
        searchRoute.getClass();
        this.f31461a = appCompatActivity;
        this.b = aVar;
        this.f31462c = searchRoute.f34591h;
    }

    public final void a(FragmentManager fragmentManager) {
        Bundle arguments;
        if (fragmentManager.isDestroyed() || fragmentManager.isStateSaved()) {
            return;
        }
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("RestaurantListingFragme");
        if (fragmentFindFragmentByTag == null && ((fragmentFindFragmentByTag = this.f31463d) == null || fragmentFindFragmentByTag.getLifecycle().getState() != Lifecycle.State.INITIALIZED || fragmentFindFragmentByTag.isRemoving())) {
            fragmentFindFragmentByTag = null;
        }
        if (Intrinsics.e((fragmentFindFragmentByTag == null || (arguments = fragmentFindFragmentByTag.getArguments()) == null) ? null : arguments.getString("compose_search_restaurant_listing_entry"), this.f31462c)) {
            fragmentManager.popBackStack("RestaurantListingFragme", 1);
            this.f31463d = null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        AppCompatActivity appCompatActivity = this.f31461a;
        if (appCompatActivity.isChangingConfigurations() || appCompatActivity.isFinishing() || appCompatActivity.isDestroyed()) {
            return;
        }
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        if (supportFragmentManager.isDestroyed()) {
            return;
        }
        if (supportFragmentManager.isStateSaved()) {
            n.w(LifecycleOwnerKt.getLifecycleScope(appCompatActivity), null, null, new SearchRestaurantListingActions$close$1(this, supportFragmentManager, null), 3);
        } else {
            a(supportFragmentManager);
        }
    }
}
