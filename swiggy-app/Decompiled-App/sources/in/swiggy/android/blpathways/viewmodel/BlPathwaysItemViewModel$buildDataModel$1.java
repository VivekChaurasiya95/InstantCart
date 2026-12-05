package in.swiggy.android.blpathways.viewmodel;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BlPathwaysItemViewModel$buildDataModel$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX WARN: Code duplicated, block: B:9:0x0064  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        boolean z;
        c cVar = (c) this.receiver;
        in.swiggy.android.tejas.feature.blpathways.model.c cVar2 = cVar.f30751l;
        in.swiggy.android.blpathways.analytics.a aVar = cVar.n;
        if (aVar != null) {
            String strK = cVar2.k();
            int iF = cVar2.f();
            boolean z2 = cVar.f30752m.b;
            String strL = cVar2.l();
            String strA = cVar2.a();
            String strI = cVar2.i();
            boolean z3 = cVar.p;
            strK.getClass();
            strL.getClass();
            strA.getClass();
            strI.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_selected", z2);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, aVar.b);
            Pair pair2 = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, strL);
            Pair pair3 = new Pair("banner_id", strA);
            if (z3) {
                z = x.q(strI, aVar.f30522d, true);
            }
            Map mapG = p0.g(pair, pair2, pair3, new Pair("default_landing_tab", String.valueOf(z)));
            in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f30520a;
            if (aVar2 != null) {
                aVar2.a(aVar2.s("food-page", "impression-pathways-tab", strK, iF, string, mapG));
            }
        }
        return Unit.f87273a;
    }
}
