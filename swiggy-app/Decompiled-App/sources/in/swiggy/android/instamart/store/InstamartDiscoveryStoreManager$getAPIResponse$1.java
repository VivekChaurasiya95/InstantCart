package in.swiggy.android.instamart.store;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.store.InstamartDiscoveryStoreManager", f = "InstamartDiscoveryStoreManager.kt", l = {58, 61, 61, SkeinParameters.PARAM_TYPE_OUTPUT, SkeinParameters.PARAM_TYPE_OUTPUT, 65, 66, 67}, m = "getAPIResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartDiscoveryStoreManager$getAPIResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.instamart.models.f f54098a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f54099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f54100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f54101e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartDiscoveryStoreManager$getAPIResponse$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f54100d = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f54099c = obj;
        this.f54101e |= Integer.MIN_VALUE;
        return this.f54100d.a(null, this);
    }
}
