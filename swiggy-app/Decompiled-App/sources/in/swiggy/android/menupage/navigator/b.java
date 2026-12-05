package in.swiggy.android.menupage.navigator;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.menupage.d;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.menu.outletselector.model.OutletSelectorBundle;
import in.swiggy.koordinates.core.e;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f56473a;

    public b(dagger.a aVar) {
        aVar.getClass();
        this.f56473a = aVar;
    }

    public final void a(FragmentActivity fragmentActivity, String str, String str2, String str3, HashMap map) {
        str2.getClass();
        Object obj = map != null ? map.get("flowContext") : null;
        FlowContext flowContext = obj instanceof FlowContext ? (FlowContext) obj : null;
        Object obj2 = this.f56473a.get();
        obj2.getClass();
        d.e((d) obj2, fragmentActivity, str, null, str2, str3, null, null, map, 0L, flowContext, null, 2572);
    }

    public final void b(Fragment fragment, RestaurantEntity restaurantEntity, Map map, String str, e eVar, Map map2, Function1 function1) {
        fragment.getClass();
        restaurantEntity.getClass();
        str.getClass();
        eVar.getClass();
        function1.getClass();
        if (fragment.isRemoving()) {
            return;
        }
        Restaurant data = restaurantEntity.getData();
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("MenuOutletSelectorFragment");
        if ((fragmentFindFragmentByTag instanceof MenuOutletSelectorFragment ? (MenuOutletSelectorFragment) fragmentFindFragmentByTag : null) == null) {
            OutletSelectorBundle outletSelectorBundle = new OutletSelectorBundle(Double.valueOf(eVar.f85061a), Double.valueOf(eVar.b), data, str, map);
            MenuOutletSelectorFragment.d2.getClass();
            MenuOutletSelectorFragment menuOutletSelectorFragmentL = in.swiggy.android.commonapp.navigator.e.l(outletSelectorBundle);
            menuOutletSelectorFragmentL.Z1 = new org.jose4j.jwa.e(26, restaurantEntity, map2, function1);
            menuOutletSelectorFragmentL.show(childFragmentManager, "MenuOutletSelectorFragment");
        }
    }
}
