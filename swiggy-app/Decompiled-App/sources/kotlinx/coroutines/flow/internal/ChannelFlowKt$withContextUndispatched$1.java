package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.internal.ChannelFlowKt", f = "ChannelFlow.kt", l = {221}, m = "withContextUndispatched", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ChannelFlowKt$withContextUndispatched$1<T, V> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CoroutineContext f87974a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CoroutineContext f87975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f87976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f87977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f87978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f87979g;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f87978f = obj;
        this.f87979g |= Integer.MIN_VALUE;
        return e.b(null, null, null, null, this);
    }
}
