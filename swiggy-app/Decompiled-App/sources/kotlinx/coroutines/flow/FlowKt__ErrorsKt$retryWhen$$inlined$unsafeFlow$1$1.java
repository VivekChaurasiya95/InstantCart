package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1", f = "Errors.kt", l = {116, 118}, m = "collect", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f87846a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f87847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f87848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Throwable f87849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f87850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f87851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f87852h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$1(n nVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f87847c = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f87846a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f87847c.collect(null, this);
    }
}
