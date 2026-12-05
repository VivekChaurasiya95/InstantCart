package in.swiggy.android.instamart.store;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.store.InstamartDiscoveryStoreManager", f = "InstamartDiscoveryStoreManager.kt", l = {165}, m = "getStore", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartDiscoveryStoreManager$getStore$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.instamart.api.b f54102a;
    public kotlinx.coroutines.sync.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f54103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f54104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f54105e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartDiscoveryStoreManager$getStore$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f54104d = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f54103c = obj;
        this.f54105e |= Integer.MIN_VALUE;
        return this.f54104d.c(null, this);
    }
}
