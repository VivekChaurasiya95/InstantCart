package in.swiggy.android.services.network;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.m;
import androidx.work.p;
import com.payu.crashlogger.e;
import in.swiggy.android.analytics.newrelic.b;
import in.swiggy.android.services.network.handlers.a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/services/network/NetworkPreHeatWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/analytics/newrelic/b;", "newRelic", "Lin/swiggy/android/services/network/handlers/a;", "requestHandler", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/analytics/newrelic/b;Lin/swiggy/android/services/network/handlers/a;)V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NetworkPreHeatWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f64395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f64396h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkPreHeatWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull b bVar, @NotNull a aVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        bVar.getClass();
        aVar.getClass();
        this.f64395g = bVar;
        this.f64396h = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(d dVar) {
        NetworkPreHeatWorker$doWork$1 networkPreHeatWorker$doWork$1;
        if (dVar instanceof NetworkPreHeatWorker$doWork$1) {
            networkPreHeatWorker$doWork$1 = (NetworkPreHeatWorker$doWork$1) dVar;
            int i2 = networkPreHeatWorker$doWork$1.f64398c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                networkPreHeatWorker$doWork$1.f64398c = i2 - Integer.MIN_VALUE;
            } else {
                networkPreHeatWorker$doWork$1 = new NetworkPreHeatWorker$doWork$1(this, (ContinuationImpl) dVar);
            }
        } else {
            networkPreHeatWorker$doWork$1 = new NetworkPreHeatWorker$doWork$1(this, (ContinuationImpl) dVar);
        }
        Object obj = networkPreHeatWorker$doWork$1.f64397a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = networkPreHeatWorker$doWork$1.f64398c;
        b bVar = this.f64395g;
        if (i3 == 0) {
            l.b(obj);
            String strB = getInputData().b("JOB");
            if (strB == null) {
                strB = "";
            }
            in.swiggy.android.services.network.model.a aVarP = e.P(strB);
            if (aVarP == null) {
                bVar.h("NETWORK_PREHEAT_WORKER_EVENT", p0.i(new Pair("NETWORK_PREHEAT_WORKER_ERROR_MESSAGE", "Json exception")));
                return new m();
            }
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar2 = kotlinx.coroutines.scheduling.d.f88225a;
            NetworkPreHeatWorker$doWork$2 networkPreHeatWorker$doWork$2 = new NetworkPreHeatWorker$doWork$2(aVarP, this, null);
            networkPreHeatWorker$doWork$1.f64398c = 1;
            if (n.D(dVar2, networkPreHeatWorker$doWork$2, networkPreHeatWorker$doWork$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        bVar.a("NETWORK_PREHEAT_WORKER_EVENT", null);
        return p.b();
    }
}
