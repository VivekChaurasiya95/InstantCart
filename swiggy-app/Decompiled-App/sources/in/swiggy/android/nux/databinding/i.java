package in.swiggy.android.nux.databinding;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60551a;
    public in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        switch (this.f60551a) {
            case 0:
                this.b.g4();
                break;
            case 1:
                this.b.g4();
                break;
            case 2:
                in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar = this.b;
                eVar.h4();
                String str2 = (String) eVar.H.b;
                if (str2 == null) {
                    str2 = "";
                }
                in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar2 = eVar.f60696d;
                aVar2.getClass();
                try {
                    JSONObject jSONObject = new JSONObject("{}");
                    jSONObject.put("error", str2);
                    String string = JSONObjectInstrumentation.toString(jSONObject);
                    string.getClass();
                    str = string;
                } catch (JSONException e2) {
                    in.swiggy.android.commons.utils.w.l("NuxExtensions", e2);
                    str = "{}";
                }
                in.swiggy.android.analytics.interfaces.a aVar3 = aVar2.f39125a;
                if (aVar3 != null && (cVarF = aVar3.f(9999, "onboarding-gift-reveal", "click-error-card", "-", str)) != null && (aVar = aVar2.f39125a) != null) {
                    aVar.d(cVarF);
                }
                break;
            default:
                this.b.g4();
                break;
        }
        return null;
    }
}
