package in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI;

import android.content.Intent;
import com.swiggy.lynx.model.request.f;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.searchpagecommons.l;
import in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.request.JuspayManageInAppUPIRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.request.JuspayOnboardingAndPayRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.response.IsInAppUpiEnabledResponsePayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.response.JuspayGSTHashResponsePayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.e;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.payment.model.juspay.request.h;
import in.swiggy.android.tejas.payment.model.juspay.request.i;
import in.swiggy.android.tejas.payment.model.juspay.request.j;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlinx.serialization.json.z;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends com.swiggy.lynx.plugin.a {

    @NotNull
    public static final a Companion = a.f65464a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        String strF;
        String strF2;
        String strF3;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        String str = cVar.b;
        f fVar = cVar.f26938c;
        Companion.getClass();
        if (Intrinsics.e(dVar, a.b)) {
            fVar.getClass();
            JuspayOnboardingAndPayRequestPayload juspayOnboardingAndPayRequestPayload = (JuspayOnboardingAndPayRequestPayload) fVar;
            String str2 = juspayOnboardingAndPayRequestPayload.f65478a;
            str.getClass();
            in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a aVar = new in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a(cVar2, swiggyLynxWebView);
            e eVar = ((d) this).f65470c;
            eVar.p = str2;
            String str3 = juspayOnboardingAndPayRequestPayload.f65480d;
            if (str3 != null && (strF3 = p.f(str3)) != null) {
                eVar.q = strF3;
            }
            String str4 = juspayOnboardingAndPayRequestPayload.b;
            String strT = ((in.swiggy.android.repositories.saveablecontexts.f) eVar.b).t();
            strT.getClass();
            i iVar = new i(new i.a(str4, str2, strT, juspayOnboardingAndPayRequestPayload.f65481e));
            eVar.I.put(str, aVar);
            eVar.t = new in.swiggy.android.swiggylynx.model.b(str, iVar.get_requestId());
            try {
                JSONObject jSONObject = new JSONObject(m.t().c(iVar));
                eVar.u(jSONObject);
                eVar.t(jSONObject, null);
                return;
            } catch (Exception e2) {
                eVar.z(str, e2);
                return;
            }
        }
        if (Intrinsics.e(dVar, a.f65465c)) {
            fVar.getClass();
            JuspayOnboardingAndPayRequestPayload juspayOnboardingAndPayRequestPayload2 = (JuspayOnboardingAndPayRequestPayload) fVar;
            d dVar2 = (d) this;
            str.getClass();
            LambdaSubscriber lambdaSubscriber = dVar2.f65473f;
            io.reactivex.disposables.a aVar2 = dVar2.f65472e;
            if (lambdaSubscriber != null) {
                aVar2.a(lambdaSubscriber);
            }
            e eVar2 = dVar2.f65470c;
            io.reactivex.disposables.b bVarK = eVar2.G.k(new l(new in.swiggy.android.dls.compose.filterchip.dropdown.a(juspayOnboardingAndPayRequestPayload2, swiggyLynxWebView, str, 22), 9));
            dVar2.f65473f = (LambdaSubscriber) bVarK;
            aVar2.d(bVarK);
            in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a aVar3 = new in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a(cVar2, swiggyLynxWebView);
            eVar2.p = juspayOnboardingAndPayRequestPayload2.f65478a;
            String str5 = juspayOnboardingAndPayRequestPayload2.f65480d;
            if (str5 != null && (strF2 = p.f(str5)) != null) {
                eVar2.q = strF2;
            }
            String str6 = juspayOnboardingAndPayRequestPayload2.b;
            eVar2.w = str6;
            eVar2.x = juspayOnboardingAndPayRequestPayload2.f65481e;
            String str7 = juspayOnboardingAndPayRequestPayload2.f65483g;
            eVar2.n = str7 != null ? str7 : "";
            String str8 = juspayOnboardingAndPayRequestPayload2.f65478a;
            String strT2 = ((in.swiggy.android.repositories.saveablecontexts.f) eVar2.b).t();
            strT2.getClass();
            j jVar = new j(new j.a(str6, str8, strT2, juspayOnboardingAndPayRequestPayload2.f65481e, juspayOnboardingAndPayRequestPayload2.f65482f, juspayOnboardingAndPayRequestPayload2.f65483g, juspayOnboardingAndPayRequestPayload2.f65484h));
            eVar2.I.put(str, aVar3);
            eVar2.t = new in.swiggy.android.swiggylynx.model.b(str, jVar.get_requestId());
            try {
                JSONObject jSONObject2 = new JSONObject(m.t().c(jVar));
                z zVar = juspayOnboardingAndPayRequestPayload2.f65485i;
                JSONObject jSONObjectW = zVar != null ? in.swiggy.android.nux.fragments.b.W(zVar) : null;
                if (jSONObjectW != null) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(PaymentConstants.PAYLOAD);
                    jSONObject3.getClass();
                    Iterator<String> itKeys = jSONObjectW.keys();
                    itKeys.getClass();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject3.put(next, jSONObjectW.get(next));
                    }
                }
                eVar2.u(jSONObject2);
                eVar2.t(jSONObject2, null);
                return;
            } catch (Exception e3) {
                eVar2.z(str, e3);
                return;
            }
        }
        if (Intrinsics.e(dVar, a.f65466d)) {
            fVar.getClass();
            JuspayOnboardingAndPayRequestPayload juspayOnboardingAndPayRequestPayload3 = (JuspayOnboardingAndPayRequestPayload) fVar;
            String str9 = juspayOnboardingAndPayRequestPayload3.f65478a;
            str.getClass();
            in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a aVar4 = new in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a(cVar2, swiggyLynxWebView);
            e eVar3 = ((d) this).f65470c;
            eVar3.p = str9;
            String str10 = juspayOnboardingAndPayRequestPayload3.f65480d;
            if (str10 != null && (strF = p.f(str10)) != null) {
                eVar3.q = strF;
            }
            String str11 = juspayOnboardingAndPayRequestPayload3.b;
            String strT3 = ((in.swiggy.android.repositories.saveablecontexts.f) eVar3.b).t();
            strT3.getClass();
            in.swiggy.android.tejas.payment.model.juspay.request.f fVar2 = new in.swiggy.android.tejas.payment.model.juspay.request.f(new in.swiggy.android.tejas.payment.model.juspay.request.f.a(str11, str9, strT3, juspayOnboardingAndPayRequestPayload3.f65481e));
            eVar3.I.put(str, aVar4);
            eVar3.u = new in.swiggy.android.swiggylynx.model.b(str, fVar2.get_requestId());
            try {
                JSONObject jSONObject4 = new JSONObject(m.t().c(fVar2));
                eVar3.u(jSONObject4);
                eVar3.t(jSONObject4, null);
                return;
            } catch (Exception e4) {
                eVar3.z(str, e4);
                return;
            }
        }
        if (Intrinsics.e(dVar, a.f65467e)) {
            fVar.getClass();
            str.getClass();
            String string = ((d) this).b.getString("android_in_app_upi_gst_hash", "");
            swiggyLynxWebView.b(str, 0, null, new JuspayGSTHashResponsePayload(string != null ? string : ""), JuspayGSTHashResponsePayload.INSTANCE.serializer());
            return;
        }
        if (Intrinsics.e(dVar, a.f65469g)) {
            fVar.getClass();
            str.getClass();
            swiggyLynxWebView.b(str, 0, null, new IsInAppUpiEnabledResponsePayload(((in.swiggy.android.feature.inAppUpi.e) ((d) this).f65471d).d()), IsInAppUpiEnabledResponsePayload.INSTANCE.serializer());
            return;
        }
        if (Intrinsics.e(dVar, a.f65468f)) {
            fVar.getClass();
            JuspayManageInAppUPIRequestPayload juspayManageInAppUPIRequestPayload = (JuspayManageInAppUPIRequestPayload) fVar;
            String str12 = juspayManageInAppUPIRequestPayload.f65476d;
            str.getClass();
            in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a aVar5 = new in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.a(cVar2, swiggyLynxWebView);
            String str13 = juspayManageInAppUPIRequestPayload.f65474a;
            e eVar4 = ((d) this).f65470c;
            eVar4.p = str13;
            String str14 = juspayManageInAppUPIRequestPayload.b;
            eVar4.w = str14;
            eVar4.x = str12;
            String strT4 = ((in.swiggy.android.repositories.saveablecontexts.f) eVar4.b).t();
            strT4.getClass();
            h hVar = new h(new h.b(str14, str13, strT4, str12));
            eVar4.I.put(str, aVar5);
            eVar4.v = new in.swiggy.android.swiggylynx.model.b(str, hVar.get_requestId());
            try {
                JSONObject jSONObject5 = new JSONObject(m.t().c(hVar));
                eVar4.u(jSONObject5);
                eVar4.t(jSONObject5, null);
            } catch (Exception e5) {
                eVar4.z(str, e5);
            }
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
