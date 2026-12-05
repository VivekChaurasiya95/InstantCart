package in.swiggy.android.cappingsdk.data.repo;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$LongRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.cappingsdk.data.repo.CappingSDKRemoteRepo", f = "CappingSDKRemoteRepo.kt", l = {111, 117, 120}, m = "retry", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CappingSDKRemoteRepo$retry$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30904a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f30908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f30909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function1 f30910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Ref$LongRef f30911i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f30912j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ b f30913k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f30914l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CappingSDKRemoteRepo$retry$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f30913k = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f30912j = obj;
        this.f30914l |= Integer.MIN_VALUE;
        return this.f30913k.c(0, 0L, 0L, 0, null, this);
    }
}
