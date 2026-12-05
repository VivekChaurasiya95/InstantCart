package in.swiggy.android.discovery.usecases;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LiteModeUseCase$getLiteModeConfig$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        l1 l1Var = (l1) this.receiver;
        l1Var.c().d(l1Var.c().f(9999, l1Var.f42877a.s(), "lite-card", "explore", JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("network_Strength", l1Var.a().a().name())))));
        l1Var.b.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.s.f57376a));
        return Unit.f87273a;
    }
}
