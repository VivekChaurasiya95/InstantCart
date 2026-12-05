package in.swiggy.android.swiggylynx.plugin.payment.juspayplugin;

import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.e;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.payment.model.juspay.request.k;
import in.swiggy.android.tejas.payment.model.juspay.request.l;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements b {

    @NotNull
    public static final c Companion = new c();
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f65501c;

    public d(SharedPreferences sharedPreferences, e eVar, io.reactivex.disposables.a aVar) {
        sharedPreferences.getClass();
        aVar.getClass();
        this.b = sharedPreferences;
        this.f65501c = eVar;
    }

    public static void E(SwiggyLynxWebView swiggyLynxWebView, String str) {
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.a(str, 1, "juspay sdk wrapper unavailable", aVar, aVar.serializer());
    }

    public final void D(e eVar, String str, String str2, String str3, String str4, String str5, String str6) {
        String strF;
        String strF2;
        String string = this.b.getString("android_in_app_upi_issuing_psp", "YES_BIZ");
        String str7 = string != null ? string : "YES_BIZ";
        int i2 = 1;
        if (str4 == null || str4.length() == 0) {
            eVar.getClass();
            str.getClass();
            str2.getClass();
            str3.getClass();
            eVar.p = str;
            if (str5 != null && (strF = p.f(str5)) != null) {
                eVar.q = strF;
            }
            if (eVar.r()) {
                return;
            }
            String strConcat = str.concat("_android");
            String strT = ((f) eVar.b).t();
            strT.getClass();
            JSONObject jSONObject = new JSONObject(m.t().c(new k(new k.a(str, strConcat, strT, str2))));
            eVar.f().initiate(jSONObject, new in.swiggy.android.payment.utility.juspay.a(eVar, i2));
            eVar.t(jSONObject, null);
            w.e("JuspaySdkWrapper", JSONObjectInstrumentation.toString(jSONObject));
            eVar.B = true;
            eVar.C = jSONObject;
            eVar.f65542k = str3;
            return;
        }
        eVar.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        eVar.p = str;
        if (str5 != null && (strF2 = p.f(str5)) != null) {
            eVar.q = strF2;
        }
        if (eVar.r()) {
            return;
        }
        String strConcat2 = str.concat("_android");
        String strT2 = ((f) eVar.b).t();
        strT2.getClass();
        l.a aVar = new l.a(str, strConcat2, strT2, str2, str4);
        if (((in.swiggy.android.feature.inAppUpi.e) eVar.f65536e).d()) {
            aVar.c();
            aVar.a(str6);
            aVar.d();
            aVar.b(str7);
        }
        JSONObject jSONObject2 = new JSONObject(m.t().c(new l(aVar)));
        eVar.f().initiate(jSONObject2, new in.swiggy.android.payment.utility.juspay.a(eVar, i2));
        eVar.t(jSONObject2, null);
        eVar.B = true;
        eVar.C = jSONObject2;
        eVar.f65542k = str3;
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void c() {
        e eVar = this.f65501c;
        if (eVar != null) {
            eVar.A();
        }
        this.f65501c = null;
    }

    @Override // com.swiggy.lynx.plugin.a
    public final boolean d(com.swiggy.lynx.webinterface.c cVar) {
        cVar.getClass();
        e eVar = this.f65501c;
        return Intrinsics.e(eVar != null ? Boolean.valueOf(eVar.f().onBackPressed()) : null, Boolean.TRUE);
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        b.Companion.getClass();
        return a0.e(a.b, a.f65492c, a.f65493d, a.f65494e, a.f65495f, a.f65496g, a.f65497h, a.f65498i, a.f65499j, a.f65500k);
    }
}
