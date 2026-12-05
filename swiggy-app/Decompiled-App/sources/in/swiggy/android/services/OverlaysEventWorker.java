package in.swiggy.android.services;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B?\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/services/OverlaysEventWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lin/swiggy/android/analytics/interfaces/a;", "swiggyEventHandler", "Lin/swiggy/android/overlay/handler/b;", "overlayUseCase", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Landroid/content/SharedPreferences;Lin/swiggy/android/analytics/interfaces/a;Lin/swiggy/android/overlay/handler/b;Lin/swiggy/android/commons/featureFlags/IFeatureFlags;)V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OverlaysEventWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SharedPreferences f64291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f64292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.overlay.handler.b f64293i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IFeatureFlags f64294j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlaysEventWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull SharedPreferences sharedPreferences, @NotNull in.swiggy.android.analytics.interfaces.a aVar, @NotNull in.swiggy.android.overlay.handler.b bVar, @NotNull IFeatureFlags iFeatureFlags) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        this.f64291g = sharedPreferences;
        this.f64292h = aVar;
        this.f64293i = bVar;
        this.f64294j = iFeatureFlags;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(kotlin.coroutines.d dVar) throws Throwable {
        OverlaysEventWorker$doWork$1 overlaysEventWorker$doWork$1;
        if (dVar instanceof OverlaysEventWorker$doWork$1) {
            overlaysEventWorker$doWork$1 = (OverlaysEventWorker$doWork$1) dVar;
            int i2 = overlaysEventWorker$doWork$1.f64296c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                overlaysEventWorker$doWork$1.f64296c = i2 - Integer.MIN_VALUE;
            } else {
                overlaysEventWorker$doWork$1 = new OverlaysEventWorker$doWork$1(this, (ContinuationImpl) dVar);
            }
        } else {
            overlaysEventWorker$doWork$1 = new OverlaysEventWorker$doWork$1(this, (ContinuationImpl) dVar);
        }
        Object objD = overlaysEventWorker$doWork$1.f64295a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = overlaysEventWorker$doWork$1.f64296c;
        if (i3 == 0) {
            l.b(objD);
            z zVarR0 = in.swiggy.android.commons.utils.f.b().R0();
            OverlaysEventWorker$doWork$2 overlaysEventWorker$doWork$2 = new OverlaysEventWorker$doWork$2(this, null);
            overlaysEventWorker$doWork$1.f64296c = 1;
            objD = n.D(zVarR0, overlaysEventWorker$doWork$2, overlaysEventWorker$doWork$1);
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
        objD.getClass();
        return objD;
    }
}
