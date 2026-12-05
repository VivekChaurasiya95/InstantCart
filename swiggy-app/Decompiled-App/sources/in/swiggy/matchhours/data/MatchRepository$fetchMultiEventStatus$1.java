package in.swiggy.matchhours.data;

import in.swiggy.android.tejas.feature.matchhours.e;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "in.swiggy.matchhours.data.MatchRepository", f = "MatchRepository.kt", l = {57, 74}, m = "fetchMultiEventStatus", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MatchRepository$fetchMultiEventStatus$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f85087a;
    public Ref$ObjectRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f85088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f85089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f85090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f85091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f85092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f85093h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchRepository$fetchMultiEventStatus$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f85092g = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f85091f = obj;
        this.f85093h |= Integer.MIN_VALUE;
        return this.f85092g.b(null, false, null, this);
    }
}
