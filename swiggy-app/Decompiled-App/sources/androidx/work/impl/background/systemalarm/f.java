package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.PowerManager;
import androidx.appcompat.widget.s0;
import androidx.camera.camera2.internal.l;
import androidx.work.impl.constraints.j;
import androidx.work.impl.model.k;
import androidx.work.impl.model.s;
import androidx.work.impl.utils.p;
import androidx.work.impl.utils.u;
import androidx.work.impl.utils.v;
import androidx.work.r;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements androidx.work.impl.constraints.g {
    public static final String o = r.g("DelayMetCommandHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12463a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f12464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f12465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f12466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f12467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.appcompat.app.r f12469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.work.impl.utils.taskexecutor.b f12470i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public PowerManager.WakeLock f12471j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12472k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.work.impl.k f12473l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final z f12474m;
    public volatile u1 n;

    public f(Context context, int i2, h hVar, androidx.work.impl.k kVar) {
        this.f12463a = context;
        this.b = i2;
        this.f12465d = hVar;
        this.f12464c = kVar.f12610a;
        this.f12473l = kVar;
        androidx.work.impl.constraints.trackers.k kVar2 = hVar.f12480e.f12709k;
        androidx.work.impl.utils.taskexecutor.c cVar = (androidx.work.impl.utils.taskexecutor.c) hVar.b;
        this.f12469h = cVar.f12776a;
        this.f12470i = cVar.f12778d;
        this.f12474m = cVar.b;
        this.f12466e = new j(kVar2);
        this.f12472k = false;
        this.f12468g = 0;
        this.f12467f = new Object();
    }

    public static void a(f fVar) {
        int i2 = fVar.b;
        androidx.work.impl.utils.taskexecutor.b bVar = fVar.f12470i;
        Context context = fVar.f12463a;
        h hVar = fVar.f12465d;
        k kVar = fVar.f12464c;
        String str = kVar.f12632a;
        int i3 = fVar.f12468g;
        String str2 = o;
        if (i3 >= 2) {
            r.e().a(str2, "Already stopped work for " + str);
            return;
        }
        fVar.f12468g = 2;
        r.e().a(str2, "Stopping work for WorkSpec " + str);
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        b.d(intent, kVar);
        bVar.execute(new s0(hVar, intent, i2, 2));
        if (!hVar.f12479d.e(kVar.f12632a)) {
            r.e().a(str2, "Processor does not have WorkSpec " + str + ". No need to reschedule");
            return;
        }
        r.e().a(str2, "WorkSpec " + str + " needs to be rescheduled");
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_SCHEDULE_WORK");
        b.d(intent2, kVar);
        bVar.execute(new s0(hVar, intent2, i2, 2));
    }

    public static void b(f fVar) {
        if (fVar.f12468g != 0) {
            r.e().a(o, "Already started work for " + fVar.f12464c);
            return;
        }
        fVar.f12468g = 1;
        r.e().a(o, "onAllConstraintsMet for " + fVar.f12464c);
        if (!fVar.f12465d.f12479d.h(fVar.f12473l, null)) {
            fVar.c();
            return;
        }
        v vVar = fVar.f12465d.f12478c;
        k kVar = fVar.f12464c;
        synchronized (vVar.f12783d) {
            r.e().a(v.f12780e, "Starting timer for " + kVar);
            vVar.a(kVar);
            u uVar = new u(vVar, kVar);
            vVar.b.put(kVar, uVar);
            vVar.f12782c.put(kVar, fVar);
            ((Handler) vVar.f12781a.b).postDelayed(uVar, 600000L);
        }
    }

    public final void c() {
        synchronized (this.f12467f) {
            try {
                if (this.n != null) {
                    this.n.e(null);
                }
                this.f12465d.f12478c.a(this.f12464c);
                PowerManager.WakeLock wakeLock = this.f12471j;
                if (wakeLock != null && wakeLock.isHeld()) {
                    r.e().a(o, "Releasing wakelock " + this.f12471j + "for WorkSpec " + this.f12464c);
                    this.f12471j.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() throws Throwable {
        String str = this.f12464c.f12632a;
        Context context = this.f12463a;
        StringBuilder sbZ = l.z(str, " (");
        sbZ.append(this.b);
        sbZ.append(")");
        this.f12471j = p.a(context, sbZ.toString());
        r rVarE = r.e();
        String str2 = o;
        rVarE.a(str2, "Acquiring wakelock " + this.f12471j + "for WorkSpec " + str);
        this.f12471j.acquire();
        s sVarJ = this.f12465d.f12480e.f12701c.D().j(str);
        if (sVarJ == null) {
            this.f12469h.execute(new e(this, 0));
            return;
        }
        boolean zC = sVarJ.c();
        this.f12472k = zC;
        if (zC) {
            this.n = androidx.work.impl.constraints.l.a(this.f12466e, sVarJ, this.f12474m, this);
        } else {
            r.e().a(str2, "No constraints for ".concat(str));
            this.f12469h.execute(new e(this, 1));
        }
    }

    @Override // androidx.work.impl.constraints.g
    public final void e(s sVar, androidx.work.impl.constraints.c cVar) {
        boolean z = cVar instanceof androidx.work.impl.constraints.a;
        androidx.appcompat.app.r rVar = this.f12469h;
        if (z) {
            rVar.execute(new e(this, 1));
        } else {
            rVar.execute(new e(this, 0));
        }
    }

    public final void f(boolean z) {
        r rVarE = r.e();
        StringBuilder sb = new StringBuilder("onExecuted ");
        k kVar = this.f12464c;
        sb.append(kVar);
        sb.append(", ");
        sb.append(z);
        rVarE.a(o, sb.toString());
        c();
        int i2 = this.b;
        h hVar = this.f12465d;
        androidx.work.impl.utils.taskexecutor.b bVar = this.f12470i;
        Context context = this.f12463a;
        if (z) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            b.d(intent, kVar);
            bVar.execute(new s0(hVar, intent, i2, 2));
        }
        if (this.f12472k) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            bVar.execute(new s0(hVar, intent2, i2, 2));
        }
    }
}
