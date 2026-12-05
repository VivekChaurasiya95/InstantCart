package in.swiggy.android.feature.dynamicAppIcon;

import android.app.Activity;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.m;
import androidx.work.p;
import in.juspay.hyperutil.constants.LogLevel;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commons.utils.s;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000bB%\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lin/swiggy/android/feature/dynamicAppIcon/AppIconSchedulerWorker;", "Landroidx/work/CoroutineWorker;", "Lin/swiggy/android/commons/utils/s;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "Lin/swiggy/android/feature/dynamicAppIcon/d;", "appIconController", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/feature/dynamicAppIcon/d;)V", "com/facebook/appevents/f", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AppIconSchedulerWorker extends CoroutineWorker implements s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f48610g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f48611h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppIconSchedulerWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull d dVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        dVar.getClass();
        this.f48610g = in.swiggy.android.commons.utils.f.b();
        this.f48611h = dVar;
    }

    @Override // in.swiggy.android.commons.utils.s
    public final b0 L1() {
        return this.f48610g.L1();
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z R0() {
        return this.f48610g.R0();
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z Z2() {
        return this.f48610g.Z2();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(kotlin.coroutines.d dVar) throws Throwable {
        AppIconSchedulerWorker$doWork$1 appIconSchedulerWorker$doWork$1;
        String simpleName;
        Activity activityM;
        if (dVar instanceof AppIconSchedulerWorker$doWork$1) {
            appIconSchedulerWorker$doWork$1 = (AppIconSchedulerWorker$doWork$1) dVar;
            int i2 = appIconSchedulerWorker$doWork$1.f48613c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                appIconSchedulerWorker$doWork$1.f48613c = i2 - Integer.MIN_VALUE;
            } else {
                appIconSchedulerWorker$doWork$1 = new AppIconSchedulerWorker$doWork$1(this, (ContinuationImpl) dVar);
            }
        } else {
            appIconSchedulerWorker$doWork$1 = new AppIconSchedulerWorker$doWork$1(this, (ContinuationImpl) dVar);
        }
        Object objD = appIconSchedulerWorker$doWork$1.f48612a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = appIconSchedulerWorker$doWork$1.f48613c;
        try {
            if (i3 == 0) {
                l.b(objD);
                Context applicationContext = getApplicationContext();
                CommonAppApplication commonAppApplication = applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null;
                boolean z = false;
                if (commonAppApplication != null && commonAppApplication.S) {
                    z = true;
                }
                if (commonAppApplication == null || (activityM = commonAppApplication.m()) == null) {
                    simpleName = null;
                } else {
                    if (activityM.isFinishing() || activityM.isDestroyed()) {
                        activityM = null;
                    }
                    if (activityM != null) {
                        simpleName = activityM.getClass().getSimpleName();
                    } else {
                        simpleName = null;
                    }
                }
                d dVar2 = this.f48611h;
                dVar2.getClass();
                d.n(dVar2, "dowork_started", null, 12);
                z zVarR0 = this.f48610g.R0();
                AppIconSchedulerWorker$doWork$changeResult$1 appIconSchedulerWorker$doWork$changeResult$1 = new AppIconSchedulerWorker$doWork$changeResult$1(this, simpleName, z, null);
                appIconSchedulerWorker$doWork$1.f48613c = 1;
                objD = n.D(zVarR0, appIconSchedulerWorker$doWork$changeResult$1, appIconSchedulerWorker$doWork$1);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objD);
            }
            k kVar = (k) objD;
            d dVar3 = this.f48611h;
            dVar3.getClass();
            kVar.getClass();
            d.n(dVar3, kVar.a(), kVar.b(), 8);
            if (!(kVar instanceof j) && !(kVar instanceof i)) {
                if (kVar instanceof h) {
                    return getRunAttemptCount() >= 4 ? p.b() : new androidx.work.n();
                }
                if (kVar instanceof g) {
                    return new m();
                }
                throw new NoWhenBranchMatchedException();
            }
            return p.b();
        } catch (Exception e2) {
            w.l("AppIconSchedulerWorker", e2);
            d dVar4 = this.f48611h;
            dVar4.getClass();
            d.n(dVar4, "dowork_failure", LogLevel.EXCEPTION, 8);
            return new m();
        }
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z getDefault() {
        return this.f48610g.getDefault();
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z w2() {
        return this.f48610g.w2();
    }
}
