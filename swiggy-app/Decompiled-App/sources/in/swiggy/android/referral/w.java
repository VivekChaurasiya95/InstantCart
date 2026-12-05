package in.swiggy.android.referral;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class w implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62674a;
    public final /* synthetic */ a0 b;

    public /* synthetic */ w(a0 a0Var, int i2) {
        this.f62674a = i2;
        this.b = a0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        String str2;
        in.swiggy.android.analytics.gtm.c cVarQ;
        in.swiggy.android.analytics.interfaces.a aVar;
        String str3;
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar2;
        int i2 = this.f62674a;
        a0 a0Var = this.b;
        String str4 = (String) obj;
        switch (i2) {
            case 0:
                a0Var.c4(a0Var.T3(), str4);
                break;
            case 1:
                a0Var.b4(a0Var.T3(), str4);
                break;
            case 2:
                str4.getClass();
                String strT3 = a0Var.T3();
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = a0Var.f62568a;
                bVar.getClass();
                str = strT3 != null ? strT3 : "";
                try {
                    JSONObject jSONObject = new JSONObject("{}");
                    jSONObject.put("flow_type", str);
                    String string = JSONObjectInstrumentation.toString(jSONObject);
                    string.getClass();
                    str2 = string;
                } catch (JSONException e2) {
                    in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
                    str2 = "{}";
                }
                in.swiggy.android.analytics.interfaces.a aVar3 = bVar.f39164a;
                if (aVar3 != null && (cVarQ = aVar3.q(str4, "impression-invite-friend-tab", "-", "-", str2)) != null && (aVar = bVar.f39164a) != null) {
                    aVar.a(cVarQ);
                }
                break;
            case 3:
                str4.getClass();
                String strT4 = a0Var.T3();
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar2 = a0Var.f62568a;
                bVar2.getClass();
                str = strT4 != null ? strT4 : "";
                try {
                    JSONObject jSONObject2 = new JSONObject("{}");
                    jSONObject2.put("flow_type", str);
                    String string2 = JSONObjectInstrumentation.toString(jSONObject2);
                    string2.getClass();
                    str3 = string2;
                } catch (JSONException e3) {
                    in.swiggy.android.commons.utils.w.l("SearchUtils", e3);
                    str3 = "{}";
                }
                in.swiggy.android.analytics.interfaces.a aVar4 = bVar2.f39164a;
                if (aVar4 != null && (cVarF = aVar4.f(9999, str4, "click-invite-friend-tab", "", str3)) != null && (aVar2 = bVar2.f39164a) != null) {
                    aVar2.d(cVarF);
                }
                break;
            case 4:
                str4.getClass();
                a0Var.h4(str4, a0Var.T3());
                break;
            default:
                str4.getClass();
                a0Var.g4(str4, a0Var.T3());
                break;
        }
        return Unit.f87273a;
    }
}
