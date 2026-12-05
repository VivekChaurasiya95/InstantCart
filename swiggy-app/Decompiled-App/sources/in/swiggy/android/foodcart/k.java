package in.swiggy.android.foodcart;

import android.view.View;
import android.view.ViewStub;
import androidx.activity.d0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51152a;
    public final /* synthetic */ ViewCartLynxActivity b;

    public /* synthetic */ k(ViewCartLynxActivity viewCartLynxActivity, int i2) {
        this.f51152a = i2;
        this.b = viewCartLynxActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewStub viewStub;
        ViewStub viewStub2;
        int i2 = this.f51152a;
        View viewInflate = null;
        ViewCartLynxActivity viewCartLynxActivity = this.b;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                in.swiggy.android.foodcart.databinding.a aVar = viewCartLynxActivity.C;
                if (aVar == null) {
                    Intrinsics.l("viewCartLynxBinding");
                    throw null;
                }
                ConstraintLayout constraintLayout = aVar.w;
                constraintLayout.getClass();
                in.swiggy.android.feature.logout.a.H(constraintLayout, zBooleanValue);
                return Unit.f87273a;
            case 1:
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
                ObservableField observableField = ViewCartLynxActivity.x1;
                listingCardEntity.getClass();
                if (listingCardEntity instanceof MenuItemV2Entity) {
                    in.swiggy.android.mvvm.services.j jVarW0 = viewCartLynxActivity.W0();
                    in.swiggy.android.foodcart.activityservices.impl.b bVar = jVarW0 instanceof in.swiggy.android.foodcart.activityservices.impl.b ? (in.swiggy.android.foodcart.activityservices.impl.b) jVarW0 : null;
                    if (bVar != null) {
                        m mVar = (m) bVar.f12629a;
                        mVar.getClass();
                        FragmentManager supportFragmentManager = mVar.getSupportFragmentManager();
                        if (supportFragmentManager != null) {
                            int i3 = MenuItemDetailsBottomSheetV4Fragment.j2;
                            MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
                            MenuItem menuItem = menuItemV2Entity.getData().getMenuItem();
                            Restaurant restaurant = menuItemV2Entity.getData().getRestaurant();
                            AnalyticsData analyticsData = menuItemV2Entity.getAnalyticsData();
                            in.swiggy.android.cartkit.interfaces.a aVar2 = viewCartLynxActivity.T;
                            if (aVar2 == null) {
                                Intrinsics.l("mroCartCommunicationService");
                                throw null;
                            }
                            MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4FragmentM = in.swiggy.android.commonapp.navigator.a.m(menuItem, restaurant, analyticsData, aVar2, false, null, null, null, null, null, null, null, false, null, null, 262128);
                            menuItemDetailsBottomSheetV4FragmentM.i2 = new in.swiggy.android.dish.impl.c();
                            in.swiggy.android.dodineoutwidgets.di.a.M(menuItemDetailsBottomSheetV4FragmentM, supportFragmentManager, "MenuItemDetailsBottomSheetV4Fragment", false);
                        }
                    }
                }
                return Unit.f87273a;
            case 2:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                in.swiggy.android.foodcart.databinding.a aVar3 = viewCartLynxActivity.C;
                if (aVar3 == null) {
                    Intrinsics.l("viewCartLynxBinding");
                    throw null;
                }
                androidx.compose.runtime.internal.b bVar2 = aVar3.x.y.w;
                bVar2.getClass();
                try {
                    if (bVar2.m()) {
                        viewInflate = (View) bVar2.f6553c;
                    } else if (zBooleanValue2 && (viewStub = (ViewStub) bVar2.f6552a) != null) {
                        viewInflate = viewStub.inflate();
                    }
                    break;
                } catch (Exception unused) {
                }
                return viewInflate;
            case 3:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                in.swiggy.android.foodcart.databinding.a aVar4 = viewCartLynxActivity.C;
                if (aVar4 == null) {
                    Intrinsics.l("viewCartLynxBinding");
                    throw null;
                }
                androidx.compose.runtime.internal.b bVar3 = aVar4.x.y.y;
                bVar3.getClass();
                try {
                    if (bVar3.m()) {
                        viewInflate = (View) bVar3.f6553c;
                    } else if (zBooleanValue3 && (viewStub2 = (ViewStub) bVar3.f6552a) != null) {
                        viewInflate = viewStub2.inflate();
                    }
                    break;
                } catch (Exception unused2) {
                }
                return viewInflate;
            default:
                return ViewCartLynxActivity.K0(viewCartLynxActivity, (d0) obj);
        }
    }
}
