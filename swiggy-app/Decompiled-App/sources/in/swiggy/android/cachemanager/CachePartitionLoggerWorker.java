package in.swiggy.android.cachemanager;

import android.content.Context;
import androidx.camera.camera2.internal.l;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.p;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.analytics.newrelic.b;
import in.swiggy.android.commons.utils.w;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/cachemanager/CachePartitionLoggerWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/analytics/newrelic/b;", "newRelic", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/analytics/newrelic/b;)V", "cache-manager"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CachePartitionLoggerWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f30829g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CachePartitionLoggerWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull b bVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        bVar.getClass();
        this.f30829g = bVar;
    }

    public static LinkedHashMap d(File file, String str, int i2, Set set) {
        File[] fileArrListFiles;
        long jSizeOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i2 >= 0 && file != null && !set.contains(file) && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                String strO = l.o(str, file2.getName());
                try {
                    jSizeOf = FileUtils.sizeOf(file2);
                } catch (Exception e2) {
                    w.l("CachePartitionLoggerWorker", e2);
                    jSizeOf = 0;
                }
                linkedHashMap.put(strO, Long.valueOf(jSizeOf));
                if (file2.isDirectory()) {
                    linkedHashMap.putAll(d(file2, strO.concat(RemoteSettings.FORWARD_SLASH_STRING), i2 - 1, set));
                }
            }
        }
        return linkedHashMap;
    }

    public static LinkedHashMap e(int i2, File file) {
        return d(file, (i2 & 2) != 0 ? "" : "files/", 0, EmptySet.f87282a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(d dVar) {
        CachePartitionLoggerWorker$doWork$1 cachePartitionLoggerWorker$doWork$1;
        if (dVar instanceof CachePartitionLoggerWorker$doWork$1) {
            cachePartitionLoggerWorker$doWork$1 = (CachePartitionLoggerWorker$doWork$1) dVar;
            int i2 = cachePartitionLoggerWorker$doWork$1.f30831c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cachePartitionLoggerWorker$doWork$1.f30831c = i2 - Integer.MIN_VALUE;
            } else {
                cachePartitionLoggerWorker$doWork$1 = new CachePartitionLoggerWorker$doWork$1(this, (ContinuationImpl) dVar);
            }
        } else {
            cachePartitionLoggerWorker$doWork$1 = new CachePartitionLoggerWorker$doWork$1(this, (ContinuationImpl) dVar);
        }
        Object obj = cachePartitionLoggerWorker$doWork$1.f30830a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cachePartitionLoggerWorker$doWork$1.f30831c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar2 = kotlinx.coroutines.scheduling.d.f88225a;
            CachePartitionLoggerWorker$doWork$2 cachePartitionLoggerWorker$doWork$2 = new CachePartitionLoggerWorker$doWork$2(this, null);
            cachePartitionLoggerWorker$doWork$1.f30831c = 1;
            if (n.D(dVar2, cachePartitionLoggerWorker$doWork$2, cachePartitionLoggerWorker$doWork$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return p.b();
    }
}
