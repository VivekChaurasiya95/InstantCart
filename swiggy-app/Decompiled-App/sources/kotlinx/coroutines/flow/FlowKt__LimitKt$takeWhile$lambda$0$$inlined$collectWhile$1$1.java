package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1", f = "Limit.kt", l = {142, 143}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FlowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f87861a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f87862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f87863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f87864e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1(t tVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f87862c = tVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f87861a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f87862c.emit(null, this);
    }
}
