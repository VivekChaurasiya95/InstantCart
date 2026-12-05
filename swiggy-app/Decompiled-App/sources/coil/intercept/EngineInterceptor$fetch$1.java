package coil.intercept;

import coil.request.k;
import coil.request.n;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {165}, m = RemoteConfigComponent.FETCH_FILE_NAME)
@Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class EngineInterceptor$fetch$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f13243a;
    public coil.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f13244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f13245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f13246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public coil.c f13247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f13249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b f13250i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13251j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$fetch$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f13250i = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13249h = obj;
        this.f13251j |= Integer.MIN_VALUE;
        return this.f13250i.c(null, null, null, null, null, this);
    }
}
