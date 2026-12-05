package in.swiggy.android.services;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.p;
import in.swiggy.android.apputils.services.worker.AbstractWorker;
import in.swiggy.android.tejas.oldapi.network.requests.l;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/services/SendFeedBackWorker;", "Lin/swiggy/android/apputils/services/worker/AbstractWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/commons/utils/gson/c;", "gson", "Lin/swiggy/android/tejas/network/b;", "apiGeneratedService", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/commons/utils/gson/c;Lin/swiggy/android/tejas/network/b;)V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SendFeedBackWorker extends AbstractWorker {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.gson.c f64310i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendFeedBackWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull in.swiggy.android.commons.utils.gson.c cVar, @NotNull in.swiggy.android.tejas.network.b bVar) {
        super(context, workerParameters, bVar);
        context.getClass();
        workerParameters.getClass();
        cVar.getClass();
        bVar.getClass();
        this.f64310i = cVar;
    }

    @Override // androidx.work.Worker
    public final p doWork() {
        String strB = getInputData().b("postableFeedbackRatings");
        if (strB != null && strB.length() != 0) {
            if (strB.length() != 0) {
                l lVar = (l) m.t().a(strB, l.class);
                in.swiggy.android.tejas.apiServices.f fVar = (in.swiggy.android.tejas.apiServices.f) this.f30399g.getF87262a();
                in.swiggy.android.tejas.oldapi.c cVar = new in.swiggy.android.tejas.oldapi.c(new in.swiggy.android.perfkit.perfprofiling.network.a(8), null);
                in.swiggy.android.perfkit.perfprofiling.network.a aVar = new in.swiggy.android.perfkit.perfprofiling.network.a(9);
                io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> dVarD = fVar.k() ? fVar.f().d(lVar) : null;
                if (!fVar.k()) {
                    dVarD = fVar.f().d(lVar).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
                }
                io.reactivex.d dVarJ = fVar.j(dVarD);
                in.swiggy.android.networkutils.e eVarI = fVar.i(cVar, aVar, null);
                dVarJ.a(eVarI);
                fVar.b().b(eVarI);
                return p.b();
            }
        }
        return new androidx.work.m();
    }
}
