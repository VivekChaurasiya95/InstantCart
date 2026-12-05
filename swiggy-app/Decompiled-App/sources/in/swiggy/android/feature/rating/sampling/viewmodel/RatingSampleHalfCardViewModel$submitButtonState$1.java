package in.swiggy.android.feature.rating.sampling.viewmodel;

import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.feature.rating.sampling.data.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RatingSampleHalfCardViewModel$submitButtonState$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m300invoke() throws JSONException {
        c cVar = (c) this.receiver;
        LinkedHashMap linkedHashMap = cVar.B;
        LinkedHashMap linkedHashMap2 = cVar.C;
        if (cVar.o.b) {
            u1 u1Var = cVar.E;
            if (u1Var == null || !u1Var.a()) {
                ArrayList arrayList = new ArrayList();
                Iterator it = linkedHashMap2.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = (String) entry.getKey();
                    int iIntValue = ((Number) entry.getValue()).intValue();
                    b bVar = (b) linkedHashMap.get(str);
                    f fVar = bVar != null ? new f(iIntValue, str, bVar.f49960a, bVar.f49961c) : null;
                    if (fVar != null) {
                        arrayList.add(fVar);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar = cVar.f49963e;
                ArrayList<in.swiggy.android.feature.rating.sampling.analytics.a> arrayList2 = new ArrayList();
                for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    int iIntValue2 = ((Number) entry2.getValue()).intValue();
                    b bVar2 = (b) linkedHashMap.get(str2);
                    in.swiggy.android.feature.rating.sampling.analytics.a aVar2 = bVar2 == null ? null : new in.swiggy.android.feature.rating.sampling.analytics.a(bVar2.b, iIntValue2);
                    if (aVar2 != null) {
                        arrayList2.add(aVar2);
                    }
                }
                aVar.getClass();
                JSONArray jSONArray = new JSONArray();
                for (in.swiggy.android.feature.rating.sampling.analytics.a aVar3 : arrayList2) {
                    JSONObject jSONObject = new JSONObject();
                    String str3 = aVar3.f49907a;
                    if (str3 == null) {
                        str3 = "-";
                    }
                    jSONObject.put("productId", str3);
                    jSONObject.put("rating", aVar3.b);
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("productArray", jSONArray);
                in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a.b(aVar, "click-submit-rating", JSONObjectInstrumentation.toString(jSONObject2), 10);
                u1 u1Var2 = cVar.E;
                if (u1Var2 != null) {
                    p.c(u1Var2);
                }
                c.a4(cVar, true, 1);
                cVar.E = n.w(ViewModelKt.getViewModelScope(cVar), cVar.H, null, new RatingSampleHalfCardViewModel$onSubmitClicked$1(cVar, arrayList, null), 2);
            }
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() throws JSONException {
        m300invoke();
        return Unit.f87273a;
    }
}
