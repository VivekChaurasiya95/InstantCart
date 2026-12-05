package in.swiggy.android.cappingsdk.workers;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.p;
import defpackage.e;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.blpathways.d;
import in.swiggy.android.cappingsdk.module.b;
import in.swiggy.android.widget.griddishfirst.view.di.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/cappingsdk/workers/SyncCappingWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "frequency-capping"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SyncCappingWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f31043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f31044h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncCappingWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.f31043g = LazyKt.lazy(new d(22));
        this.f31044h = LazyKt.lazy(new d(23));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(kotlin.coroutines.d dVar) {
        SyncCappingWorker$doWork$1 syncCappingWorker$doWork$1;
        if (dVar instanceof SyncCappingWorker$doWork$1) {
            syncCappingWorker$doWork$1 = (SyncCappingWorker$doWork$1) dVar;
            int i2 = syncCappingWorker$doWork$1.f31046c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                syncCappingWorker$doWork$1.f31046c = i2 - Integer.MIN_VALUE;
            } else {
                syncCappingWorker$doWork$1 = new SyncCappingWorker$doWork$1(this, (ContinuationImpl) dVar);
            }
        } else {
            syncCappingWorker$doWork$1 = new SyncCappingWorker$doWork$1(this, (ContinuationImpl) dVar);
        }
        Object obj = syncCappingWorker$doWork$1.f31045a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = syncCappingWorker$doWork$1.f31046c;
        if (i3 == 0) {
            l.b(obj);
            b bVar = b.f30960a;
            if (!b.a()) {
                Context applicationContext = getApplicationContext();
                applicationContext.getClass();
                a.A(applicationContext);
            }
            ((in.swiggy.android.cappingsdk.core.d) this.f31043g.getF87262a()).a("syncing data...");
            in.swiggy.android.cappingsdk.integration.a aVar = (in.swiggy.android.cappingsdk.integration.a) this.f31044h.getF87262a();
            syncCappingWorker$doWork$1.f31046c = 1;
            if (aVar.a(syncCappingWorker$doWork$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return p.b();
    }
}
