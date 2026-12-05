package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ScrollableNode$ensureTrackpadScrollingLogicInitialized$1 extends AdaptedFunctionReference implements Function2<androidx.compose.ui.unit.q, kotlin.coroutines.d<? super Unit>, Object> {
    public ScrollableNode$ensureTrackpadScrollingLogicInitialized$1(e1 e1Var) {
        super(2, e1Var, e1.class, "onTrackpadScrollStopped", "onTrackpadScrollStopped-TH1AsA0(J)V", 4);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j2 = ((androidx.compose.ui.unit.q) obj).f8742a;
        e1 e1Var = (e1) this.f87417a;
        kotlinx.coroutines.n.w(e1Var.L.c(), null, null, new ScrollableNode$onTrackpadScrollStopped$1(e1Var, j2, null), 3);
        return Unit.f87273a;
    }
}
