package in.swiggy.android.widgetitem.dishfirst;

import androidx.databinding.ObservableField;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.BadgePosition;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79493a;
    public final /* synthetic */ o b;

    public /* synthetic */ n(o oVar, int i2) {
        this.f79493a = i2;
        this.b = oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ICartService iCartService;
        int i2;
        int i3 = this.f79493a;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        boolean z2 = false;
        z = false;
        boolean z3 = false;
        iN = 0;
        iN = 0;
        int iN = 0;
        int i4 = 0;
        z = false;
        ICartService iCartService2 = null;
        iCartService2 = null;
        o oVar = this.b;
        switch (i3) {
            case 0:
                ICartServiceProvider iCartServiceProvider = oVar.f79501i;
                String str = oVar.U.mId;
                String str2 = str == null ? "" : str;
                in.swiggy.android.apputils.f fVar = oVar.I;
                if (fVar != null && fVar.b.b) {
                    z = true;
                }
                if (fVar != null && (iCartService = fVar.f30324a) != null) {
                    iCartService2 = iCartService;
                }
                return in.swiggy.android.dodineoutwidgets.di.a.p(iCartServiceProvider, str2, z, iCartService2);
            case 1:
                RestaurantEntity restaurantEntity = new RestaurantEntity(oVar.U, null, null, null, null, null, false, null, null, 510, null);
                restaurantEntity.setContextMetadata(oVar.t);
                return restaurantEntity;
            case 2:
                return new ObservableField(oVar.P0());
            case 3:
                MenuItemV2Entity menuItemV2Entity = new MenuItemV2Entity(new ListingMenuItem(oVar.T, oVar.U, oVar.s, null, null, 24, null), null, true, null, null, null, null, 96, null);
                String str3 = menuItemV2Entity.getData().getMenuItem().mId;
                str3.getClass();
                menuItemV2Entity.setDeeplink(in.swiggy.android.menucommons.util.a.a(str3, menuItemV2Entity.getData().getMenuItem().menuScrollConfig, oVar.f79494a.getCta(), (in.swiggy.android.menucommons.generator.b) oVar.U1.getF87262a(), (RestaurantEntity) oVar.V1.getF87262a(), new LinkedHashMap()));
                return menuItemV2Entity;
            case 4:
                in.swiggy.android.mvvm.services.k kVar = oVar.b;
                in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = oVar.f79494a;
                boolean z4 = oVar.f79504l;
                int iN2 = kVar.n(w.small_dish_item_card_height_without_image);
                int iN3 = kVar.n(w.small_dish_item_card_height);
                int iN4 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                int iN5 = kVar.n(w.small_dish_item_card_rx_info_height);
                Integer num = oVar.w;
                if (num != null) {
                    iN3 = num.intValue() + iN2;
                }
                if (oVar.P) {
                    iN3 -= kVar.n(in.swiggy.android.commonsui.ui.g.dimen_17dp);
                }
                if (!z4) {
                    iN3 -= iN4;
                }
                int i5 = aVar.getHideRestaurantDetails() ? iN3 - iN5 : iN3 + iN5;
                if (oVar.z1()) {
                    List<BadgePosition> listJ = kotlin.collections.a0.j(BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_BELOW_DISH_TITLE, BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION);
                    if ((listJ instanceof Collection) && listJ.isEmpty()) {
                        i2 = 0;
                    } else {
                        i2 = 0;
                        for (BadgePosition badgePosition : listJ) {
                            List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> list = aVar.getMenuItem().getMenuItem().widgetBadges;
                            list.getClass();
                            List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> list2 = list;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator<T> it = list2.iterator();
                                while (it.hasNext()) {
                                    if (((in.swiggy.android.tejas.commons.oldapi.models.menu.d) it.next()).b() == badgePosition) {
                                        i2++;
                                        if (i2 >= 0) {
                                            break;
                                        }
                                        kotlin.collections.a0.o();
                                        throw null;
                                    }
                                }
                            }
                        }
                    }
                    int iN6 = kVar.n(w.dish_first_widget_badge_row_height) * i2;
                    List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> list3 = aVar.getMenuItem().getMenuItem().widgetBadges;
                    list3.getClass();
                    List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> list4 = list3;
                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                        Iterator<T> it2 = list4.iterator();
                        while (it2.hasNext()) {
                            if (((in.swiggy.android.tejas.commons.oldapi.models.menu.d) it2.next()).b() == BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION) {
                                if (z4) {
                                    iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                                }
                            }
                        }
                    }
                    i4 = iN6 - iN;
                }
                return Integer.valueOf(i5 + i4);
            case 5:
                return oVar.U0().getCart();
            case 6:
                in.swiggy.android.analytics.interfaces.a aVar2 = oVar.o;
                AnalyticsData analyticsData = oVar.s;
                String screenName = analyticsData.getScreenName();
                Integer position = analyticsData.getPosition();
                Restaurant restaurant = oVar.U;
                String str4 = restaurant.adTrackingID;
                if (str4 == null) {
                    str4 = "";
                }
                String strA = in.swiggy.android.listingkit.analytics.a.a(str4, analyticsData.getImpressionObjectName());
                String value = analyticsData.getValue();
                String str5 = restaurant.adTrackingID;
                if (str5 == null) {
                    str5 = "";
                }
                String strB = in.swiggy.android.listingkit.analytics.a.b(str5, analyticsData.getContext());
                String str6 = restaurant.adTrackingID;
                return new i(aVar2, screenName, position, strA, value, strB, str6 == null ? "" : str6);
            case 7:
                in.swiggy.android.analytics.interfaces.a aVar3 = oVar.o;
                AnalyticsData analyticsData2 = oVar.s;
                String str7 = "";
                String screenName2 = analyticsData2.getScreenName();
                Integer position2 = analyticsData2.getPosition();
                Restaurant restaurant2 = oVar.U;
                String str8 = restaurant2.adTrackingID;
                if (str8 == null) {
                    str8 = str7;
                }
                String strA2 = in.swiggy.android.listingkit.analytics.a.a(str8, analyticsData2.getClickObjectName());
                String value2 = analyticsData2.getValue();
                String str9 = restaurant2.adTrackingID;
                String strB2 = in.swiggy.android.listingkit.analytics.a.b(str9 != null ? str9 : "", analyticsData2.getContext());
                String attributionContext = analyticsData2.getAttributionContext();
                String str10 = restaurant2.mId;
                Integer intOrNull = StringsKt.toIntOrNull(oVar.r);
                Integer numValueOf = Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 9999);
                Integer intOrNull2 = StringsKt.toIntOrNull(oVar.q);
                return new c(aVar3, screenName2, position2, strA2, value2, strB2, attributionContext, str10, numValueOf, Integer.valueOf(intOrNull2 != null ? intOrNull2.intValue() : 9999));
            case 8:
                if (Intrinsics.e(oVar.p, "menu") && com.payu.otpparser.d.d0(oVar.f79495c)) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 9:
                return new in.swiggy.android.dish.dishviewmodels.t(oVar, 12);
            case 10:
                in.swiggy.android.widget.commons.offers.b bVar = new in.swiggy.android.widget.commons.offers.b(oVar.U, oVar.b, false, in.swiggy.android.commonsui.ui.g.dimen_14dp, in.swiggy.android.commonsui.ui.g.dimen_68dp);
                bVar.a();
                return bVar;
            case 11:
                if (oVar.A1() && ((Boolean) oVar.A1.getF87262a()).booleanValue() && oVar.f79494a.getMenuItem().getMenuItem().enableWidgetBadges && oVar.J != null) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 12:
                return com.airbnb.lottie.compose.a.h(oVar.f79495c, "consumer_android_badges_framework_enabled", true);
            case 13:
                if (!oVar.z1() || oVar.J == null) {
                    return null;
                }
                List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> list5 = oVar.f79494a.getMenuItem().getMenuItem().widgetBadges;
                list5.getClass();
                return new a0(list5, oVar.J, oVar.o, oVar.p, oVar.X0(oVar.r, oVar.q));
            case 14:
                androidx.camera.view.c cVar = oVar.y;
                if (cVar != null) {
                    cVar.f1976a = true;
                }
                int i6 = oVar.W1.b;
                Lazy lazy = oVar.g1;
                if (i6 == 0) {
                    ((in.swiggy.android.dish.dishviewmodels.t) lazy.getF87262a()).a();
                } else {
                    ((in.swiggy.android.dish.dishviewmodels.t) lazy.getF87262a()).c();
                }
                return Unit.f87273a;
            case 15:
                c cVarV0 = oVar.V0();
                in.swiggy.android.widgetitem.dishfirst.analytics.a aVar4 = oVar.u;
                in.swiggy.android.tejas.commons.feature.dishfirst.a aVar5 = oVar.f79494a;
                Integer intOrNull3 = StringsKt.toIntOrNull(oVar.q);
                AnalyticsData analyticsDataK = aVar4.k(aVar5, intOrNull3 != null ? intOrNull3.intValue() : 9999, oVar.s.getExtraData());
                cVarV0.getClass();
                in.swiggy.android.analytics.interfaces.a aVar6 = cVarV0.f79435a;
                String str11 = cVarV0.b;
                String clickObjectName = analyticsDataK.getClickObjectName();
                String value3 = analyticsDataK.getValue();
                if (value3 == null) {
                    value3 = "-";
                }
                Integer position3 = analyticsDataK.getPosition();
                int iIntValue = position3 != null ? position3.intValue() + 1 : 9999;
                String context = analyticsDataK.getContext();
                cVarV0.f79435a.d(aVar6.s(str11, clickObjectName, value3, iIntValue, context == null ? "-" : context, analyticsDataK.getExtraData()));
                in.swiggy.android.listingkit.handlers.c cVar2 = oVar.n;
                if (cVar2 == null) {
                    return null;
                }
                CTA redirectionCta = aVar5.getRedirectionCta();
                cVar2.I2(new in.swiggy.android.widgetitem.dishfirst.kit.actions.b(aVar5.getMenuItem().getRestaurant(), redirectionCta != null ? redirectionCta.getLink() : null), oVar);
                return Unit.f87273a;
            case 16:
                androidx.camera.view.c cVar3 = oVar.y;
                if (cVar3 != null) {
                    cVar3.f1976a = true;
                }
                ((in.swiggy.android.dish.dishviewmodels.t) oVar.g1.getF87262a()).b();
                return Unit.f87273a;
            default:
                oVar.onClick();
                return Unit.f87273a;
        }
    }
}
