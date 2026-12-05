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
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/cappingsdk/workers/CappingCleanupWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "frequency-capping"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CappingCleanupWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f31039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f31040h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CappingCleanupWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.f31039g = LazyKt.lazy(new d(20));
        this.f31040h = LazyKt.lazy(new d(21));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(kotlin.coroutines.d dVar) throws Throwable {
        CappingCleanupWorker$doWork$1 cappingCleanupWorker$doWork$1;
        if (dVar instanceof CappingCleanupWorker$doWork$1) {
            cappingCleanupWorker$doWork$1 = (CappingCleanupWorker$doWork$1) dVar;
            int i2 = cappingCleanupWorker$doWork$1.f31042c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cappingCleanupWorker$doWork$1.f31042c = i2 - Integer.MIN_VALUE;
            } else {
                cappingCleanupWorker$doWork$1 = new CappingCleanupWorker$doWork$1(this, (ContinuationImpl) dVar);
            }
        } else {
            cappingCleanupWorker$doWork$1 = new CappingCleanupWorker$doWork$1(this, (ContinuationImpl) dVar);
        }
        Object obj = cappingCleanupWorker$doWork$1.f31041a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cappingCleanupWorker$doWork$1.f31042c;
        Lazy lazy = this.f31039g;
        if (i3 == 0) {
            l.b(obj);
            b bVar = b.f30960a;
            if (!b.a()) {
                Context applicationContext = getApplicationContext();
                applicationContext.getClass();
                a.A(applicationContext);
            }
            ((in.swiggy.android.cappingsdk.core.d) lazy.getF87262a()).a("running CappingCleanupWorker...");
            in.swiggy.android.cappingsdk.data.repo.a aVar = (in.swiggy.android.cappingsdk.data.repo.a) this.f31040h.getF87262a();
            cappingCleanupWorker$doWork$1.f31042c = 1;
            Object objF = androidx.room.util.a.f(aVar.f30919a.f30873a, cappingCleanupWorker$doWork$1, new in.swiggy.android.analytics.thirdparty.moengage.a(15), false, true);
            if (objF != obj2) {
                objF = Unit.f87273a;
            }
            if (objF != obj2) {
                objF = Unit.f87273a;
            }
            if (objF == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        ((in.swiggy.android.cappingsdk.core.d) lazy.getF87262a()).a("CappingCleanupWorker: deleted discarded events");
        return p.b();
    }
}
