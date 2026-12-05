package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory;

import in.swiggy.android.listingkit.interfaces.x;
import in.swiggy.android.mndutils.m;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.HorizontalRxDishRevampedToingItemDietaryClassification;
import in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.HorizontalRxDishRevampedToingItemOfferKind;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f73394a;
    public final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f73395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dineout.entityTile.ui.g f73396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f73397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f73398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f73399g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MenuItemV2Entity f73400h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e0 f73401i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LambdaSubscriber f73402j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LambdaSubscriber f73403k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f73404l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f73405m;

    /* JADX WARN: Code duplicated, block: B:30:0x00dd  */
    public f(h hVar, in.swiggy.android.accounts.fragmentservices.impl.e eVar, m mVar, a aVar, in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.mxn.feature.floatingwidget.view.a aVar3) {
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.f fVarC;
        String strM;
        String imageId;
        aVar2.getClass();
        this.f73394a = hVar;
        this.b = mVar;
        this.f73395c = aVar;
        this.f73396d = gVar;
        this.f73397e = aVar2;
        AnalyticsData analyticsData = hVar.f73410e;
        this.f73398f = analyticsData;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(0);
        this.f73399g = q0VarA;
        ListingMenuItem listingMenuItem = hVar.f73408c;
        RestaurantEntity restaurantEntity = new RestaurantEntity(listingMenuItem.getRestaurant(), null, null, null, null, null, false, null, null, 510, null);
        restaurantEntity.setContextMetadata(hVar.f73418m);
        MenuItemV2Entity menuItemV2Entity = new MenuItemV2Entity(listingMenuItem, null, true, analyticsData, null, null, null, 96, null);
        String str = listingMenuItem.getMenuItem().mId;
        str = str == null ? "" : str;
        MenuScrollConfig menuScrollConfig = listingMenuItem.getMenuItem().menuScrollConfig;
        CTA cta = restaurantEntity.getData().redirectionCta;
        in.swiggy.android.menucommons.generator.b bVar = new in.swiggy.android.menucommons.generator.b();
        Map map = hVar.f73417l;
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.g gVar2 = null;
        menuItemV2Entity.setDeeplink(in.swiggy.android.menucommons.util.a.a(str, menuScrollConfig, cta, bVar, restaurantEntity, map != null ? new HashMap(map) : null));
        this.f73400h = menuItemV2Entity;
        e0 e0VarD = kotlinx.coroutines.flow.i.d(q0VarA);
        MenuItem menuItem = listingMenuItem.getMenuItem();
        String strM2 = menuItem.mIsInStock ? null : menuItem.m();
        boolean zU = menuItem.u();
        String str2 = hVar.f73407a;
        String str3 = menuItem.mId;
        String str4 = str3 == null ? "" : str3;
        String str5 = menuItem.mName;
        String str6 = str5 == null ? "" : str5;
        String str7 = menuItem.mImagePath;
        if (str7 == null) {
            fVarC = null;
        } else {
            str7 = str7.length() <= 0 ? null : str7;
            if (str7 != null) {
                fVarC = eVar.C(str7, true, false);
            } else {
                fVarC = null;
            }
        }
        HorizontalRxDishRevampedToingItemDietaryClassification horizontalRxDishRevampedToingItemDietaryClassification = Intrinsics.e(menuItem.r(), MenuItem.VEG) ? HorizontalRxDishRevampedToingItemDietaryClassification.VEG : HorizontalRxDishRevampedToingItemDietaryClassification.NON_VEG;
        String strF = zU ? menuItem.f() : menuItem.h();
        String strH = zU ? menuItem.h() : null;
        String str8 = menuItem.offerHeader;
        String str9 = menuItem.offerSubHeader;
        HorizontalRxDishRevampedToingItemOfferKind horizontalRxDishRevampedToingItemOfferKind = menuItem.offerCategory == MenuItemOfferCategory.DEALRUSH ? HorizontalRxDishRevampedToingItemOfferKind.DEAL_RUSH : HorizontalRxDishRevampedToingItemOfferKind.STANDARD;
        List<DishImageBadge> list = menuItem.itemOverlayTags;
        list.getClass();
        DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list);
        if (dishImageBadge != null && (imageId = dishImageBadge.getImageId()) != null) {
            gVar2 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.g(eVar.C(imageId, false, true));
        }
        this.f73401i = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.h(str2, str4, str6, fVarC, horizontalRxDishRevampedToingItemDietaryClassification, strF, strH, str8, str9, horizontalRxDishRevampedToingItemOfferKind, gVar2, hVar.f73409d.q() && (strM2 == null || strM2.length() == 0), strM2, menuItem.y() && ((strM = menuItem.m()) == null || StringsKt.T(strM)), e0VarD)));
        this.f73405m = "{}";
    }

    public final void a() {
        Integer position;
        h hVar = this.f73394a;
        Restaurant restaurant = hVar.f73409d;
        String str = restaurant.adTrackingID;
        String str2 = (str == null || StringsKt.T(str)) ? "click-item-add" : "click-item-add-ad";
        AnalyticsData analyticsData = this.f73398f;
        d((analyticsData == null || (position = analyticsData.getPosition()) == null) ? 0 : position.intValue(), str2);
        MenuItem menuItem = hVar.f73408c.getMenuItem();
        menuItem.getClass();
        restaurant.getClass();
        x xVar = (x) this.b.f57184c;
        String strR = menuItem.r();
        strR.getClass();
        xVar.j(menuItem, restaurant, strR);
    }

    public final String b() {
        if (this.f73404l) {
            return this.f73405m;
        }
        String strG = this.f73396d.g(this.f73394a);
        this.f73405m = strG;
        return strG;
    }

    public final void c() {
        Map widgetAttributes;
        h hVar = this.f73394a;
        in.swiggy.android.analytics.attribution.b bVar = hVar.f73412g;
        if (bVar != null) {
            in.swiggy.android.analytics.attribution.a additionalEventDetails = bVar.getAdditionalEventDetails();
            LinkedHashMap linkedHashMap = (additionalEventDetails == null || (widgetAttributes = additionalEventDetails.getWidgetAttributes()) == null) ? new LinkedHashMap() : new LinkedHashMap(widgetAttributes);
            String str = hVar.f73408c.getMenuItem().mId;
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("item_id", str);
            in.swiggy.android.analytics.attribution.a additionalEventDetails2 = bVar.getAdditionalEventDetails();
            this.f73397e.k(in.swiggy.android.analytics.attribution.b.a(bVar, additionalEventDetails2 == null ? null : new in.swiggy.android.analytics.attribution.a(additionalEventDetails2.getFilter(), additionalEventDetails2.getSort(), additionalEventDetails2.getVPos(), additionalEventDetails2.getHPos(), additionalEventDetails2.getAdType(), additionalEventDetails2.getExtras(), additionalEventDetails2.getExtraContext(), additionalEventDetails2.getParentSrw(), additionalEventDetails2.getExtras2(), additionalEventDetails2.getWidgetId(), additionalEventDetails2.getRequestId(), additionalEventDetails2.getAdsCid(), additionalEventDetails2.getSubSection(), linkedHashMap), 47));
        }
    }

    public final void d(int i2, String str) {
        AnalyticsData analyticsData = this.f73398f;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        String value = analyticsData != null ? analyticsData.getValue() : null;
        if (value == null) {
            value = "";
        }
        String str2 = value;
        String strB = b();
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        in.swiggy.android.analytics.interfaces.a aVar = this.f73397e;
        aVar.d(aVar.s(screenName, str, str2, i2, strB, extraData));
    }

    public final void e() {
        String string;
        h hVar = this.f73394a;
        ListingMenuItem listingMenuItem = hVar.f73408c;
        if (this.f73404l) {
            return;
        }
        q0 q0Var = this.f73399g;
        int iIntValue = ((Number) q0Var.getValue()).intValue();
        MenuItem menuItem = listingMenuItem.getMenuItem();
        Restaurant restaurant = hVar.f73409d;
        menuItem.getClass();
        int iC0 = this.b.m(restaurant).getCart().c0(menuItem);
        if (iIntValue != iC0) {
            MenuItem menuItem2 = listingMenuItem.getMenuItem();
            a aVar = this.f73395c;
            k kVar = (k) aVar.f73383c;
            menuItem2.getClass();
            if (iIntValue != iC0) {
                if (iIntValue < iC0 && iC0 == 1) {
                    string = kVar.getString(i.horizontal_rx_toing_item_added_short);
                } else if (iIntValue < iC0) {
                    string = kVar.d(i.horizontal_rx_toing_item_added_description, menuItem2.mName, Integer.valueOf(iC0));
                } else {
                    string = iC0 == 0 ? kVar.getString(i.horizontal_rx_toing_item_removed_short) : kVar.d(i.horizontal_rx_toing_item_removed_description, menuItem2.mName, Integer.valueOf(iC0));
                }
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) aVar.b;
                Object f87262a = ((Lazy) aVar.f73384d).getF87262a();
                f87262a.getClass();
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M((Class) f87262a, string);
            }
            Integer numValueOf = Integer.valueOf(iC0);
            q0Var.getClass();
            q0Var.l(null, numValueOf);
        }
    }
}
