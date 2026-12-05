package in.swiggy.android.instamart.store;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.store.InstamartSearchStoreManager", f = "InstamartSearchStoreManager.kt", l = {149}, m = "getActiveAPIResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartSearchStoreManager$getActiveAPIResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f54123a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54124c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartSearchStoreManager$getActiveAPIResponse$1(j jVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f54123a = obj;
        this.f54124c |= Integer.MIN_VALUE;
        return this.b.e(null, null, this);
    }
}
