package in.swiggy.android.compose.search.navigation;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class y implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36437a;
    public final /* synthetic */ AutoCloseable b;

    public /* synthetic */ y(AutoCloseable autoCloseable, int i2) {
        this.f36437a = i2;
        this.b = autoCloseable;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() throws Exception {
        boolean zIsTerminated;
        boolean zIsTerminated2;
        int i2 = this.f36437a;
        TimeUnit timeUnit = TimeUnit.DAYS;
        boolean z = false;
        AutoCloseable autoCloseable = this.b;
        switch (i2) {
            case 0:
                if (autoCloseable instanceof AutoCloseable) {
                    autoCloseable.close();
                } else if (autoCloseable instanceof ExecutorService) {
                    ExecutorService executorService = (ExecutorService) autoCloseable;
                    if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                        executorService.shutdown();
                        while (!zIsTerminated) {
                            try {
                                zIsTerminated = executorService.awaitTermination(1L, timeUnit);
                            } catch (InterruptedException unused) {
                                if (!z) {
                                    executorService.shutdownNow();
                                    z = true;
                                }
                            }
                        }
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } else if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                } else if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                } else if (!(autoCloseable instanceof MediaDrm)) {
                    kotlinx.io.a.w();
                } else {
                    ((MediaDrm) autoCloseable).release();
                }
                break;
            default:
                if (autoCloseable instanceof AutoCloseable) {
                    autoCloseable.close();
                } else if (autoCloseable instanceof ExecutorService) {
                    ExecutorService executorService2 = (ExecutorService) autoCloseable;
                    if (executorService2 != ForkJoinPool.commonPool() && !(zIsTerminated2 = executorService2.isTerminated())) {
                        executorService2.shutdown();
                        while (!zIsTerminated2) {
                            try {
                                zIsTerminated2 = executorService2.awaitTermination(1L, timeUnit);
                            } catch (InterruptedException unused2) {
                                if (!z) {
                                    executorService2.shutdownNow();
                                    z = true;
                                }
                            }
                        }
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } else if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                } else if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                } else if (!(autoCloseable instanceof MediaDrm)) {
                    kotlinx.io.a.w();
                } else {
                    ((MediaDrm) autoCloseable).release();
                }
                break;
        }
    }
}
