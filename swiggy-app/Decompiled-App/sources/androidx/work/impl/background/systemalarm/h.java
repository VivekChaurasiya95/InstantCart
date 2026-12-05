package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.appcompat.widget.s0;
import androidx.work.impl.l;
import androidx.work.impl.model.k;
import androidx.work.impl.model.m;
import androidx.work.impl.q;
import androidx.work.impl.utils.p;
import androidx.work.impl.utils.v;
import androidx.work.r;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements androidx.work.impl.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f12476k = r.g("SystemAlarmDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12477a;
    public final androidx.work.impl.utils.taskexecutor.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f12478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.work.impl.e f12479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f12480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f12481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f12482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Intent f12483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SystemAlarmService f12484i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m f12485j;

    public h(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.f12477a = applicationContext;
        androidx.work.impl.model.e eVar = new androidx.work.impl.model.e(new l(0));
        q qVarE = q.e(systemAlarmService);
        this.f12480e = qVarE;
        this.f12481f = new b(applicationContext, qVarE.b.f12353d, eVar);
        this.f12478c = new v(qVarE.b.f12356g);
        androidx.work.impl.e eVar2 = qVarE.f12704f;
        this.f12479d = eVar2;
        androidx.work.impl.utils.taskexecutor.a aVar = qVarE.f12702d;
        this.b = aVar;
        this.f12485j = new m(eVar2, aVar);
        eVar2.a(this);
        this.f12482g = new ArrayList();
        this.f12483h = null;
    }

    public static void b() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        defpackage.e.f("Needs to be invoked on the main thread.");
    }

    public final void a(Intent intent, int i2) {
        r rVarE = r.e();
        String str = f12476k;
        rVarE.a(str, "Adding command " + intent + " (" + i2 + ")");
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            r.e().h(str, "Unknown command. Ignoring");
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            b();
            synchronized (this.f12482g) {
                try {
                    Iterator it = this.f12482g.iterator();
                    while (it.hasNext()) {
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        intent.putExtra("KEY_START_ID", i2);
        synchronized (this.f12482g) {
            try {
                boolean zIsEmpty = this.f12482g.isEmpty();
                this.f12482g.add(intent);
                if (zIsEmpty) {
                    d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.work.impl.a
    public final void c(k kVar, boolean z) {
        androidx.work.impl.utils.taskexecutor.b bVar = ((androidx.work.impl.utils.taskexecutor.c) this.b).f12778d;
        String str = b.f12453f;
        Intent intent = new Intent(this.f12477a, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        b.d(intent, kVar);
        bVar.execute(new s0(this, intent, 0, 2));
    }

    public final void d() {
        b();
        PowerManager.WakeLock wakeLockA = p.a(this.f12477a, "ProcessCommand");
        try {
            wakeLockA.acquire();
            this.f12480e.f12702d.a(new g(this, 0));
        } finally {
            wakeLockA.release();
        }
    }
}
