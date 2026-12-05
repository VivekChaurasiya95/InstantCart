package in.swiggy.android.payment.utility.juspay;

import com.google.android.play.core.integrity.d;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hypersdk.data.JuspayResponseHandler;
import in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.feature.inAppUpi.e;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.g;
import in.swiggy.android.nux.databinding.a0;
import in.swiggy.android.payment.utility.placeorder.f;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends HyperPaymentsCallbackAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61778a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f61778a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0155  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // in.juspay.hypersdk.ui.HyperPaymentsCallback
    public final void onEvent(JSONObject jSONObject, JuspayResponseHandler juspayResponseHandler) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        int i2 = this.f61778a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                b bVar = (b) obj;
                if (jSONObject != null) {
                    try {
                        String strOptString = jSONObject.optString(LoggingConstants.THREE_DS_EVENT);
                        if (strOptString != null) {
                            switch (strOptString.hashCode()) {
                                case -1870252837:
                                    if (strOptString.equals("log_stream")) {
                                        d dVar = bVar.x;
                                        if (dVar != null) {
                                            dVar.g(bVar.z, jSONObject);
                                            return;
                                        } else {
                                            Intrinsics.l("juspayAnalyticsHandler");
                                            throw null;
                                        }
                                    }
                                    return;
                                case -174112336:
                                    if (strOptString.equals("hide_loader")) {
                                        ((f) bVar.b.get()).getClass();
                                        return;
                                    }
                                    return;
                                case 24468461:
                                    if (strOptString.equals("process_result")) {
                                        bVar.k(jSONObject);
                                        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                                        String strOptString2 = (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(PaymentConstants.PAYLOAD)) == null) ? null : jSONObjectOptJSONObject.optString("action");
                                        if (strOptString2 != null) {
                                            int iHashCode = strOptString2.hashCode();
                                            if (iHashCode != -1799980989) {
                                                if (iHashCode != -1580058517) {
                                                    if (iHashCode == -930847859 && strOptString2.equals("eligibility")) {
                                                        bVar.e(jSONObject);
                                                    }
                                                } else if (strOptString2.equals("upiGetSessionToken")) {
                                                    bVar.f(jSONObject);
                                                }
                                            } else if (strOptString2.equals("management")) {
                                                bVar.h(jSONObject);
                                            }
                                        }
                                        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                                        String strOptString3 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("requestId") : null;
                                        if (Intrinsics.e(strOptString3, "")) {
                                            b.a(bVar, jSONObject);
                                            return;
                                        } else if (Intrinsics.e(strOptString3, "")) {
                                            b.b(bVar, jSONObject);
                                            return;
                                        } else {
                                            if (Intrinsics.e(strOptString3, bVar.f61789l)) {
                                                bVar.d(jSONObject);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    return;
                                case 88988284:
                                    if (strOptString.equals("session_expired")) {
                                        in.swiggy.android.payment.utility.inappupi.a aVar = bVar.y;
                                        if (aVar == null) {
                                            Intrinsics.l("inAppUPIManager");
                                            throw null;
                                        }
                                        ((e) aVar).e("payment_utils", bVar.f61788k, jSONObject);
                                        String str = bVar.f61788k;
                                        str.getClass();
                                        a0 a0Var = new a0(bVar, 2);
                                        in.swiggy.android.payment.utility.inappupi.a aVar2 = bVar.y;
                                        if (aVar2 != null) {
                                            ((e) aVar2).b(a0Var, str);
                                            return;
                                        } else {
                                            Intrinsics.l("inAppUPIManager");
                                            throw null;
                                        }
                                    }
                                    return;
                                case 334457749:
                                    if (strOptString.equals("show_loader")) {
                                        ((f) bVar.b.get()).getClass();
                                        return;
                                    }
                                    return;
                                case 1858061443:
                                    if (strOptString.equals("initiate_result")) {
                                        bVar.g(jSONObject);
                                        return;
                                    }
                                    return;
                                default:
                                    return;
                            }
                        }
                        return;
                    } catch (Exception e2) {
                        FirebaseCrashlytics.getInstance().recordException(e2);
                        bVar.i("juspay_genereic_error_event", p0.i(new Pair("jsupay_generic_error", String.valueOf(e2.getMessage()))));
                        return;
                    }
                }
                return;
            default:
                in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.e eVar = (in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.e) obj;
                w.e("JuspaySdkWrapper", jSONObject != null ? JSONObjectInstrumentation.toString(jSONObject) : null);
                if (jSONObject != null) {
                    try {
                        in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.e.b(eVar, jSONObject);
                        in.swiggy.android.payment.utility.inappupi.a aVar3 = eVar.f65536e;
                        String strOptString4 = jSONObject.optString(LoggingConstants.THREE_DS_EVENT);
                        if (strOptString4 != null) {
                            int iHashCode2 = strOptString4.hashCode();
                            if (iHashCode2 == -1870252837) {
                                if (strOptString4.equals("log_stream")) {
                                    eVar.f65537f.g("", jSONObject);
                                    return;
                                }
                                return;
                            }
                            if (iHashCode2 != 24468461) {
                                if (iHashCode2 == 88988284 && strOptString4.equals("session_expired")) {
                                    ((e) aVar3).e("lynx", eVar.q, jSONObject);
                                    String str2 = eVar.q;
                                    str2.getClass();
                                    ((e) aVar3).b(new g(eVar, 8), str2);
                                    return;
                                }
                                return;
                            }
                            if (strOptString4.equals("process_result")) {
                                Map mapC = (Map) eVar.K.get(eVar.f65543l);
                                if (mapC == null) {
                                    mapC = p0.c();
                                }
                                in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.e.a(eVar, jSONObject, mapC);
                                JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                                String strOptString5 = (jSONObjectOptJSONObject5 == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject5.optJSONObject(PaymentConstants.PAYLOAD)) == null) ? null : jSONObjectOptJSONObject2.optString("action");
                                if (strOptString5 != null) {
                                    switch (strOptString5.hashCode()) {
                                        case -1799980989:
                                            if (strOptString5.equals("management")) {
                                                eVar.m(jSONObject);
                                            }
                                            break;
                                        case -1580058517:
                                            if (strOptString5.equals("upiGetSessionToken")) {
                                                eVar.l(jSONObject);
                                            }
                                            break;
                                        case -930847859:
                                            if (strOptString5.equals("eligibility")) {
                                                eVar.j(jSONObject);
                                            }
                                            break;
                                        case 218557040:
                                            if (strOptString5.equals("getBankList")) {
                                                eVar.n(jSONObject);
                                            }
                                            break;
                                        case 565296460:
                                            if (strOptString5.equals("onboardingAndPay")) {
                                                eVar.o(jSONObject);
                                            }
                                            break;
                                    }
                                }
                                JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
                                String strOptString6 = jSONObjectOptJSONObject6 != null ? jSONObjectOptJSONObject6.optString("requestId") : null;
                                if (Intrinsics.e(strOptString6, eVar.f65544m)) {
                                    eVar.k(jSONObject);
                                    return;
                                } else if (Intrinsics.e(strOptString6, eVar.f65543l)) {
                                    eVar.p(jSONObject);
                                    return;
                                } else {
                                    if (Intrinsics.e(strOptString6, eVar.o)) {
                                        eVar.i(jSONObject);
                                        return;
                                    }
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    } catch (Exception e3) {
                        FirebaseCrashlytics.getInstance().recordException(e3);
                        String message = e3.getMessage();
                        String str3 = "no error message";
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
                        eVar.s("juspay_genereic_error_event", p0.i(new Pair("jsupay_generic_error", message)));
                        String message2 = e3.getMessage();
                        if (message2 != null) {
                            String str4 = !StringsKt.T(message2) ? message2 : null;
                            if (str4 != null) {
                                str3 = str4;
                            }
                        }
                        eVar.x(str3);
                        return;
                    }
                }
                return;
        }
    }
}
