package coil3.network;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", l = {84, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, 139}, m = "doFetch", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class NetworkFetcher$doFetch$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$ObjectRef f13696a;
    public Ref$ObjectRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f13697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f13698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13699e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkFetcher$doFetch$1(j jVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f13698d = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13697c = obj;
        this.f13699e |= Integer.MIN_VALUE;
        return j.b(this.f13698d, this);
    }
}
