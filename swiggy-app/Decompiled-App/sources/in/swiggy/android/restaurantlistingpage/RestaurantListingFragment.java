package in.swiggy.android.restaurantlistingpage;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.foodcartcommons.fragment.ComponentCartFragment;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.componentkit.basecrouton.ui.j;
import java.util.HashMap;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/restaurantlistingpage/RestaurantListingFragment;", "Lin/swiggy/android/foodcartcommons/fragment/ComponentCartFragment;", "Lin/swiggy/android/restaurantlistingpage/i;", "Lin/swiggy/android/restaurantlistingpage/databinding/a;", "Lin/swiggy/android/dishkit/interfaces/a;", "<init>", "()V", "restaurantlistingpage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantListingFragment extends ComponentCartFragment<i, in.swiggy.android.restaurantlistingpage.databinding.a> implements in.swiggy.android.dishkit.interfaces.a {
    public static final /* synthetic */ int y1 = 0;
    public dagger.b e1;
    public in.swiggy.android.tejas.feature.relevance.b g1;
    public Optional p1;
    public final h x1;

    public RestaurantListingFragment() {
        super(d.layout_restaurant_listing, q.a(i.class));
        this.x1 = new h(this, 0);
    }

    @Override // in.swiggy.android.base.fragments.arch.ComponentBaseFragment
    public final String B1() {
        return "explore";
    }

    @Override // in.swiggy.android.dishkit.interfaces.a
    public final void F(ListingMenuItem listingMenuItem, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData, AnalyticsData analyticsData2, Restaurant restaurant, HashMap map, Function0 function0, boolean z) {
        listingMenuItem.getClass();
        restaurant.getClass();
        function0.getClass();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager != null) {
            int i2 = MenuItemDetailsBottomSheetV4Fragment.j2;
            MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4FragmentM = in.swiggy.android.commonapp.navigator.a.m(listingMenuItem.getMenuItem(), restaurant, analyticsData, C1(), true, map, requestContextMetadata, null, null, null, null, null, z, null, null, 245632);
            dagger.b bVar = this.e1;
            if (bVar == null) {
                Intrinsics.l("membersInjector");
                throw null;
            }
            bVar.injectMembers(menuItemDetailsBottomSheetV4FragmentM);
            in.swiggy.android.dodineoutwidgets.di.a.M(menuItemDetailsBottomSheetV4FragmentM, supportFragmentManager, "MenuItemDetailsBottomSheetV4Fragment", false);
        }
    }

    @Override // in.swiggy.android.dishkit.interfaces.a
    public final Function1 L2() {
        return this.x1;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "RestaurantListingFragment";
    }

    @Override // in.swiggy.android.base.fragments.arch.ComponentBaseFragment, in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        q0 q0Var = ((i) u1()).O.x1;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        new j(q0Var, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), getViewLifecycleOwner().getLifecycle(), new h(this, 1));
        q0 q0Var2 = ((i) u1()).O.A1;
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        new j(q0Var2, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), getViewLifecycleOwner().getLifecycle(), new h(this, 2));
    }
}
