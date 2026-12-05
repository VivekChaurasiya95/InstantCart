package coil3.intercept;

import coil3.request.f;
import coil3.request.l;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {169}, m = RemoteConfigComponent.FETCH_FILE_NAME, v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class EngineInterceptor$fetch$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public coil3.d f13634a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f13635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f13636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public coil3.f f13637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f13639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b f13640h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13641i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$fetch$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f13640h = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13639g = obj;
        this.f13641i |= Integer.MIN_VALUE;
        return this.f13640h.c(null, null, null, null, null, this);
    }
}
