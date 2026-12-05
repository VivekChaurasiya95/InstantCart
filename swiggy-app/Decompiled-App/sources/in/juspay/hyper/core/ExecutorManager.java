package in.juspay.hyper.core;

import android.os.Handler;
import android.os.Looper;
import com.newrelic.agent.android.agentdata.HexAttribute;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0010\"\u0004\b\u0000\u0010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0013H\u0007J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0012\u0010\u001a\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007J\u0012\u0010\u001b\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007J\u0012\u0010\u001c\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007J\u0010\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0010\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0010\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0017H\u0007J\u0010\u0010#\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0017H\u0007R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lin/juspay/hyper/core/ExecutorManager;", "", "()V", "logPusherPool", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "logSessioniserPool", "logsPool", "logsThreadId", "", "processQueuePool", "Ljava/util/concurrent/ThreadPoolExecutor;", "sdkTrackerPool", "sharedPool", "trackerThreadId", "doAsync", "Ljava/util/concurrent/Future;", "V", "callable", "Ljava/util/concurrent/Callable;", "postOnMainThread", "", "milliSecond", "", "task", "Ljava/lang/Runnable;", "runOnBackgroundThread", "runOnLogPusherThread", "runOnLogSessioniserThread", "runOnLogsPool", "runOnMainThread", "runOnProcessQueuePool", "runOnSdkTrackerPool", "setLogsThreadId", HexAttribute.HEX_ATTR_THREAD_ID, "setTrackerThreadId", "hyper_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExecutorManager {
    private static String logsThreadId;
    private static String trackerThreadId;

    @NotNull
    public static final ExecutorManager INSTANCE = new ExecutorManager();
    private static final ExecutorService logsPool = Executors.newSingleThreadExecutor();
    private static final ExecutorService sharedPool = Executors.newFixedThreadPool(4);
    private static final ExecutorService sdkTrackerPool = Executors.newSingleThreadExecutor();
    private static final ExecutorService logSessioniserPool = Executors.newSingleThreadExecutor();
    private static final ExecutorService logPusherPool = Executors.newSingleThreadExecutor();

    @NotNull
    private static final ThreadPoolExecutor processQueuePool = new ThreadPoolExecutor(0, 1, 5, TimeUnit.SECONDS, new LinkedBlockingQueue());

    private ExecutorManager() {
    }

    @NotNull
    public static final <V> Future<V> doAsync(@NotNull Callable<V> callable) {
        callable.getClass();
        Future<V> futureSubmit = sharedPool.submit(callable);
        futureSubmit.getClass();
        return futureSubmit;
    }

    public static final void postOnMainThread(long milliSecond, @NotNull Runnable task) {
        task.getClass();
        new Handler(Looper.getMainLooper()).postDelayed(task, milliSecond);
    }

    public static final void runOnBackgroundThread(Runnable task) {
        sharedPool.execute(task);
    }

    public static final void runOnLogPusherThread(Runnable task) {
        logPusherPool.execute(task);
    }

    public static final void runOnLogSessioniserThread(Runnable task) {
        logSessioniserPool.execute(task);
    }

    public static final void runOnLogsPool(@NotNull Runnable task) {
        task.getClass();
        if (Intrinsics.e(logsThreadId, String.valueOf(Thread.currentThread().getId()))) {
            task.run();
        } else {
            logsPool.execute(task);
        }
    }

    public static final void runOnMainThread(@NotNull Runnable task) {
        task.getClass();
        if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
            task.run();
        } else {
            new Handler(Looper.getMainLooper()).post(task);
        }
    }

    public static final void runOnProcessQueuePool(@NotNull Runnable task) {
        task.getClass();
        processQueuePool.execute(task);
    }

    public static final void runOnSdkTrackerPool(@NotNull Runnable task) {
        task.getClass();
        if (Intrinsics.e(trackerThreadId, String.valueOf(Thread.currentThread().getId()))) {
            task.run();
        } else {
            sdkTrackerPool.execute(task);
        }
    }

    public static final void setLogsThreadId(long threadId) {
        logsThreadId = String.valueOf(threadId);
    }

    public static final void setTrackerThreadId(long threadId) {
        trackerThreadId = String.valueOf(threadId);
    }
}
