package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class j {
    public static final Object a(n nVar, Object obj) {
        Object objG = ((m) nVar).f87766d.g(obj);
        if (objG instanceof g) {
            return ((h) kotlinx.coroutines.n.z(EmptyCoroutineContext.f87364a, new ChannelsKt__ChannelsKt$trySendBlocking$2(nVar, obj, null))).f87762a;
        }
        return Unit.f87273a;
    }
}
