package in.swiggy.android.payment.utility.juspay;

import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.appevents.j;
import com.google.android.play.core.integrity.d;
import com.google.gson.reflect.TypeToken;
import com.moengage.core.internal.repository.e;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.services.HyperServices;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.payment.f;
import in.swiggy.android.payment.utility.PaymentUtils$LogType;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.payment.model.juspay.request.g;
import in.swiggy.android.tejas.payment.model.juspay.response.JuspayBaseResponse;
import in.swiggy.android.tejas.payment.model.juspay.response.JuspayEligibilityResponse;
import in.swiggy.android.tejas.payment.model.juspay.response.JuspayListWalletResponse;
import in.swiggy.android.tejas.payment.model.juspay.response.JuspayTransactionResponse;
import in.swiggy.android.tejas.payment.model.juspay.response.JuspayWalletDelinkResponse;
import io.reactivex.processors.c;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONArray;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final List B = a0.j("AUTHORIZATION_FAILED", "AUTHENTICATION_FAILED", "JUSPAY_DECLINED");
    public JSONArray A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f61779a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f61780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f61781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f61782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f61783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HyperServices f61784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f61785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f61786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map f61787j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f61788k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f61789l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f61790m;
    public final io.reactivex.processors.a n;
    public final io.reactivex.processors.a o;
    public final c p;
    public final c q;
    public final c r;
    public final c s;
    public final c t;
    public final c u;
    public final c v;
    public SharedPreferences w;
    public d x;
    public in.swiggy.android.payment.utility.inappupi.a y;
    public String z;

    public b(WeakReference weakReference, dagger.a aVar, in.swiggy.android.repositories.interfaces.a aVar2, k kVar, in.swiggy.android.commons.utils.a aVar3, in.swiggy.android.analytics.newrelic.b bVar, e eVar) {
        weakReference.getClass();
        aVar.getClass();
        aVar2.getClass();
        kVar.getClass();
        aVar3.getClass();
        bVar.getClass();
        this.f61779a = weakReference;
        this.b = aVar;
        this.f61780c = aVar2;
        this.f61781d = kVar;
        this.f61782e = aVar3;
        this.f61783f = bVar;
        this.f61785h = "";
        this.f61786i = "";
        this.f61787j = p0.c();
        this.f61788k = "";
        this.f61789l = "";
        new LinkedHashMap();
        this.n = new io.reactivex.processors.a();
        this.o = new io.reactivex.processors.a();
        this.p = new c();
        this.q = new c();
        this.r = new c();
        this.s = new c();
        this.t = new c();
        this.u = new c();
        new io.reactivex.processors.a();
        this.v = new c();
        this.z = "";
        this.A = new JSONArray();
    }

    public static final void a(b bVar, JSONObject jSONObject) {
        Object objB;
        String errorMessage;
        Object objB2;
        JuspayListWalletResponse.Payload payload;
        io.reactivex.processors.a aVar = bVar.n;
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        try {
            in.swiggy.android.commons.utils.gson.c cVarU = m.u();
            cVarU.getClass();
            objB = cVarU.b(string, new TypeToken<JuspayListWalletResponse>() { // from class: in.swiggy.android.payment.utility.juspay.JuspaySdkWrapper$handleFetchWalletResponse$$inlined$toClass$1
            }.getType());
        } catch (Throwable th) {
            w.l("Extension", th);
            objB = null;
        }
        JuspayListWalletResponse juspayListWalletResponse = (JuspayListWalletResponse) objB;
        w.e("JuspaySdkWrapper", String.valueOf(juspayListWalletResponse != null ? m.t().c(juspayListWalletResponse) : null));
        JuspayBaseResponse.Payload<JuspayListWalletResponse.Payload> payload2 = juspayListWalletResponse != null ? juspayListWalletResponse.getPayload() : null;
        List<JuspayListWalletResponse.Payload.Data> walletsList = (payload2 == null || (payload = (JuspayListWalletResponse.Payload) payload2.getData()) == null) ? null : payload.getWalletsList();
        if (!j.C(payload2 != null ? payload2.getError() : null)) {
            if (payload2 == null || (errorMessage = payload2.getErrorMessage()) == null) {
                errorMessage = "no error message or empty list";
            }
            bVar.i("juspay_sdk_error_event", p0.i(new Pair("juspay_sdk_error", errorMessage)));
            aVar.onError(new Exception("Some error occurred"));
            return;
        }
        if (walletsList != null) {
            for (JuspayListWalletResponse.Payload.Data data : walletsList) {
                try {
                    String strValueOf = String.valueOf(data.getMetadata());
                    try {
                        in.swiggy.android.commons.utils.gson.c cVarU2 = m.u();
                        cVarU2.getClass();
                        objB2 = cVarU2.b(strValueOf, new TypeToken<JuspayListWalletResponse.Payload.Data.Metadata>() { // from class: in.swiggy.android.payment.utility.juspay.JuspaySdkWrapper$handleFetchWalletResponse$lambda$0$$inlined$toClass$1
                        }.getType());
                    } catch (Throwable th2) {
                        w.l("Extension", th2);
                        objB2 = null;
                    }
                    data.setSerializedMetadata((JuspayListWalletResponse.Payload.Data.Metadata) objB2);
                } catch (Exception unused) {
                }
            }
        }
        if (walletsList == null) {
            walletsList = EmptyList.f87280a;
        }
        aVar.onNext(walletsList);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:44:0x0111  */
    /* JADX WARN: Code duplicated, block: B:46:0x011d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0123  */
    public static final void b(b bVar, JSONObject jSONObject) {
        Object objB;
        AppCompatActivity appCompatActivity;
        AppCompatActivity appCompatActivity2;
        String status;
        AppCompatActivity appCompatActivity3;
        AppCompatActivity appCompatActivity4;
        k kVar = bVar.f61781d;
        WeakReference weakReference = bVar.f61779a;
        in.swiggy.android.commons.utils.a aVar = bVar.f61782e;
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        try {
            in.swiggy.android.commons.utils.gson.c cVarU = m.u();
            cVarU.getClass();
            objB = cVarU.b(string, new TypeToken<JuspayTransactionResponse>() { // from class: in.swiggy.android.payment.utility.juspay.JuspaySdkWrapper$handleTransaction$$inlined$toClass$1
            }.getType());
        } catch (Throwable th) {
            w.l("Extension", th);
            objB = null;
        }
        JuspayTransactionResponse juspayTransactionResponse = (JuspayTransactionResponse) objB;
        w.e("response", String.valueOf(juspayTransactionResponse != null ? m.t().c(juspayTransactionResponse) : null));
        JuspayBaseResponse.Payload<JuspayTransactionResponse.Payload> payload = juspayTransactionResponse != null ? juspayTransactionResponse.getPayload() : null;
        if (payload != null) {
            if (j.C(payload.getError())) {
                JuspayTransactionResponse.Payload payload2 = (JuspayTransactionResponse.Payload) payload.getData();
                if (payload2 != null) {
                    List list = B;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (StringsKt.K((String) it.next(), String.valueOf(payload2.getStatus()), false)) {
                                if (((in.swiggy.android.dependencyconfig.d) aVar).f() && (appCompatActivity2 = (AppCompatActivity) weakReference.get()) != null) {
                                    in.swiggy.android.orderdetails.utils.b.a0(appCompatActivity2, kVar.getString(f.transaction_failed_retry), 1);
                                }
                                bVar.i("juspay_sdk_transaction_error_event", p0.i(new Pair("juspay_transaction_error", String.valueOf(payload2.getStatus())), new Pair("order_id", "")));
                            }
                        }
                        if (Intrinsics.e(payload2.getStatus(), CLConstants.OUTPUT_ERROR_MESSAGE)) {
                            if (((in.swiggy.android.dependencyconfig.d) aVar).f() && (appCompatActivity4 = (AppCompatActivity) weakReference.get()) != null) {
                                in.swiggy.android.orderdetails.utils.b.a0(appCompatActivity4, "Transaction cancelled!", 1);
                            }
                            bVar.i("juspay_sdk_transaction_error_event", p0.i(new Pair("juspay_transaction_error", String.valueOf(payload2.getStatus())), new Pair("order_id", "")));
                        } else if (!Intrinsics.e(payload2.getStatus(), "CHARGED")) {
                            status = payload2.getStatus();
                            if (status == null) {
                                status = "null status message";
                            }
                            bVar.i("juspay_sdk_transaction_error_event", p0.i(new Pair("juspay_transaction_error", status), new Pair("order_id", "")));
                            if (((in.swiggy.android.dependencyconfig.d) aVar).f() && (appCompatActivity3 = (AppCompatActivity) weakReference.get()) != null) {
                                in.swiggy.android.orderdetails.utils.b.a0(appCompatActivity3, kVar.getString(f.transaction_failed_retry), 1);
                            }
                        }
                    } else if (Intrinsics.e(payload2.getStatus(), CLConstants.OUTPUT_ERROR_MESSAGE)) {
                        if (((in.swiggy.android.dependencyconfig.d) aVar).f()) {
                            in.swiggy.android.orderdetails.utils.b.a0(appCompatActivity4, "Transaction cancelled!", 1);
                        }
                        bVar.i("juspay_sdk_transaction_error_event", p0.i(new Pair("juspay_transaction_error", String.valueOf(payload2.getStatus())), new Pair("order_id", "")));
                    } else if (!Intrinsics.e(payload2.getStatus(), "CHARGED")) {
                        status = payload2.getStatus();
                        if (status == null) {
                            status = "null status message";
                        }
                        bVar.i("juspay_sdk_transaction_error_event", p0.i(new Pair("juspay_transaction_error", status), new Pair("order_id", "")));
                        if (((in.swiggy.android.dependencyconfig.d) aVar).f()) {
                            in.swiggy.android.orderdetails.utils.b.a0(appCompatActivity3, kVar.getString(f.transaction_failed_retry), 1);
                        }
                    }
                }
            } else {
                String errorMessage = payload.getErrorMessage();
                if (((in.swiggy.android.dependencyconfig.d) aVar).f() && errorMessage != null && (appCompatActivity = (AppCompatActivity) weakReference.get()) != null) {
                    in.swiggy.android.orderdetails.utils.b.a0(appCompatActivity, errorMessage, 1);
                }
                if (errorMessage == null) {
                    errorMessage = "no error message";
                }
                Pair pair = new Pair("juspay_sdk_error", errorMessage);
                Pair pair2 = new Pair("order_id", "");
                String errorCode = payload.getErrorCode();
                if (errorCode == null) {
                    errorCode = "empty error code";
                }
                bVar.i("juspay_sdk_error_event", p0.i(pair, pair2, new Pair("juspay_sdk_error_code", errorCode)));
            }
        }
        in.swiggy.android.payment.utility.placeorder.f fVar = (in.swiggy.android.payment.utility.placeorder.f) bVar.b.get();
        fVar.getClass();
        fVar.e(null, "", p0.c(), null, null, "", null, false);
    }

    public final void c(g gVar) {
        try {
            gVar.getPayload().a(this.f61785h);
            this.z = "upiGetSessionToken";
            if (p.f(this.f61786i) != null) {
                gVar.getPayload().b(this.f61786i.toString());
                JSONObject jSONObject = new JSONObject(m.t().c(gVar));
                HyperServices hyperServices = this.f61784g;
                if (hyperServices != null) {
                    hyperServices.process(jSONObject);
                }
                j(jSONObject);
            }
        } catch (Exception e2) {
            w.l("JuspaySdkWrapper", e2);
        }
    }

    public final void d(JSONObject jSONObject) {
        Object objB;
        JuspayBaseResponse.Payload<JuspayWalletDelinkResponse.Payload> payload;
        JuspayBaseResponse.Payload<JuspayWalletDelinkResponse.Payload> payload2;
        JuspayBaseResponse.Payload<JuspayWalletDelinkResponse.Payload> payload3;
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        String errorCode = null;
        try {
            in.swiggy.android.commons.utils.gson.c cVarU = m.u();
            cVarU.getClass();
            objB = cVarU.b(string, new TypeToken<JuspayWalletDelinkResponse>() { // from class: in.swiggy.android.payment.utility.juspay.JuspaySdkWrapper$handleDeLink$$inlined$toClass$1
            }.getType());
        } catch (Throwable th) {
            w.l("Extension", th);
            objB = null;
        }
        JuspayWalletDelinkResponse juspayWalletDelinkResponse = (JuspayWalletDelinkResponse) objB;
        boolean zC = j.C((juspayWalletDelinkResponse == null || (payload3 = juspayWalletDelinkResponse.getPayload()) == null) ? null : payload3.getError());
        io.reactivex.processors.a aVar = this.o;
        if (zC) {
            aVar.onNext(Boolean.TRUE);
        } else {
            String errorMessage = (juspayWalletDelinkResponse == null || (payload2 = juspayWalletDelinkResponse.getPayload()) == null) ? null : payload2.getErrorMessage();
            if (juspayWalletDelinkResponse != null && (payload = juspayWalletDelinkResponse.getPayload()) != null) {
                errorCode = payload.getErrorCode();
            }
            aVar.onError(new Exception(defpackage.w.n("delink error occurred: message ->", errorMessage, " code ->", errorCode)));
        }
        w.e("JuspaySdkWrapper", JSONObjectInstrumentation.toString(jSONObject));
    }

    public final void e(JSONObject jSONObject) {
        Object objB;
        JuspayBaseResponse.Payload<JuspayEligibilityResponse.Payload> payload;
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        Boolean error = null;
        try {
            in.swiggy.android.commons.utils.gson.c cVarU = m.u();
            cVarU.getClass();
            objB = cVarU.b(string, new TypeToken<JuspayEligibilityResponse>() { // from class: in.swiggy.android.payment.utility.juspay.JuspaySdkWrapper$handleEligibilityResponse$$inlined$toClass$1
            }.getType());
        } catch (Throwable th) {
            w.l("Extension", th);
            objB = null;
        }
        JuspayEligibilityResponse juspayEligibilityResponse = (JuspayEligibilityResponse) objB;
        if (juspayEligibilityResponse != null && (payload = juspayEligibilityResponse.getPayload()) != null) {
            error = payload.getError();
        }
        if (j.C(error)) {
            this.q.onNext(juspayEligibilityResponse);
        }
    }

    public final void f(JSONObject jSONObject) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("error")) == null) {
            return;
        }
        if (!strOptString.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            this.u.onNext(Unit.f87273a);
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject(PaymentConstants.PAYLOAD) : null;
        if (jSONObjectOptJSONObject3 != null) {
            RequestBody.Companion companion = RequestBody.INSTANCE;
            String string = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject3);
            string.getClass();
            this.s.onNext(new in.swiggy.android.tejas.feature.inappupi.a(companion.create(string, MediaType.INSTANCE.parse("application/json; charset=utf-8")), jSONObjectOptJSONObject3));
        }
    }

    public final void g(JSONObject jSONObject) {
        String strOptString;
        k(jSONObject);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
        if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("error")) != null) {
            boolean zEquals = strOptString.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            c cVar = this.p;
            if (zEquals) {
                cVar.onNext(Boolean.FALSE);
            } else {
                cVar.onNext(Boolean.TRUE);
            }
        }
        w.e("JuspaySdkWrapper", JSONObjectInstrumentation.toString(jSONObject));
    }

    public final void h(JSONObject jSONObject) {
        String strOptString;
        this.z = "";
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("error")) == null || !strOptString.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            return;
        }
        this.v.onNext(Unit.f87273a);
        g.Companion companion = g.INSTANCE;
        String strT = ((in.swiggy.android.repositories.saveablecontexts.f) this.f61780c).t();
        strT.getClass();
        companion.getClass();
        c(g.Companion.a("com.swiggy", strT));
    }

    public final void i(String str, LinkedHashMap linkedHashMap) {
        linkedHashMap.put("payment_platform", "native");
        this.f61783f.h(str, linkedHashMap);
        SharedPreferences sharedPreferences = this.w;
        if (sharedPreferences != null) {
            com.facebook.appevents.cloudbridge.c.f(sharedPreferences, "juspay_errors", str, linkedHashMap);
        } else {
            Intrinsics.l("preferences");
            throw null;
        }
    }

    public final void j(JSONObject jSONObject) {
        this.f61783f.a("juspay_sdk_request_response_event_v2", p0.i(new Pair("juspay_sdk_request", JSONObjectInstrumentation.toString(in.swiggy.android.widget.instamart.item.kit.marker.c.o(jSONObject, this.A, "payment_utils", PaymentUtils$LogType.REQUEST)))));
    }

    public final void k(JSONObject jSONObject) {
        this.f61783f.a("juspay_sdk_request_response_event_v2", p0.i(new Pair("juspay_sdk_response", JSONObjectInstrumentation.toString(in.swiggy.android.widget.instamart.item.kit.marker.c.o(jSONObject, this.A, "payment_utils", PaymentUtils$LogType.RESPONSE)))));
    }
}
