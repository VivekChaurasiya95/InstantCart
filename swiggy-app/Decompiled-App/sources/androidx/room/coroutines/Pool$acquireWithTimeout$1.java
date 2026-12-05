package androidx.room.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.room.coroutines.Pool", f = "ConnectionPoolImpl.kt", l = {209}, m = "acquireWithTimeout-KLykuaI")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class Pool$acquireWithTimeout$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f11714a;
    public Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ref$ObjectRef f11715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f11716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f11717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f11718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11719g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Pool$acquireWithTimeout$1(h hVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f11718f = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11717e = obj;
        this.f11719g |= Integer.MIN_VALUE;
        return this.f11718f.b(0L, null, this);
    }
}
