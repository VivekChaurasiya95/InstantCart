package in.swiggy.android.swiggylynx.plugin.payment.juspayplugin;

import android.content.Intent;
import android.content.SharedPreferences;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.isjuspayavailable.IsJuspayAvailableResponsePayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspayeligibility.CredEligibilityCache;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspayeligibility.JuspayEligibilityRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspayeligibility.JuspayEligibilityResponsePayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspayinit.JustpayInitRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspaytransaction.JuspayMakePaymentRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspaywalletinit.InitJuspayWalletRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.JuspayMetaData;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.JuspayRequestParams;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.e;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.payment.model.juspay.request.o;
import in.swiggy.android.tejas.payment.model.juspay.request.t;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends com.swiggy.lynx.plugin.a {

    @NotNull
    public static final a Companion = a.f65491a;

    /* JADX WARN: Code duplicated, block: B:117:0x035f  */
    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        String str;
        HashMap map;
        boolean zBooleanValue;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        String str2 = cVar.b;
        f fVar = cVar.f26938c;
        Companion.getClass();
        if (Intrinsics.e(dVar, a.b)) {
            fVar.getClass();
            str2.getClass();
            SharedPreferences sharedPreferences = ((d) this).b;
            boolean zEquals = "true".equals(sharedPreferences.getString("android_enable_juspay_sdk", "true"));
            String string = sharedPreferences.getString("payment_config", "{\n        \"credEnabled\":false,\n        \"cardEnabled\": false,\n        \"netBankingEnabled\":false,\n        \"nativeUpiEnabled\":false,\n        \"inAppUpiEnabled\":false\n    }");
            if (string == null) {
                string = "";
            }
            Type type = new JuspayPlugin$getFeaturesAvailability$mapType$1().getType();
            type.getClass();
            try {
                Object objB = m.t().b(string, type);
                objB.getClass();
                Map map2 = (Map) objB;
                map = new LinkedHashMap(o0.a(map2.size()));
                for (Object obj : map2.entrySet()) {
                    Object key = ((Map.Entry) obj).getKey();
                    try {
                        zBooleanValue = ((Boolean) ((Map.Entry) obj).getValue()).booleanValue();
                    } catch (Exception e2) {
                        w.l("JuspayPlugin", e2);
                        zBooleanValue = false;
                    }
                    map.put(key, Boolean.valueOf(zBooleanValue));
                }
            } catch (Exception e3) {
                w.l("JuspayPlugin", e3);
                map = new HashMap();
            }
            swiggyLynxWebView.b(str2, 0, null, new IsJuspayAvailableResponsePayload(map, zEquals), IsJuspayAvailableResponsePayload.INSTANCE.serializer());
            return;
        }
        if (!Intrinsics.e(dVar, a.f65492c)) {
            if (Intrinsics.e(dVar, a.f65493d)) {
                fVar.getClass();
                JuspayMakePaymentRequestPayload juspayMakePaymentRequestPayload = (JuspayMakePaymentRequestPayload) fVar;
                str2.getClass();
                e eVar = ((d) this).f65501c;
                if (eVar == null) {
                    d.E(swiggyLynxWebView, str2);
                    return;
                }
                JuspayRequestParams juspayRequestParams = juspayMakePaymentRequestPayload.f65508a;
                in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a aVar = new in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a(cVar2, swiggyLynxWebView);
                juspayRequestParams.getClass();
                eVar.f65542k = str2;
                eVar.H = aVar;
                String str3 = juspayRequestParams.f65518d;
                if (str3 == null) {
                    return;
                }
                eVar.q(new o(new o.a(str3, new String[]{juspayRequestParams.b}, juspayRequestParams.f65516a, juspayRequestParams.f65525k, juspayRequestParams.f65526l)));
                return;
            }
            if (Intrinsics.e(dVar, a.f65494e) || Intrinsics.e(dVar, a.f65495f)) {
                fVar.getClass();
                JuspayMakePaymentRequestPayload juspayMakePaymentRequestPayload2 = (JuspayMakePaymentRequestPayload) fVar;
                str2.getClass();
                e eVar2 = ((d) this).f65501c;
                if (eVar2 == null) {
                    d.E(swiggyLynxWebView, str2);
                    return;
                }
                JuspayRequestParams juspayRequestParams2 = juspayMakePaymentRequestPayload2.f65508a;
                in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a aVar2 = new in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a(cVar2, swiggyLynxWebView);
                LinkedHashMap linkedHashMap = eVar2.K;
                juspayRequestParams2.getClass();
                JuspayMetaData juspayMetaData = juspayRequestParams2.D;
                eVar2.f65542k = str2;
                eVar2.H = aVar2;
                if (juspayMetaData == null || (str = juspayMetaData.f65511a) == null) {
                    str = juspayRequestParams2.f65519e;
                } else {
                    if (StringsKt.T(str)) {
                        str = null;
                    }
                    if (str == null) {
                        str = juspayRequestParams2.f65519e;
                    }
                }
                in.swiggy.android.tejas.payment.model.juspay.request.b bVar = new in.swiggy.android.tejas.payment.model.juspay.request.b(new in.swiggy.android.tejas.payment.model.juspay.request.b.a(juspayRequestParams2.v, juspayRequestParams2.f65516a, juspayRequestParams2.f65523i, str, String.valueOf(juspayRequestParams2.f65524j), juspayRequestParams2.f65525k, juspayRequestParams2.f65526l, juspayRequestParams2.f65527m, z.c(juspayRequestParams2.b), juspayRequestParams2.p, juspayRequestParams2.r, juspayRequestParams2.s, juspayRequestParams2.n, juspayRequestParams2.q, juspayRequestParams2.f65521g, juspayRequestParams2.u, juspayRequestParams2.o, juspayRequestParams2.w, juspayRequestParams2.x, juspayRequestParams2.y, juspayRequestParams2.z, juspayRequestParams2.A, juspayMetaData != null ? juspayMetaData.b : null, juspayMetaData != null ? juspayMetaData.f65512c : null, juspayMetaData != null ? juspayMetaData.f65513d : null, juspayMetaData != null ? juspayMetaData.f65514e : null));
                eVar2.q(bVar);
                linkedHashMap.clear();
                Boolean bool = juspayRequestParams2.x;
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.e(bool, bool2)) {
                    String str4 = bVar.get_requestId();
                    Pair pair = new Pair("isEmi", bool2);
                    String str5 = juspayRequestParams2.z;
                    if (str5 == null) {
                        str5 = "unknown";
                    }
                    linkedHashMap.put(str4, p0.g(pair, new Pair("emiType", str5)));
                    return;
                }
                return;
            }
            if (Intrinsics.e(dVar, a.f65496g)) {
                fVar.getClass();
                InitJuspayWalletRequestPayload initJuspayWalletRequestPayload = (InitJuspayWalletRequestPayload) fVar;
                str2.getClass();
                e eVar3 = ((d) this).f65501c;
                if (eVar3 != null) {
                    in.swiggy.android.tejas.payment.model.juspay.request.m mVar = new in.swiggy.android.tejas.payment.model.juspay.request.m(new in.swiggy.android.tejas.payment.model.juspay.request.m.a(initJuspayWalletRequestPayload.f65510a));
                    eVar3.f65544m = mVar.get_requestId();
                    JSONObject jSONObject = new JSONObject(m.t().c(mVar));
                    eVar3.u(jSONObject);
                    eVar3.t(jSONObject, null);
                    return;
                }
                return;
            }
            if (Intrinsics.e(dVar, a.f65497h)) {
                fVar.getClass();
                JuspayMakePaymentRequestPayload juspayMakePaymentRequestPayload3 = (JuspayMakePaymentRequestPayload) fVar;
                str2.getClass();
                e eVar4 = ((d) this).f65501c;
                if (eVar4 == null) {
                    d.E(swiggyLynxWebView, str2);
                    return;
                }
                JuspayRequestParams juspayRequestParams3 = juspayMakePaymentRequestPayload3.f65508a;
                in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a aVar3 = new in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a(cVar2, swiggyLynxWebView);
                juspayRequestParams3.getClass();
                eVar4.f65542k = str2;
                eVar4.H = aVar3;
                eVar4.q(new t(new t.a(juspayRequestParams3.f65516a, (String) eVar4.D.get(juspayRequestParams3.f65517c), juspayRequestParams3.t, new String[]{juspayRequestParams3.b})));
                return;
            }
            if (!Intrinsics.e(dVar, a.f65498i)) {
                if (Intrinsics.e(dVar, a.f65499j)) {
                    fVar.getClass();
                    str2.getClass();
                    swiggyLynxWebView.b(str2, 0, null, CredEligibilityCache.INSTANCE.getResponse(((d) this).b), JuspayEligibilityResponsePayload.INSTANCE.serializer());
                    return;
                }
                if (Intrinsics.e(dVar, a.f65500k)) {
                    fVar.getClass();
                    JuspayMakePaymentRequestPayload juspayMakePaymentRequestPayload4 = (JuspayMakePaymentRequestPayload) fVar;
                    str2.getClass();
                    e eVar5 = ((d) this).f65501c;
                    if (eVar5 == null) {
                        d.E(swiggyLynxWebView, str2);
                        return;
                    }
                    JuspayRequestParams juspayRequestParams4 = juspayMakePaymentRequestPayload4.f65508a;
                    in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a aVar4 = new in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a(cVar2, swiggyLynxWebView);
                    juspayRequestParams4.getClass();
                    eVar5.f65542k = str2;
                    eVar5.H = aVar4;
                    eVar5.q(new in.swiggy.android.tejas.payment.model.juspay.request.c(new in.swiggy.android.tejas.payment.model.juspay.request.c.a(juspayRequestParams4.f65516a, juspayRequestParams4.f65525k, juspayRequestParams4.t)));
                    return;
                }
                return;
            }
            fVar.getClass();
            JuspayEligibilityRequestPayload juspayEligibilityRequestPayload = (JuspayEligibilityRequestPayload) fVar;
            str2.getClass();
            e eVar6 = ((d) this).f65501c;
            if (eVar6 == null) {
                d.E(swiggyLynxWebView, str2);
                return;
            }
            in.swiggy.android.tejas.payment.model.juspay.request.e eVar7 = new in.swiggy.android.tejas.payment.model.juspay.request.e(new in.swiggy.android.tejas.payment.model.juspay.request.e.b(juspayEligibilityRequestPayload.getAuthToken(), juspayEligibilityRequestPayload.getAmount(), new in.swiggy.android.tejas.payment.model.juspay.request.e.b.a((in.swiggy.android.tejas.payment.model.juspay.request.e.b.a.C0133a[]) z.c(new in.swiggy.android.tejas.payment.model.juspay.request.e.b.a.C0133a((String[]) z.c(in.swiggy.android.payment.utility.placeorder.f.q).toArray(new String[0]), new in.swiggy.android.tejas.payment.model.juspay.request.e.b.a.C0133a.C0134a(7))).toArray(new in.swiggy.android.tejas.payment.model.juspay.request.e.b.a.C0133a[0])), juspayEligibilityRequestPayload.getMerchantId()));
            String tenant = juspayEligibilityRequestPayload.getTenant();
            if (tenant == null) {
                tenant = "";
            }
            in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a aVar5 = new in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a(cVar2, swiggyLynxWebView);
            try {
                in.swiggy.android.swiggylynx.model.b bVar2 = new in.swiggy.android.swiggylynx.model.b(str2, eVar7.get_requestId());
                if (eVar7.c()) {
                    eVar6.s = bVar2;
                }
                eVar6.I.put(str2, aVar5);
                eVar6.J.put(eVar7.get_requestId(), tenant);
                JSONObject jSONObject2 = new JSONObject(m.t().c(eVar7));
                if (eVar6.C != null || eVar6.r()) {
                    eVar6.u(jSONObject2);
                }
                eVar6.t(jSONObject2, null);
                return;
            } catch (Exception e4) {
                eVar6.z(str2, e4);
                return;
            }
        }
        fVar.getClass();
        JustpayInitRequestPayload justpayInitRequestPayload = (JustpayInitRequestPayload) fVar;
        d dVar2 = (d) this;
        str2.getClass();
        e eVar8 = dVar2.f65501c;
        if (eVar8 == null) {
            com.swiggy.lynx.model.response.a aVar6 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str2, 1, "juspay sdk wrapper unavailable", aVar6, aVar6.serializer());
            return;
        }
        String str6 = str2;
        try {
            try {
                dVar2.D(eVar8, justpayInitRequestPayload.b, justpayInitRequestPayload.f65504a, str6, justpayInitRequestPayload.f65505c, justpayInitRequestPayload.f65506d, justpayInitRequestPayload.f65507e);
                str6 = str6;
                com.swiggy.lynx.model.response.a aVar7 = com.swiggy.lynx.model.response.a.INSTANCE;
                swiggyLynxWebView.b(str6, 0, null, aVar7, aVar7.serializer());
            } catch (Exception e5) {
                e = e5;
                str6 = str6;
                w.l("JuspayPlugin", e);
                String message = e.getMessage();
                com.swiggy.lynx.model.response.a aVar8 = com.swiggy.lynx.model.response.a.INSTANCE;
                swiggyLynxWebView.a(str6, 1, message, aVar8, aVar8.serializer());
            }
        } catch (Exception e6) {
            e = e6;
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    default void b(Intent intent) {
        intent.getClass();
    }

    @Override // com.swiggy.lynx.plugin.a
    default void onActivityResult(int i2, int i3, Intent intent) {
    }
}
