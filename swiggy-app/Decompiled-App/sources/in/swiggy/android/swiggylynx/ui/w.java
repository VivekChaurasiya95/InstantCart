package in.swiggy.android.swiggylynx.ui;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.swiggylynx.model.HeroInlineXpConfigMap;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getSwiggyHeaders.GetSwiggyHeaderResponsePayload;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.serialization.json.d0;

/* JADX INFO: loaded from: classes7.dex */
public final class w {
    public static void a(SwiggyLynxWebView swiggyLynxWebView) {
        String name;
        if (swiggyLynxWebView != null) {
            try {
                swiggyLynxWebView.evaluateJavascript("javascript:try{clearLocalStorage()}catch(error){}", null);
            } catch (Exception e2) {
                if (w.class.isAnonymousClass()) {
                    name = w.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = w.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name, e2);
            }
        }
    }

    public static void b(String str, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.koordinates.compass.core.b bVar, String str2, in.swiggy.android.repositories.interfaces.b bVar2, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, String str3, SwiggyLynxWebView swiggyLynxWebView, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.feature.ozone.a aVar3, String str4, String str5, String str6, Function1 function1, Map map, String str7, String str8, String str9, String str10, AppType appType, String str11, String str12, in.swiggy.android.repositories.address.a aVar4, Map map2, in.swiggy.android.swiggylocation.base.a aVar5, Boolean bool, in.swiggy.android.instamart.repository.k kVar, in.swiggy.android.repositories.cart.interfaces.c cVar2, in.swiggy.android.repositories.cart.interfaces.f fVar, String str13, int i2) {
        String str14 = (i2 & 16384) != 0 ? null : str6;
        Function1 function2 = (32768 & i2) != 0 ? null : function1;
        String str15 = (262144 & i2) != 0 ? null : str8;
        Map mapC = (33554432 & i2) != 0 ? p0.c() : map2;
        Boolean bool2 = (134217728 & i2) != 0 ? null : bool;
        String str16 = (i2 & Integer.MIN_VALUE) != 0 ? null : str13;
        str.getClass();
        str2.getClass();
        str4.getClass();
        str5.getClass();
        map.getClass();
        appType.getClass();
        str11.getClass();
        mapC.getClass();
        Boolean bool3 = bool2;
        GetSwiggyHeaderResponsePayload getSwiggyHeaderResponsePayloadI = i(str, aVar, cVar, bVar, str2, bVar2, sharedPreferences, str3, aVar2, aVar3, str4, str5, str14, function2, str7, str15, str9, str10, iFeatureFlags, appType, str11, str12, "", aVar4, aVar5, kVar, cVar2, fVar, mapC, str16);
        Map map3 = mapC;
        boolean zContainsKey = map.containsKey("foodcartheaders");
        Object obj = map3.get("fullscreenStatusbarHeight");
        if (obj == null) {
            obj = null;
        }
        String str17 = (String) obj;
        Object obj2 = map3.get("fullscreenBottomOffset");
        if (obj2 == null) {
            obj2 = null;
        }
        GetSwiggyHeaderResponsePayload getSwiggyHeaderResponsePayloadA = GetSwiggyHeaderResponsePayload.a(getSwiggyHeaderResponsePayloadI, zContainsKey ? null : getSwiggyHeaderResponsePayloadI.f65741e, null, zContainsKey ? null : getSwiggyHeaderResponsePayloadI.D, null, zContainsKey ? null : getSwiggyHeaderResponsePayloadI.L, str17, (String) obj2, null, (String) map.get("foodcartheaders"), -536870929, 973078495);
        in.swiggy.android.repositories.saveablecontexts.f fVar2 = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
        getSwiggyHeaderResponsePayloadA.f65738a = fVar2.K();
        getSwiggyHeaderResponsePayloadA.b = fVar2.G();
        getSwiggyHeaderResponsePayloadA.f65739c = fVar2.u();
        if (Intrinsics.e(bool3, Boolean.TRUE)) {
            if (swiggyLynxWebView != null) {
                swiggyLynxWebView.addJavascriptInterface(new q(getSwiggyHeaderResponsePayloadA, iFeatureFlags, p0.k(map, map3)), "__native_headers__");
            }
        } else if (swiggyLynxWebView != null) {
            swiggyLynxWebView.addJavascriptInterface(new q(getSwiggyHeaderResponsePayloadA, iFeatureFlags, map), "__native_headers__");
        }
    }

