package in.swiggy.android.searchpagecommons;

import android.view.View;
import androidx.compose.foundation.lazy.layout.r1;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.dagger.z2;
import in.swiggy.android.searchcommons.SearchStackBehaviour;
import in.swiggy.android.searchcommons.s;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.searchresultskit.BackSource;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.BusinessLineType;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class k implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63852a;
    public final /* synthetic */ o b;

    public /* synthetic */ k(o oVar, int i2) {
        this.f63852a = i2;
        this.b = oVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String string;
        in.swiggy.android.searchlanding.g gVar;
        z2 z2Var;
        View view;
        int i2 = this.f63852a;
        boolean z = true;
        o oVar = this.b;
        switch (i2) {
            case 0:
                List list = (List) obj;
                list.getClass();
                in.swiggy.android.searchpagecommons.equitablesearch.analytics.a aVar = oVar.z;
                if (aVar == null) {
                    Intrinsics.l("equitableSearchAnalyticsHandler");
                    throw null;
                }
                String str = oVar.L;
                SearchEntryPoint searchEntryPoint = oVar.f63858d;
                str.getClass();
                searchEntryPoint.getClass();
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((BusinessLineType) it.next()).name());
                }
                jSONObject.put("flag", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                jSONObject.put("trackingId", str);
                jSONObject.put("categoryPage", searchEntryPoint.name());
                aVar.f63822a.a(aVar.f63822a.f(9999, aVar.b.j(), "impression-business-categories", JSONArrayInstrumentation.toString(jSONArray), JSONObjectInstrumentation.toString(jSONObject)));
                return Unit.f87273a;
            case 1:
                BusinessLineType businessLineType = (BusinessLineType) obj;
                businessLineType.getClass();
                in.swiggy.android.searchpagecommons.equitablesearch.analytics.a aVar2 = oVar.z;
                if (aVar2 == null) {
                    Intrinsics.l("equitableSearchAnalyticsHandler");
                    throw null;
                }
                String str2 = oVar.L;
                SearchEntryPoint searchEntryPoint2 = oVar.f63858d;
                str2.getClass();
                searchEntryPoint2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("flag", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                jSONObject2.put("trackingId", str2);
                jSONObject2.put("categoryPage", searchEntryPoint2.name());
                aVar2.f63822a.d(aVar2.f63822a.f(9999, aVar2.b.j(), "click-business-category", businessLineType.name(), JSONObjectInstrumentation.toString(jSONObject2)));
                return Unit.f87273a;
            case 2:
                ((String) obj).getClass();
                return Boolean.valueOf(!oVar.s);
            case 3:
                String str3 = (String) oVar.V.b;
                if (str3 == null || (string = StringsKt.u0(str3).toString()) == null) {
                    string = "";
                }
                if (!StringsKt.T(string) && (gVar = oVar.f63864j) != null) {
                    gVar.f63674g.setValue(in.swiggy.android.searchlanding.h.f63681a);
                }
                oVar.t(string, false);
                return Unit.f87273a;
            default:
                BackSource backSource = (BackSource) obj;
                in.swiggy.android.feature.search.instamart.e eVar = oVar.r0;
                boolean zE = Intrinsics.e(eVar != null ? (Boolean) eVar.invoke() : null, Boolean.TRUE);
                in.swiggy.android.searchcommons.interfaces.a aVar3 = oVar.b;
                in.swiggy.android.searchpagecommons.interfaces.a aVar4 = aVar3 instanceof in.swiggy.android.searchpagecommons.interfaces.a ? (in.swiggy.android.searchpagecommons.interfaces.a) aVar3 : null;
                boolean z2 = (aVar4 == null || (z2Var = ((in.swiggy.android.fragmentservices.impl.l) aVar4).f51575f) == null || (view = (View) z2Var.f40677e) == null || view.getVisibility() != 0) ? false : true;
                r1 r1Var = oVar.J;
                if (r1Var != null) {
                    Stack stack = (Stack) r1Var.f4070d;
                    if (stack == null || !stack.isEmpty()) {
                        Iterator it2 = stack.iterator();
                        while (it2.hasNext()) {
                            if (((s) it2.next()) instanceof o0) {
                                if (oVar.p != SearchStackBehaviour.Default) {
                                    z = false;
                                }
                            }
                        }
                    }
                    if (in.swiggy.android.widget.list.label.di.a.x(r1Var) != null && !z2 && z) {
                        oVar.b();
                    }
                }
                oVar.X.f(false);
                oVar.T.f(false);
                if (backSource != null) {
                    oVar.v("click-back-button", backSource, zE);
                }
                ((Function0) oVar.f63856a.f29599d).invoke();
                return Unit.f87273a;
        }
    }
}
