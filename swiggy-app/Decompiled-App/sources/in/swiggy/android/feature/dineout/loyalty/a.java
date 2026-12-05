package in.swiggy.android.feature.dineout.loyalty;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.utils.w;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48528a;
    public final /* synthetic */ Ref$ObjectRef b;

    public /* synthetic */ a(Ref$ObjectRef ref$ObjectRef, int i2) {
        this.f48528a = i2;
        this.b = ref$ObjectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f48528a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        String str = (String) obj;
        switch (i2) {
            case 0:
                str.getClass();
                ref$ObjectRef.f87429a = str;
                break;
            case 1:
                str.getClass();
                if (!"INVALID".equalsIgnoreCase(str)) {
                    String str2 = (String) ref$ObjectRef.f87429a;
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    str2.getClass();
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        jSONObject.put(PaymentConstants.OFFER_APPLIED, lowerCase);
                        String string = JSONObjectInstrumentation.toString(jSONObject);
                        string.getClass();
                        str2 = string;
                    } catch (JSONException e2) {
                        w.l("SearchUtils", e2);
                    }
                    ref$ObjectRef.f87429a = str2;
                }
                break;
            default:
                str.getClass();
                if (!"INVALID".equalsIgnoreCase(str)) {
                    String str3 = (String) ref$ObjectRef.f87429a;
                    String lowerCase2 = str.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    str3.getClass();
                    try {
                        JSONObject jSONObject2 = new JSONObject(str3);
                        jSONObject2.put(PaymentConstants.OFFER_APPLIED, lowerCase2);
                        String string2 = JSONObjectInstrumentation.toString(jSONObject2);
                        string2.getClass();
                        str3 = string2;
                    } catch (JSONException e3) {
                        w.l("SearchUtils", e3);
                    }
                    ref$ObjectRef.f87429a = str3;
                }
                break;
        }
        return Unit.f87273a;
    }
}