    public static String c(IFeatureFlags iFeatureFlags, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.repositories.address.a aVar) {
        iFeatureFlags.getClass();
        bVar.getClass();
        aVar.getClass();
        if (!com.facebook.appevents.j.O(iFeatureFlags.getValue("location_context_caching_enabled"), false)) {
            return null;
        }
        q0 q0Var = ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f;
        if (((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).b instanceof in.swiggy.koordinates.compass.core.dataModels.l) {
            return aVar.b(((in.swiggy.koordinates.compass.core.dataModels.l) ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).b).f84868a);
        }
        return null;
    }

    public static Map d(Set set) {
        set.getClass();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            SwiggyLynxPluginData swiggyLynxPluginData = (SwiggyLynxPluginData) it.next();
            if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.SwiggyLynxCorePluginData) {
                return ((SwiggyLynxPluginData.SwiggyLynxCorePluginData) swiggyLynxPluginData).b;
            }
        }
        return p0.c();
    }

    public static Triple e(in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.swiggylocation.base.a aVar2, in.swiggy.koordinates.compass.core.b bVar) {
        String str;
        in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).b;
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
        List listP = fVar.p();
        listP.getClass();
        in.swiggy.android.swiggylocation.helpers.a aVarM = in.swiggy.android.utils.toolargetool.d.m(bVar, listP, aVar2);
        Object obj = null;
        String str2 = aVarM != null ? aVarM.f64732a : null;
        if (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) {
            str = ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a;
            List listP2 = fVar.p();
            listP2.getClass();
            for (Object obj2 : listP2) {
                if (Intrinsics.e(((Address) obj2).getId(), str)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (Address) obj;
        } else {
            str = "";
        }
        return new Triple(str2, str, obj);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    public static String f(IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.b bVar) {
        String str;
        iFeatureFlags.getClass();
        bVar.getClass();
        String value = iFeatureFlags.getValue("enable_hero_inline_headers");
        if (value == null) {
            value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        if (!com.facebook.appevents.j.O(value, false)) {
            return null;
        }
        String value2 = iFeatureFlags.getValue("enable_exposing_direct_bridge");
        if (value2 == null) {
            value2 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        if (com.facebook.appevents.j.O(value2, false)) {
            String strB = ((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("is_hero_api_inline_html", "default");
            if (strB.equals("true") || strB.equals(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                str = strB;
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        String value3 = iFeatureFlags.getValue("is_hero_api_inline_dineout");
        if (value3 == null) {
            value3 = "default";
        }
        String str2 = (value3.equals("true") || value3.equals(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) ? value3 : null;
        String value4 = iFeatureFlags.getValue("is_hero_api_inline_scenes");
        if (value4 == null) {
            value4 = "default";
        }
        String str3 = (value4.equals("true") || value4.equals(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) ? value4 : null;
        String value5 = iFeatureFlags.getValue("im_cart_api_inline_xp");
        String str4 = value5 != null ? value5 : "default";
        String str5 = (str4.equals("true") || str4.equals(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) ? str4 : null;
        String value6 = iFeatureFlags.getValue("is_hero_api_inline_steal_deal");
        if (value6 == null) {
            value6 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        return kotlinx.serialization.json.b.f88604d.d(HeroInlineXpConfigMap.INSTANCE.serializer(), new HeroInlineXpConfigMap(str, str2, str5, str3, (value6.equals("true") || value6.equals(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) ? value6 : null));
    }

    public static String g(in.swiggy.koordinates.compass.core.b bVar) {
        in.swiggy.koordinates.compass.core.dataModels.a aVar = (in.swiggy.koordinates.compass.core.dataModels.a) ((in.swiggy.koordinates.compass.impl.c) bVar).f85012h.getValue();
        if (aVar == null) {
            return "0.0,0.0";
        }
        in.swiggy.koordinates.core.e eVar = aVar.f84847a;
        return eVar.f85061a + "," + eVar.b;
    }

    public static String h(SharedPreferences sharedPreferences, String str) {
        String string;
        return (!kotlin.text.x.x(str, "https://payments-staging.swiggy.com", false) || (string = sharedPreferences.getString("payment-secret-key", "22ZsWnFBjrQc2vu6eqQE")) == null || StringsKt.T(string)) ? "" : string;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0189 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x018b  */
    public static GetSwiggyHeaderResponsePayload i(String str, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.koordinates.compass.core.b bVar, String str2, in.swiggy.android.repositories.interfaces.b bVar2, SharedPreferences sharedPreferences, String str3, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.feature.ozone.a aVar3, String str4, String str5, String str6, Function1 function1, String str7, String str8, String str9, String str10, IFeatureFlags iFeatureFlags, AppType appType, String str11, String str12, String str13, in.swiggy.android.repositories.address.a aVar4, in.swiggy.android.swiggylocation.base.a aVar5, in.swiggy.android.instamart.repository.k kVar, in.swiggy.android.repositories.cart.interfaces.c cVar2, in.swiggy.android.repositories.cart.interfaces.f fVar, Map map, String str14) {
        String str15;
        String str16;
        GetSwiggyHeaderResponsePayload getSwiggyHeaderResponsePayload;
        Function1 function2;
        String str17;
        String str18;
        str.getClass();
        aVar.getClass();
        cVar.getClass();
        bVar.getClass();
        str2.getClass();
        bVar2.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        aVar3.getClass();
        str4.getClass();
        str5.getClass();
        iFeatureFlags.getClass();
        appType.getClass();
        str11.getClass();
        str13.getClass();
        aVar4.getClass();
        aVar5.getClass();
        kVar.getClass();
        String str19 = ((fVar == null || !((in.swiggy.android.menupage.utils.cart.k) fVar).a(str14)) && (cVar2 == null || !cVar2.a(str14))) ? in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT : "true";
        q0 q0Var = ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f;
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).f84864a;
        in.swiggy.android.repositories.saveablecontexts.f fVar2 = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
        List listP = fVar2.p();
        listP.getClass();
        in.swiggy.android.swiggylocation.helpers.a aVarM = in.swiggy.android.utils.toolargetool.d.m(bVar, listP, aVar5);
        in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).b;
        in.swiggy.koordinates.compass.core.dataModels.l lVar = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? (in.swiggy.koordinates.compass.core.dataModels.l) qVar : null;
        String str20 = lVar != null ? lVar.f84868a : null;
        if (aVar3.e()) {
            String strB = aVar3.b();
            str15 = strB == null ? "" : strB;
        } else {
            str15 = null;
        }
        String strValueOf = String.valueOf(kVar.f54094d);
        Object obj = map.get("marketplaceId");
        if (obj == null) {
            obj = "1";
        }
        String str21 = (String) obj;
        Object obj2 = map.get("marketplaceCategory");
        if (obj2 == null) {
            obj2 = "FOOD";
        }
        String str22 = (String) obj2;
        String str23 = str20;
        if (fVar2.T()) {
            String strK = fVar2.K();
            String strG = fVar2.G();
            String strU = fVar2.u();
            String strT = fVar2.t();
            String strG2 = g(bVar);
            String strL = fVar2.L();
            strL.getClass();
            in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) aVar2;
            String strValueOf2 = String.valueOf(dVar.b());
            String strJ = fVar2.J();
            strJ.getClass();
            String strValueOf3 = String.valueOf(aVarM != null ? aVarM.f64733c : null);
            String strY = com.google.android.gms.dynamite.f.Y(dVar.a());
            String str24 = Build.VERSION.RELEASE;
            String str25 = Build.MODEL;
            String strM = str25 != null ? com.airbnb.lottie.compose.a.m("\\s", str25, "") : null;
            in.swiggy.koordinates.compass.core.dataModels.q qVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).b;
            String str26 = strM;
            in.swiggy.koordinates.compass.core.dataModels.l lVar2 = qVar2 instanceof in.swiggy.koordinates.compass.core.dataModels.l ? (in.swiggy.koordinates.compass.core.dataModels.l) qVar2 : null;
            String str27 = lVar2 != null ? lVar2.f84868a : null;
            if (str3 != null) {
                String str28 = !StringsKt.T(str3) ? str3 : null;
                if (str28 != null) {
                    str27 = str28;
                } else if (str27 == null) {
                    str27 = "";
                }
            } else if (str27 == null) {
                str27 = "";
            }
            String strH = h(sharedPreferences, str);
            String str29 = (String) e(fVar2, aVar5, bVar).f87271a;
            String str30 = (String) e(fVar2, aVar5, bVar).b;
            String str31 = str27;
            String strValueOf4 = String.valueOf(eVar.f85061a);
            String strValueOf5 = String.valueOf(eVar.b);
            Address address = (Address) e(fVar2, aVar5, bVar).f87272c;
            String name = address != null ? address.getName() : null;
            Address address2 = (Address) e(fVar2, aVar5, bVar).f87272c;
            String contactNumber = address2 != null ? address2.getContactNumber() : null;
            Address address3 = (Address) e(fVar2, aVar5, bVar).f87272c;
            String strY2 = address3 != null ? address3.y() : null;
            in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i.Companion.getClass();
            String strValueOf6 = String.valueOf("true".equals(sharedPreferences.getString("android_enable_ux4_for_web_cart_payment", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)));
            String strU2 = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_user_agent_migration"), false) ? null : com.bumptech.glide.d.U(sharedPreferences);
            String strValueOf7 = String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar).H());
            String str32 = in.swiggy.android.analytics.gtm.b.f30011c;
            String string = sharedPreferences.getString("current_city_id", "");
            String str33 = string == null ? "" : string;
            String strValueOf8 = String.valueOf(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.o(iFeatureFlags, bVar2));
            if (function1 != null) {
                function2 = function1;
                str17 = (String) function2.invoke("retainedCartOrderId");
            } else {
                function2 = function1;
                str17 = null;
            }
            String str34 = function2 != null ? (String) function2.invoke("cartSource") : null;
            String str35 = function2 != null ? (String) function2.invoke("cartEntry") : null;
            String strA = fVar2.A();
            String str36 = str8 == null ? in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT : str8;
            String str37 = str9 == null ? in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT : str9;
            if (com.facebook.appevents.j.O(iFeatureFlags.getValue("android_feature_flag_segmented_asset_aggregator_instamart"), true)) {
                String value = iFeatureFlags.getValue("android_segmented_asset_aggregator_instamart");
                str18 = value == null ? "true" : value;
            } else {
                str18 = null;
            }
            String str38 = str10 == null ? in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT : str10;
            String strI0 = com.google.android.gms.dynamite.f.i0(appType);
            String strA0 = com.google.android.gms.dynamite.f.a0(appType);
            String strZ = com.google.android.gms.dynamite.f.Z(appType);
            String strC = c(iFeatureFlags, bVar, aVar4);
            String strS0 = com.google.android.gms.dynamite.f.s0(appType);
            Pair pairU = com.facebook.appevents.codeless.i.u(iFeatureFlags, dVar);
            getSwiggyHeaderResponsePayload = new GetSwiggyHeaderResponsePayload(strK, strG, strU, strT, strG2, strL, strValueOf2, strJ, strValueOf3, strY, str26, str31, str21, str22, str2, strH, str29, str30, strValueOf4, strValueOf5, name, contactNumber, strY2, strValueOf6, strU2, strValueOf7, str32, str33, str15, strValueOf8, str4, str5, str17, str34, str35, str19, str6, strA, str7, str36, str37, str18, str38, strI0, strZ, strA0, str11, str13, str12, strC, pairU != null ? (String) pairU.b : null, strS0, strValueOf, 1442840576);
        } else {
            String strK2 = fVar2.K();
            String strG3 = fVar2.G();
            String strU3 = fVar2.u();
            String strG4 = g(bVar);
            String strL2 = fVar2.L();
            strL2.getClass();
            in.swiggy.android.dependencyconfig.d dVar2 = (in.swiggy.android.dependencyconfig.d) aVar2;
            String strValueOf9 = String.valueOf(dVar2.b());
            String strJ2 = fVar2.J();
            strJ2.getClass();
            String strValueOf10 = String.valueOf(aVarM != null ? aVarM.f64733c : null);
            String strY3 = com.google.android.gms.dynamite.f.Y(dVar2.a());
            String str39 = Build.VERSION.RELEASE;
            String str40 = Build.MODEL;
            String strM2 = str40 != null ? com.airbnb.lottie.compose.a.m("\\s", str40, "") : null;
            String str41 = str23 == null ? "" : str23;
            String strH2 = h(sharedPreferences, str);
            String str42 = (String) e(fVar2, aVar5, bVar).f87271a;
            String str43 = (String) e(fVar2, aVar5, bVar).b;
            String strValueOf11 = String.valueOf(eVar.f85061a);
            String strValueOf12 = String.valueOf(eVar.b);
            in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i.Companion.getClass();
            String strValueOf13 = String.valueOf("true".equals(sharedPreferences.getString("android_enable_ux4_for_web_cart_payment", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)));
            String strU4 = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_user_agent_migration"), false) ? null : com.bumptech.glide.d.U(sharedPreferences);
            String strValueOf14 = String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar).H());
            String str44 = in.swiggy.android.analytics.gtm.b.f30011c;
            String strValueOf15 = String.valueOf(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.o(iFeatureFlags, bVar2));
            String str45 = function1 != null ? (String) function1.invoke("retainedCartOrderId") : null;
            String str46 = function1 != null ? (String) function1.invoke("cartSource") : null;
            String str47 = function1 != null ? (String) function1.invoke("cartEntry") : null;
            String strA2 = fVar2.A();
            String str48 = str8 == null ? in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT : str8;
            String str49 = str9 == null ? in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT : str9;
            if (com.facebook.appevents.j.O(iFeatureFlags.getValue("android_feature_flag_segmented_asset_aggregator_instamart"), true)) {
                String value2 = iFeatureFlags.getValue("android_segmented_asset_aggregator_instamart");
                str16 = value2 == null ? "true" : value2;
            } else {
                str16 = null;
            }
            String str50 = str10 == null ? in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT : str10;
            String strI1 = com.google.android.gms.dynamite.f.i0(appType);
            String strA1 = com.google.android.gms.dynamite.f.a0(appType);
            String strZ2 = com.google.android.gms.dynamite.f.Z(appType);
            String strS1 = com.google.android.gms.dynamite.f.s0(appType);
            Pair pairU2 = com.facebook.appevents.codeless.i.u(iFeatureFlags, dVar2);
            getSwiggyHeaderResponsePayload = new GetSwiggyHeaderResponsePayload(strK2, strG3, strU3, null, strG4, strL2, strValueOf9, strJ2, strValueOf10, strY3, strM2, str41, str21, str22, str2, strH2, str42, str43, strValueOf11, strValueOf12, null, null, null, strValueOf13, strU4, strValueOf14, str44, null, str15, strValueOf15, str4, str5, str45, str46, str47, str19, str6, strA2, str7, str48, str49, str16, str50, strI1, strZ2, strA1, str11, str13, str12, null, pairU2 != null ? (String) pairU2.b : null, strS1, strValueOf, 1451229186);
        }
        String strF = f(iFeatureFlags, bVar2);
        return strF != null ? GetSwiggyHeaderResponsePayload.a(getSwiggyHeaderResponsePayload, null, null, null, null, null, null, null, strF, null, -1, 1879048191) : getSwiggyHeaderResponsePayload;
    }

    public static kotlinx.serialization.json.z j(GetSwiggyHeaderResponsePayload getSwiggyHeaderResponsePayload, Map map) {
        map.getClass();
        kotlinx.serialization.json.z zVarJ = kotlinx.serialization.json.m.j(kotlinx.serialization.json.s.a(new in.swiggy.android.swiggylynx.plugin.cart.h(7)).c(GetSwiggyHeaderResponsePayload.INSTANCE.serializer(), getSwiggyHeaderResponsePayload));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : zVarJ.f88705a.entrySet()) {
            String str = (String) entry.getKey();
            kotlinx.serialization.json.l lVar = (kotlinx.serialization.json.l) entry.getValue();
            str.getClass();
            lVar.getClass();
        }
        for (Map.Entry entry2 : map.entrySet()) {
            String str2 = (String) entry2.getKey();
            d0 d0VarC = kotlinx.serialization.json.m.c((String) entry2.getValue());
            str2.getClass();
            d0VarC.getClass();
        }
        return kotlinx.serialization.json.m.j(new kotlinx.serialization.json.z(linkedHashMap));
    }

    public static void k(SwiggyLynxWebView swiggyLynxWebView, Bundle bundle) {
        if (!Intrinsics.e(bundle != null ? Boolean.valueOf(bundle.getBoolean("isInstamart", false)) : null, Boolean.TRUE) || swiggyLynxWebView == null) {
            return;
        }
        swiggyLynxWebView.evaluateJavascript("javascript: BUILD_IM_CART()", null);
    }

    public static void l(SwiggyLynxWebView swiggyLynxWebView, boolean z, boolean z2) {
        String name;
        if (swiggyLynxWebView != null) {
            try {
                swiggyLynxWebView.evaluateJavascript("javascript:try{" + ("swipeBottomsheet(" + z + "," + z2 + ")") + "}catch(error){}", null);
            } catch (Exception e2) {
                if (w.class.isAnonymousClass()) {
                    name = w.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = w.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name, e2);
            }
        }
    }
}
