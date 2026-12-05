package coil.intercept;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil.intercept.RealInterceptorChain", f = "RealInterceptorChain.kt", l = {25}, m = "proceed")
@Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class RealInterceptorChain$proceed$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f13274a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f13275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f13276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13277e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealInterceptorChain$proceed$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f13276d = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13275c = obj;
        this.f13277e |= Integer.MIN_VALUE;
        return this.f13276d.b(null, this);
    }
}
