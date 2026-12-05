package in.swiggy.android.feature.fingerprint;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.tejas.feature.tns.IFnaApi;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019Be\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/feature/fingerprint/TnsApiWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/tejas/feature/tns/IFnaApi;", "iFnaApi", "Lin/swiggy/android/repositories/interfaces/a;", LogSubCategory.Action.USER, "Lin/swiggy/android/commons/utils/contextservice/c;", "contextService", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lin/swiggy/koordinates/compass/core/b;", "locationContext", "Lin/swiggy/android/analytics/newrelic/b;", "newrelicPerformanceUtils", "Ldagger/a;", "Lin/swiggy/android/analytics/interfaces/a;", "mSwiggyEventHandler", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/tejas/feature/tns/IFnaApi;Lin/swiggy/android/repositories/interfaces/a;Lin/swiggy/android/commons/utils/contextservice/c;Landroid/content/SharedPreferences;Lin/swiggy/koordinates/compass/core/b;Lin/swiggy/android/analytics/newrelic/b;Ldagger/a;Lin/swiggy/android/commons/featureFlags/IFeatureFlags;)V", "in/swiggy/android/analytics/gtm/b", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TnsApiWorker extends CoroutineWorker {
    public static final AtomicBoolean o = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFnaApi f48799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f48800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f48801i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SharedPreferences f48802j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f48803k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f48804l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.a f48805m;
    public final IFeatureFlags n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TnsApiWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull IFnaApi iFnaApi, @NotNull in.swiggy.android.repositories.interfaces.a aVar, @NotNull in.swiggy.android.commons.utils.contextservice.c cVar, @NotNull SharedPreferences sharedPreferences, @NotNull in.swiggy.koordinates.compass.core.b bVar, @NotNull in.swiggy.android.analytics.newrelic.b bVar2, @NotNull dagger.a aVar2, @NotNull IFeatureFlags iFeatureFlags) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        iFnaApi.getClass();
        aVar.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        bVar2.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        this.f48799g = iFnaApi;
        this.f48800h = aVar;
        this.f48801i = cVar;
        this.f48802j = sharedPreferences;
        this.f48803k = bVar;
        this.f48804l = bVar2;
        this.f48805m = aVar2;
        this.n = iFeatureFlags;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(kotlin.coroutines.d dVar) throws Throwable {
        TnsApiWorker$doWork$1 tnsApiWorker$doWork$1;
        if (dVar instanceof TnsApiWorker$doWork$1) {
            tnsApiWorker$doWork$1 = (TnsApiWorker$doWork$1) dVar;
            int i2 = tnsApiWorker$doWork$1.f48807c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tnsApiWorker$doWork$1.f48807c = i2 - Integer.MIN_VALUE;
            } else {
                tnsApiWorker$doWork$1 = new TnsApiWorker$doWork$1(this, (ContinuationImpl) dVar);
            }
        } else {
            tnsApiWorker$doWork$1 = new TnsApiWorker$doWork$1(this, (ContinuationImpl) dVar);
        }
        Object objD = tnsApiWorker$doWork$1.f48806a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = tnsApiWorker$doWork$1.f48807c;
        if (i3 == 0) {
            l.b(objD);
            z zVarR0 = f.b().R0();
            TnsApiWorker$doWork$2 tnsApiWorker$doWork$2 = new TnsApiWorker$doWork$2(this, null);
            tnsApiWorker$doWork$1.f48807c = 1;
            objD = n.D(zVarR0, tnsApiWorker$doWork$2, tnsApiWorker$doWork$1);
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
