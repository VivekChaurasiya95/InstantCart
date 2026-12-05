package in.swiggy.android.feature.ozone;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.ozone.OzoneTokenFetchAndRefreshManager", f = "OzoneTokenFetchAndRefreshManager.kt", l = {156}, m = "refreshAccessTokenHandling", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f49658a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f49659c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f49658a = obj;
        this.f49659c |= Integer.MIN_VALUE;
        return this.b.d(null, this);
    }
}
