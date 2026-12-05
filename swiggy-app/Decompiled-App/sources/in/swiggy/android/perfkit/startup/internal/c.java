package in.swiggy.android.perfkit.startup.internal;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f62080a;
    public final /* synthetic */ Thread.UncaughtExceptionHandler b;

    public /* synthetic */ c(d dVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f62080a = dVar;
        this.b = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        th.getClass();
        this.f62080a.b().edit().putLong("crash_realtime", SystemClock.elapsedRealtime()).putString("crash_message", th.getMessage()).apply();
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
