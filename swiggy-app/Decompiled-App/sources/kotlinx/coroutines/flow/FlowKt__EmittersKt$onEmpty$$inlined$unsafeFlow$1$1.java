package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.internal.SafeCollector;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {113, 121}, m = "collect", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f87821a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f87822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f87823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ref$BooleanRef f87824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SafeCollector f87825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f87826g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1(o oVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f87822c = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f87821a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f87822c.collect(null, this);
    }
}
