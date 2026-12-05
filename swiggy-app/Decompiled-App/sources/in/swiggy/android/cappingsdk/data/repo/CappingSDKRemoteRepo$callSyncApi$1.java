package in.swiggy.android.cappingsdk.data.repo;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.cappingsdk.data.repo.CappingSDKRemoteRepo", f = "CappingSDKRemoteRepo.kt", l = {75, 77}, m = "callSyncApi", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CappingSDKRemoteRepo$callSyncApi$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f30902a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30903c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CappingSDKRemoteRepo$callSyncApi$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f30902a = obj;
        this.f30903c |= Integer.MIN_VALUE;
        return b.a(this.b, null, this);
    }
}
