package in.swiggy.android.menupage;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.play.core.splitinstall.o;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.compose.screen.host.kc;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f56207a;
    public final in.swiggy.android.commoninterfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IMroCartService f56208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f56209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f56210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Optional f56211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.deeplinkactivity.i f56212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.a f56213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.a f56214i;

    public d(in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.commoninterfaces.a aVar2, IMroCartService iMroCartService, in.swiggy.koordinates.compass.core.b bVar2, dagger.a aVar3, Optional optional, in.swiggy.android.deeplinkactivity.i iVar, dagger.a aVar4, dagger.a aVar5) {
        bVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        iMroCartService.getClass();
        bVar2.getClass();
        aVar3.getClass();
        optional.getClass();
        aVar4.getClass();
        aVar5.getClass();
        this.f56207a = aVar;
        this.b = aVar2;
        this.f56208c = iMroCartService;
        this.f56209d = bVar2;
        this.f56210e = aVar3;
        this.f56211f = optional;
        this.f56212g = iVar;
        this.f56213h = aVar4;
        this.f56214i = aVar5;
    }

    public static boolean a(HashMap map) {
        Object obj = map != null ? map.get(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED) : null;
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003f  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void e(d dVar, Activity activity, String str, Boolean bool, String str2, String str3, String str4, String str5, HashMap map, long j2, FlowContext flowContext, String str6, int i2) {
        List listY;
        Boolean bool2 = (i2 & 4) != 0 ? Boolean.FALSE : bool;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        String str7 = (i2 & 32) != 0 ? null : str3;
        long j3 = (i2 & 512) != 0 ? 0L : j2;
        FlowContext flowContext2 = (i2 & 1024) != 0 ? null : flowContext;
        String str8 = (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str6;
        dVar.getClass();
        activity.getClass();
        str2.getClass();
        if (str == null) {
            listY = null;
        } else {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = CartServiceProviderExtensionsKt.getCartService(dVar.f56208c, new CartServiceProviderContext(StringsKt.u0(str).toString(), objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0)).getCart();
            if (cart == null || !Intrinsics.e(cart.g0(), str)) {
                listY = null;
            } else {
                listY = cart.y();
                List list = listY;
                if (list == null || list.isEmpty()) {
                    listY = null;
                }
            }
        }
        PostableMenuRequest postableMenuRequest = new PostableMenuRequest(null, bool2 != null ? bool2.booleanValue() : false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, flowContext2, null, null, 33030135);
        FlowContext flowContext3 = flowContext2;
        postableMenuRequest.O(listY);
        boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
        String strG = ((in.swiggy.android.repositories.saveablecontexts.f) dVar.f56207a).G();
        if (listY == null) {
            listY = EmptyList.f87280a;
        }
        String str9 = str7;
        if (dVar.b(activity, new MenuRoute(str, null, null, null, zBooleanValue, str7, null, strG, null, null, null, null, null, null, null, null, null, null, null, null, null, str4, str5, listY, flowContext3 != null ? flowContext3.getType() : null, flowContext3 != null ? Long.valueOf(flowContext3.getStartTime()) : null, flowContext3 != null ? Long.valueOf(flowContext3.getEndTime()) : null, flowContext3 != null ? flowContext3.getOffsetTime() : null, str2, null, String.valueOf(j3), null, a(map), null, false, j(map), 0, null, g(map), com.facebook.appevents.f.b, null, null, null, null, null, false, str2, i(str8, map), o.s(map), o.r(map), 236977998, 63175093), 289)) {
            return;
        }
        dVar.c(activity, str, postableMenuRequest, str2, str9, str4, str5, map, j3, flowContext3);
    }

    public static Map g(HashMap map) {
        Object obj = map != null ? map.get("nav_search_meta_map") : null;
        HashMap map2 = obj instanceof HashMap ? (HashMap) obj : null;
        return map2 != null ? map2 : p0.c();
    }

    public static String i(String str, HashMap map) {
        String string;
        Object obj;
        if (str != null) {
            return str;
        }
        if (map == null || (obj = map.get("extra_mro_cart_scope")) == null || (string = obj.toString()) == null || StringsKt.T(string)) {
            string = null;
        }
        if (string != null) {
            return string;
        }
        Object obj2 = map != null ? map.get("flowContext") : null;
        FlowContext flowContext = obj2 instanceof FlowContext ? (FlowContext) obj2 : null;
        if (flowContext != null) {
            String scopeValue = MroCartScope.PREORDER.getScopeValue();
            if (Intrinsics.e(flowContext.getType(), CTAData.TYPE_PREORDER)) {
                return scopeValue;
            }
        }
        return null;
    }

    public static String j(HashMap map) {
        Object obj;
        String string = (map == null || (obj = map.get("restaurant_meta_data")) == null) ? null : obj.toString();
        return string == null ? "" : string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b(Activity activity, MenuRoute menuRoute, int i2) {
        Object failure;
        Object failure2;
        dagger.a aVar;
        in.swiggy.android.compose.screen.host.prefetch.b bVar;
        if (!com.facebook.appevents.j.O(((IFeatureFlags) this.f56213h.get()).getValue("enable_menu_compose_migration"), true)) {
            return false;
        }
        if (this.f56212g.a(menuRoute.getU(), Intrinsics.e(menuRoute.getF34500f(), "irctc_food_screen"), Intrinsics.e(menuRoute.getY(), CTAData.TYPE_PREORDER)) != null) {
            return false;
        }
        String strB = null;
        Optional optional = this.f56211f;
        if (optional != null) {
            if (n0.D(optional)) {
                optional = null;
            }
            if (optional != null && (aVar = (dagger.a) optional.get()) != null && (bVar = (in.swiggy.android.compose.screen.host.prefetch.b) aVar.get()) != null) {
                strB = bVar.b(menuRoute);
            }
        }
        if (strB == null) {
            w.e("MenuPrefetchMeasurement", "MENU_LAUNCH_NO_PREFETCH restaurant=" + menuRoute.getF34496a());
        }
        MenuRoute menuRouteZ = strB != null ? kc.z(menuRoute, strB) : menuRoute;
        in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
        String localClassName = activity.getLocalClassName();
        localClassName.getClass();
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g(localClassName, "compose-menu"));
        if (activity instanceof in.swiggy.android.deeplink.d) {
            try {
                kotlin.k kVar = Result.b;
                failure = Boolean.valueOf(((ComposeHostActivity) ((in.swiggy.android.deeplink.d) activity)).K0(menuRouteZ));
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Object obj = Boolean.FALSE;
            if (failure instanceof Result.Failure) {
                failure = obj;
            }
            if (((Boolean) failure).booleanValue()) {
                w.e("MenuPrefetchMeasurement", "MENU_LAUNCH_IN_PLACE restaurant=" + menuRoute.getF34496a() + " key=" + menuRouteZ.getE1());
                return true;
            }
        }
        this.b.getClass();
        try {
            kotlin.k kVar3 = Result.b;
            Intent intent = new Intent(activity, (Class<?>) ComposeHostActivity.class);
            intent.putExtra("compose_menu_launch_for_result", true);
            Bundle bundle = new Bundle();
            kc.s(bundle, menuRouteZ);
            intent.putExtras(bundle);
            activity.startActivityForResult(intent, i2);
            failure2 = Unit.f87273a;
        } catch (Throwable th2) {
            kotlin.k kVar4 = Result.b;
            failure2 = new Result.Failure(th2);
        }
        return !(failure2 instanceof Result.Failure);
    }

    public final void c(Activity activity, String str, PostableMenuRequest postableMenuRequest, String str2, String str3, String str4, String str5, HashMap map, long j2, FlowContext flowContext) {
        activity.getClass();
        str2.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        w.e("MenuPrefetchMeasurement", "MENU_CLICK restaurant=" + str + " uptime=" + jUptimeMillis);
        String strH = h(str, postableMenuRequest, str4, map);
        int i2 = MenuV2Activity.C;
        in.swiggy.android.feature.egregiouscart.d.d0(activity, str, postableMenuRequest, str2, str3, str4, str5, j2, map, flowContext, strH, Long.valueOf(jUptimeMillis));
    }

    public final MenuRoute f(String str, PostableMenuRequest postableMenuRequest, String str2, HashMap map, String str3, boolean z) {
        String strW = postableMenuRequest.getSlug();
        boolean zT = postableMenuRequest.getSld();
        String strX = postableMenuRequest.getSource();
        String strY = postableMenuRequest.getSourceRequestId();
        String strZ = postableMenuRequest.getSourceSessionId();
        if (strZ == null) {
            strZ = ((in.swiggy.android.repositories.saveablecontexts.f) this.f56207a).G();
        }
        String str4 = strZ;
        String strA = postableMenuRequest.getSubSource();
        String strM = postableMenuRequest.getQuery();
        String strB = postableMenuRequest.getSubmitAction();
        String strC = postableMenuRequest.getSuggestType();
        String strG = postableMenuRequest.getMetaData();
        String strD = postableMenuRequest.getSuggestionTitle();
        String strH = postableMenuRequest.getOfferIds();
        String strB2 = postableMenuRequest.getCollectionId();
        String strF = postableMenuRequest.getItemId();
        List listN = postableMenuRequest.getRequestContexts();
        if (listN == null) {
            listN = EmptyList.f87280a;
        }
        List list = listN;
        String strL = postableMenuRequest.getQrEnabled();
        FlowContext flowContextE = postableMenuRequest.getFlowContext();
        Map mapC = null;
        String type = flowContextE != null ? flowContextE.getType() : null;
        FlowContext flowContextE2 = postableMenuRequest.getFlowContext();
        Long lValueOf = flowContextE2 != null ? Long.valueOf(flowContextE2.getStartTime()) : null;
        FlowContext flowContextE3 = postableMenuRequest.getFlowContext();
        Long lValueOf2 = flowContextE3 != null ? Long.valueOf(flowContextE3.getEndTime()) : null;
        FlowContext flowContextE4 = postableMenuRequest.getFlowContext();
        Long offsetTime = flowContextE4 != null ? flowContextE4.getOffsetTime() : null;
        boolean zA = a(map);
        String strJ = j(map);
        Map mapP = postableMenuRequest.getSearchMetaMap();
        if (mapP != null) {
            mapC = new LinkedHashMap(o0.a(mapP.size()));
            for (Map.Entry entry : mapP.entrySet()) {
                Object key = entry.getKey();
                String str5 = (String) entry.getValue();
                if (str5 == null) {
                    str5 = "";
                }
                mapC.put(key, str5);
            }
        }
        if (mapC == null) {
            mapC = p0.c();
        }
        return new MenuRoute(str, null, null, strW, zT, strX, strY, str4, strA, strM, strB, strC, strG, null, strD, strH, strB2, strF, null, strL, null, null, null, list, type, lValueOf, lValueOf2, offsetTime, str2, null, null, null, zA, null, false, strJ, 0, null, mapC, z || com.facebook.appevents.f.b, null, null, null, null, null, false, str2, str3, o.s(map), o.r(map), 242491398, 63175095);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    /* JADX WARN: Multi-variable type inference failed */
    public final String h(String str, PostableMenuRequest postableMenuRequest, String str2, HashMap map) {
        String str3;
        Object obj;
        String strG0;
        String strW;
        postableMenuRequest.getClass();
        Object obj2 = this.f56213h.get();
        obj2.getClass();
        boolean zH = com.payu.crashlogger.e.H((IFeatureFlags) obj2);
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj3 = map != null ? map.get("is_seo_flow") : null;
        Boolean bool = obj3 instanceof Boolean ? (Boolean) obj3 : null;
        Boolean bool2 = Boolean.TRUE;
        boolean z = Intrinsics.e(bool, bool2) || !((strW = postableMenuRequest.getSlug()) == null || strW.length() == 0);
        if (!zH || str == null || StringsKt.T(str) || z) {
            StringBuilder sbR = com.airbnb.lottie.compose.a.r("MENU_PREFETCH_SKIPPED restaurant=", str, " enabled=", zH, " seo=");
            sbR.append(z);
            w.e("MenuPrefetchMeasurement", sbR.toString());
            return null;
        }
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f56209d).f85010f.getValue()).f84864a;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = CartServiceProviderExtensionsKt.getCartService(this.f56208c, new CartServiceProviderContext(StringsKt.u0(str).toString(), objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0)).getCart();
        Bundle bundle = new Bundle();
        Object obj4 = map != null ? map.get("nav_search_meta_map") : null;
        bundle.putSerializable("nav_search_meta_map", obj4 instanceof HashMap ? (HashMap) obj4 : null);
        PostableMenuRequest postableMenuRequestI = com.google.android.play.core.splitinstall.l.i(postableMenuRequest);
        String strA = postableMenuRequest.getSubSource();
        if (cart == null || (strG0 = cart.g0()) == null) {
            str3 = str;
        } else {
            if (StringsKt.T(strG0)) {
                strG0 = null;
            }
            if (strG0 == null) {
                str3 = str;
            } else {
                str3 = strG0;
            }
        }
        Object obj5 = map != null ? map.get(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED) : null;
        boolean zE = Intrinsics.e(obj5 instanceof Boolean ? (Boolean) obj5 : null, bool2);
        Object obj6 = this.f56214i.get();
        obj6.getClass();
        PostableMenuRequest postableMenuRequestC = in.swiggy.android.feature.fingerprint.e.C(postableMenuRequestI, strA, str3, zE, null, bundle, (in.swiggy.android.smart_filters.f) obj6, cart);
        Object obj7 = map != null ? map.get("category_tab") : null;
        String[] strArrJ = obj7 instanceof String[] ? (String[]) obj7 : null;
        if (strArrJ == null) {
            strArrJ = postableMenuRequest.getPreSelectedTabs();
        }
        postableMenuRequestC.N(strArrJ);
        String string = (map == null || (obj = map.get("source-widget-id")) == null) ? null : obj.toString();
        Object obj8 = map != null ? map.get("sourceWidgetCached") : null;
        String strE = ((in.swiggy.android.menupage.prefetch.c) this.f56210e.get()).e(in.swiggy.android.feature.fingerprint.e.H(str, eVar.f85061a, eVar.b, postableMenuRequestC, str2, in.swiggy.android.feature.fingerprint.e.G(string, Intrinsics.e(obj8 instanceof Boolean ? (Boolean) obj8 : null, bool2))));
        w.e("MenuPrefetchMeasurement", "MENU_PREFETCH_QUEUED restaurant=" + str + " key=" + strE);
        return strE;
    }
}
