package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes3.dex */
public interface p extends kotlinx.coroutines.flow.g {
    static /* synthetic */ kotlinx.coroutines.flow.g b(p pVar, CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow, int i3) {
        if ((i3 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f87364a;
        }
        if ((i3 & 2) != 0) {
            i2 = -3;
        }
        if ((i3 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return pVar.c(coroutineContext, i2, bufferOverflow);
    }

    kotlinx.coroutines.flow.g c(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow);
}
