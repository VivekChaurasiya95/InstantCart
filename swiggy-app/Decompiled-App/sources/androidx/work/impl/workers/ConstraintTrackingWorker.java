package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.h0;
import androidx.work.impl.constraints.j;
import androidx.work.impl.constraints.trackers.k;
import androidx.work.impl.model.s;
import androidx.work.impl.model.x;
import androidx.work.m;
import androidx.work.p;
import androidx.work.q;
import androidx.work.r;
import defpackage.e;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "ConstraintUnsatisfiedException", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ConstraintTrackingWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final WorkerParameters f12792g;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker$ConstraintUnsatisfiedException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ConstraintUnsatisfiedException extends CancellationException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12793a;

        public ConstraintUnsatisfiedException(int i2) {
            this.f12793a = i2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.f12792g = workerParameters;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(ConstraintTrackingWorker constraintTrackingWorker, q qVar, j jVar, s sVar, ContinuationImpl continuationImpl) {
        ConstraintTrackingWorker$runWorker$1 constraintTrackingWorker$runWorker$1;
        if (continuationImpl instanceof ConstraintTrackingWorker$runWorker$1) {
            constraintTrackingWorker$runWorker$1 = (ConstraintTrackingWorker$runWorker$1) continuationImpl;
            int i2 = constraintTrackingWorker$runWorker$1.f12796c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                constraintTrackingWorker$runWorker$1.f12796c = i2 - Integer.MIN_VALUE;
            } else {
                constraintTrackingWorker$runWorker$1 = new ConstraintTrackingWorker$runWorker$1(constraintTrackingWorker, continuationImpl);
            }
        } else {
            constraintTrackingWorker$runWorker$1 = new ConstraintTrackingWorker$runWorker$1(constraintTrackingWorker, continuationImpl);
        }
        Object objK = constraintTrackingWorker$runWorker$1.f12795a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = constraintTrackingWorker$runWorker$1.f12796c;
        if (i3 == 0) {
            l.b(objK);
            ConstraintTrackingWorker$runWorker$2 constraintTrackingWorker$runWorker$2 = new ConstraintTrackingWorker$runWorker$2(qVar, jVar, sVar, null);
            constraintTrackingWorker$runWorker$1.f12796c = 1;
            objK = n.k(constraintTrackingWorker$runWorker$2, constraintTrackingWorker$runWorker$1);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objK);
        }
        objK.getClass();
        return objK;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static final Object e(ConstraintTrackingWorker constraintTrackingWorker, ContinuationImpl continuationImpl) {
        ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$1 constraintTrackingWorker$setupAndRunConstraintTrackingWork$1;
        q qVar;
        ConstraintTrackingWorker constraintTrackingWorker2;
        int stopReason;
        WorkerParameters workerParameters = constraintTrackingWorker.f12792g;
        if (continuationImpl instanceof ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$1) {
            constraintTrackingWorker$setupAndRunConstraintTrackingWork$1 = (ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$1) continuationImpl;
            int i2 = constraintTrackingWorker$setupAndRunConstraintTrackingWork$1.f12810e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                constraintTrackingWorker$setupAndRunConstraintTrackingWork$1.f12810e = i2 - Integer.MIN_VALUE;
            } else {
                constraintTrackingWorker$setupAndRunConstraintTrackingWork$1 = new ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$1(constraintTrackingWorker, continuationImpl);
            }
        } else {
            constraintTrackingWorker$setupAndRunConstraintTrackingWork$1 = new ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$1(constraintTrackingWorker, continuationImpl);
        }
        ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$1 constraintTrackingWorker$setupAndRunConstraintTrackingWork$2 = constraintTrackingWorker$setupAndRunConstraintTrackingWork$1;
        Object objD = constraintTrackingWorker$setupAndRunConstraintTrackingWork$2.f12808c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = constraintTrackingWorker$setupAndRunConstraintTrackingWork$2.f12810e;
        if (i3 == 0) {
            l.b(objD);
            String strB = constraintTrackingWorker.getInputData().b("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
            if (strB == null || strB.length() == 0) {
                r.e().c(b.f12820a, "No worker to delegate to.");
                return new m();
            }
            androidx.work.impl.q qVarE = androidx.work.impl.q.e(constraintTrackingWorker.getApplicationContext());
            qVarE.getClass();
            x xVarD = qVarE.f12701c.D();
            String string = constraintTrackingWorker.getId().toString();
            string.getClass();
            s sVarJ = xVarD.j(string);
            if (sVarJ == null) {
                return new m();
            }
            k kVar = qVarE.f12709k;
            kVar.getClass();
            j jVar = new j(kVar);
            if (!jVar.a(sVarJ)) {
                String str = b.f12820a;
                r.e().a(str, "Constraints not met for delegate " + strB + ". Requesting retry.");
                return new androidx.work.n();
            }
            r.e().a(b.f12820a, "Constraints met for delegate ".concat(strB));
            try {
                h0 workerFactory = constraintTrackingWorker.getWorkerFactory();
                Context applicationContext = constraintTrackingWorker.getApplicationContext();
                applicationContext.getClass();
                q qVarB = workerFactory.b(applicationContext, strB, workerParameters);
                androidx.work.impl.utils.taskexecutor.b bVar = workerParameters.f12346h.f12778d;
                bVar.getClass();
                try {
                    z zVarP = n.p(bVar);
                    qVar = qVarB;
                    try {
                        ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$5 constraintTrackingWorker$setupAndRunConstraintTrackingWork$5 = new ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$5(constraintTrackingWorker, qVar, jVar, sVarJ, null);
                        constraintTrackingWorker$setupAndRunConstraintTrackingWork$2.f12807a = constraintTrackingWorker;
                        constraintTrackingWorker$setupAndRunConstraintTrackingWork$2.b = qVar;
                        constraintTrackingWorker$setupAndRunConstraintTrackingWork$2.f12810e = 1;
                        objD = n.D(zVarP, constraintTrackingWorker$setupAndRunConstraintTrackingWork$5, constraintTrackingWorker$setupAndRunConstraintTrackingWork$2);
                        if (objD == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        constraintTrackingWorker2 = constraintTrackingWorker;
                        return (p) objD;
                    } catch (CancellationException e2) {
                        e = e2;
                        constraintTrackingWorker2 = constraintTrackingWorker;
                    }
                } catch (CancellationException e3) {
                    e = e3;
                    qVar = qVarB;
                }
            } catch (Throwable unused) {
                r.e().a(b.f12820a, "No worker to delegate to.");
                qVarE.b.getClass();
                return new m();
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            q qVar2 = constraintTrackingWorker$setupAndRunConstraintTrackingWork$2.b;
            ConstraintTrackingWorker constraintTrackingWorker3 = constraintTrackingWorker$setupAndRunConstraintTrackingWork$2.f12807a;
            try {
                l.b(objD);
                qVar = qVar2;
                constraintTrackingWorker2 = constraintTrackingWorker3;
                try {
                    return (p) objD;
                } catch (CancellationException e4) {
                    e = e4;
                }
            } catch (CancellationException e5) {
                e = e5;
                qVar = qVar2;
                constraintTrackingWorker2 = constraintTrackingWorker3;
            }
        }
        if (constraintTrackingWorker2.isStopped() || (e instanceof ConstraintUnsatisfiedException)) {
            if (Build.VERSION.SDK_INT < 31) {
                stopReason = -512;
            } else if (constraintTrackingWorker2.isStopped()) {
                stopReason = constraintTrackingWorker2.getStopReason();
            } else {
                if (!(e instanceof ConstraintUnsatisfiedException)) {
                    e.f("Unreachable");
                    return null;
                }
                stopReason = ((ConstraintUnsatisfiedException) e).f12793a;
            }
            qVar.stop(stopReason);
        }
        if (e instanceof ConstraintUnsatisfiedException) {
            return new androidx.work.n();
        }
        throw e;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object a(d dVar) {
        Executor backgroundExecutor = getBackgroundExecutor();
        backgroundExecutor.getClass();
        return n.D(n.p(backgroundExecutor), new ConstraintTrackingWorker$doWork$2(this, null), dVar);
    }
}
