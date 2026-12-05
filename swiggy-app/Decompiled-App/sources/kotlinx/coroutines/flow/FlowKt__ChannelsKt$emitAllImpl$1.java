package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", l = {32, 33}, m = "emitAllImpl$FlowKt__ChannelsKt", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FlowKt__ChannelsKt$emitAllImpl$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f87791a;
    public kotlinx.coroutines.channels.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlinx.coroutines.channels.a f87792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f87793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f87794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f87795f;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f87794e = obj;
        this.f87795f |= Integer.MIN_VALUE;
        return k.e(null, null, false, this);
    }
}
