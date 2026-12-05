package in.swiggy.android.compose.screen.host;

import android.os.SystemClock;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference f34787a = new AtomicReference(null);

    public static xh a() {
        c3 c3Var = (c3) f34787a.getAndSet(null);
        if (c3Var == null) {
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - c3Var.b;
        xh xhVar = c3Var.f34714a;
        if (jElapsedRealtime <= 10000) {
            return xhVar;
        }
        LogInstrumentation.d("ComposeHostWarmLaunch", "request EXPIRED (" + kotlin.jvm.internal.q.a(MenuRoute.class).f() + ")");
        return null;
    }
}
