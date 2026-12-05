package in.swiggy.android.cachemanager;

import in.swiggy.android.commons.utils.w;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.x;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.cachemanager.CachePartitionLoggerWorker$doWork$2", f = "CachePartitionLoggerWorker.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CachePartitionLoggerWorker$doWork$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CachePartitionLoggerWorker f30832a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CachePartitionLoggerWorker$doWork$2(CachePartitionLoggerWorker cachePartitionLoggerWorker, d dVar) {
        super(2, dVar);
        this.f30832a = cachePartitionLoggerWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new CachePartitionLoggerWorker$doWork$2(this.f30832a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CachePartitionLoggerWorker$doWork$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jSizeOf;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CachePartitionLoggerWorker cachePartitionLoggerWorker = this.f30832a;
        File cacheDir = cachePartitionLoggerWorker.getApplicationContext().getCacheDir();
        linkedHashMap.putAll(CachePartitionLoggerWorker.e(14, cacheDir));
        cacheDir.getClass();
        long jSizeOf2 = 0;
        try {
            jSizeOf = FileUtils.sizeOf(cacheDir);
        } catch (Exception e2) {
            w.l("CachePartitionLoggerWorker", e2);
            jSizeOf = 0;
        }
        linkedHashMap.put("cache-dir-size", Long.valueOf(jSizeOf));
        File filesDir = cachePartitionLoggerWorker.getApplicationContext().getFilesDir();
        linkedHashMap.putAll(CachePartitionLoggerWorker.e(12, filesDir));
        File dataDir = cachePartitionLoggerWorker.getApplicationContext().getDataDir();
        linkedHashMap.putAll(CachePartitionLoggerWorker.d(dataDir, "data/", 1, x.U(new File[]{cacheDir, filesDir})));
        dataDir.getClass();
        try {
            jSizeOf2 = FileUtils.sizeOf(dataDir);
        } catch (Exception e3) {
            w.l("CachePartitionLoggerWorker", e3);
        }
        linkedHashMap.put("data-dir-size", Long.valueOf(jSizeOf2));
        cachePartitionLoggerWorker.f30829g.a("cache-partition", linkedHashMap);
        w.e("CachePartitionLoggerWorker", "Cache partition: " + linkedHashMap);
        return Unit.f87273a;
    }
}
