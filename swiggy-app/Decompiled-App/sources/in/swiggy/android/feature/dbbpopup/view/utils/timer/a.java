package in.swiggy.android.feature.dbbpopup.view.utils.timer;

import androidx.concurrent.futures.q;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f48427a;
    public final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f0 f48428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u1 f48429d;

    public a(long j2, Function0 function0) {
        this.f48427a = function0;
        e eVar = o0.f88175a;
        this.b = n.a(m.f88127a);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        this.f48428c = new f0(new TimerFlow$timer$1(j2, timeUnit, null));
    }

    public final void a() {
        u1 u1Var = this.f48429d;
        if (u1Var != null) {
            u1Var.e(null);
        }
    }

    public final void b() {
        a();
        this.f48429d = n.w(this.b, null, null, new Timer$startTicker$1(this, null), 3);
    }
}
