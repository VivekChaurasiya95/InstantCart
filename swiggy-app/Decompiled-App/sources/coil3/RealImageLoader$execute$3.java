package coil3;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.RealImageLoader", f = "RealImageLoader.kt", l = {118, 130, 134}, m = "execute", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class RealImageLoader$execute$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public coil3.request.m f13439a;
    public coil3.request.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f13440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f13441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13442e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f13443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o f13444g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13445h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealImageLoader$execute$3(o oVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f13444g = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13443f = obj;
        this.f13445h |= Integer.MIN_VALUE;
        return this.f13444g.a(null, 0, this);
    }
}
