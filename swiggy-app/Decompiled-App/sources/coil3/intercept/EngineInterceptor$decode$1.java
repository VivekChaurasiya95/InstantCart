package coil3.intercept;

import coil3.fetch.k;
import coil3.request.f;
import coil3.request.l;
import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE}, m = "decode", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class EngineInterceptor$decode$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f13609a;
    public coil3.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f13610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f13611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f13612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public coil3.f f13613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13614g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f13615h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b f13616i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13617j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$decode$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f13616i = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13615h = obj;
        this.f13617j |= Integer.MIN_VALUE;
        return b.a(this.f13616i, null, null, null, null, null, null, this);
    }
}
