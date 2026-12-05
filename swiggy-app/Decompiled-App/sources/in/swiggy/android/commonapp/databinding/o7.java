package in.swiggy.android.commonapp.databinding;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class o7 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31327a;
    public in.swiggy.android.feature.featureFlags.v2.usecase.b b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f31327a) {
            case 0:
                in.swiggy.android.feature.featureFlags.v2.usecase.b bVar = this.b;
                bVar.f48743d.f(false);
                dagger.a aVar = bVar.f48745f;
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) aVar.get();
                String str = bVar.n;
                String str2 = str == null ? "-" : str;
                Pair pair = new Pair("flow_type", "referee");
                Pair pair2 = new Pair("Title", String.valueOf(bVar.n));
                Pair pair3 = new Pair("Subtitle", String.valueOf(bVar.o));
                String str3 = bVar.f48752m;
                ((in.swiggy.android.analytics.interfaces.a) aVar.get()).d(aVar2.f(9999, "food-page", "click-halfcard", str2, JSONObjectInstrumentation.toString(new JSONObject(kotlin.collections.p0.g(pair, pair2, pair3, new Pair(PaymentConstants.URL, str3 != null ? str3 : ""), new Pair("action", "continue"))))));
                String str4 = bVar.f48752m;
                if (str4 != null && !StringsKt.T(str4)) {
                    bVar.f48746g.invoke(str4);
                }
                break;
            default:
                in.swiggy.android.feature.featureFlags.v2.usecase.b bVar2 = this.b;
                dagger.a aVar3 = bVar2.f48745f;
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) aVar3.get();
                String str5 = bVar2.n;
                ((in.swiggy.android.analytics.interfaces.a) aVar3.get()).d(aVar4.f(9999, "food-page", "click-halfcard", str5 == null ? "-" : str5, JSONObjectInstrumentation.toString(new JSONObject(kotlin.collections.p0.g(new Pair("flow_type", "referee"), new Pair("Title", String.valueOf(bVar2.n)), new Pair("Subtitle", String.valueOf(bVar2.o)), new Pair(PaymentConstants.URL, ""), new Pair("action", "dismiss"))))));
                bVar2.f48743d.f(false);
                break;
        }
        return null;
    }
}
