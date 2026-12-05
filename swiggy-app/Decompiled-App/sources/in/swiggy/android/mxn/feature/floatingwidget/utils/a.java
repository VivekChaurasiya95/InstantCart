package in.swiggy.android.mxn.feature.floatingwidget.utils;

import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCapping;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCappingInfo;
import in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.p0;
import kotlin.jvm.internal.m;
import kotlin.k;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {
    public static String a(String str, List list) {
        ArrayList<DynamicInfoV2> arrayList = new ArrayList();
        for (Object obj : list) {
            if (((DynamicInfoV2) obj).getDynamicValue() instanceof DynamicValue.Value) {
                arrayList.add(obj);
            }
        }
        for (DynamicInfoV2 dynamicInfoV2 : arrayList) {
            String key = dynamicInfoV2.getKey();
            DynamicValue dynamicValue = dynamicInfoV2.getDynamicValue();
            DynamicValue.Value value = dynamicValue instanceof DynamicValue.Value ? (DynamicValue.Value) dynamicValue : null;
            String value2 = value != null ? value.getValue() : null;
            if (value2 == null) {
                value2 = "";
            }
            key.getClass();
            try {
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.put(key, value2);
                String string = JSONObjectInstrumentation.toString(jSONObject);
                string.getClass();
                str = string;
            } catch (JSONException e2) {
                w.l("SearchUtils", e2);
            }
        }
        return str;
    }

    public static String b(b bVar, int i2) {
        PeriodicFrequencyCapping periodicFrequencyCapping;
        bVar.getClass();
        try {
            k kVar = Result.b;
            Pair pair = new Pair("offer_id", bVar.i());
            Pair pair2 = new Pair("no_times_banner_shown", String.valueOf(i2));
            PeriodicFrequencyCappingInfo periodicFrequencyCappingInfoJ = bVar.j();
            String string = (periodicFrequencyCappingInfoJ == null || (periodicFrequencyCapping = periodicFrequencyCappingInfoJ.getPeriodicFrequencyCapping()) == null) ? null : periodicFrequencyCapping.toString();
            if (string == null) {
                string = "";
            }
            Map mapG = p0.g(pair, pair2, new Pair("frequency_cap", string));
            Gson gson = m.t().f31976a;
            String json = gson == null ? gson.toJson(mapG) : GsonInstrumentation.toJson(gson, mapG);
            json.getClass();
            return a(json, bVar.g());
        } catch (Throwable th) {
            k kVar2 = Result.b;
            w.l("PeriodicCappingAnalyticsUtils", Result.a(new Result.Failure(th)));
            return "";
        }
    }
}
