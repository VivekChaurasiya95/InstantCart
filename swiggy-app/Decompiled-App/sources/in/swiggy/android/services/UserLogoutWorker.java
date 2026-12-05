package in.swiggy.android.services;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.p;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import in.swiggy.android.apputils.services.worker.AbstractWorker;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/services/UserLogoutWorker;", "Lin/swiggy/android/apputils/services/worker/AbstractWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/differentialapps/b;", "differentialAppExperienceProvider", "Lin/swiggy/android/tejas/network/b;", "apiGeneratedService", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/differentialapps/b;Lin/swiggy/android/tejas/network/b;)V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UserLogoutWorker extends AbstractWorker {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static long f64318j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f64319i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserLogoutWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull in.swiggy.android.differentialapps.b bVar, @NotNull in.swiggy.android.tejas.network.b bVar2) {
        super(context, workerParameters, bVar2);
        context.getClass();
        workerParameters.getClass();
        bVar.getClass();
        bVar2.getClass();
        this.f64319i = bVar;
    }

    @Override // androidx.work.Worker
    public final p doWork() {
        this.f64319i.getClass();
        in.swiggy.android.tejas.apiServices.f fVar = (in.swiggy.android.tejas.apiServices.f) this.f30399g.getF87262a();
        io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> dVarA = fVar.k() ? fVar.g().a() : null;
        if (!fVar.k()) {
            dVarA = fVar.g().a().p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
        }
        io.reactivex.d dVarJ = fVar.j(dVarA);
        in.swiggy.android.networkutils.e eVarI = fVar.i(null, null, null);
        dVarJ.a(eVarI);
        fVar.b().b(eVarI);
        FirebaseMessaging.getInstance().deleteToken();
        Task<String> token = FirebaseMessaging.getInstance().getToken();
        token.getClass();
        com.bumptech.glide.d.v(token);
        if (!token.r()) {
            w.i("UserLogoutWorker", "getInstanceId failed", token.m());
        }
        return p.b();
    }
}
