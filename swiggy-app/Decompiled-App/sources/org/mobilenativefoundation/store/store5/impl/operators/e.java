package org.mobilenativefoundation.store.store5.impl.operators;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {
    public static final g a(q qVar, q qVar2) {
        FlowMergeKt$merge$1 flowMergeKt$merge$1 = new FlowMergeKt$merge$1(qVar, qVar2, null);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f87364a;
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        return i.e(new kotlinx.coroutines.flow.c(flowMergeKt$merge$1, emptyCoroutineContext, -2, bufferOverflow), 0, bufferOverflow);
    }
}
