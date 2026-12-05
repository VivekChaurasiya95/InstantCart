package androidx.work.impl;

import android.content.Context;
import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.work.impl.WorkerWrapper$runWorker$result$1", f = "WorkerWrapper.kt", l = {MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 311}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/work/p;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroidx/work/p;"}, k = 3, mv = {1, 8, 0})
final class WorkerWrapper$runWorker$result$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super androidx.work.p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12414a;
    public final /* synthetic */ c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.work.q f12415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.utils.s f12416d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkerWrapper$runWorker$result$1(c0 c0Var, androidx.work.q qVar, androidx.work.impl.utils.s sVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = c0Var;
        this.f12415c = qVar;
        this.f12416d = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new WorkerWrapper$runWorker$result$1(this.b, this.f12415c, this.f12416d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WorkerWrapper$runWorker$result$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WorkerWrapper$runWorker$result$1 workerWrapper$runWorker$result$1;
        c0 c0Var = this.b;
        androidx.work.impl.model.s sVar = c0Var.f12503a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f12414a;
        androidx.work.q qVar = this.f12415c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Context context = c0Var.b;
            androidx.work.impl.utils.taskexecutor.c cVar = c0Var.f12506e;
            this.f12414a = 1;
            workerWrapper$runWorker$result$1 = this;
            if (androidx.work.impl.utils.r.a(context, sVar, qVar, this.f12416d, cVar, workerWrapper$runWorker$result$1) != coroutineSingletons) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        workerWrapper$runWorker$result$1 = this;
        String str = d0.f12575a;
        androidx.work.r.e().a(str, "Starting work for " + sVar.f12655c);
        com.google.common.util.concurrent.j jVarStartWork = qVar.startWork();
        jVarStartWork.getClass();
        workerWrapper$runWorker$result$1.f12414a = 2;
        Object objA = d0.a(jVarStartWork, qVar, workerWrapper$runWorker$result$1);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
