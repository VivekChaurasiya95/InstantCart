package androidx.arch.core.executor;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import in.swiggy.android.utils.c0;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class d extends com.facebook.appevents.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f870d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ExecutorService f871e = Executors.newFixedThreadPool(4, new c());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Handler f872f;

    public static Handler K0(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return c0.a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }

    public final boolean L0() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
