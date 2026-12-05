package in.swiggy.android.feature.inAppUpi;

import android.content.SharedPreferences;
import androidx.concurrent.futures.q;
import coil.f;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.repositories.saveablecontexts.h;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.payment.IPaymentV2Api;
import in.swiggy.android.tejas.payment.model.juspay.response.JuspayInAppUPIGstResponse;
import in.swiggy.android.tejas.payment.model.juspaywallet.JuspayAuthTokenEntry;
import in.swiggy.android.tejas.payment.model.juspaywallet.JuspayAuthTokenV3Response;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.m;
import kotlin.l;
import kotlin.reflect.k;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;
import org.json.JSONObject;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public final class e implements in.swiggy.android.payment.utility.inappupi.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ k[] f49200j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f49201a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.inappupi.usecase.b f49202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f49203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f49204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IPaymentV2Api f49205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f49206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u1 f49207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u1 f49208i;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(e.class, "<v#0>");
        kotlin.jvm.internal.q.f87457a.getClass();
        f49200j = new k[]{mutablePropertyReference0Impl};
    }

    public e(dagger.a aVar, dagger.a aVar2, in.swiggy.android.tejas.feature.inappupi.usecase.b bVar, in.swiggy.android.tejas.feature.inappupi.usecase.a aVar3, in.swiggy.android.analytics.newrelic.b bVar2, in.swiggy.android.commons.utils.a aVar4, IPaymentV2Api iPaymentV2Api) {
        aVar.getClass();
        aVar2.getClass();
        bVar2.getClass();
        aVar4.getClass();
        this.f49201a = aVar;
        this.b = aVar2;
        this.f49202c = bVar;
        this.f49203d = bVar2;
        this.f49204e = aVar4;
        this.f49205f = iPaymentV2Api;
        w1 w1VarD = n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f49206g = n.a(g.c(w1VarD, kotlinx.coroutines.scheduling.d.f88225a));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, in.swiggy.android.payment.utility.a aVar, ContinuationImpl continuationImpl) {
        InAppUPIManager$clientAuthTokenV3Handling$1 inAppUPIManager$clientAuthTokenV3Handling$1;
        String str2;
        JuspayAuthTokenV3Response juspayAuthTokenV3Response;
        if (continuationImpl instanceof InAppUPIManager$clientAuthTokenV3Handling$1) {
            inAppUPIManager$clientAuthTokenV3Handling$1 = (InAppUPIManager$clientAuthTokenV3Handling$1) continuationImpl;
            int i2 = inAppUPIManager$clientAuthTokenV3Handling$1.f49183e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                inAppUPIManager$clientAuthTokenV3Handling$1.f49183e = i2 - Integer.MIN_VALUE;
            } else {
                inAppUPIManager$clientAuthTokenV3Handling$1 = new InAppUPIManager$clientAuthTokenV3Handling$1(this, continuationImpl);
            }
        } else {
            inAppUPIManager$clientAuthTokenV3Handling$1 = new InAppUPIManager$clientAuthTokenV3Handling$1(this, continuationImpl);
        }
        Object authTokenForJuspayV3Suspend = inAppUPIManager$clientAuthTokenV3Handling$1.f49181c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = inAppUPIManager$clientAuthTokenV3Handling$1.f49183e;
        try {
            if (i3 == 0) {
                l.b(authTokenForJuspayV3Suspend);
                int i4 = d.f49199a[((in.swiggy.android.dependencyconfig.d) this.f49204e).a().ordinal()];
                if (i4 != 1) {
                    str2 = i4 != 2 ? "CHECKOUT" : "CHECKOUT,DASH";
                } else {
                    str2 = "DASH";
                }
                IPaymentV2Api iPaymentV2Api = this.f49205f;
                inAppUPIManager$clientAuthTokenV3Handling$1.f49180a = str;
                inAppUPIManager$clientAuthTokenV3Handling$1.b = aVar;
                inAppUPIManager$clientAuthTokenV3Handling$1.f49183e = 1;
                authTokenForJuspayV3Suspend = iPaymentV2Api.getAuthTokenForJuspayV3Suspend(str2, inAppUPIManager$clientAuthTokenV3Handling$1);
                if (authTokenForJuspayV3Suspend == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar = inAppUPIManager$clientAuthTokenV3Handling$1.b;
                str = inAppUPIManager$clientAuthTokenV3Handling$1.f49180a;
                l.b(authTokenForJuspayV3Suspend);
            }
            in.swiggy.android.tejas.commons.api.models.a aVar2 = (in.swiggy.android.tejas.commons.api.models.a) ((Response) authTokenForJuspayV3Suspend).body();
            Map authTokens = (aVar2 == null || (juspayAuthTokenV3Response = (JuspayAuthTokenV3Response) aVar2.getData()) == null) ? null : juspayAuthTokenV3Response.getAuthTokens();
            if (authTokens == null) {
                aVar.a();
                return Unit.f87273a;
            }
            String upperCase = str.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            List list = (List) authTokens.get(upperCase.equals("DASH") ? "DASH" : "CHECKOUT");
            JuspayAuthTokenEntry juspayAuthTokenEntry = list != null ? (JuspayAuthTokenEntry) CollectionsKt.firstOrNull(list) : null;
            String authToken = juspayAuthTokenEntry != null ? juspayAuthTokenEntry.getAuthToken() : null;
            String extendedCustomerId = juspayAuthTokenEntry != null ? juspayAuthTokenEntry.getExtendedCustomerId() : null;
            if (extendedCustomerId == null) {
                extendedCustomerId = "";
            }
            if (authToken != null) {
                aVar.c(authToken, extendedCustomerId);
            } else {
                aVar.e();
            }
            aVar.getClass();
            return Unit.f87273a;
        } catch (Exception e2) {
            w.l("InAppUPIManager", e2);
            aVar.a();
        }
    }

    public final void b(in.swiggy.android.payment.utility.a aVar, String str) {
        str.getClass();
        u1 u1Var = this.f49208i;
        if (u1Var != null) {
            p.c(u1Var);
        }
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f49208i = n.w(this.f49206g, kotlinx.coroutines.scheduling.d.f88225a.plus(new f(15)), null, new InAppUPIManager$getClientAuthTokenV3$1(this, str, aVar, null), 2);
    }

    public final SharedPreferences c() {
        Object obj = this.f49201a.get();
        obj.getClass();
        return (SharedPreferences) obj;
    }

    public final boolean d() {
        c cVar;
        boolean zA;
        Object obj = this.b.get();
        obj.getClass();
        boolean zEquals = ((h) ((in.swiggy.android.repositories.interfaces.b) obj)).b("one_tap_upi_xp", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true");
        String string = c().getString("android_in_app_upi_config_enabled", "{\"pop_shell_app_enabled\":\"false\",\"im_shell_app_enabled\":\"false\",\"toing_shell_app_enabled\":\"false\"}");
        String str = string != null ? string : "{\"pop_shell_app_enabled\":\"false\",\"im_shell_app_enabled\":\"false\",\"toing_shell_app_enabled\":\"false\"}";
        try {
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            aVar.getClass();
            cVar = (c) aVar.b(str, c.Companion.serializer());
        } catch (Exception e2) {
            w.l("InAppUPIManager", e2);
            cVar = new c();
        }
        int i2 = d.f49199a[((in.swiggy.android.dependencyconfig.d) this.f49204e).a().ordinal()];
        if (i2 == 1) {
            zA = cVar.a();
        } else if (i2 == 2) {
            zA = in.swiggy.android.widget.instamart.grid.di.a.n(c()).getInAppUpiEnabled();
        } else if (i2 == 3) {
            zA = cVar.b();
        } else {
            if (i2 != 4) {
                androidx.work.impl.model.p.j();
                return false;
            }
            zA = false;
        }
        return zA && zEquals;
    }

    public final void e(String str, String str2, JSONObject jSONObject) {
        str2.getClass();
        HashMap map = new HashMap();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("requestCode", null) : null;
        if (strOptString != null) {
            map.put("juspay_swiggy_upi_session_expiry_event_request_code", strOptString);
        }
        map.put("source_class", str);
        map.put("tenant", str2);
        this.f49203d.a("juspay_swiggy_upi_session_expiry_event", map);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    public final void f(in.swiggy.android.tejas.feature.inappupi.a aVar) {
        String status;
        Object objB;
        List<JuspayInAppUPIGstResponse.Payload.JuspayInAppUPIAccount> listS0;
        aVar.getClass();
        JSONObject jSONObjectB = aVar.b();
        int i2 = 2;
        if (jSONObjectB != null) {
            String string = JSONObjectInstrumentation.toString(jSONObjectB);
            string.getClass();
            try {
                in.swiggy.android.commons.utils.gson.c cVarU = m.u();
                cVarU.getClass();
                objB = cVarU.b(string, new TypeToken<JuspayInAppUPIGstResponse.Payload>() { // from class: in.swiggy.android.feature.inAppUpi.InAppUPIManager$getGstResponseHash$lambda$0$$inlined$toClass$1
                }.getType());
            } catch (Throwable th) {
                w.l("Extension", th);
                objB = null;
            }
            JuspayInAppUPIGstResponse.Payload payload = (JuspayInAppUPIGstResponse.Payload) objB;
            if (payload != null) {
                status = payload.getStatus();
                if (status == null) {
                    status = "";
                }
                List<JuspayInAppUPIGstResponse.Payload.JuspayInAppUPIAccount> vpaAccounts = payload.getVpaAccounts();
                if (vpaAccounts != null) {
                    listS0 = CollectionsKt.s0(new in.swiggy.android.feature.address.a(i2), vpaAccounts);
                } else {
                    listS0 = null;
                }
                payload.setVpaAccounts(listS0);
                try {
                    status = in.swiggy.android.tejas.commons.oldapi.utils.b.b(payload.toString());
                } catch (Exception e2) {
                    w.l("InAppUPIManager", e2);
                }
            } else {
                status = "";
            }
        } else {
            status = "";
        }
        if (p.f(status) != null) {
            String string2 = c().getString("android_in_app_upi_gst_hash", "");
            if ((string2 != null ? string2 : "").equals(status)) {
                return;
            }
            in.swiggy.android.tejas.feature.inappupi.b bVar = new in.swiggy.android.tejas.feature.inappupi.b(status, aVar.a());
            u1 u1Var = this.f49207h;
            if (u1Var != null) {
                p.c(u1Var);
            }
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            this.f49207h = n.w(this.f49206g, kotlinx.coroutines.scheduling.d.f88225a.plus(new f(15)), null, new InAppUPIManager$saveGstResponse$1(this, bVar, null), 2);
        }
    }
}
