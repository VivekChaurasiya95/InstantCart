package androidx.work.impl.utils.taskexecutor;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.tasks.zza;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12775a;
    public final Object b;

    public b() {
        this.f12775a = 3;
        this.b = new zza(Looper.getMainLooper());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i2 = this.f12775a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((c) obj).f12777c.post(runnable);
                break;
            case 1:
                ((Executor) obj).execute(new com.bumptech.glide.load.engine.a(runnable, 1));
                break;
            case 2:
                ((Handler) obj).post(runnable);
                break;
            default:
                ((zza) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ b(Object obj, int i2) {
        this.f12775a = i2;
        this.b = obj;
    }
}
