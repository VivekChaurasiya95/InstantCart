package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.internal.SafeCollector;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f88072a;
    public final Function2 b;

    public s0(h hVar, Function2 function2) {
        this.f88072a = hVar;
        this.b = function2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        if (((kotlinx.coroutines.flow.s0) r4).b(r0) == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ContinuationImpl continuationImpl) throws Throwable {
        SubscribedFlowCollector$onSubscription$1 subscribedFlowCollector$onSubscription$1;
        Throwable th;
        SafeCollector safeCollector;
        if (continuationImpl instanceof SubscribedFlowCollector$onSubscription$1) {
            subscribedFlowCollector$onSubscription$1 = (SubscribedFlowCollector$onSubscription$1) continuationImpl;
            int i2 = subscribedFlowCollector$onSubscription$1.f87946d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                subscribedFlowCollector$onSubscription$1.f87946d = i2 - Integer.MIN_VALUE;
            } else {
                subscribedFlowCollector$onSubscription$1 = new SubscribedFlowCollector$onSubscription$1(this, continuationImpl);
            }
        } else {
            subscribedFlowCollector$onSubscription$1 = new SubscribedFlowCollector$onSubscription$1(this, continuationImpl);
        }
        Object obj = subscribedFlowCollector$onSubscription$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = subscribedFlowCollector$onSubscription$1.f87946d;
        h hVar = this.f88072a;
        if (i3 != 0) {
            if (i3 == 1) {
                safeCollector = subscribedFlowCollector$onSubscription$1.f87944a;
                try {
                    kotlin.l.b(obj);
                    safeCollector.releaseIntercepted();
                    if (hVar instanceof s0) {
                        return Unit.f87273a;
                    }
                    subscribedFlowCollector$onSubscription$1.f87944a = null;
                    subscribedFlowCollector$onSubscription$1.f87946d = 2;
                } catch (Throwable th2) {
                    th = th2;
                    safeCollector.releaseIntercepted();
                    throw th;
                }
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        SafeCollector safeCollector2 = new SafeCollector(hVar, subscribedFlowCollector$onSubscription$1.getContext());
        try {
            Function2 function2 = this.b;
            subscribedFlowCollector$onSubscription$1.f87944a = safeCollector2;
            subscribedFlowCollector$onSubscription$1.f87946d = 1;
            if (function2.invoke(safeCollector2, subscribedFlowCollector$onSubscription$1) != coroutineSingletons) {
                safeCollector = safeCollector2;
                safeCollector.releaseIntercepted();
                if (hVar instanceof s0) {
                    return Unit.f87273a;
                }
                subscribedFlowCollector$onSubscription$1.f87944a = null;
                subscribedFlowCollector$onSubscription$1.f87946d = 2;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            th = th3;
            safeCollector = safeCollector2;
            safeCollector.releaseIntercepted();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        return this.f88072a.emit(obj, dVar);
    }
}
