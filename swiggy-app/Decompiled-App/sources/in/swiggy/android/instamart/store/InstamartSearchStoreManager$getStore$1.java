package in.swiggy.android.instamart.store;

import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.store.InstamartSearchStoreManager", f = "InstamartSearchStoreManager.kt", l = {MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR}, m = "getStore", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartSearchStoreManager$getStore$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.instamart.api.b f54125a;
    public kotlinx.coroutines.sync.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f54126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f54127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f54128e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartSearchStoreManager$getStore$1(j jVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f54127d = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f54126c = obj;
        this.f54128e |= Integer.MIN_VALUE;
        return this.f54127d.f(null, this);
    }
}
