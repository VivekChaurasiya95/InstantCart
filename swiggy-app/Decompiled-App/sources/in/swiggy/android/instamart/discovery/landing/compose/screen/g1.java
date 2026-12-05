package in.swiggy.android.instamart.discovery.landing.compose.screen;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.appsflyer.AppsFlyerLib;
import com.google.android.gms.maps.model.LatLng;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.pos.service.grpc.v1.DeliveryInstructions;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.giftingCartKit.models.GiftingItemType;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.trackevent.TrackEventPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.OverlayIcon;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms;
import in.swiggy.dls.componentkit.databinding.m2;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53712a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f53713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f53714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f53715e;

    public /* synthetic */ g1(OrderTrackingStatusCardView orderTrackingStatusCardView, in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d dVar, Ref$ObjectRef ref$ObjectRef, in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d dVar2) {
        this.f53712a = 18;
        this.b = orderTrackingStatusCardView;
        this.f53713c = dVar;
        this.f53715e = ref$ObjectRef;
        this.f53714d = dVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        String str;
        Pair pair;
        LottieAnimationView lottieAnimationView;
        String str2;
        int i2 = this.f53712a;
        boolean z = true;
        iIntValue = 1;
        int iIntValue = 1;
        Object obj = this.f53715e;
        Object obj2 = this.f53714d;
        Object obj3 = this.f53713c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                androidx.compose.foundation.lazy.grid.y yVar = (androidx.compose.foundation.lazy.grid.y) obj4;
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj3;
                Ref$IntRef ref$IntRef2 = (Ref$IntRef) obj2;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj;
                int iA = yVar.f3882d.a();
                int iB = yVar.f3882d.b();
                if (yVar.f3886h.a()) {
                    int i3 = ref$IntRef.f87427a;
                    str = (iA > i3 || (iA == i3 && iB > ref$IntRef2.f87427a)) ? "down" : (iA < i3 || (iA == i3 && iB < ref$IntRef2.f87427a)) ? "up" : (String) ref$ObjectRef.f87429a;
                } else {
                    str = "idle";
                }
                ref$IntRef.f87427a = iA;
                ref$IntRef2.f87427a = iB;
                ref$ObjectRef.f87429a = str;
                return str;
            case 1:
                in.swiggy.android.giftingCart.d dVar = (in.swiggy.android.giftingCart.d) obj4;
                ListingMenuItem listingMenuItem = (ListingMenuItem) obj3;
                com.google.android.exoplayer2.util.k kVar = (com.google.android.exoplayer2.util.k) obj2;
                CTA cta = (CTA) obj;
                String str3 = listingMenuItem.getMenuItem().mId;
                str3.getClass();
                if (dVar.c(str3, GiftingItemType.FOOD) == 0) {
                    in.swiggy.android.widget.instamart.item.kit.b bVar = (in.swiggy.android.widget.instamart.item.kit.b) kVar.f19718d;
                    kVar.g("click-item-add", String.valueOf(bVar.f74367d), String.valueOf(bVar.f74366c));
                } else {
                    in.swiggy.android.widget.instamart.item.kit.b bVar2 = (in.swiggy.android.widget.instamart.item.kit.b) kVar.f19718d;
                    kVar.g("click-item-increment", String.valueOf(bVar2.f74367d), String.valueOf(bVar2.f74366c));
                }
                dVar.f(new in.swiggy.android.giftingCartKit.operations.c(listingMenuItem.getMenuItem(), listingMenuItem.getRestaurant(), listingMenuItem.getMenuItem().mIsVeg ? MenuItem.VEG : MenuItem.NON_VEG, cta, 8));
                return Unit.f87273a;
            case 2:
                IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj4;
                in.swiggy.android.giftingCart.d dVar2 = (in.swiggy.android.giftingCart.d) obj3;
                com.google.android.exoplayer2.util.k kVar2 = (com.google.android.exoplayer2.util.k) obj2;
                Function1 function1 = (Function1) obj;
                in.swiggy.android.imCart.e0 cart = dVar2.f51641a.getCart();
                if (cart instanceof in.swiggy.android.imCart.c0) {
                    List list = ((in.swiggy.android.imCart.c0) cart).f52017a.b;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj5 : list) {
                        if (Intrinsics.e(((in.swiggy.android.imCart.data.l) obj5).f52273a, iMProductWithAnalytics.getItem().getProductId())) {
                            arrayList.add(obj5);
                        }
                    }
                    int size = arrayList.size();
                    pair = size != 0 ? size != 1 ? new Pair(Boolean.TRUE, null) : new Pair(Boolean.FALSE, ((in.swiggy.android.imCart.data.l) arrayList.get(0)).f52274c) : new Pair(Boolean.FALSE, null);
                } else {
                    pair = new Pair(Boolean.FALSE, null);
                }
                boolean zBooleanValue = ((Boolean) pair.f87263a).booleanValue();
                Variation variation = (Variation) pair.b;
                if (zBooleanValue) {
                    kVar2.e(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE, null);
                    if (function1 != null) {
                        function1.invoke(iMProductWithAnalytics);
                    }
                } else {
                    kVar2.e(EventType.CLICK_DEC, variation != null ? variation.getStoreId() : null);
                    if (variation != null) {
                        dVar2.f(new in.swiggy.android.giftingCartKit.operations.b(iMProductWithAnalytics.getItem().getProductId(), variation.getItemId(), variation.getSpinId(), 1, iMProductWithAnalytics.getItem().getUniqueItemId()));
                    }
                }
                return Unit.f87273a;
            case 3:
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj4;
                in.swiggy.android.mxn.grid.viewmodels.m mVar = (in.swiggy.android.mxn.grid.viewmodels.m) obj3;
                BusinessLine businessLine = (BusinessLine) obj;
                int iFloatValue = (int) ((Number) mVar.p2.getF87262a()).floatValue();
                OverlayIcon overlayIcon = ((GridImageItem) obj2).getOverlayIcon();
                return in.swiggy.android.commons.utils.contextservice.c.f(cVar, iFloatValue, -1, overlayIcon != null ? overlayIcon.getImageId() : null, businessLine, mVar.m2, 96);
            case 4:
                in.swiggy.android.mxn.grid.viewmodels.itemcollection.b bVar3 = (in.swiggy.android.mxn.grid.viewmodels.itemcollection.b) obj4;
                in.swiggy.android.widget.multisizemxn.item.d dVar3 = new in.swiggy.android.widget.multisizemxn.item.d(bVar3.M, (String) obj3, (in.swiggy.android.mvvm.services.k) obj2, ((RemoteLottieEntity) obj).getData().getDynamicInfoV2(), null, null, new in.swiggy.android.menupage.service.a(bVar3, 17), 96);
                dVar3.c();
                return dVar3;
            case 5:
                Activity activity = (Activity) obj2;
                in.swiggy.android.perfkit.jankstats.internal.i iVar = (in.swiggy.android.perfkit.jankstats.internal.i) obj;
                if (Intrinsics.e(in.swiggy.android.perfkit.jankstats.b.b.get((String) obj4), (in.swiggy.android.perfkit.jankstats.d) obj3) && !activity.isDestroyed()) {
                    iVar.r(activity);
                }
                return Unit.f87273a;
            case 6:
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) obj4;
                Map map = (Map) obj3;
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) obj2;
                BusinessLine businessLine2 = (BusinessLine) obj;
                com.airbnb.lottie.j composition = lottieAnimationView2.getComposition();
                Map mapC = composition != null ? composition.c() : null;
                if (mapC == null) {
                    mapC = kotlin.collections.p0.c();
                }
                float f2 = lottieAnimationView2.getResources().getDisplayMetrics().density;
                Set setKeySet = map.keySet();
                LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.o0.a(mapC.size()));
                for (Map.Entry entry : mapC.entrySet()) {
                    linkedHashMap.put(entry.getKey(), ((com.airbnb.lottie.y) entry.getValue()).f14610f);
                }
                for (Map.Entry entry2 : in.swiggy.android.searchresults.aisearchloader.a.a(setKeySet, linkedHashMap).entrySet()) {
                    lottieAnimationView2.p((Bitmap) entry2.getValue(), (String) entry2.getKey());
                }
                for (Map.Entry entry3 : map.entrySet()) {
                    String str4 = (String) entry3.getKey();
                    in.swiggy.android.commonsui.bindingadapters.e0 e0Var = (in.swiggy.android.commonsui.bindingadapters.e0) entry3.getValue();
                    com.airbnb.lottie.y yVar2 = (com.airbnb.lottie.y) mapC.get(str4);
                    if (yVar2 == null) {
                        lottieAnimationView = lottieAnimationView2;
                        jVar = jVar;
                        businessLine2 = businessLine2;
                    } else {
                        int i4 = yVar2.b;
                        int i5 = yVar2.f14606a;
                        String str5 = e0Var.f32172a;
                        String strB = (kotlin.text.x.x(str5, "https://", z) || kotlin.text.x.x(str5, "http://", z)) ? str5 : in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine2, Integer.valueOf(i5), Integer.valueOf(i4), false, false, 1010).b(i4, i5, str5);
                        ConcurrentHashMap concurrentHashMap = in.swiggy.android.commonsui.utils.v.f32681a;
                        Context context = lottieAnimationView2.getContext();
                        context.getClass();
                        lottieAnimationView = lottieAnimationView2;
                        in.swiggy.android.commonsui.utils.v.d(context, lottieAnimationView, str4, strB, yVar2.f14606a, yVar2.b, f2 * e0Var.b, null, null, in.swiggy.android.searchresults.aisearchloader.h.f63943a, 832);
                    }
                    lottieAnimationView2 = lottieAnimationView;
                    jVar = jVar;
                    businessLine2 = businessLine2;
                    z = true;
                }
                return Unit.f87273a;
            case 7:
                TrackEventPayload trackEventPayload = (TrackEventPayload) obj4;
                in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i iVar2 = (in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i) obj3;
                SwiggyLynxWebView swiggyLynxWebView = (SwiggyLynxWebView) obj2;
                String str6 = (String) obj;
                try {
                    HashMap map2 = new HashMap();
                    String string = trackEventPayload.b.toString();
                    if (string != null) {
                        JSONObject jSONObject = new JSONObject(string);
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String string2 = itKeys.next().toString();
                            map2.put(string2, jSONObject.opt(string2));
                        }
                    }
                    AppsFlyerLib.getInstance().logEvent(iVar2.f65759f, trackEventPayload.f65871a, map2, new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.g(iVar2, swiggyLynxWebView, str6));
                    break;
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("AppsFlyerJsInterface", e2);
                    String message = e2.getMessage();
                    if (message == null) {
                        message = "Unable to track event";
                    }
                    String strConcat = "processTrackEvent: ".concat(message);
                    com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
                    swiggyLynxWebView.a(str6, 1, strConcat, aVar, aVar.serializer());
                }
                return Unit.f87273a;
            case 8:
                in.swiggy.android.track.deliveryInstructions.c cVar2 = (in.swiggy.android.track.deliveryInstructions.c) obj4;
                cVar2.f66294m.i((String) obj3);
                cVar2.P3((ArrayList) obj2, (DeliveryInstructions) obj);
                return Unit.f87273a;
            case 9:
                com.google.android.gms.maps.model.e eVar = (com.google.android.gms.maps.model.e) obj4;
                in.swiggy.koordinates.compass.directions.data.a aVar2 = (in.swiggy.koordinates.compass.directions.data.a) obj2;
                Function1 function2 = (Function1) obj;
                ArrayList arrayList2 = (ArrayList) com.facebook.appevents.j.K(0, (List) obj3);
                in.swiggy.android.discovery.services.b0.p(eVar, arrayList2 != null ? (LatLng) com.facebook.appevents.j.K(1, arrayList2) : null, 6);
                LatLng latLngA = eVar.a();
                latLngA.getClass();
                in.swiggy.android.track.utils.b bVar4 = in.swiggy.android.track.utils.b.f66413a;
                ArrayList arrayListL = kotlin.collections.a0.l(latLngA, in.swiggy.android.track.utils.b.g(aVar2.f84917c));
                List<in.swiggy.koordinates.core.e> list2 = aVar2.f84918d;
                ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(list2, 10));
                for (in.swiggy.koordinates.core.e eVar2 : list2) {
                    arrayList3.add(new LatLng(eVar2.f85061a, eVar2.b));
                }
                arrayListL.addAll(arrayList3);
                LatLng[] latLngArr = (LatLng[]) arrayListL.toArray(new LatLng[0]);
                function2.invoke(in.swiggy.android.discovery.services.b0.A((LatLng[]) Arrays.copyOf(latLngArr, latLngArr.length)));
                return Unit.f87273a;
            case 10:
                String str7 = (String) obj4;
                in.swiggy.android.track.v4.service.d0 d0Var = (in.swiggy.android.track.v4.service.d0) obj3;
                Function1 function3 = (Function1) obj2;
                String str8 = (String) obj;
                in.swiggy.android.track.v4.repository.e eVar3 = d0Var.f67150a;
                if (!Intrinsics.e(str7, eVar3.f66964a)) {
                    in.swiggy.android.analytics.interfaces.a aVar3 = d0Var.f67154f;
                    aVar3.d(aVar3.v(9999, d0Var.b, "click-toggle-button", eVar3.f66964a, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, str8 != null ? str8 : "-", null, 2)));
                    function3.invoke(str7);
                }
                return Unit.f87273a;
            case 11:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) obj4;
                String str9 = (String) obj3;
                in.swiggy.android.widget.dish.compose.factory.m mVar2 = (in.swiggy.android.widget.dish.compose.factory.m) obj2;
                AnalyticsData analyticsData = (AnalyticsData) obj;
                if (!ref$BooleanRef.f87424a) {
                    ref$BooleanRef.f87424a = true;
                    if (str9 == null) {
                        str9 = "-";
                    }
                    try {
                        JSONObject jSONObject2 = new JSONObject("{}");
                        jSONObject2.put("section", str9);
                        String string3 = JSONObjectInstrumentation.toString(jSONObject2);
                        string3.getClass();
                        str2 = string3;
                    } catch (JSONException e3) {
                        in.swiggy.android.commons.utils.w.l("DishUtils", e3);
                        str2 = "{}";
                    }
                    in.swiggy.android.analytics.interfaces.a aVar4 = mVar2.f70796a;
                    String screenName = analyticsData.getScreenName();
                    String clickObjectName = analyticsData.getClickObjectName();
                    if (clickObjectName == null) {
                        clickObjectName = "impression-widget";
                    }
                    String str10 = clickObjectName;
                    String value = analyticsData.getValue();
                    String str11 = value == null ? "-" : value;
                    Integer position = analyticsData.getPosition();
                    aVar4.a(aVar4.f(position != null ? position.intValue() : 9999, screenName, str10, str11, str2));
                }
                return Unit.f87273a;
            case 12:
                in.swiggy.android.tejas.commons.feature.dishfirst.a aVar5 = (in.swiggy.android.tejas.commons.feature.dishfirst.a) obj4;
                return in.swiggy.android.dish.dishviewmodels.h0.C(aVar5.getMenuItem().getRestaurant(), ((AnalyticsData) obj3).getExtraData(), aVar5.getMenuItem().getMenuItem(), (ICartService) obj2, ((in.swiggy.android.widget.grid.dish.first.compose.factory.t) obj).f72029d);
            case 13:
                in.swiggy.android.widget.menu.category.footer.compose.factory.a aVar6 = (in.swiggy.android.widget.menu.category.footer.compose.factory.a) obj3;
                CTA cta2 = (CTA) obj2;
                in.swiggy.android.widget.compose.kit.h hVar = (in.swiggy.android.widget.compose.kit.h) obj;
                AnalyticsData analyticsData2 = ((LabelEntity) obj4).getAnalyticsData();
                if (analyticsData2 != null) {
                    in.swiggy.android.analytics.interfaces.a aVar7 = aVar6.f74888a;
                    String screenName2 = analyticsData2.getScreenName();
                    if (screenName2 == null) {
                        screenName2 = aVar6.f74889c;
                    }
                    String str12 = screenName2;
                    String clickObjectName2 = analyticsData2.getClickObjectName();
                    String value2 = analyticsData2.getValue();
                    Integer position2 = analyticsData2.getPosition();
                    aVar7.d(aVar7.s(str12, clickObjectName2, value2, position2 != null ? position2.intValue() : hVar.b, analyticsData2.getContext(), analyticsData2.getExtraData()));
                }
                aVar6.b.f69854a.a(new in.swiggy.android.widget.compose.kit.h1(cta2.getType(), cta2.getLink(), null, (ArrayList) hVar.f69882g.invoke(), hVar.f69881f, null, null, null, 228));
                return Unit.f87273a;
            case 14:
                in.swiggy.android.widgetitem.dishfirst.q qVar = (in.swiggy.android.widgetitem.dishfirst.q) obj4;
                Integer num = (Integer) obj3;
                in.swiggy.android.mvvm.services.k kVar3 = (in.swiggy.android.mvvm.services.k) obj2;
                GridDishFirstSection.DishFirstMetaInfo dishFirstMetaInfo = (GridDishFirstSection.DishFirstMetaInfo) obj;
                boolean z2 = qVar.z == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD;
                int iIntValue2 = num != null ? num.intValue() : kVar3.n(in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_big_image_card_height);
                int iN = kVar3.n(in.swiggy.android.dls.h.spacing_x_small);
                int iN2 = kVar3.n(in.swiggy.android.dls.h.dimen_6dp);
                int iN3 = kVar3.n(in.swiggy.android.dls.h.spacing_xx_small);
                int iN4 = kVar3.n(in.swiggy.android.dls.h.spacing_xxx_small);
                if (z2) {
                    in.swiggy.android.dls.textview.x xVar = TextStyleV2.Companion;
                } else {
                    in.swiggy.android.dls.textview.x xVar2 = TextStyleV2.Companion;
                }
                int iN5 = kVar3.n(qVar.P ? z2 ? in.swiggy.dls.componentkit.e.dls_ck_dimen_26dp : in.swiggy.dls.componentkit.e.dls_ck_dimen_18dp : z2 ? in.swiggy.dls.componentkit.e.dls_ck_dimen_39dp : in.swiggy.dls.componentkit.e.dls_ck_dimen_31dp);
                int iN6 = kVar3.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
                int iN7 = kVar3.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_19dp);
                int iN8 = kVar3.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_14dp);
                int iN9 = in.swiggy.android.widgetitem.dishfirst.o.y1(qVar).length() > 0 ? kVar3.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_25dp) : kVar3.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_18dp);
                int i6 = iN5 + iN;
                if (dishFirstMetaInfo.getShouldShowRating()) {
                    i6 = i6 + iN2 + iN6;
                }
                if (dishFirstMetaInfo.getShouldShowRestaurantName()) {
                    i6 = i6 + iN7 + iN4;
                }
                if (!dishFirstMetaInfo.getShouldShowRating() && dishFirstMetaInfo.getShouldShowSla()) {
                    i6 = i6 + iN8 + iN2;
                }
                return Integer.valueOf(i6 + iN + iN9 + iN3 + iIntValue2);
            case 15:
                Integer num2 = (Integer) obj4;
                in.swiggy.android.mvvm.services.k kVar4 = (in.swiggy.android.mvvm.services.k) obj3;
                in.swiggy.android.widgetitem.dishfirst.t tVar = (in.swiggy.android.widgetitem.dishfirst.t) obj2;
                GridDishFirstSection.DishFirstMetaInfo dishFirstMetaInfo2 = (GridDishFirstSection.DishFirstMetaInfo) obj;
                int iIntValue3 = num2 != null ? num2.intValue() : kVar4.n(in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_big_image_card_height);
                int iN10 = kVar4.n(in.swiggy.android.dls.h.spacing_x_small);
                int iN11 = kVar4.n(in.swiggy.android.dls.h.spacing_xx_small);
                int iN12 = kVar4.n(in.swiggy.android.dls.h.spacing_xxx_small);
                int iN13 = kVar4.n(tVar.P ? in.swiggy.dls.componentkit.e.dls_ck_dimen_18dp : in.swiggy.dls.componentkit.e.dls_ck_dimen_31dp);
                int iN14 = kVar4.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_19dp);
                int iN15 = in.swiggy.android.widgetitem.dishfirst.o.y1(tVar).length() > 0 ? kVar4.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_28dp) : kVar4.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_21dp);
                int iA2 = iN13 + iN11;
                if (dishFirstMetaInfo2.getShouldShowRestaurantName()) {
                    iA2 = androidx.activity.a.a(iA2, iN14, iN10, iN12);
                }
                int iA3 = androidx.activity.a.a(iA2, iN11, iN15, iN11);
                PriceComparisonComms priceComparisonComms = tVar.T.priceComparisonComms;
                if (priceComparisonComms != null && !priceComparisonComms.getData().isEmpty()) {
                    iA3 = kVar4.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_22dp) + iA3 + iN12;
                }
                return Integer.valueOf(iIntValue3 + iA3);
            case 16:
                Integer num3 = (Integer) obj4;
                in.swiggy.android.mvvm.services.k kVar5 = (in.swiggy.android.mvvm.services.k) obj3;
                in.swiggy.android.widgetitem.dishfirst.u uVar = (in.swiggy.android.widgetitem.dishfirst.u) obj2;
                GridDishFirstSection.DishFirstMetaInfo dishFirstMetaInfo3 = (GridDishFirstSection.DishFirstMetaInfo) obj;
                int iIntValue4 = num3 != null ? num3.intValue() : kVar5.n(in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_big_image_card_height);
                int iN16 = kVar5.n(in.swiggy.android.dls.h.spacing_x_small);
                int iN17 = kVar5.n(in.swiggy.android.dls.h.dimen_6dp);
                int iN18 = kVar5.n(in.swiggy.android.dls.h.spacing_xx_small);
                int iN19 = kVar5.n(in.swiggy.android.dls.h.spacing_xxx_small);
                int iN20 = kVar5.n(uVar.P ? in.swiggy.dls.componentkit.e.dls_ck_dimen_18dp : in.swiggy.dls.componentkit.e.dls_ck_dimen_31dp);
                int iN21 = kVar5.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
                int iN22 = kVar5.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_19dp);
                int iN23 = kVar5.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_14dp);
                int iN24 = in.swiggy.android.widgetitem.dishfirst.o.y1(uVar).length() > 0 ? kVar5.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_25dp) : kVar5.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_18dp);
                int i7 = iN20 + iN16;
                if (dishFirstMetaInfo3.getShouldShowRating()) {
                    i7 = i7 + iN17 + iN21;
                }
                if (dishFirstMetaInfo3.getShouldShowRestaurantName()) {
                    i7 = i7 + iN22 + iN19;
                }
                if (!dishFirstMetaInfo3.getShouldShowRating() && dishFirstMetaInfo3.getShouldShowSla()) {
                    i7 = i7 + iN23 + iN17;
                }
                int iA4 = androidx.activity.a.a(i7, iN16, iN24, iN18);
                PriceComparisonComms priceComparisonComms2 = uVar.T.priceComparisonComms;
                if (priceComparisonComms2 != null && !priceComparisonComms2.getData().isEmpty()) {
                    iA4 = kVar5.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_22dp) + iA4 + iN19;
                }
                return Integer.valueOf(iIntValue4 + iA4);
            case 17:
                in.swiggy.dls.componentkit.checkbox.a aVar8 = (in.swiggy.dls.componentkit.checkbox.a) obj4;
                View view = (View) obj3;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj2;
                androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) obj;
                if (((Boolean) aVar8.f80249c.invoke()).booleanValue()) {
                    if (aVar8.b) {
                        view.performHapticFeedback(1);
                    }
                    h1Var.setValue(Boolean.valueOf(!((Boolean) h1Var.getValue()).booleanValue()));
                    h1Var2.setValue(Boolean.FALSE);
                    Function1 function4 = aVar8.f80251e;
                    if (function4 != null) {
                        function4.invoke(h1Var.getValue());
                    }
                }
                return Unit.f87273a;
            case 18:
                OrderTrackingStatusCardView orderTrackingStatusCardView = (OrderTrackingStatusCardView) obj4;
                in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d dVar4 = (in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d) obj3;
                Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) obj;
                in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d dVar5 = (in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d) obj2;
                int i8 = OrderTrackingStatusCardView.N;
                orderTrackingStatusCardView.w(dVar4.f81310a, dVar4.b, (m2) ref$ObjectRef2.f87429a);
                OrderTrackingStatusCardView.y(orderTrackingStatusCardView, dVar5.f81310a, dVar5.b, (m2) ref$ObjectRef2.f87429a);
                return Unit.f87273a;
            default:
                in.swiggy.dls.do_component_kit.dineout.edp.datamodel.c cVar3 = (in.swiggy.dls.do_component_kit.dineout.edp.datamodel.c) obj4;
                in.swiggy.android.food.databinding.t tVar2 = (in.swiggy.android.food.databinding.t) obj3;
                in.swiggy.dls.do_component_kit.dineout.edp.ui.c cVar4 = (in.swiggy.dls.do_component_kit.dineout.edp.ui.c) obj2;
                in.swiggy.dls.do_component_kit.dineout.edp.datamodel.i iVar3 = (in.swiggy.dls.do_component_kit.dineout.edp.datamodel.i) obj;
                Integer num4 = cVar3.f82707f;
                if (num4 != null && ((AddItemButtonV2) tVar2.f50788e).getQuantity() == num4.intValue()) {
                    iIntValue = num4.intValue();
                }
                AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) tVar2.f50788e;
                addItemButtonV2.B(addItemButtonV2.quantity - iIntValue);
                kotlin.jvm.functions.c cVar5 = cVar4.f82751d.f82726d;
                String str13 = iVar3.f82736j;
                Integer numValueOf = Integer.valueOf(((AddItemButtonV2) tVar2.f50788e).getQuantity());
                Float fL = in.swiggy.android.menupage.fragment.g.l(cVar3.b);
                cVar5.invoke(str13, numValueOf, Float.valueOf(fL != null ? fL.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ g1(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f53712a = i2;
        this.b = obj;
        this.f53713c = obj2;
        this.f53714d = obj3;
        this.f53715e = obj4;
    }
}
