package in.swiggy.android.cachemanager;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.p;
import in.swiggy.android.cachemanager.datacleaner.a;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/cachemanager/CacheCleanUpWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "", "Lin/swiggy/android/cachemanager/datacleaner/a;", "dataCleaners", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Ljava/util/Set;)V", "cache-manager"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CacheCleanUpWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set f30825g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheCleanUpWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull Set<a> set) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        set.getClass();
        this.f30825g = set;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(d dVar) {
        CacheCleanUpWorker$doWork$1 cacheCleanUpWorker$doWork$1;
        if (dVar instanceof CacheCleanUpWorker$doWork$1) {
            cacheCleanUpWorker$doWork$1 = (CacheCleanUpWorker$doWork$1) dVar;
            int i2 = cacheCleanUpWorker$doWork$1.f30827c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cacheCleanUpWorker$doWork$1.f30827c = i2 - Integer.MIN_VALUE;
            } else {
                cacheCleanUpWorker$doWork$1 = new CacheCleanUpWorker$doWork$1(this, (ContinuationImpl) dVar);
            }
        } else {
            cacheCleanUpWorker$doWork$1 = new CacheCleanUpWorker$doWork$1(this, (ContinuationImpl) dVar);
        }
        Object obj = cacheCleanUpWorker$doWork$1.f30826a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cacheCleanUpWorker$doWork$1.f30827c;
        if (i3 == 0) {
            l.b(obj);
            e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar2 = kotlinx.coroutines.scheduling.d.f88225a;
            CacheCleanUpWorker$doWork$2 cacheCleanUpWorker$doWork$2 = new CacheCleanUpWorker$doWork$2(this, null);
            cacheCleanUpWorker$doWork$1.f30827c = 1;
            if (n.D(dVar2, cacheCleanUpWorker$doWork$2, cacheCleanUpWorker$doWork$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return p.b();
    }
}
