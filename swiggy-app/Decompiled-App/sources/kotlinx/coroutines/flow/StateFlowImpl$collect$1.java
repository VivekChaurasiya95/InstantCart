package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.g1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.StateFlowImpl", f = "StateFlow.kt", l = {389, in.swiggy.android.tejas.r.ERROR_CODE_UNAUTHENTICATED_INVALID_TOKEN, in.swiggy.android.tejas.r.ERROR_CODE_IRCTC_VALIDATION_FAILURE}, m = "collect", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class StateFlowImpl$collect$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f87937a;
    public r0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g1 f87938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f87939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f87940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f87941f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q0 f87942g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f87943h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StateFlowImpl$collect$1(q0 q0Var, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f87942g = q0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f87941f = obj;
        this.f87943h |= Integer.MIN_VALUE;
        return this.f87942g.collect(null, this);
    }
}
