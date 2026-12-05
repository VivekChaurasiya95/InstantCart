package androidx.core.os;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.common.zzg;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9803a;
    public final Handler b;

    public g() {
        this.f9803a = 2;
        this.b = new Handler(Looper.getMainLooper());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i2 = this.f9803a;
        Handler handler = this.b;
        switch (i2) {
            case 0:
                runnable.getClass();
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            case 1:
                runnable.getClass();
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            case 2:
                handler.post(runnable);
                return;
            case 3:
                handler.post(runnable);
                return;
            default:
                ((zzg) handler).post(runnable);
                return;
        }
    }

    public g(Looper looper) {
        this.f9803a = 4;
        this.b = new zzg(looper);
    }

    public /* synthetic */ g(Handler handler, int i2) {
        this.f9803a = i2;
        this.b = handler;
    }
}
