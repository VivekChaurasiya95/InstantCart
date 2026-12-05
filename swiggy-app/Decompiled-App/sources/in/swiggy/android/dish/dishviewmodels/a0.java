package in.swiggy.android.dish.dishviewmodels;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f43518a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ a0(c0 c0Var, Function1 function1) {
        this.f43518a = c0Var;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        Integer position;
        String str2 = (String) obj;
        AnalyticsData analyticsData = (AnalyticsData) obj2;
        str2.getClass();
        analyticsData.getClass();
        String context = analyticsData.getContext();
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject(context);
                jSONObject.put("Source", "null");
                String string = JSONObjectInstrumentation.toString(jSONObject);
                string.getClass();
                context = string;
            } catch (JSONException e2) {
                in.swiggy.android.commons.utils.w.l("DishUtils", e2);
            }
            str = context;
        } else {
            str = "-";
        }
        c0 c0Var = this.f43518a;
        in.swiggy.android.analytics.interfaces.a aVarK = c0Var.k();
        String screenName = analyticsData.getScreenName();
        String value = analyticsData.getValue();
        String str3 = value != null ? value : "-";
        AnalyticsData analyticsDataL = c0Var.l();
        in.swiggy.android.analytics.gtm.c cVarS = aVarK.s(screenName, str2, str3, (analyticsDataL == null || (position = analyticsDataL.getPosition()) == null) ? 9999 : position.intValue(), str, (Map) c0Var.Y2.getF87262a());
        cVarS.getClass();
        this.b.invoke(cVarS);
        return Unit.f87273a;
    }
}
