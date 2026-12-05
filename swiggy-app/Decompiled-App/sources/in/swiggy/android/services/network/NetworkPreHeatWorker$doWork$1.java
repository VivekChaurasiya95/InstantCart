package in.swiggy.android.services.network;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.services.network.NetworkPreHeatWorker", f = "NetworkPreHeatWorker.kt", l = {78}, m = "doWork", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class NetworkPreHeatWorker$doWork$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f64397a;
    public final /* synthetic */ NetworkPreHeatWorker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f64398c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkPreHeatWorker$doWork$1(NetworkPreHeatWorker networkPreHeatWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = networkPreHeatWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f64397a = obj;
        this.f64398c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
