package in.swiggy.android.dash.feedback;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.e;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.commons.utils.gson.c;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B-\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/dash/feedback/DashFeedbackWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/commons/utils/gson/c;", "gson", "Lin/swiggy/android/tejas/feature/feedback/b;", "feedbackManager", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/commons/utils/gson/c;Lin/swiggy/android/tejas/feature/feedback/b;)V", "dash"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DashFeedbackWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f40789g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.feedback.b f40790h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashFeedbackWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull c cVar, @NotNull in.swiggy.android.tejas.feature.feedback.b bVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        cVar.getClass();
        bVar.getClass();
        this.f40789g = cVar;
        this.f40790h = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(d dVar) throws Throwable {
        DashFeedbackWorker$doWork$1 dashFeedbackWorker$doWork$1;
        if (dVar instanceof DashFeedbackWorker$doWork$1) {
            dashFeedbackWorker$doWork$1 = (DashFeedbackWorker$doWork$1) dVar;
            int i2 = dashFeedbackWorker$doWork$1.f40792c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dashFeedbackWorker$doWork$1.f40792c = i2 - Integer.MIN_VALUE;
            } else {
                dashFeedbackWorker$doWork$1 = new DashFeedbackWorker$doWork$1(this, (ContinuationImpl) dVar);
            }
        } else {
            dashFeedbackWorker$doWork$1 = new DashFeedbackWorker$doWork$1(this, (ContinuationImpl) dVar);
        }
        Object objD = dashFeedbackWorker$doWork$1.f40791a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dashFeedbackWorker$doWork$1.f40792c;
        if (i3 == 0) {
            l.b(objD);
            z zVarR0 = f.b().R0();
            DashFeedbackWorker$doWork$2 dashFeedbackWorker$doWork$2 = new DashFeedbackWorker$doWork$2(this, null);
            dashFeedbackWorker$doWork$1.f40792c = 1;
            objD = n.D(zVarR0, dashFeedbackWorker$doWork$2, dashFeedbackWorker$doWork$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objD);
        }
        objD.getClass();
        return objD;
    }
}
