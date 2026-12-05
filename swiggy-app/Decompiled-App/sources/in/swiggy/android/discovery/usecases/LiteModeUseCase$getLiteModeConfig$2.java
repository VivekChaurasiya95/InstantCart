package in.swiggy.android.discovery.usecases;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LiteModeUseCase$getLiteModeConfig$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        l1 l1Var = (l1) this.receiver;
        in.swiggy.android.analytics.interfaces.a aVarC = l1Var.c();
        q qVar = l1Var.f42877a;
        l1Var.c().d(aVarC.f(9999, qVar.s(), "lite-card", "pay-bill", JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("network_Strength", l1Var.a().a().name())))));
        l1Var.c().d(l1Var.c().f(9999, qVar.s(), "lite-card", "lite-mode", JSONObjectInstrumentation.toString(new JSONObject(kotlin.collections.p0.g(new Pair("network_Strength", l1Var.a().a().name()), new Pair("lite_mode", "on"))))));
        in.swiggy.android.listingkit.interfaces.k kVar = l1Var.f42884i;
        if (kVar != null) {
            in.swiggy.android.listingkit.interfaces.k.v(kVar, "deeplink", "swiggydiners://paybilllanding?isLiteModeEnabled=true", null, 4);
            return Unit.f87273a;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }
}
