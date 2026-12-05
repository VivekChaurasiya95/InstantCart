package in.swiggy.swiggylytics.core.jobs;

import android.content.Context;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.e;
import androidx.work.impl.q;
import androidx.work.impl.utils.d;
import androidx.work.p;
import androidx.work.t;
import androidx.work.u;
import in.swiggy.swiggylytics.core.impl.ConfigManager;
import java.util.LinkedHashSet;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u001d\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lin/swiggy/swiggylytics/core/jobs/WorkManagerUtil;", "Landroidx/work/Worker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Companion", "WorkManagerUtilFactoryInterface", "Factory", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class WorkManagerUtil extends Worker {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/jobs/WorkManagerUtil$Companion;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static UUID a(ConfigManager configManager, Context context, boolean z) {
            configManager.getClass();
            long j2 = configManager.c() ? configManager.f85453i : 60000L;
            NetworkType networkType = NetworkType.NOT_REQUIRED;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            NetworkType networkType2 = NetworkType.CONNECTED;
            e eVar = new e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, true, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
            t tVar = (t) new t(WorkManagerUtil.class).f(j2, TimeUnit.MILLISECONDS);
            tVar.f12388c.f12662j = eVar;
            u uVar = (u) ((t) tVar.a("schedule_early_tag")).b();
            q qVarE = q.e(context);
            qVarE.getClass();
            if (z) {
                qVarE.c("schedule_early_tag", ExistingWorkPolicy.REPLACE, uVar);
            } else {
                d.e(qVarE, "schedule_early_tag");
                qVarE.a(uVar);
            }
            return uVar.f12391a;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/jobs/WorkManagerUtil$Factory;", "Lin/swiggy/swiggylytics/core/jobs/WorkManagerUtil$WorkManagerUtilFactoryInterface;", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public interface Factory extends WorkManagerUtilFactoryInterface {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/jobs/WorkManagerUtil$WorkManagerUtilFactoryInterface;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public interface WorkManagerUtilFactoryInterface {
        WorkManagerUtil a(Context context, WorkerParameters workerParameters);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkManagerUtil(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // androidx.work.Worker
    public final p doWork() {
        ConcurrentHashMap concurrentHashMap = EventWorkersCommonTask.f85571a;
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        return EventWorkersCommonTask.a(applicationContext, "period_event_sync_worker");
    }
}
