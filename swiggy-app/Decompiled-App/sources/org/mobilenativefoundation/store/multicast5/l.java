package org.mobilenativefoundation.store.multicast5;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.flow.o;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f90486a;
    public final Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u1 f90487c = kotlinx.coroutines.n.w(b1.f87717a, null, CoroutineStart.LAZY, new SharedFlowProducer$collectionJob$1(this, null), 1);

    public l(Function2 function2, o oVar) {
        this.f90486a = oVar;
        this.b = function2;
    }
}
