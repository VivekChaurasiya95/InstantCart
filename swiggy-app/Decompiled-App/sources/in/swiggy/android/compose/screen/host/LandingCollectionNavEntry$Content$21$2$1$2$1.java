package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LandingCollectionNavEntry$Content$21$2$1$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m274invoke() {
        LandingCollectionContextualTriggerPresentation landingCollectionContextualTriggerPresentation;
        LandingCollectionContextualTriggerPresentation landingCollectionContextualTriggerPresentation2;
        androidx.profileinstaller.a aVar = ((j1) this.receiver).A0;
        kotlinx.coroutines.flow.q0 q0Var = (kotlinx.coroutines.flow.q0) aVar.f11314g;
        s5 s5Var = (s5) q0Var.getValue();
        if (s5Var.f35554a == null || (landingCollectionContextualTriggerPresentation = s5Var.b) == LandingCollectionContextualTriggerPresentation.Hidden || landingCollectionContextualTriggerPresentation == (landingCollectionContextualTriggerPresentation2 = LandingCollectionContextualTriggerPresentation.Dismissing)) {
            return;
        }
        kotlinx.coroutines.u1 u1Var = (kotlinx.coroutines.u1) aVar.f11317j;
        if (u1Var != null) {
            u1Var.e(null);
        }
        q0Var.l(null, s5.a(s5Var, landingCollectionContextualTriggerPresentation2));
        aVar.f11317j = kotlinx.coroutines.n.w((kotlinx.coroutines.d0) aVar.f11311d, null, null, new LandingCollectionContextualTriggerCoordinator$onDismiss$1(aVar, null), 3);
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        m274invoke();
        return Unit.f87273a;
    }
}
