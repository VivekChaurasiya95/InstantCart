package androidx.datastore.core;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", l = {50}, m = "tryLock")
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SingleProcessCoordinator$tryLock$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.c f10291a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f10292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f10293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10294e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleProcessCoordinator$tryLock$1(t tVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f10293d = tVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10292c = obj;
        this.f10294e |= Integer.MIN_VALUE;
        return this.f10293d.c(null, this);
    }
}
