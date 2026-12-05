package coil3.network;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", l = {184, 199}, m = "writeToDiskCache", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class NetworkFetcher$writeToDiskCache$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public coil3.disk.g f13711a;
    public m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f13712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.airbnb.lottie.network.d f13713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f13714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f13715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13716g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkFetcher$writeToDiskCache$1(j jVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f13715f = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13714e = obj;
        this.f13716g |= Integer.MIN_VALUE;
        return j.d(this.f13715f, null, null, null, this);
    }
}
