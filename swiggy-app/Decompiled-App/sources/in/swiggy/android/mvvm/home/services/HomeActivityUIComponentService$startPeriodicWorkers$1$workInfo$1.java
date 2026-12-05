package in.swiggy.android.mvvm.home.services;

import androidx.work.d0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.services.HomeActivityUIComponentService$startPeriodicWorkers$1$workInfo$1", f = "HomeActivityUIComponentService.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/work/d0;", "workInfo", "", "<anonymous>", "(Landroidx/work/d0;)Z"}, k = 3, mv = {2, 2, 0})
final class HomeActivityUIComponentService$startPeriodicWorkers$1$workInfo$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f57640a;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeActivityUIComponentService$startPeriodicWorkers$1$workInfo$1 homeActivityUIComponentService$startPeriodicWorkers$1$workInfo$1 = new HomeActivityUIComponentService$startPeriodicWorkers$1$workInfo$1(2, dVar);
        homeActivityUIComponentService$startPeriodicWorkers$1$workInfo$1.f57640a = obj;
        return homeActivityUIComponentService$startPeriodicWorkers$1$workInfo$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityUIComponentService$startPeriodicWorkers$1$workInfo$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f57640a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        return Boolean.valueOf(d0Var != null && d0Var.b.isFinished());
    }
}
