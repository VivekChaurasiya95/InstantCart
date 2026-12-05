package org.mobilenativefoundation.store.multicast5;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.multicast5.SharedFlowProducer$start$1", f = "SharedFlowProducer.kt", l = {72, 77, 77}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 0, 0})
final class SharedFlowProducer$start$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f90455a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f90456c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedFlowProducer$start$1(l lVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f90456c = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SharedFlowProducer$start$1(this.f90456c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SharedFlowProducer$start$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        if (r7 == r2) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005a, code lost:
    
        if (((org.mobilenativefoundation.store.multicast5.StoreChannelManager$Actor$newProducer$1) r1).invoke(r3, r7) == r2) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        l lVar = this.f90456c;
        Function2 function2 = lVar.b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        try {
            try {
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    u1 u1Var = lVar.f90487c;
                    this.b = 1;
                    if (u1Var.M(this) != obj2) {
                    }
                    return obj2;
                }
                if (i2 == 1) {
                    kotlin.l.b(obj);
                } else {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th = this.f90455a;
                        try {
                            kotlin.l.b(obj);
                            throw th;
                        } catch (ClosedSendChannelException unused) {
                            throw th;
                        }
                    }
                    kotlin.l.b(obj);
                }
                return Unit.f87273a;
                Object dVar = new d(lVar);
                this.b = 2;
                function2 = (StoreChannelManager$Actor$newProducer$1) function2;
                this = function2.invoke(dVar, this);
            } catch (Throwable th2) {
                try {
                    Object dVar2 = new d(lVar);
                    this.f90455a = th2;
                    this.b = 3;
                } catch (ClosedSendChannelException unused2) {
                }
            }
        } catch (ClosedSendChannelException unused3) {
        }
        throw th2;
    }
}
