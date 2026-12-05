package androidx.room.coroutines;

import androidx.room.Transactor$SQLiteTransactionType;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", l = {562}, m = "beginTransaction")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PooledConnectionImpl$beginTransaction$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f11723a;
    public Transactor$SQLiteTransactionType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f11724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f11725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f11726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11727f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PooledConnectionImpl$beginTransaction$1(m mVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f11726e = mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11725d = obj;
        this.f11727f |= Integer.MIN_VALUE;
        return this.f11726e.e(null, this);
    }
}
