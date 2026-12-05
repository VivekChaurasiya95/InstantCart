package org.mobilenativefoundation.store.store5.impl;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import org.mobilenativefoundation.store.multicast5.j;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.store5.impl.FetcherController$acquireFetcher$2", f = "FetcherController.kt", l = {170}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Network", "Lkotlinx/coroutines/d0;", "Lorg/mobilenativefoundation/store/multicast5/j;", "Lorg/mobilenativefoundation/store/store5/m;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lorg/mobilenativefoundation/store/multicast5/j;"}, k = 3, mv = {2, 0, 0})
final class FetcherController$acquireFetcher$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super j>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f90519a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f90520c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetcherController$acquireFetcher$2(a aVar, Object obj, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f90520c = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FetcherController$acquireFetcher$2(this.b, this.f90520c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FetcherController$acquireFetcher$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f90519a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        e eVar = (e) this.b.b;
        this.f90519a = 1;
        Object objA = eVar.a(this.f90520c, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
