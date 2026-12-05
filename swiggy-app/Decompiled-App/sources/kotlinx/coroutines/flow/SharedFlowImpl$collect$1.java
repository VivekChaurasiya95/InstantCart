package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.g1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.SharedFlowImpl", f = "SharedFlow.kt", l = {387, 394, 397}, m = "collect$suspendImpl", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SharedFlowImpl$collect$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j0 f87923a;
    public h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k0 f87924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g1 f87925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f87926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j0 f87927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f87928g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedFlowImpl$collect$1(j0 j0Var, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f87927f = j0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f87926e = obj;
        this.f87928g |= Integer.MIN_VALUE;
        return j0.l(this.f87927f, null, this);
    }
}
