package in.swiggy.android.services.devicedetails;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import in.swiggy.android.commons.utils.f;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB5\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/services/devicedetails/DeviceDetailsWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/tejas/feature/dataplatform/b;", "dataPlatformManager", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lin/swiggy/android/commons/utils/contextservice/c;", "contextService", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/tejas/feature/dataplatform/b;Landroid/content/SharedPreferences;Lin/swiggy/android/commons/utils/contextservice/c;)V", "in/swiggy/android/feature/fingerprint/e", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DeviceDetailsWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.dataplatform.b f64369g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f64370h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f64371i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceDetailsWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull in.swiggy.android.tejas.feature.dataplatform.b bVar, @NotNull SharedPreferences sharedPreferences, @NotNull in.swiggy.android.commons.utils.contextservice.c cVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        cVar.getClass();
        this.f64369g = bVar;
        this.f64370h = sharedPreferences;
        this.f64371i = cVar;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object a(d dVar) {
        return n.D(f.b().R0(), new DeviceDetailsWorker$doWork$2(this, null), dVar);
    }
}
