package in.swiggy.android.mxn.grid.viewmodels;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GridWidgetVideoViewModel$init$3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws JSONException {
        String string;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        w wVar = (w) this.receiver;
        AnalyticsData analyticsData = wVar.f59727j;
        if (analyticsData != null) {
            int i2 = !zBooleanValue ? 1 : 0;
            try {
                String context = analyticsData.getContext();
                JSONObject jSONObject = context != null ? new JSONObject(context) : new JSONObject();
                jSONObject.put("mutePostClickStatus", i2);
                string = JSONObjectInstrumentation.toString(jSONObject);
            } catch (Exception unused) {
                in.swiggy.android.commons.utils.w.e("GridWidgetVideoViewModel", "Incorrect JSON string format for context in analyticsData");
                JSONObject jSONObjectPut = new JSONObject().put("mutePostClickStatus", i2);
                string = jSONObjectPut == null ? jSONObjectPut.toString() : JSONObjectInstrumentation.toString(jSONObjectPut);
            }
            String str = string;
            str.getClass();
            AnalyticsData analyticsData2 = wVar.f59727j;
            String value = analyticsData2.getValue();
            if (value == null || StringsKt.T(value)) {
                value = null;
            }
            if (value == null) {
                value = wVar.K;
            }
            in.swiggy.android.analytics.gtm.c cVarI0 = wVar.I0(AnalyticsData.copy$default(analyticsData2, null, value, str, null, "L2-mute-click", null, null, null, 233, null), true);
            if (cVarI0 != null) {
                wVar.f59728k.d(cVarI0);
            }
        }
        return Unit.f87273a;
    }
}
