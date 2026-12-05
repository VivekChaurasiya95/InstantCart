package in.swiggy.android.application;

import android.content.SharedPreferences;
import androidx.work.impl.model.p;
import com.moengage.core.internal.data.reports.l;
import in.swiggy.android.commons.utils.w;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.z;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f30191a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.d f30192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f30193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f30194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque f30195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Executor f30196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f30197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f30198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SystemThemeTracker$ReportingState f30199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f30200k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f30201l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f30202m;

    public h(dagger.a aVar, dagger.a aVar2, in.swiggy.android.commoninterfaces.d dVar, in.swiggy.android.commons.utils.a aVar3, dagger.a aVar4) {
        Executor executorU;
        aVar.getClass();
        aVar2.getClass();
        dVar.getClass();
        aVar3.getClass();
        aVar4.getClass();
        this.f30191a = aVar;
        this.b = aVar2;
        this.f30192c = dVar;
        this.f30193d = aVar3;
        this.f30194e = aVar4;
        this.f30195f = new ArrayDeque();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        z zVarLimitedParallelism$default = z.limitedParallelism$default(kotlinx.coroutines.scheduling.d.f88225a, 1, null, 2, null);
        z0 z0Var = zVarLimitedParallelism$default instanceof z0 ? (z0) zVarLimitedParallelism$default : null;
        this.f30196g = (z0Var == null || (executorU = z0Var.U()) == null) ? new n0(zVarLimitedParallelism$default) : executorU;
        this.f30197h = new AtomicBoolean(false);
        this.f30198i = LazyKt.lazy(new l(this, 14));
        this.f30199j = SystemThemeTracker$ReportingState.WAITING_FOR_INITIALIZATION;
    }

    public final boolean a(int i2, SystemThemeTracker$ChangeSource systemThemeTracker$ChangeSource) {
        String str;
        int i3 = i2 & 48;
        if (i3 == 16) {
            str = "light";
        } else {
            if (i3 != 32) {
                return false;
            }
            str = "dark";
        }
        Object obj = this.f30191a.get();
        obj.getClass();
        SharedPreferences sharedPreferences = (SharedPreferences) obj;
        String string = null;
        try {
            string = sharedPreferences.getString("last_observed_system_theme", null);
        } catch (ClassCastException unused) {
        }
        if (!Intrinsics.e(string, str)) {
            sharedPreferences.edit().putString("last_observed_system_theme", str).apply();
            if (Intrinsics.e(string, "light") || Intrinsics.e(string, "dark")) {
                e eVar = new e(string, str, systemThemeTracker$ChangeSource);
                int i4 = f.f30189a[this.f30199j.ordinal()];
                if (i4 == 1) {
                    d(eVar);
                } else if (i4 != 2) {
                    if (i4 != 3) {
                        p.j();
                        return false;
                    }
                    ArrayDeque arrayDeque = this.f30195f;
                    if (arrayDeque.size() == 100) {
                        arrayDeque.removeFirst();
                    }
                    arrayDeque.addLast(eVar);
                }
            }
        }
        return true;
    }

    public final synchronized void b(boolean z) {
        try {
            if (((Boolean) this.f30198i.getF87262a()).booleanValue()) {
                this.f30199j = z ? SystemThemeTracker$ReportingState.ENABLED : SystemThemeTracker$ReportingState.DISABLED;
                while (!this.f30195f.isEmpty()) {
                    e eVar = (e) this.f30195f.removeFirst();
                    if (z) {
                        eVar.getClass();
                        d(eVar);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(int i2) {
        if (((Boolean) this.f30198i.getF87262a()).booleanValue()) {
            if (this.f30200k) {
                return;
            }
            this.f30200k = a(i2, SystemThemeTracker$ChangeSource.STARTUP);
        }
    }

    public final void d(e eVar) {
        in.swiggy.android.commoninterfaces.d dVar = this.f30192c;
        try {
            in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) this.b.get();
            Pair pair = new Pair("previous_theme", eVar.b());
            Pair pair2 = new Pair("current_theme", eVar.a());
            Pair pair3 = new Pair("change_source", eVar.c().getValue());
            dVar.getClass();
            bVar.a("system_theme_changed", p0.g(pair, pair2, pair3, new Pair("app_version_name", "4.122.0"), new Pair("app_version_code", 1895), new Pair("build_type", "release")));
        } catch (Exception e2) {
            w.l("SystemThemeTracker", e2);
        }
    }
}
