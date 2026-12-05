package coil3.intercept;

import coil3.request.f;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {126, 130, 148}, m = "execute", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class EngineInterceptor$execute$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f13618a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public coil3.f f13619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ref$ObjectRef f13620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ref$ObjectRef f13621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Ref$ObjectRef f13622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ref$ObjectRef f13623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f13624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b f13625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13626j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$execute$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f13625i = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13624h = obj;
        this.f13626j |= Integer.MIN_VALUE;
        return b.b(this.f13625i, null, null, null, null, this);
    }
}
