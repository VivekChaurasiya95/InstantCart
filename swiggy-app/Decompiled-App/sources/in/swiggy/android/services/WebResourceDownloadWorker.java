package in.swiggy.android.services;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.m;
import androidx.work.p;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/services/WebResourceDownloadWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/web/utility/e;", "webResourceDownloadUtility", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/web/utility/e;)V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class WebResourceDownloadWorker extends Worker {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.web.utility.e f64322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f64323f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebResourceDownloadWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull in.swiggy.android.web.utility.e eVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        eVar.getClass();
        this.f64322e = eVar;
        this.f64323f = "WebResourceDownloadWorker";
    }

    @Override // androidx.work.Worker
    public final p doWork() {
        try {
            boolean zA = getInputData().a("from_page_skeleton");
            String strB = getInputData().b("worker_tag_name");
            if (strB == null) {
                strB = "";
            }
            in.swiggy.android.web.utility.e.a(this.f64322e, zA, strB);
            return p.b();
        } catch (Exception e2) {
            w.l(this.f64323f, e2);
            return new m();
        }
    }
}
