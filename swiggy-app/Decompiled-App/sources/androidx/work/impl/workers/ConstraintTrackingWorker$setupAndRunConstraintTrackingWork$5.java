package androidx.work.impl.workers;

import androidx.work.impl.constraints.j;
import androidx.work.impl.model.s;
import androidx.work.p;
import androidx.work.q;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.work.impl.workers.ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$5", f = "ConstraintTrackingWorker.kt", l = {98}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/work/p;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroidx/work/p;"}, k = 3, mv = {1, 8, 0})
final class ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$5 extends SuspendLambda implements Function2<d0, d<? super p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12811a;
    public final /* synthetic */ ConstraintTrackingWorker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f12812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f12813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f12814e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$5(ConstraintTrackingWorker constraintTrackingWorker, q qVar, j jVar, s sVar, d dVar) {
        super(2, dVar);
        this.b = constraintTrackingWorker;
        this.f12812c = qVar;
        this.f12813d = jVar;
        this.f12814e = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$5(this.b, this.f12812c, this.f12813d, this.f12814e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$5) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f12811a;
        if (i2 == 0) {
            l.b(obj);
            this.f12811a = 1;
            Object objD = ConstraintTrackingWorker.d(this.b, this.f12812c, this.f12813d, this.f12814e, this);
            return objD == coroutineSingletons ? coroutineSingletons : objD;
        }
        if (i2 == 1) {
            l.b(obj);
            return obj;
        }
        e.f("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
