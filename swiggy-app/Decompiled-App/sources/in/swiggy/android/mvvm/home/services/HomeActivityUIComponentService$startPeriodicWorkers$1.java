package in.swiggy.android.mvvm.home.services;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.work.WorkInfo$State;
import androidx.work.impl.q;
import in.swiggy.android.commons.utils.w;
import in.swiggy.swiggylytics.core.jobs.EventWorkersCommonTask;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.services.HomeActivityUIComponentService$startPeriodicWorkers$1", f = "HomeActivityUIComponentService.kt", l = {1461}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityUIComponentService$startPeriodicWorkers$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57638a;
    public final /* synthetic */ o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UUID f57639c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityUIComponentService$startPeriodicWorkers$1(o oVar, UUID uuid, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = oVar;
        this.f57639c = uuid;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityUIComponentService$startPeriodicWorkers$1(this.b, this.f57639c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityUIComponentService$startPeriodicWorkers$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WorkInfo$State workInfo$State;
        AppCompatActivity appCompatActivity = this.b.f57674a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57638a;
        String strName = null;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                Context applicationContext = appCompatActivity.getApplicationContext();
                applicationContext.getClass();
                q qVarE = q.e(applicationContext);
                qVarE.getClass();
                kotlinx.coroutines.flow.g gVarD = com.payu.crashlogger.e.D(qVarE.f12701c.D(), this.f57639c);
                HomeActivityUIComponentService$startPeriodicWorkers$1$workInfo$1 homeActivityUIComponentService$startPeriodicWorkers$1$workInfo$1 = new HomeActivityUIComponentService$startPeriodicWorkers$1$workInfo$1(2, null);
                this.f57638a = 1;
                obj = kotlinx.coroutines.flow.i.l(gVarD, homeActivityUIComponentService$startPeriodicWorkers$1$workInfo$1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            androidx.work.d0 d0Var = (androidx.work.d0) obj;
            ConcurrentHashMap concurrentHashMap = EventWorkersCommonTask.f85571a;
            Context applicationContext2 = appCompatActivity.getApplicationContext();
            applicationContext2.getClass();
            if (d0Var != null && (workInfo$State = d0Var.b) != null) {
                strName = workInfo$State.name();
            }
            if (strName == null) {
                strName = "";
            }
            EventWorkersCommonTask.d(applicationContext2, "schedule_early_tag", strName);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            w.l("HomeActUICompService", new Throwable(defpackage.w.k("startPeriodicWorkers() Exception ", e3.getMessage())));
        }
        return Unit.f87273a;
    }
}
