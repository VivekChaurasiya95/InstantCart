package coil.intercept;

import coil.fetch.l;
import coil.request.k;
import coil.request.n;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {199}, m = "decode")
@Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class EngineInterceptor$decode$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f13216a;
    public l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public coil.b f13217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f13218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f13219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n f13220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public coil.c f13221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f13223i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ b f13224j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13225k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$decode$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f13224j = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13223i = obj;
        this.f13225k |= Integer.MIN_VALUE;
        return b.a(this.f13224j, null, null, null, null, null, null, this);
    }
}
