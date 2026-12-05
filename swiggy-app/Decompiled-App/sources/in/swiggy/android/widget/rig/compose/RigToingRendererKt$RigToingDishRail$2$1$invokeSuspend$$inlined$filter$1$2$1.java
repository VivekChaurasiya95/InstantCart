package in.swiggy.android.widget.rig.compose;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.rig.compose.RigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2", f = "RigToingRenderer.kt", l = {50}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f77418a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g1 f77419c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2$1(g1 g1Var, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f77419c = g1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f77418a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f77419c.emit(null, this);
    }
}
