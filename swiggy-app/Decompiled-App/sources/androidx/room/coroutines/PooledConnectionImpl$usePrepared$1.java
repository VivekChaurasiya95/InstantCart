package androidx.room.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", l = {573}, m = "usePrepared")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PooledConnectionImpl$usePrepared$1<R> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f11738a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function1 f11739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f11740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f11741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f11742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11743g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PooledConnectionImpl$usePrepared$1(m mVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f11742f = mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11741e = obj;
        this.f11743g |= Integer.MIN_VALUE;
        return this.f11742f.b(null, null, this);
    }
}
