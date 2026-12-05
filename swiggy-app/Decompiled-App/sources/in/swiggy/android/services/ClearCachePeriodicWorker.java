package in.swiggy.android.services;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.m;
import androidx.work.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.utils.v;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.l;
import kotlin.time.DurationUnit;
import kotlin.time.Instant;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB5\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/services/ClearCachePeriodicWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/analytics/newrelic/b;", "newRelic", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lin/swiggy/koordinates/compass/directions/dataSource/storage/a;", "storage", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/analytics/newrelic/b;Landroid/content/SharedPreferences;Lin/swiggy/koordinates/compass/directions/dataSource/storage/a;)V", "androidx/camera/core/impl/utils/p", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ClearCachePeriodicWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f64251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f64252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.directions.dataSource.storage.a f64253i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClearCachePeriodicWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull in.swiggy.android.analytics.newrelic.b bVar, @NotNull SharedPreferences sharedPreferences, @NotNull in.swiggy.koordinates.compass.directions.dataSource.storage.a aVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        this.f64251g = bVar;
        this.f64252h = sharedPreferences;
        this.f64253i = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(kotlin.coroutines.d dVar) {
        ClearCachePeriodicWorker$doWork$1 clearCachePeriodicWorker$doWork$1;
        HashMap map;
        String message;
        SharedPreferences sharedPreferences = this.f64252h;
        if (dVar instanceof ClearCachePeriodicWorker$doWork$1) {
            clearCachePeriodicWorker$doWork$1 = (ClearCachePeriodicWorker$doWork$1) dVar;
            int i2 = clearCachePeriodicWorker$doWork$1.f64258d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                clearCachePeriodicWorker$doWork$1.f64258d = i2 - Integer.MIN_VALUE;
            } else {
                clearCachePeriodicWorker$doWork$1 = new ClearCachePeriodicWorker$doWork$1(this, (ContinuationImpl) dVar);
            }
        } else {
            clearCachePeriodicWorker$doWork$1 = new ClearCachePeriodicWorker$doWork$1(this, (ContinuationImpl) dVar);
        }
        Object obj = clearCachePeriodicWorker$doWork$1.b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = clearCachePeriodicWorker$doWork$1.f64258d;
        in.swiggy.android.analytics.newrelic.b bVar = this.f64251g;
        if (i3 == 0) {
            l.b(obj);
            HashMap map2 = new HashMap();
            map2.put("cache_folder_name", "lottie_network_cache");
            Ref$LongRef ref$LongRef = new Ref$LongRef();
            try {
                File[] fileArrListFiles = new File(getApplicationContext().getCacheDir(), "lottie_network_cache").listFiles();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        ref$LongRef.f87428a += file.length();
                        if (file.delete()) {
                            String name = file.getName();
                            name.getClass();
                            linkedHashSet.add(name);
                        }
                    }
                }
                map2.put("no_of_files_on_cache_folder_to_be_deleted", new Integer(fileArrListFiles != null ? fileArrListFiles.length : 0));
                map2.put("size_of_folder_to_be_deleted", new Long(ref$LongRef.f87428a));
                ConcurrentHashMap concurrentHashMap = v.f32681a;
                Set setC = v.c(sharedPreferences);
                map2.put("no_of_files_on_spf_to_be_deleted", new Integer(setC != null ? setC.size() : 0));
                v.g(sharedPreferences, linkedHashSet);
                bVar.a("clear_cache_metric_name", map2);
                clearCachePeriodicWorker$doWork$1.f64256a = map2;
                clearCachePeriodicWorker$doWork$1.f64258d = 1;
                if (d(clearCachePeriodicWorker$doWork$1) == obj2) {
                    return obj2;
                }
                map = map2;
            } catch (Throwable th) {
                th = th;
                map = map2;
                map.getClass();
                w.e("ClearCachePeriodicWorker", th.getMessage());
                message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                map.put("clear_cache_exception_error_message", message);
                bVar.h("clear_cache_exception_metric_name", map);
                return new m();
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            map = clearCachePeriodicWorker$doWork$1.f64256a;
            try {
                l.b(obj);
            } catch (Throwable th2) {
                th = th2;
                map.getClass();
                w.e("ClearCachePeriodicWorker", th.getMessage());
                message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                map.put("clear_cache_exception_error_message", message);
                bVar.h("clear_cache_exception_metric_name", map);
                return new m();
            }
        }
        return p.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ContinuationImpl continuationImpl) {
        ClearCachePeriodicWorker$clearExpiredDirectionsCache$1 clearCachePeriodicWorker$clearExpiredDirectionsCache$1;
        if (continuationImpl instanceof ClearCachePeriodicWorker$clearExpiredDirectionsCache$1) {
            clearCachePeriodicWorker$clearExpiredDirectionsCache$1 = (ClearCachePeriodicWorker$clearExpiredDirectionsCache$1) continuationImpl;
            int i2 = clearCachePeriodicWorker$clearExpiredDirectionsCache$1.f64255c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                clearCachePeriodicWorker$clearExpiredDirectionsCache$1.f64255c = i2 - Integer.MIN_VALUE;
            } else {
                clearCachePeriodicWorker$clearExpiredDirectionsCache$1 = new ClearCachePeriodicWorker$clearExpiredDirectionsCache$1(this, continuationImpl);
            }
        } else {
            clearCachePeriodicWorker$clearExpiredDirectionsCache$1 = new ClearCachePeriodicWorker$clearExpiredDirectionsCache$1(this, continuationImpl);
        }
        Object obj = clearCachePeriodicWorker$clearExpiredDirectionsCache$1.f64254a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = clearCachePeriodicWorker$clearExpiredDirectionsCache$1.f64255c;
        if (i3 == 0) {
            l.b(obj);
            kotlin.time.e eVar = kotlin.time.f.b;
            androidx.camera.core.streamsharing.h hVar = new androidx.camera.core.streamsharing.h(this.f64253i, com.google.android.play.core.appupdate.b.J0(24, DurationUnit.HOURS));
            Instant instantA = kotlin.time.b.f87575a.a();
            instantA.getClass();
            String strA = kotlin.time.m.a(instantA);
            clearCachePeriodicWorker$clearExpiredDirectionsCache$1.f64255c = 1;
            if (hVar.f(strA) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        w.e("ClearCachePeriodicWorker", "Done cleaning Directions API Cache");
        return Unit.f87273a;
    }
}
