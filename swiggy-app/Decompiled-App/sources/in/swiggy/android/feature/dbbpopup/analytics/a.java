package in.swiggy.android.feature.dbbpopup.analytics;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.analytics.gtm.c;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f48282a;

    public a(in.swiggy.android.analytics.interfaces.a aVar) {
        this.f48282a = aVar;
    }

    public static c a(in.swiggy.android.analytics.interfaces.a aVar, String str, String str2, String str3, String str4, List list, String str5) {
        String strValueOf;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str4, str3);
        if (list.isEmpty() && str5 == null) {
            c cVarV = aVar.v(9999, str, str2, str3, mapC);
            cVarV.getClass();
            return cVarV;
        }
        if (str5 == null) {
            str5 = "{}";
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DynamicInfoV2 dynamicInfoV2 = (DynamicInfoV2) it.next();
            DynamicValue dynamicValue = dynamicInfoV2.getDynamicValue();
            if (dynamicValue instanceof DynamicValue.Value) {
                strValueOf = ((DynamicValue.Value) dynamicValue).getValue();
            } else if (dynamicValue instanceof DynamicValue.Timer) {
                strValueOf = ((DynamicValue.Timer) dynamicValue).getTimerInfo().getEndTime();
            } else {
                strValueOf = dynamicValue instanceof DynamicValue.Progress ? String.valueOf(((DynamicValue.Progress) dynamicValue).getProgressBar().getCurrentCount()) : null;
            }
            String key = dynamicInfoV2.getKey();
            if (strValueOf == null) {
                strValueOf = "";
            }
            key.getClass();
            try {
                JSONObject jSONObject = new JSONObject(str5);
                jSONObject.put(key, strValueOf);
                String string = JSONObjectInstrumentation.toString(jSONObject);
                string.getClass();
                str5 = string;
            } catch (JSONException e2) {
                w.l("SearchUtils", e2);
            }
        }
        c cVarS = aVar.s(str, str2, str3, 9999, str5, mapC);
        cVarS.getClass();
        return cVarS;
    }
}
