package in.swiggy.android.discovery.reorder;

import android.view.View;
import androidx.core.view.k2;
import androidx.core.view.p0;
import androidx.core.view.x0;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.feature.fingerprint.TnsApiWorker;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42334a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i2) {
        this.f42334a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f42334a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.accounts.fragmentservices.impl.e eVar = (in.swiggy.android.accounts.fragmentservices.impl.e) obj2;
                SearchOnReorderActivity searchOnReorderActivity = (SearchOnReorderActivity) eVar.b;
                h hVar = (h) obj;
                hVar.getClass();
                if (hVar.equals(c.f42328a)) {
                    searchOnReorderActivity.finish();
                } else {
                    Boolean boolValueOf = null;
                    if (hVar instanceof f) {
                        View currentFocus = searchOnReorderActivity.getCurrentFocus();
                        if (currentFocus == null) {
                            boolValueOf = Boolean.FALSE;
                        } else {
                            WeakHashMap weakHashMap = x0.f10008a;
                            k2 k2VarA = p0.a(currentFocus);
                            if (k2VarA != null) {
                                boolValueOf = Boolean.valueOf(k2VarA.f9964a.q(8));
                            }
                        }
                        if (currentFocus != null && Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                            com.facebook.appevents.internal.e.E(searchOnReorderActivity, currentFocus);
                        }
                        FragmentManager supportFragmentManager = searchOnReorderActivity.getSupportFragmentManager();
                        if (!supportFragmentManager.isDestroyed()) {
                            int i3 = MenuItemDetailsBottomSheetV4Fragment.j2;
                            f fVar = (f) hVar;
                            MenuItem menuItem = fVar.b;
                            Restaurant restaurant = fVar.f42331a;
                            in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.a.m(menuItem, restaurant, in.swiggy.android.feature.home.bookinghud.f.p(menuItem, restaurant, fVar.f42332c), (in.swiggy.android.cartkit.interfaces.a) eVar.f29598c, true, null, null, null, null, null, null, null, false, null, null, 261856), supportFragmentManager, "MenuItemDetailsBottomSheetV4Fragment", false);
                        }
                    } else if (hVar instanceof d) {
                        d dVar = (d) hVar;
                        in.swiggy.android.menupage.d.e((in.swiggy.android.menupage.d) eVar.f29599d, searchOnReorderActivity, dVar.f42329a, Boolean.FALSE, dVar.b, null, null, null, null, 0L, null, null, 3072);
                    } else if (hVar instanceof g) {
                        AtomicBoolean atomicBoolean = TnsApiWorker.o;
                        in.swiggy.android.analytics.gtm.b.e(searchOnReorderActivity, (IFeatureFlags) eVar.f29600e, false);
                    } else {
                        if (!(hVar instanceof e)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        searchOnReorderActivity.U0();
                    }
                }
                return Unit.f87273a;
            default:
                u uVar = (u) obj2;
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
                listingCardEntity.getClass();
                if (listingCardEntity instanceof MenuItemV2Entity) {
                    MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
                    uVar.A.setValue(new in.swiggy.android.commons.utils.l(new f(menuItemV2Entity.getData().getMenuItem(), menuItemV2Entity.getData().getRestaurant(), uVar.f42356e)));
                }
                return Unit.f87273a;
        }
    }
}
