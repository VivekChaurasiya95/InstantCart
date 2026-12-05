package in.swiggy.android.menucommons.prefetch;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menucommons.prefetch.PrefetchCoordinator", f = "PrefetchCoordinator.kt", l = {57}, m = "consume", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PrefetchCoordinator$consume$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f56132a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f56133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f56134d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrefetchCoordinator$consume$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f56133c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f56134d |= Integer.MIN_VALUE;
        return this.f56133c.a(null, this);
    }
}
