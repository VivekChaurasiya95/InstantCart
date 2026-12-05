package androidx.room.coroutines;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", l = {395, 399, 412, 412, 412}, m = "transaction")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PooledConnectionImpl$transaction$1<R> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f11733a;
    public Serializable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f11735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f11736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11737f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PooledConnectionImpl$transaction$1(m mVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f11736e = mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11735d = obj;
        this.f11737f |= Integer.MIN_VALUE;
        return this.f11736e.g(null, null, this);
    }
}
