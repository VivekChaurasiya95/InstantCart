package in.swiggy.android.perfkit.crashrecovery;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import androidx.camera.camera2.internal.l;
import com.moengage.core.internal.repository.e;
import in.swiggy.android.feature.bottombar.c;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.io.o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.s;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f61845a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.perfkit.perfkit.a f61846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f61847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.perfkit.utils.b f61848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f61849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f61850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f61851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f61852i;

    public b(Application application, long j2, in.swiggy.android.perfkit.perfkit.a aVar, Lazy lazy, in.swiggy.android.perfkit.utils.b bVar, a aVar2) {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        e eVar = new e();
        application.getClass();
        lazy.getClass();
        bVar.getClass();
        this.f61845a = application;
        this.b = j2;
        this.f61846c = aVar;
        this.f61847d = lazy;
        this.f61848e = bVar;
        this.f61849f = aVar2;
        this.f61850g = defaultUncaughtExceptionHandler;
        this.f61851h = eVar;
        if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
            this.f61852i = LazyKt.lazy(new c(this, 21));
        } else {
            defpackage.e.f("This should be called from the main thread");
            throw null;
        }
    }

    public final void a() {
        d0 d0Var = (d0) this.f61847d.getF87262a();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        n.w(d0Var, d.f88225a, null, new EarlyCrashHandler$clearPrefs$1(this, null), 2);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        thread.getClass();
        th.getClass();
        this.f61849f.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis() - this.b;
        String strB = kotlin.e.b(th);
        strB.getClass();
        String strK = s.k(s.n(new o(strB, 3), 2), " ");
        String strK2 = l.k(jUptimeMillis, "EarlyCrashHandler: Crash Duration from startup: ");
        in.swiggy.android.perfkit.utils.b bVar = this.f61848e;
        bVar.getClass();
        PerfkitLogLevel perfkitLogLevel = PerfkitLogLevel.DEBUG;
        bVar.b(perfkitLogLevel, strK2);
        if (jUptimeMillis < 5000) {
            int i2 = ((SharedPreferences) this.f61852i.getF87262a()).getInt("crash_count", 0);
            bVar.b(perfkitLogLevel, "EarlyCrashHandler: crashCount: " + i2);
            in.swiggy.android.perfkit.perfkit.a aVar = this.f61846c;
            if (aVar != null) {
                aVar.b(strK);
            }
            Lazy lazy = this.f61847d;
            if (i2 >= 4) {
                d0 d0Var = (d0) lazy.getF87262a();
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                n.w(d0Var, d.f88225a, null, new EarlyCrashHandler$saveCrashCount$1(this, 0, null), 2);
                bVar.b(perfkitLogLevel, "EarlyCrashHandler: Detected Repeated Crash: ".concat(strK));
                if (aVar != null) {
                    aVar.a(this.f61845a, strK);
                }
                this.f61851h.getClass();
                Process.killProcess(Process.myPid());
                return;
            }
            d0 d0Var2 = (d0) lazy.getF87262a();
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            n.w(d0Var2, d.f88225a, null, new EarlyCrashHandler$saveCrashCount$1(this, i2 + 1, null), 2);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f61850g;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
