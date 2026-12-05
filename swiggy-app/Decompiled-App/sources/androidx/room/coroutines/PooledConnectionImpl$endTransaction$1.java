package androidx.room.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", l = {562}, m = "endTransaction")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PooledConnectionImpl$endTransaction$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f11728a;
    public e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f11730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f11731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11732f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PooledConnectionImpl$endTransaction$1(m mVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f11731e = mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11730d = obj;
        this.f11732f |= Integer.MIN_VALUE;
        return this.f11731e.f(false, this);
    }
}
