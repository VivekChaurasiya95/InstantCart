package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1", f = "Builders.kt", l = {113}, m = "collect", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f87785a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f87786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f87787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f87788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f87789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f87790g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1$1(j jVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f87786c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f87785a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f87786c.collect(null, this);
    }
}
