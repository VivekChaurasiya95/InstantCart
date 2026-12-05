package in.swiggy.android.feature.ozone;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.ozone.OzoneTokenFetchAndRefreshManager", f = "OzoneTokenFetchAndRefreshManager.kt", l = {196, 64, 67, 71}, m = "fetchAndRefreshTokens", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OzoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f49648a;
    public kotlinx.coroutines.sync.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f49649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f49650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f49651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f49652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f49653g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OzoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f49652f = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f49651e = obj;
        this.f49653g |= Integer.MIN_VALUE;
        return this.f49652f.b(null, this);
    }
}
