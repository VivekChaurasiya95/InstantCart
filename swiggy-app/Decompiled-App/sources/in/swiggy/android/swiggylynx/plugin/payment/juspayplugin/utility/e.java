package in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import com.facebook.appevents.j;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.services.HyperServices;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.payment.utility.PaymentUtils$LogType;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.response.JuspaySelectedAccountResponsePayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspayeligibility.JuspayEligibilityResponsePayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspaytransaction.JuspayMakePaymentResponsePayload;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.payment.model.juspay.request.g;
import in.swiggy.android.tejas.payment.model.juspay.request.q;
import in.swiggy.android.tejas.payment.model.juspay.response.JuspayBaseResponse;
import in.swiggy.android.tejas.payment.model.juspay.response.JuspayEligibilityResponse;
import in.swiggy.android.tejas.payment.model.juspay.response.JuspayListWalletResponse;
import in.swiggy.android.tejas.payment.model.juspay.response.JuspayTransactionResponse;
import in.swiggy.android.tejas.payment.model.juspay.response.JuspayWalletDelinkResponse;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.z;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    public static final c Companion = new c();
    public static final List M = a0.j("AUTHORIZATION_FAILED", "AUTHENTICATION_FAILED", "JUSPAY_DECLINED");
    public final Lazy A;
    public boolean B;
    public JSONObject C;
    public final LinkedHashMap D;
    public final io.reactivex.processors.a E;
    public final io.reactivex.processors.a F;
    public final io.reactivex.processors.c G;
    public a H;
    public final HashMap I;
    public final HashMap J;
    public final LinkedHashMap K;
    public final ConcurrentHashMap L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentActivity f65533a;
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f65534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f65535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.payment.utility.inappupi.a f65536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.play.core.integrity.d f65537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f65538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final JSONArray f65539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f65540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f65541j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f65542k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f65543l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f65544m;
    public String n;
    public final String o;
    public String p;
    public String q;
    public String r;
    public in.swiggy.android.swiggylynx.model.b s;
    public in.swiggy.android.swiggylynx.model.b t;
    public in.swiggy.android.swiggylynx.model.b u;
    public in.swiggy.android.swiggylynx.model.b v;
    public String w;
    public String x;
    public final Lazy y;
    public final Lazy z;

    public e(FragmentActivity fragmentActivity, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.analytics.newrelic.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.payment.utility.inappupi.a aVar2, com.google.android.play.core.integrity.d dVar, IFeatureFlags iFeatureFlags) {
        JSONArray jSONArray;
        fragmentActivity.getClass();
        aVar.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        dVar.getClass();
        iFeatureFlags.getClass();
        this.f65533a = fragmentActivity;
        this.b = aVar;
        this.f65534c = bVar;
        this.f65535d = sharedPreferences;
        this.f65536e = aVar2;
        this.f65537f = dVar;
        this.f65538g = iFeatureFlags;
        this.f65539h = new JSONArray();
        final int i2 = 0;
        this.f65540i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                Object failure2;
                Object failure3;
                Long lS0;
                int i3 = i2;
                e eVar = this.b;
                switch (i3) {
                    case 0:
                        return new HyperServices(eVar.f65533a);
                    case 1:
                        Context applicationContext = eVar.f65533a.getApplicationContext();
                        applicationContext.getClass();
                        return com.facebook.appevents.cloudbridge.c.u(applicationContext);
                    case 2:
                        try {
                            k kVar = Result.b;
                            failure2 = Boolean.valueOf(j.O(eVar.f65538g.getValue("juspay_re_init_fix_enabled"), false));
                            break;
                        } catch (Throwable th) {
                            k kVar2 = Result.b;
                            failure2 = new Result.Failure(th);
                        }
                        Object obj = Boolean.FALSE;
                        if (failure2 instanceof Result.Failure) {
                            failure2 = obj;
                        }
                        return (Boolean) failure2;
                    case 3:
                        try {
                            k kVar3 = Result.b;
                            String value = eVar.f65538g.getValue("juspay_re_init_process_log_ttl");
                            failure3 = Long.valueOf((value == null || (lS0 = StringsKt.s0(10, value)) == null) ? Long.parseLong("600000") : lS0.longValue());
                            break;
                        } catch (Throwable th2) {
                            k kVar4 = Result.b;
                            failure3 = new Result.Failure(th2);
                        }
                        Object objValueOf = Long.valueOf(Long.parseLong("600000"));
                        if (failure3 instanceof Result.Failure) {
                            failure3 = objValueOf;
                        }
                        return Long.valueOf(((Number) failure3).longValue());
                    default:
                        try {
                            k kVar5 = Result.b;
                            failure = Boolean.valueOf(j.O(eVar.f65538g.getValue("juspay_sdk_extra_logs"), false));
                            break;
                        } catch (Throwable th3) {
                            k kVar6 = Result.b;
                            failure = new Result.Failure(th3);
                        }
                        Object obj2 = Boolean.FALSE;
                        if (failure instanceof Result.Failure) {
                            failure = obj2;
                        }
                        return (Boolean) failure;
                }
            }
        });
        final int i3 = 1;
        this.f65541j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                Object failure2;
                Object failure3;
                Long lS0;
                int i4 = i3;
                e eVar = this.b;
                switch (i4) {
                    case 0:
                        return new HyperServices(eVar.f65533a);
                    case 1:
                        Context applicationContext = eVar.f65533a.getApplicationContext();
                        applicationContext.getClass();
                        return com.facebook.appevents.cloudbridge.c.u(applicationContext);
                    case 2:
                        try {
                            k kVar = Result.b;
                            failure2 = Boolean.valueOf(j.O(eVar.f65538g.getValue("juspay_re_init_fix_enabled"), false));
                            break;
                        } catch (Throwable th) {
                            k kVar2 = Result.b;
                            failure2 = new Result.Failure(th);
                        }
                        Object obj = Boolean.FALSE;
                        if (failure2 instanceof Result.Failure) {
                            failure2 = obj;
                        }
                        return (Boolean) failure2;
                    case 3:
                        try {
                            k kVar3 = Result.b;
                            String value = eVar.f65538g.getValue("juspay_re_init_process_log_ttl");
                            failure3 = Long.valueOf((value == null || (lS0 = StringsKt.s0(10, value)) == null) ? Long.parseLong("600000") : lS0.longValue());
                            break;
                        } catch (Throwable th2) {
                            k kVar4 = Result.b;
                            failure3 = new Result.Failure(th2);
                        }
                        Object objValueOf = Long.valueOf(Long.parseLong("600000"));
                        if (failure3 instanceof Result.Failure) {
                            failure3 = objValueOf;
                        }
                        return Long.valueOf(((Number) failure3).longValue());
                    default:
                        try {
                            k kVar5 = Result.b;
                            failure = Boolean.valueOf(j.O(eVar.f65538g.getValue("juspay_sdk_extra_logs"), false));
                            break;
                        } catch (Throwable th3) {
                            k kVar6 = Result.b;
                            failure = new Result.Failure(th3);
                        }
                        Object obj2 = Boolean.FALSE;
                        if (failure instanceof Result.Failure) {
                            failure = obj2;
                        }
                        return (Boolean) failure;
                }
            }
        });
        this.f65542k = "";
        this.f65543l = "";
        this.f65544m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
        this.r = "";
        this.w = "";
        final int i4 = 2;
        this.y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                Object failure2;
                Object failure3;
                Long lS0;
                int i5 = i4;
                e eVar = this.b;
                switch (i5) {
                    case 0:
                        return new HyperServices(eVar.f65533a);
                    case 1:
                        Context applicationContext = eVar.f65533a.getApplicationContext();
                        applicationContext.getClass();
                        return com.facebook.appevents.cloudbridge.c.u(applicationContext);
                    case 2:
                        try {
                            k kVar = Result.b;
                            failure2 = Boolean.valueOf(j.O(eVar.f65538g.getValue("juspay_re_init_fix_enabled"), false));
                            break;
                        } catch (Throwable th) {
                            k kVar2 = Result.b;
                            failure2 = new Result.Failure(th);
                        }
                        Object obj = Boolean.FALSE;
                        if (failure2 instanceof Result.Failure) {
                            failure2 = obj;
                        }
                        return (Boolean) failure2;
                    case 3:
                        try {
                            k kVar3 = Result.b;
                            String value = eVar.f65538g.getValue("juspay_re_init_process_log_ttl");
                            failure3 = Long.valueOf((value == null || (lS0 = StringsKt.s0(10, value)) == null) ? Long.parseLong("600000") : lS0.longValue());
                            break;
                        } catch (Throwable th2) {
                            k kVar4 = Result.b;
                            failure3 = new Result.Failure(th2);
                        }
                        Object objValueOf = Long.valueOf(Long.parseLong("600000"));
                        if (failure3 instanceof Result.Failure) {
                            failure3 = objValueOf;
                        }
                        return Long.valueOf(((Number) failure3).longValue());
                    default:
                        try {
                            k kVar5 = Result.b;
                            failure = Boolean.valueOf(j.O(eVar.f65538g.getValue("juspay_sdk_extra_logs"), false));
                            break;
                        } catch (Throwable th3) {
                            k kVar6 = Result.b;
                            failure = new Result.Failure(th3);
                        }
                        Object obj2 = Boolean.FALSE;
                        if (failure instanceof Result.Failure) {
                            failure = obj2;
                        }
                        return (Boolean) failure;
                }
            }
        });
        final int i5 = 3;
        this.z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                Object failure2;
                Object failure3;
                Long lS0;
                int i6 = i5;
                e eVar = this.b;
                switch (i6) {
                    case 0:
                        return new HyperServices(eVar.f65533a);
                    case 1:
                        Context applicationContext = eVar.f65533a.getApplicationContext();
                        applicationContext.getClass();
                        return com.facebook.appevents.cloudbridge.c.u(applicationContext);
                    case 2:
                        try {
                            k kVar = Result.b;
                            failure2 = Boolean.valueOf(j.O(eVar.f65538g.getValue("juspay_re_init_fix_enabled"), false));
                            break;
                        } catch (Throwable th) {
                            k kVar2 = Result.b;
                            failure2 = new Result.Failure(th);
                        }
                        Object obj = Boolean.FALSE;
                        if (failure2 instanceof Result.Failure) {
                            failure2 = obj;
                        }
                        return (Boolean) failure2;
                    case 3:
                        try {
                            k kVar3 = Result.b;
                            String value = eVar.f65538g.getValue("juspay_re_init_process_log_ttl");
                            failure3 = Long.valueOf((value == null || (lS0 = StringsKt.s0(10, value)) == null) ? Long.parseLong("600000") : lS0.longValue());
                            break;
                        } catch (Throwable th2) {
                            k kVar4 = Result.b;
                            failure3 = new Result.Failure(th2);
                        }
                        Object objValueOf = Long.valueOf(Long.parseLong("600000"));
                        if (failure3 instanceof Result.Failure) {
                            failure3 = objValueOf;
                        }
                        return Long.valueOf(((Number) failure3).longValue());
                    default:
                        try {
                            k kVar5 = Result.b;
                            failure = Boolean.valueOf(j.O(eVar.f65538g.getValue("juspay_sdk_extra_logs"), false));
                            break;
                        } catch (Throwable th3) {
                            k kVar6 = Result.b;
                            failure = new Result.Failure(th3);
                        }
                        Object obj2 = Boolean.FALSE;
                        if (failure instanceof Result.Failure) {
                            failure = obj2;
                        }
                        return (Boolean) failure;
                }
            }
        });
        final int i6 = 4;
        this.A = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                Object failure2;
                Object failure3;
                Long lS0;
                int i7 = i6;
                e eVar = this.b;
                switch (i7) {
                    case 0:
                        return new HyperServices(eVar.f65533a);
                    case 1:
                        Context applicationContext = eVar.f65533a.getApplicationContext();
                        applicationContext.getClass();
                        return com.facebook.appevents.cloudbridge.c.u(applicationContext);
                    case 2:
                        try {
                            k kVar = Result.b;
                            failure2 = Boolean.valueOf(j.O(eVar.f65538g.getValue("juspay_re_init_fix_enabled"), false));
                            break;
                        } catch (Throwable th) {
                            k kVar2 = Result.b;
                            failure2 = new Result.Failure(th);
                        }
                        Object obj = Boolean.FALSE;
                        if (failure2 instanceof Result.Failure) {
                            failure2 = obj;
                        }
                        return (Boolean) failure2;
                    case 3:
                        try {
                            k kVar3 = Result.b;
                            String value = eVar.f65538g.getValue("juspay_re_init_process_log_ttl");
                            failure3 = Long.valueOf((value == null || (lS0 = StringsKt.s0(10, value)) == null) ? Long.parseLong("600000") : lS0.longValue());
                            break;
                        } catch (Throwable th2) {
                            k kVar4 = Result.b;
                            failure3 = new Result.Failure(th2);
                        }
                        Object objValueOf = Long.valueOf(Long.parseLong("600000"));
                        if (failure3 instanceof Result.Failure) {
                            failure3 = objValueOf;
                        }
                        return Long.valueOf(((Number) failure3).longValue());
                    default:
                        try {
                            k kVar5 = Result.b;
                            failure = Boolean.valueOf(j.O(eVar.f65538g.getValue("juspay_sdk_extra_logs"), false));
                            break;
                        } catch (Throwable th3) {
                            k kVar6 = Result.b;
                            failure = new Result.Failure(th3);
                        }
                        Object obj2 = Boolean.FALSE;
                        if (failure instanceof Result.Failure) {
                            failure = obj2;
                        }
                        return (Boolean) failure;
                }
            }
        });
        this.D = new LinkedHashMap();
        this.E = new io.reactivex.processors.a();
        this.F = new io.reactivex.processors.a();
        this.G = new io.reactivex.processors.c();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = new LinkedHashMap();
        this.L = new ConcurrentHashMap();
        try {
            jSONArray = new JSONArray(sharedPreferences.getString("android_juspay_allowed_keys", "[\"action\",\"status\",\"errorCode\",\"event\",\"error\",\"clientId\",\"merchantId\",\"authType\",\"endUrls\",\"requestId\",\"isEligible\",\"isEmi\",\"emiTenure\",\"emiType\"]"));
        } catch (Exception unused) {
            jSONArray = new JSONArray();
        }
        this.f65539h = jSONArray;
    }

    public static final void a(e eVar, JSONObject jSONObject, Map map) throws JSONException {
        d dVar;
        JSONArray jSONArray = eVar.f65539h;
        ConcurrentHashMap concurrentHashMap = eVar.L;
        JSONObject jSONObjectO = in.swiggy.android.widget.instamart.item.kit.marker.c.o(jSONObject, jSONArray, "lynx", PaymentUtils$LogType.RESPONSE);
        String strD = d(jSONObject);
        if (strD == null || StringsKt.T(strD)) {
            dVar = null;
        } else {
            eVar.v();
            dVar = (d) concurrentHashMap.get(strD);
        }
        c(jSONObjectO, map);
        if (jSONObject.optBoolean("error")) {
            c(jSONObjectO, p0.g(new Pair("error", Boolean.TRUE), new Pair(CLConstants.FIELD_ERROR_CODE, jSONObject.optString(CLConstants.FIELD_ERROR_CODE)), new Pair("requestId", jSONObject.optString("requestId")), new Pair(LoggingConstants.THREE_DS_EVENT, jSONObject.optString(LoggingConstants.THREE_DS_EVENT))));
        }
        HashMap mapE = p0.e(new Pair("juspay_sdk_response", JSONObjectInstrumentation.toString(jSONObjectO)));
        if (dVar != null) {
            mapE.put("isReInitProcessCall", Boolean.valueOf(dVar.f65530a));
        }
        if (dVar != null) {
            AtomicBoolean atomicBoolean = dVar.f65532d;
            atomicBoolean.set(true);
            if (strD != null && dVar.f65531c.get() && atomicBoolean.get()) {
                concurrentHashMap.remove(strD, dVar);
            }
        }
        eVar.f65534c.a("juspay_sdk_request_response_event_v2", mapE);
    }

    public static final void b(e eVar, JSONObject jSONObject) {
        if (((Boolean) eVar.A.getF87262a()).booleanValue() && jSONObject.optBoolean("error")) {
            String strOptString = jSONObject.optString(CLConstants.FIELD_ERROR_CODE);
            String strOptString2 = jSONObject.optString("errorMessage");
            String strOptString3 = jSONObject.optString(LoggingConstants.THREE_DS_EVENT);
            StringBuilder sbW = w.w("Juspay SDK level error code=", strOptString, " message=", strOptString2, " event=");
            sbW.append(strOptString3);
            in.swiggy.android.commons.utils.w.h("JuspaySdkWrapper", sbW.toString());
            if (StringsKt.T(strOptString2)) {
                strOptString2 = "no error message";
            }
            Pair pair = new Pair("juspay_sdk_error", strOptString2);
            Pair pair2 = new Pair("order_id", eVar.n);
            if (strOptString.length() == 0) {
                strOptString = "empty error code";
            }
            eVar.s("juspay_sdk_error_event", p0.i(pair, pair2, new Pair("juspay_sdk_error_code", strOptString)));
        }
    }

    public static void c(JSONObject jSONObject, Map map) {
        try {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.putOpt((String) entry.getKey(), entry.getValue());
            }
        } catch (Exception unused) {
            in.swiggy.android.commons.utils.w.h("JuspaySdkWrapper", "Error while adding parameters");
        }
    }

    public static String d(JSONObject jSONObject) {
        String strOptString;
        String strOptString2 = jSONObject.optString("requestId");
        strOptString2.getClass();
        if (StringsKt.T(strOptString2)) {
            strOptString2 = null;
        }
        if (strOptString2 != null) {
            return strOptString2;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("requestId")) == null || StringsKt.T(strOptString)) {
            return null;
        }
        return strOptString;
    }

    public static z h(JSONObject jSONObject) {
        try {
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            return m.j(aVar.e(string));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.g(e2.toString());
            return null;
        }
    }

    public final void A() {
        this.C = null;
        this.L.clear();
        if (r()) {
            this.B = false;
            try {
                f().terminate();
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("JuspaySdkWrapper", e2);
            }
        }
    }

    public final void e() {
        try {
            g.Companion companion = g.INSTANCE;
            String str = this.p;
            String strT = ((f) this.b).t();
            strT.getClass();
            companion.getClass();
            g gVarA = g.Companion.a(str, strT);
            gVarA.getPayload().a(this.w);
            String str2 = this.x;
            if (str2 == null || p.f(str2) == null) {
                return;
            }
            gVarA.getPayload().b(String.valueOf(this.x));
            JSONObject jSONObject = new JSONObject(kotlin.jvm.internal.m.t().c(gVarA));
            u(jSONObject);
            t(jSONObject, null);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("JuspaySdkWrapper", e2);
        }
    }

    public final HyperServices f() {
        return (HyperServices) this.f65540i.getF87262a();
    }

    public final String g(String str) {
        String str2;
        in.swiggy.android.swiggylynx.model.b bVar = this.s;
        if (str.equals(bVar != null ? bVar.b : null)) {
            in.swiggy.android.swiggylynx.model.b bVar2 = this.s;
            str2 = bVar2 != null ? bVar2.f64908a : null;
            return str2 == null ? "" : str2;
        }
        in.swiggy.android.swiggylynx.model.b bVar3 = this.u;
        if (str.equals(bVar3 != null ? bVar3.b : null)) {
            in.swiggy.android.swiggylynx.model.b bVar4 = this.u;
            str2 = bVar4 != null ? bVar4.f64908a : null;
            return str2 == null ? "" : str2;
        }
        in.swiggy.android.swiggylynx.model.b bVar5 = this.t;
        if (str.equals(bVar5 != null ? bVar5.b : null)) {
            in.swiggy.android.swiggylynx.model.b bVar6 = this.t;
            str2 = bVar6 != null ? bVar6.f64908a : null;
            return str2 == null ? "" : str2;
        }
        if (str.equals(null)) {
            return "";
        }
        in.swiggy.android.swiggylynx.model.b bVar7 = this.v;
        if (!str.equals(bVar7 != null ? bVar7.b : null)) {
            return "";
        }
        in.swiggy.android.swiggylynx.model.b bVar8 = this.v;
        str2 = bVar8 != null ? bVar8.f64908a : null;
        return str2 == null ? "" : str2;
    }

    public final void i(JSONObject jSONObject) {
        Object objB;
        JuspayBaseResponse.Payload<JuspayWalletDelinkResponse.Payload> payload;
        JuspayBaseResponse.Payload<JuspayWalletDelinkResponse.Payload> payload2;
        JuspayBaseResponse.Payload<JuspayWalletDelinkResponse.Payload> payload3;
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        String errorCode = null;
        try {
            in.swiggy.android.commons.utils.gson.c cVarU = kotlin.jvm.internal.m.u();
            cVarU.getClass();
            objB = cVarU.b(string, new JuspaySdkWrapper$handleDeLink$$inlined$toClass$1().getType());
        } catch (Throwable th) {
            in.swiggy.android.commons.utils.w.l("Extension", th);
            objB = null;
        }
        JuspayWalletDelinkResponse juspayWalletDelinkResponse = (JuspayWalletDelinkResponse) objB;
        boolean zC = j.C((juspayWalletDelinkResponse == null || (payload3 = juspayWalletDelinkResponse.getPayload()) == null) ? null : payload3.getError());
        io.reactivex.processors.a aVar = this.F;
        if (zC) {
            aVar.onNext(Boolean.TRUE);
        } else {
            String errorMessage = (juspayWalletDelinkResponse == null || (payload2 = juspayWalletDelinkResponse.getPayload()) == null) ? null : payload2.getErrorMessage();
            if (juspayWalletDelinkResponse != null && (payload = juspayWalletDelinkResponse.getPayload()) != null) {
                errorCode = payload.getErrorCode();
            }
            aVar.onError(new Exception(w.n("delink error occurred: message ->", errorMessage, " code ->", errorCode)));
        }
        in.swiggy.android.commons.utils.w.e("JuspaySdkWrapper", JSONObjectInstrumentation.toString(jSONObject));
    }

    public final void j(JSONObject jSONObject) {
        Object objB;
        JuspayEligibilityResponsePayload juspayEligibilityResponsePayload;
        JuspayEligibilityResponsePayload juspayEligibilityResponsePayload2;
        JuspayEligibilityResponse.Payload payload;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("requestId") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        String str = strOptString;
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        try {
            in.swiggy.android.commons.utils.gson.c cVarU = kotlin.jvm.internal.m.u();
            cVarU.getClass();
            objB = cVarU.b(string, new JuspaySdkWrapper$handleEligibilityResponse$$inlined$toClass$1().getType());
        } catch (Throwable th) {
            in.swiggy.android.commons.utils.w.l("Extension", th);
            objB = null;
        }
        JuspayEligibilityResponse juspayEligibilityResponse = (JuspayEligibilityResponse) objB;
        JuspayBaseResponse.Payload<JuspayEligibilityResponse.Payload> payload2 = juspayEligibilityResponse != null ? juspayEligibilityResponse.getPayload() : null;
        List<JuspayEligibilityResponse.Payload.AppsData> appsData = (payload2 == null || (payload = (JuspayEligibilityResponse.Payload) payload2.getData()) == null) ? null : payload.getAppsData();
        String strG = g(str);
        if (!j.C(payload2 != null ? payload2.getError() : null)) {
            w(strG);
            return;
        }
        if (appsData != null) {
            if (appsData.isEmpty()) {
                juspayEligibilityResponsePayload2 = null;
                break;
            }
            Iterator<JuspayEligibilityResponse.Payload.AppsData> it = appsData.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    juspayEligibilityResponsePayload2 = null;
                    break;
                }
                List<JuspayEligibilityResponse.Payload.AppsData.PaymentMethods> paymentMethodsEligibility = it.next().getPaymentMethodsEligibility();
                List<JuspayEligibilityResponse.Payload.AppsData.PaymentMethods> list = paymentMethodsEligibility;
                if (list != null && !list.isEmpty()) {
                    for (JuspayEligibilityResponse.Payload.AppsData.PaymentMethods paymentMethods : paymentMethodsEligibility) {
                        if (Intrinsics.e(paymentMethods.getPaymentMethod(), "CRED")) {
                            boolean isEligible = paymentMethods.getIsEligible();
                            JuspayEligibilityResponse.Payload.AppsData.PaymentMethods.Layoutdata layout = paymentMethods.getLayout();
                            juspayEligibilityResponsePayload2 = new JuspayEligibilityResponsePayload(isEligible, layout != null ? layout.getSubText() : null, paymentMethods.getFlowType());
                            break loop0;
                        }
                    }
                }
            }
            juspayEligibilityResponsePayload = juspayEligibilityResponsePayload2;
        } else {
            juspayEligibilityResponsePayload = null;
        }
        in.swiggy.android.swiggylynx.model.b bVar = this.s;
        if (!Intrinsics.e(bVar != null ? bVar.f64908a : null, strG) || juspayEligibilityResponsePayload == null) {
            w(strG);
            return;
        }
        this.f65535d.edit().putString("juspay_eligibility_cached", kotlin.jvm.internal.m.t().c(juspayEligibilityResponsePayload)).apply();
        HashMap map = this.I;
        a aVar = (a) map.get(strG);
        if (aVar != null) {
            aVar.b(strG, 0, null, juspayEligibilityResponsePayload, JuspayEligibilityResponsePayload.INSTANCE.serializer());
        }
        map.remove(strG);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00e0  */
    public final void k(JSONObject jSONObject) {
        Object objB;
        String errorMessage;
        Object next;
        JuspayListWalletResponse.Payload payload;
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        try {
            in.swiggy.android.commons.utils.gson.c cVarU = kotlin.jvm.internal.m.u();
            cVarU.getClass();
            objB = cVarU.b(string, new JuspaySdkWrapper$handleFetchWalletResponse$$inlined$toClass$1().getType());
        } catch (Throwable th) {
            in.swiggy.android.commons.utils.w.l("Extension", th);
            objB = null;
        }
        JuspayListWalletResponse juspayListWalletResponse = (JuspayListWalletResponse) objB;
        in.swiggy.android.commons.utils.w.e("JuspaySdkWrapper", String.valueOf(juspayListWalletResponse != null ? kotlin.jvm.internal.m.t().c(juspayListWalletResponse) : null));
        JuspayBaseResponse.Payload<JuspayListWalletResponse.Payload> payload2 = juspayListWalletResponse != null ? juspayListWalletResponse.getPayload() : null;
        List<JuspayListWalletResponse.Payload.Data> walletsList = (payload2 == null || (payload = (JuspayListWalletResponse.Payload) payload2.getData()) == null) ? null : payload.getWalletsList();
        String str = "no error message";
        if (!j.C(payload2 != null ? payload2.getError() : null)) {
            if (payload2 != null && (errorMessage = payload2.getErrorMessage()) != null) {
                String str2 = StringsKt.T(errorMessage) ? null : errorMessage;
                if (str2 != null) {
                    str = str2;
                }
            }
            s("juspay_sdk_error_event", p0.i(new Pair("juspay_sdk_error", str)));
            x(str);
            return;
        }
        if (walletsList != null) {
            for (JuspayListWalletResponse.Payload.Data data : walletsList) {
                try {
                    Iterator it = walletsList.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.e(((JuspayListWalletResponse.Payload.Data) next).getWalletName(), "PAYPAL"));
                    JuspayListWalletResponse.Payload.Data data2 = (JuspayListWalletResponse.Payload.Data) next;
                    String token = data2 != null ? data2.getToken() : null;
                    if (token != null && com.google.android.play.core.appupdate.b.v0(token)) {
                        this.D.put("PAYPAL", token);
                    }
                    a aVar = this.H;
                    if (aVar != null) {
                        com.swiggy.lynx.webinterface.f.b(aVar, this.f65542k, null, new JuspayMakePaymentResponsePayload("SUCCESS", this.n), JuspayMakePaymentResponsePayload.INSTANCE.serializer(), 2);
                    }
                } catch (Exception e2) {
                    String message = e2.getMessage();
                    if (message == null) {
                        message = "no error message";
                    } else {
                        if (StringsKt.T(message)) {
                            message = null;
                        }
                        if (message == null) {
                            message = "no error message";
                        }
                    }
                    x(message);
                }
            }
        }
        if (walletsList == null) {
            walletsList = EmptyList.f87280a;
        }
        this.E.onNext(walletsList);
    }

    public final void l(JSONObject jSONObject) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("error")) == null) {
            return;
        }
        if (strOptString.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject(PaymentConstants.PAYLOAD) : null;
            if (jSONObjectOptJSONObject3 != null) {
                RequestBody.Companion companion = RequestBody.INSTANCE;
                String string = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject3);
                string.getClass();
                ((in.swiggy.android.feature.inAppUpi.e) this.f65536e).f(new in.swiggy.android.tejas.feature.inappupi.a(companion.create(string, MediaType.INSTANCE.parse("application/json; charset=utf-8")), jSONObjectOptJSONObject3));
            }
        }
        this.G.onNext(this.r);
        this.r = "";
    }

    public final void m(JSONObject jSONObject) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
        String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("requestId") : null;
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        String strG = g(strOptString2);
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
        HashMap map = this.I;
        if (jSONObjectOptJSONObject3 != null && (strOptString = jSONObjectOptJSONObject3.optString("error")) != null) {
            if (strOptString.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                e();
                a aVar = (a) map.get(strG);
                if (aVar != null) {
                    com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                    aVar.b(strG, 0, null, aVar2, aVar2.serializer());
                }
            } else {
                JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                String strOptString3 = (jSONObjectOptJSONObject4 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject(PaymentConstants.PAYLOAD)) == null) ? null : jSONObjectOptJSONObject.optString("status");
                if (strOptString3 == null) {
                    strOptString3 = "";
                }
                Locale locale = Locale.getDefault();
                locale.getClass();
                String lowerCase = strOptString3.toLowerCase(locale);
                lowerCase.getClass();
                if (lowerCase.equals("backpress")) {
                    a aVar3 = (a) map.get(strG);
                    if (aVar3 != null) {
                        com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
                        aVar3.b(strG, 0, null, aVar4, aVar4.serializer());
                    }
                } else {
                    JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                    String strOptString4 = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optString("errorMessage") : null;
                    String str = strOptString4 == null ? "" : strOptString4;
                    a aVar5 = (a) map.get(strG);
                    if (aVar5 != null) {
                        com.swiggy.lynx.model.response.a aVar6 = com.swiggy.lynx.model.response.a.INSTANCE;
                        aVar5.a(strG, 1, str, aVar6, aVar6.serializer());
                    }
                }
            }
        }
        map.remove(strG);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    public final void n(JSONObject jSONObject) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        JuspaySelectedAccountResponsePayload juspaySelectedAccountResponsePayload;
        a aVar;
        Unit unit;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
        String strOptString2 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("requestId") : null;
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        String strG = g(strOptString2);
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
        HashMap map = this.I;
        if (jSONObjectOptJSONObject5 != null && (strOptString = jSONObjectOptJSONObject5.optString("error")) != null) {
            if (strOptString.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                JSONObject jSONObjectOptJSONObject7 = (jSONObjectOptJSONObject6 == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject6.optJSONObject(PaymentConstants.PAYLOAD)) == null) ? null : jSONObjectOptJSONObject3.optJSONObject("sessionTokenResponse");
                if (jSONObjectOptJSONObject7 != null) {
                    RequestBody.Companion companion = RequestBody.INSTANCE;
                    String string = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject7);
                    string.getClass();
                    ((in.swiggy.android.feature.inAppUpi.e) this.f65536e).f(new in.swiggy.android.tejas.feature.inappupi.a(companion.create(string, MediaType.INSTANCE.parse("application/json; charset=utf-8")), jSONObjectOptJSONObject7));
                }
                JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                JSONObject jSONObjectOptJSONObject9 = (jSONObjectOptJSONObject8 == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject8.optJSONObject(PaymentConstants.PAYLOAD)) == null) ? null : jSONObjectOptJSONObject2.optJSONObject("selectedAccount");
                if (jSONObjectOptJSONObject9 != null) {
                    JuspaySelectedAccountResponsePayload juspaySelectedAccountResponsePayload2 = new JuspaySelectedAccountResponsePayload(2, h(jSONObjectOptJSONObject9));
                    a aVar2 = (a) map.get(strG);
                    if (aVar2 != null) {
                        aVar2.b(strG, 0, null, juspaySelectedAccountResponsePayload2, JuspaySelectedAccountResponsePayload.INSTANCE.serializer());
                        unit = Unit.f87273a;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        juspaySelectedAccountResponsePayload = new JuspaySelectedAccountResponsePayload(3, null);
                        aVar = (a) map.get(strG);
                        if (aVar != null) {
                            aVar.b(strG, 0, null, juspaySelectedAccountResponsePayload, JuspaySelectedAccountResponsePayload.INSTANCE.serializer());
                        }
                    }
                } else {
                    juspaySelectedAccountResponsePayload = new JuspaySelectedAccountResponsePayload(3, null);
                    aVar = (a) map.get(strG);
                    if (aVar != null) {
                        aVar.b(strG, 0, null, juspaySelectedAccountResponsePayload, JuspaySelectedAccountResponsePayload.INSTANCE.serializer());
                    }
                }
            } else {
                JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                String strOptString3 = (jSONObjectOptJSONObject10 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject10.optJSONObject(PaymentConstants.PAYLOAD)) == null) ? null : jSONObjectOptJSONObject.optString("status");
                if (strOptString3 == null) {
                    strOptString3 = "";
                }
                Locale locale = Locale.getDefault();
                locale.getClass();
                String lowerCase = strOptString3.toLowerCase(locale);
                lowerCase.getClass();
                if (lowerCase.equals("backpress")) {
                    a aVar3 = (a) map.get(strG);
                    if (aVar3 != null) {
                        com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
                        aVar3.b(strG, 0, null, aVar4, aVar4.serializer());
                    }
                } else {
                    JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                    String strOptString4 = jSONObjectOptJSONObject11 != null ? jSONObjectOptJSONObject11.optString("errorMessage") : null;
                    String str = strOptString4 == null ? "" : strOptString4;
                    a aVar5 = (a) map.get(strG);
                    if (aVar5 != null) {
                        com.swiggy.lynx.model.response.a aVar6 = com.swiggy.lynx.model.response.a.INSTANCE;
                        aVar5.a(strG, 1, str, aVar6, aVar6.serializer());
                    }
                }
            }
        }
        map.remove(strG);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e3  */
    public final void o(JSONObject jSONObject) {
        String strOptString;
        String strOptString2;
        JSONObject jSONObjectOptJSONObject;
        JuspaySelectedAccountResponsePayload juspaySelectedAccountResponsePayload;
        a aVar;
        Unit unit;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        String str;
        Object objB;
        in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.response.a aVar2;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5;
        JSONObject jSONObjectOptJSONObject6;
        JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
        String strOptString3 = jSONObjectOptJSONObject7 != null ? jSONObjectOptJSONObject7.optString("requestId") : null;
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
        String strOptString4 = (jSONObjectOptJSONObject8 == null || (jSONObjectOptJSONObject6 = jSONObjectOptJSONObject8.optJSONObject(PaymentConstants.PAYLOAD)) == null) ? null : jSONObjectOptJSONObject6.optString("orderId");
        if (strOptString4 == null) {
            strOptString4 = "";
        }
        String strG = g(strOptString3);
        JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
        HashMap map = this.I;
        if (jSONObjectOptJSONObject9 != null && (strOptString = jSONObjectOptJSONObject9.optString("error")) != null) {
            if (StringsKt.T(strOptString4) || strOptString4.equals("null")) {
                if (strOptString.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                    JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                    JSONObject jSONObjectOptJSONObject11 = (jSONObjectOptJSONObject10 == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject10.optJSONObject(PaymentConstants.PAYLOAD)) == null) ? null : jSONObjectOptJSONObject3.optJSONObject("sessionTokenResponse");
                    if (jSONObjectOptJSONObject11 != null) {
                        RequestBody.Companion companion = RequestBody.INSTANCE;
                        String string = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject11);
                        string.getClass();
                        ((in.swiggy.android.feature.inAppUpi.e) this.f65536e).f(new in.swiggy.android.tejas.feature.inappupi.a(companion.create(string, MediaType.INSTANCE.parse("application/json; charset=utf-8")), jSONObjectOptJSONObject11));
                    }
                    JSONObject jSONObjectOptJSONObject12 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                    JSONObject jSONObjectOptJSONObject13 = (jSONObjectOptJSONObject12 == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject12.optJSONObject(PaymentConstants.PAYLOAD)) == null) ? null : jSONObjectOptJSONObject2.optJSONObject("selectedAccount");
                    if (jSONObjectOptJSONObject13 != null) {
                        JuspaySelectedAccountResponsePayload juspaySelectedAccountResponsePayload2 = new JuspaySelectedAccountResponsePayload(2, h(jSONObjectOptJSONObject13));
                        a aVar3 = (a) map.get(strG);
                        if (aVar3 != null) {
                            aVar3.b(strG, 0, null, juspaySelectedAccountResponsePayload2, JuspaySelectedAccountResponsePayload.INSTANCE.serializer());
                            unit = Unit.f87273a;
                        } else {
                            unit = null;
                        }
                        if (unit == null) {
                            juspaySelectedAccountResponsePayload = new JuspaySelectedAccountResponsePayload(3, null);
                            juspaySelectedAccountResponsePayload.b = Boolean.TRUE;
                            aVar = (a) map.get(strG);
                            if (aVar != null) {
                                aVar.b(strG, 0, null, juspaySelectedAccountResponsePayload, JuspaySelectedAccountResponsePayload.INSTANCE.serializer());
                            }
                        }
                    } else {
                        juspaySelectedAccountResponsePayload = new JuspaySelectedAccountResponsePayload(3, null);
                        juspaySelectedAccountResponsePayload.b = Boolean.TRUE;
                        aVar = (a) map.get(strG);
                        if (aVar != null) {
                            aVar.b(strG, 0, null, juspaySelectedAccountResponsePayload, JuspaySelectedAccountResponsePayload.INSTANCE.serializer());
                        }
                    }
                } else {
                    JSONObject jSONObjectOptJSONObject14 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                    String strOptString5 = (jSONObjectOptJSONObject14 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject14.optJSONObject(PaymentConstants.PAYLOAD)) == null) ? null : jSONObjectOptJSONObject.optString("status");
                    if (strOptString5 == null) {
                        strOptString5 = "";
                    }
                    Locale locale = Locale.getDefault();
                    locale.getClass();
                    String lowerCase = strOptString5.toLowerCase(locale);
                    lowerCase.getClass();
                    if (lowerCase.equals("backpress")) {
                        a aVar4 = (a) map.get(strG);
                        if (aVar4 != null) {
                            com.swiggy.lynx.model.response.a aVar5 = com.swiggy.lynx.model.response.a.INSTANCE;
                            aVar4.b(strG, 0, null, aVar5, aVar5.serializer());
                        }
                    } else {
                        JSONObject jSONObjectOptJSONObject15 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                        strOptString2 = jSONObjectOptJSONObject15 != null ? jSONObjectOptJSONObject15.optString("errorMessage") : null;
                        String str2 = strOptString2 == null ? "" : strOptString2;
                        a aVar6 = (a) map.get(strG);
                        if (aVar6 != null) {
                            com.swiggy.lynx.model.response.a aVar7 = com.swiggy.lynx.model.response.a.INSTANCE;
                            aVar6.a(strG, 1, str2, aVar7, aVar7.serializer());
                        }
                    }
                }
            } else if (strOptString.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                String strOptString6 = (jSONObjectOptJSONObject16 == null || (jSONObjectOptJSONObject5 = jSONObjectOptJSONObject16.optJSONObject(PaymentConstants.PAYLOAD)) == null) ? null : jSONObjectOptJSONObject5.optString("status");
                str = strOptString6 != null ? strOptString6 : "";
                if (str.equals("SUCCESS")) {
                    JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                    JSONObject jSONObjectOptJSONObject18 = (jSONObjectOptJSONObject17 == null || (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject17.optJSONObject(PaymentConstants.PAYLOAD)) == null) ? null : jSONObjectOptJSONObject4.optJSONObject("selectedAccount");
                    boolean z = false;
                    if (jSONObjectOptJSONObject18 != null) {
                        String string2 = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject18);
                        string2.getClass();
                        try {
                            in.swiggy.android.commons.utils.gson.c cVarU = kotlin.jvm.internal.m.u();
                            cVarU.getClass();
                            objB = cVarU.b(string2, new JuspaySdkWrapper$handleProcessOnBoardingAndPay$lambda$0$0$$inlined$toClass$1().getType());
                        } catch (Throwable th) {
                            in.swiggy.android.commons.utils.w.l("Extension", th);
                            objB = null;
                        }
                        in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.response.b bVar = (in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.response.b) objB;
                        if (bVar != null && (aVar2 = bVar.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.LABEL_ACCOUNT java.lang.String()) != null && aVar2.getType() != null) {
                            String type = aVar2.getType();
                            strOptString2 = type != null ? o6.o(type) : null;
                            if (strOptString2 != null && StringsKt.K(strOptString2, "lite", false)) {
                                z = true;
                            }
                        }
                    }
                    if (!z) {
                        a aVar8 = (a) map.get(strG);
                        if (aVar8 != null) {
                            aVar8.b(strG, 0, null, new JuspayMakePaymentResponsePayload(str, strOptString4), JuspayMakePaymentResponsePayload.INSTANCE.serializer());
                        }
                    } else if (!z) {
                        androidx.work.impl.model.p.j();
                        return;
                    } else {
                        this.r = "source_pay_via_lite_success";
                        e();
                    }
                } else {
                    if (StringsKt.T(str)) {
                        str = "null status message";
                    }
                    y(strG, str);
                }
            } else {
                JSONObject jSONObjectOptJSONObject19 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                String strOptString7 = jSONObjectOptJSONObject19 != null ? jSONObjectOptJSONObject19.optString(CLConstants.FIELD_ERROR_CODE) : null;
                if (strOptString7 == null) {
                    strOptString7 = "";
                }
                if (strOptString7.equals("JP_012") || strOptString7.equals("JP_003")) {
                    this.r = "source_pay_stale_data_error";
                    e();
                } else {
                    JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                    strOptString2 = jSONObjectOptJSONObject20 != null ? jSONObjectOptJSONObject20.optString("errorMessage") : null;
                    str = strOptString2 != null ? strOptString2 : "";
                    if (StringsKt.T(str)) {
                        str = "no error message";
                    }
                    y(strG, str);
                }
            }
        }
        map.remove(strG);
    }

    public final void p(JSONObject jSONObject) {
        Object objB;
        String str;
        a aVar;
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        try {
            in.swiggy.android.commons.utils.gson.c cVarU = kotlin.jvm.internal.m.u();
            cVarU.getClass();
            objB = cVarU.b(string, new JuspaySdkWrapper$handleTransaction$$inlined$toClass$1().getType());
        } catch (Throwable th) {
            in.swiggy.android.commons.utils.w.l("Extension", th);
            objB = null;
        }
        JuspayTransactionResponse juspayTransactionResponse = (JuspayTransactionResponse) objB;
        JuspayBaseResponse.Payload<JuspayTransactionResponse.Payload> payload = juspayTransactionResponse != null ? juspayTransactionResponse.getPayload() : null;
        if (payload == null) {
            x("no transaction response");
            return;
        }
        if (!j.C(payload.getError())) {
            String errorMessage = payload.getErrorMessage();
            String str2 = "no error message";
            Pair pair = new Pair("juspay_sdk_error", errorMessage == null ? "no error message" : errorMessage);
            Pair pair2 = new Pair("order_id", this.n);
            String errorCode = payload.getErrorCode();
            if (errorCode == null) {
                errorCode = "empty error code";
            }
            s("juspay_sdk_error_event", p0.i(pair, pair2, new Pair("juspay_sdk_error_code", errorCode)));
            if (errorMessage != null) {
                str = StringsKt.T(errorMessage) ? null : errorMessage;
                if (str != null) {
                    str2 = str;
                }
            }
            x(str2);
            return;
        }
        JuspayTransactionResponse.Payload payload2 = (JuspayTransactionResponse.Payload) payload.getData();
        if (payload2 == null) {
            x("no transaction data");
            return;
        }
        List list = M;
        String str3 = "null status message";
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.K((String) it.next(), String.valueOf(payload2.getStatus()), false)) {
                    String status = payload2.getStatus();
                    if (status != null) {
                        str = StringsKt.T(status) ? null : status;
                        if (str != null) {
                            str3 = str;
                        }
                    }
                    s("juspay_sdk_transaction_error_event", p0.i(new Pair("juspay_transaction_error", str3), new Pair("order_id", this.n)));
                    x(str3);
                    return;
                }
            }
        }
        if (Intrinsics.e(payload2.getStatus(), CLConstants.OUTPUT_ERROR_MESSAGE)) {
            String status2 = payload2.getStatus();
            if (status2 != null) {
                str = StringsKt.T(status2) ? null : status2;
                if (str != null) {
                    str3 = str;
                }
            }
            s("juspay_sdk_transaction_error_event", p0.i(new Pair("juspay_transaction_error", str3), new Pair("order_id", this.n)));
            x(str3);
            return;
        }
        if (Intrinsics.e(payload2.getStatus(), "CHARGED")) {
            String status3 = payload2.getStatus();
            String orderId = payload2.getOrderId();
            if (status3 == null || orderId == null || (aVar = this.H) == null) {
                return;
            }
            com.swiggy.lynx.webinterface.f.b(aVar, this.f65542k, null, new JuspayMakePaymentResponsePayload(status3, orderId), JuspayMakePaymentResponsePayload.INSTANCE.serializer(), 2);
            return;
        }
        String status4 = payload2.getStatus();
        if (status4 != null) {
            str = StringsKt.T(status4) ? null : status4;
            if (str != null) {
                str3 = str;
            }
        }
        s("juspay_sdk_transaction_error_event", p0.i(new Pair("juspay_transaction_error", str3), new Pair("order_id", this.n)));
        x(str3);
    }

    public final void q(q qVar) {
        try {
            this.f65543l = qVar.get_requestId();
            this.n = qVar.getPayload().getOrderId();
            JSONObject jSONObject = new JSONObject(kotlin.jvm.internal.m.t().c(qVar));
            u(jSONObject);
            t(jSONObject, null);
            in.swiggy.android.commons.utils.w.e("JuspaySdkWrapper", JSONObjectInstrumentation.toString(jSONObject));
        } catch (Exception e2) {
            z(this.f65542k, e2);
        }
    }

    public final boolean r() {
        Object failure;
        try {
            k kVar = Result.b;
            failure = Boolean.valueOf(!((Boolean) this.y.getF87262a()).booleanValue() ? this.B : f().isInitialised());
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        return ((Boolean) failure).booleanValue();
    }

    public final void s(String str, LinkedHashMap linkedHashMap) {
        linkedHashMap.put("payment_platform", "web");
        this.f65534c.h(str, linkedHashMap);
        com.facebook.appevents.cloudbridge.c.f((SharedPreferences) this.f65541j.getF87262a(), "juspay_errors", str, linkedHashMap);
    }

    public final void t(JSONObject jSONObject, Boolean bool) {
        d dVar;
        JSONObject jSONObjectO = in.swiggy.android.widget.instamart.item.kit.marker.c.o(jSONObject, this.f65539h, "lynx", PaymentUtils$LogType.REQUEST);
        String strD = d(jSONObject);
        ConcurrentHashMap concurrentHashMap = this.L;
        if (strD == null || StringsKt.T(strD)) {
            dVar = null;
        } else {
            v();
            dVar = (d) concurrentHashMap.get(strD);
        }
        Pair pair = new Pair("juspay_sdk_request", JSONObjectInstrumentation.toString(jSONObjectO));
        Pair pair2 = new Pair("isSdkInitialised", Boolean.valueOf(f().isInitialised()));
        Boolean bool2 = (Boolean) this.y.getF87262a();
        bool2.booleanValue();
        HashMap mapE = p0.e(pair, pair2, new Pair("isJuspayReInitFixEnabled", bool2));
        if (bool != null) {
            mapE.put("isReInitCall", bool);
        }
        if (dVar != null) {
            mapE.put("isReInitProcessCall", Boolean.valueOf(dVar.f65530a));
        }
        if (dVar != null) {
            AtomicBoolean atomicBoolean = dVar.f65531c;
            atomicBoolean.set(true);
            if (strD != null && atomicBoolean.get() && dVar.f65532d.get()) {
                concurrentHashMap.remove(strD, dVar);
            }
        }
        this.f65534c.a("juspay_sdk_request_response_event_v2", mapE);
    }

    public final void u(JSONObject jSONObject) {
        String strD = d(jSONObject);
        JSONObject jSONObject2 = (r() || !((Boolean) this.y.getF87262a()).booleanValue()) ? null : this.C;
        int i2 = 1;
        boolean z = jSONObject2 != null;
        ConcurrentHashMap concurrentHashMap = this.L;
        if (strD != null && !StringsKt.T(strD)) {
            v();
            concurrentHashMap.put(strD, new d(System.currentTimeMillis(), z));
        }
        if (jSONObject2 != null) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("action") : null;
                if (strOptString == null) {
                    strOptString = "";
                }
                in.swiggy.android.commons.utils.w.h("JuspaySdkWrapper", "Juspay SDK not initialised before process(" + strOptString + "); re-initiating");
                JSONObject jSONObject3 = new JSONObject(JSONObjectInstrumentation.toString(jSONObject2));
                JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject(PaymentConstants.PAYLOAD);
                if (jSONObjectOptJSONObject2 != null) {
                    jSONObjectOptJSONObject2.remove("clientAuthToken");
                }
                f().initiate(this.f65533a, jSONObject3, new in.swiggy.android.payment.utility.juspay.a(this, i2));
                t(jSONObject3, Boolean.TRUE);
            } catch (Exception e2) {
                if (strD != null) {
                }
                throw e2;
            }
        }
        f().process(jSONObject);
    }

    public final void v() {
        long jCurrentTimeMillis = System.currentTimeMillis() - ((Number) this.z.getF87262a()).longValue();
        ConcurrentHashMap concurrentHashMap = this.L;
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            String str = (String) entry.getKey();
            d dVar = (d) entry.getValue();
            if (dVar.b < jCurrentTimeMillis) {
                concurrentHashMap.remove(str, dVar);
            }
        }
    }

    public final void w(String str) {
        String str2;
        if (com.google.android.play.core.appupdate.b.v0(str)) {
            JuspayEligibilityResponsePayload juspayEligibilityResponsePayload = new JuspayEligibilityResponsePayload(false, null, null);
            HashMap map = this.I;
            a aVar = (a) map.get(str);
            if (aVar != null) {
                str2 = str;
                aVar.b(str2, 0, null, juspayEligibilityResponsePayload, JuspayEligibilityResponsePayload.INSTANCE.serializer());
            } else {
                str2 = str;
            }
            map.remove(str2);
        }
    }

    public final void x(String str) {
        a aVar = this.H;
        if (aVar != null) {
            aVar.b(this.f65542k, 1002, str, new JuspayMakePaymentResponsePayload(APIConstants.FAILURE, this.n), JuspayMakePaymentResponsePayload.INSTANCE.serializer());
        }
    }

    public final void y(String str, String str2) {
        a aVar = (a) this.I.get(str);
        if (aVar != null) {
            aVar.b(str, 1002, str2, new JuspayMakePaymentResponsePayload(APIConstants.FAILURE, this.n), JuspayMakePaymentResponsePayload.INSTANCE.serializer());
        }
    }

    public final void z(String str, Exception exc) {
        in.swiggy.android.commons.utils.w.l("JuspaySdkWrapper", exc);
        a aVar = (a) this.I.remove(str);
        if (aVar == null) {
            aVar = this.H;
        }
        com.swiggy.lynx.webinterface.a aVar2 = aVar;
        if (aVar2 != null) {
            String message = exc.getMessage();
            String str2 = (message == null || StringsKt.T(message)) ? null : message;
            com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
            aVar2.a(str, 1, str2, aVar3, aVar3.serializer());
        }
    }
}
