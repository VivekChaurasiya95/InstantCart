package org.mobilenativefoundation.store.multicast5;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f90485a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k(Object obj, int i2) {
        this.f90485a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ac, code lost:
    
        if (r9.w(r0) == r10) goto L39;
     */
    @Override // kotlinx.coroutines.flow.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        SharedFlowProducer$collectionJob$1$2$emit$1 sharedFlowProducer$collectionJob$1$2$emit$1;
        t tVar;
        Multicaster$newDownstream$2$invokeSuspend$$inlined$transform$1$1$1 multicaster$newDownstream$2$invokeSuspend$$inlined$transform$1$1$1;
        e eVar;
        int i2 = this.f90485a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                if (dVar instanceof SharedFlowProducer$collectionJob$1$2$emit$1) {
                    sharedFlowProducer$collectionJob$1$2$emit$1 = (SharedFlowProducer$collectionJob$1$2$emit$1) dVar;
                    int i3 = sharedFlowProducer$collectionJob$1$2$emit$1.f90454d;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        sharedFlowProducer$collectionJob$1$2$emit$1.f90454d = i3 - Integer.MIN_VALUE;
                    } else {
                        sharedFlowProducer$collectionJob$1$2$emit$1 = new SharedFlowProducer$collectionJob$1$2$emit$1(this, dVar);
                    }
                } else {
                    sharedFlowProducer$collectionJob$1$2$emit$1 = new SharedFlowProducer$collectionJob$1$2$emit$1(this, dVar);
                }
                Object obj3 = sharedFlowProducer$collectionJob$1$2$emit$1.b;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i4 = sharedFlowProducer$collectionJob$1$2$emit$1.f90454d;
                if (i4 != 0) {
                    if (i4 == 1) {
                        tVar = sharedFlowProducer$collectionJob$1$2$emit$1.f90452a;
                        kotlin.l.b(obj3);
                    } else {
                        if (i4 != 2) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kotlin.l.b(obj3);
                    }
                    return Unit.f87273a;
                }
                kotlin.l.b(obj3);
                t tVar2 = new t();
                Function2 function2 = ((l) obj2).b;
                e eVar2 = new e(obj, tVar2);
                sharedFlowProducer$collectionJob$1$2$emit$1.f90452a = tVar2;
                sharedFlowProducer$collectionJob$1$2$emit$1.f90454d = 1;
                if (((StoreChannelManager$Actor$newProducer$1) function2).invoke(eVar2, sharedFlowProducer$collectionJob$1$2$emit$1) != coroutineSingletons) {
                    tVar = tVar2;
                }
                return coroutineSingletons;
                sharedFlowProducer$collectionJob$1$2$emit$1.f90452a = null;
                sharedFlowProducer$collectionJob$1$2$emit$1.f90454d = 2;
                break;
            default:
                if (dVar instanceof Multicaster$newDownstream$2$invokeSuspend$$inlined$transform$1$1$1) {
                    multicaster$newDownstream$2$invokeSuspend$$inlined$transform$1$1$1 = (Multicaster$newDownstream$2$invokeSuspend$$inlined$transform$1$1$1) dVar;
                    int i5 = multicaster$newDownstream$2$invokeSuspend$$inlined$transform$1$1$1.b;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        multicaster$newDownstream$2$invokeSuspend$$inlined$transform$1$1$1.b = i5 - Integer.MIN_VALUE;
                    } else {
                        multicaster$newDownstream$2$invokeSuspend$$inlined$transform$1$1$1 = new Multicaster$newDownstream$2$invokeSuspend$$inlined$transform$1$1$1(this, dVar);
                    }
                } else {
                    multicaster$newDownstream$2$invokeSuspend$$inlined$transform$1$1$1 = new Multicaster$newDownstream$2$invokeSuspend$$inlined$transform$1$1$1(this, dVar);
                }
                Object obj4 = multicaster$newDownstream$2$invokeSuspend$$inlined$transform$1$1$1.f90439a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i6 = multicaster$newDownstream$2$invokeSuspend$$inlined$transform$1$1$1.b;
                if (i6 == 0) {
                    kotlin.l.b(obj4);
                    eVar = (e) obj;
                    Object obj5 = eVar.f90479a;
                    multicaster$newDownstream$2$invokeSuspend$$inlined$transform$1$1$1.f90441d = eVar;
                    multicaster$newDownstream$2$invokeSuspend$$inlined$transform$1$1$1.b = 1;
                    if (((kotlinx.coroutines.flow.h) obj2).emit(obj5, multicaster$newDownstream$2$invokeSuspend$$inlined$transform$1$1$1) == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (i6 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    eVar = multicaster$newDownstream$2$invokeSuspend$$inlined$transform$1$1$1.f90441d;
                    kotlin.l.b(obj4);
                }
                t tVar3 = eVar.b;
                Unit unit = Unit.f87273a;
                tVar3.W(unit);
                return unit;
        }
    }
}
