package in.swiggy.android.services;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.m;
import androidx.work.p;
import in.swiggy.android.commonapp.l;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB-\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lin/swiggy/android/services/WebAssetBackupWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/web/utility/d;", "webAssetsBackupUtility", "Lin/swiggy/android/commons/utils/a;", "appBuildDetails", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/web/utility/d;Lin/swiggy/android/commons/utils/a;)V", "in/swiggy/android/feature/egregiouscart/d", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class WebAssetBackupWorker extends Worker {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.web.utility.d f64320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f64321f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebAssetBackupWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull in.swiggy.android.web.utility.d dVar, @NotNull in.swiggy.android.commons.utils.a aVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        dVar.getClass();
        aVar.getClass();
        this.f64320e = dVar;
        this.f64321f = aVar;
    }

    @Override // androidx.work.Worker
    public final p doWork() {
        try {
            this.f64320e.a(((in.swiggy.android.dependencyconfig.d) this.f64321f).e(), l.asset_file);
            return p.b();
        } catch (Throwable th) {
            w.l("WebAssetBackupWorker", th);
            return new m();
        }
    }
}
