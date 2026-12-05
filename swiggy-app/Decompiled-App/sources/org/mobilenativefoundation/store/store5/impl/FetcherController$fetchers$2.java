package org.mobilenativefoundation.store.store5.impl;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import org.mobilenativefoundation.store.multicast5.j;
import org.mobilenativefoundation.store.multicast5.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.store5.impl.FetcherController$fetchers$2", f = "FetcherController.kt", l = {135}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0003\u001a\u00028\u00002\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00050\u0004H\n"}, d2 = {"", "Key", "Network", "<unused var>", "Lorg/mobilenativefoundation/store/multicast5/j;", "Lorg/mobilenativefoundation/store/store5/m;", "multicaster", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
final class FetcherController$fetchers$2 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f90531a;
    public /* synthetic */ j b;

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FetcherController$fetchers$2 fetcherController$fetchers$2 = new FetcherController$fetchers$2(3, (kotlin.coroutines.d) obj3);
        fetcherController$fetchers$2.b = (j) obj2;
        return fetcherController$fetchers$2.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f90531a;
        if (i2 == 0) {
            l.b(obj);
            j jVar = this.b;
            this.f90531a = 1;
            Object objD = ((n) jVar.f90484d.getF87262a()).f90498c.d(this);
            if (objD != coroutineSingletons) {
                objD = Unit.f87273a;
            }
            if (objD != coroutineSingletons) {
                objD = Unit.f87273a;
            }
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
