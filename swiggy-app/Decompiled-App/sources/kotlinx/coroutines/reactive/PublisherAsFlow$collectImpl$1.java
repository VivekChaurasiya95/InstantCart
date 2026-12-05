package kotlinx.coroutines.reactive;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.reactive.PublisherAsFlow", f = "ReactiveFlow.kt", l = {89, 91}, m = "collectImpl", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PublisherAsFlow$collectImpl$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.flow.h f88187a;
    public h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f88188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f88189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f88190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f88191f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublisherAsFlow$collectImpl$1(f fVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f88190e = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f88189d = obj;
        this.f88191f |= Integer.MIN_VALUE;
        return this.f88190e.j(null, this);
    }
}
