package androidx.loader.content;

import android.util.Log;
import com.airbnb.lottie.c0;
import com.airbnb.lottie.d0;
import com.google.android.gms.analytics.k;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends FutureTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10896a = 0;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(k kVar, Runnable runnable, Object obj) {
        super(runnable, obj);
        this.b = kVar;
    }

    @Override // java.util.concurrent.FutureTask
    public void done() {
        switch (this.f10896a) {
            case 0:
                a aVar = (a) this.b;
                AtomicBoolean atomicBoolean = aVar.f10893d;
                try {
                    Object obj = get();
                    if (atomicBoolean.get()) {
                        return;
                    }
                    aVar.a(obj);
                    return;
                } catch (InterruptedException e2) {
                    Log.w("AsyncTask", e2);
                    return;
                } catch (CancellationException unused) {
                    if (atomicBoolean.get()) {
                        return;
                    }
                    aVar.a(null);
                    return;
                } catch (ExecutionException e3) {
                    retrofit2.b.c("An error occurred while executing doInBackground()", e3.getCause());
                    return;
                } catch (Throwable th) {
                    retrofit2.b.c("An error occurred while executing doInBackground()", th);
                    return;
                }
            case 1:
                try {
                    if (!isCancelled()) {
                        try {
                            ((d0) this.b).d((c0) get());
                        } catch (InterruptedException | ExecutionException e4) {
                            ((d0) this.b).d(new c0(e4));
                        }
                        break;
                    }
                    return;
                } finally {
                    this.b = null;
                }
            default:
                super.done();
                return;
        }
    }

    @Override // java.util.concurrent.FutureTask
    public void setException(Throwable th) {
        switch (this.f10896a) {
            case 2:
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = ((k) this.b).f20307a.f20313e;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
                } else if (Log.isLoggable("GAv4", 6)) {
                    LogInstrumentation.e("GAv4", "MeasurementExecutor: job failed with ".concat(String.valueOf(th)));
                }
                super.setException(th);
                break;
            default:
                super.setException(th);
                break;
        }
    }

    public /* synthetic */ c(Callable callable) {
        super(callable);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar, b bVar) {
        super(bVar);
        this.b = aVar;
    }
}
