package rmqfk;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public final class qhvsh {

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public String f90954cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public ArrayList f90955irjuc;

    public static qhvsh irjuc(jmjou.jmjou jmjouVar, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        qhvsh qhvshVar = new qhvsh();
        ArrayList arrayList = new ArrayList();
        qhvshVar.f90954cqqlq = !jSONObject.isNull(PaymentConstants.URL) ? jSONObject.getString(PaymentConstants.URL) : null;
        JSONArray jSONArray = jSONObject.isNull("params") ? null : jSONObject.getJSONArray("params");
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject2 = (JSONObject) irjuc.get(jSONArray, i2);
                if (jSONObject2 != null) {
                    arrayList.add((fffzd) irjuc.fromJsonString(JSONObjectInstrumentation.toString(jSONObject2), jmjouVar, fffzd.class));
                }
            }
        }
        qhvshVar.f90955irjuc = arrayList;
        return qhvshVar;
    }
}
