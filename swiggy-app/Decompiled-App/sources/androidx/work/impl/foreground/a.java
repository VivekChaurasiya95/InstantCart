package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.compose.ui.platform.u0;
import androidx.work.impl.constraints.b;
import androidx.work.impl.constraints.g;
import androidx.work.impl.constraints.j;
import androidx.work.impl.model.k;
import androidx.work.impl.model.s;
import androidx.work.impl.q;
import androidx.work.impl.utils.o;
import androidx.work.r;
import com.google.gson.internal.c;
import defpackage.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements g, androidx.work.impl.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f12593j = r.g("SystemFgDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f12594a;
    public final androidx.work.impl.utils.taskexecutor.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f12595c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f12596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f12597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f12598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f12599g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f12600h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SystemForegroundService f12601i;

    public a(Context context) {
        q qVarE = q.e(context);
        this.f12594a = qVarE;
        this.b = qVarE.f12702d;
        this.f12596d = null;
        this.f12597e = new LinkedHashMap();
        this.f12599g = new HashMap();
        this.f12598f = new HashMap();
        this.f12600h = new j(qVarE.f12709k);
        qVarE.f12704f.a(this);
    }

    public static Intent a(Context context, k kVar, androidx.work.j jVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", kVar.f12632a);
        intent.putExtra("KEY_GENERATION", kVar.b);
        intent.putExtra("KEY_NOTIFICATION_ID", jVar.f12825a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", jVar.b);
        intent.putExtra("KEY_NOTIFICATION", jVar.f12826c);
        return intent;
    }

    public static Intent b(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    @Override // androidx.work.impl.a
    public final void c(k kVar, boolean z) {
        Map.Entry entry;
        synchronized (this.f12595c) {
            try {
                g1 g1Var = ((s) this.f12598f.remove(kVar)) != null ? (g1) this.f12599g.remove(kVar) : null;
                if (g1Var != null) {
                    g1Var.e(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        androidx.work.j jVar = (androidx.work.j) this.f12597e.remove(kVar);
        if (kVar.equals(this.f12596d)) {
            if (this.f12597e.size() > 0) {
                Iterator it = this.f12597e.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f12596d = (k) entry.getKey();
                if (this.f12601i != null) {
                    androidx.work.j jVar2 = (androidx.work.j) entry.getValue();
                    SystemForegroundService systemForegroundService = this.f12601i;
                    int i2 = jVar2.f12825a;
                    int i3 = jVar2.b;
                    Notification notification = jVar2.f12826c;
                    systemForegroundService.getClass();
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 31) {
                        u0.l(systemForegroundService, i2, notification, i3);
                    } else if (i4 >= 29) {
                        androidx.camera.camera2.internal.compat.a.r(systemForegroundService, i2, notification, i3);
                    } else {
                        systemForegroundService.startForeground(i2, notification);
                    }
                    this.f12601i.f12592c.cancel(jVar2.f12825a);
                }
            } else {
                this.f12596d = null;
            }
        }
        SystemForegroundService systemForegroundService2 = this.f12601i;
        if (jVar == null || systemForegroundService2 == null) {
            return;
        }
        r.e().a(f12593j, "Removing Notification (id: " + jVar.f12825a + ", workSpecId: " + kVar + ", notificationType: " + jVar.b);
        systemForegroundService2.f12592c.cancel(jVar.f12825a);
    }

    public final void d(Intent intent) {
        if (this.f12601i == null) {
            e.f("handleNotify was called on the destroyed dispatcher");
            return;
        }
        int i2 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        k kVar = new k(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        r rVarE = r.e();
        StringBuilder sbN = androidx.compose.ui.unit.a.n(intExtra, "Notifying with (id:", ", workSpecId: ", stringExtra, ", notificationType :");
        sbN.append(intExtra2);
        sbN.append(")");
        rVarE.a(f12593j, sbN.toString());
        if (notification == null) {
            c.t("Notification passed in the intent was null.");
            return;
        }
        androidx.work.j jVar = new androidx.work.j(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.f12597e;
        linkedHashMap.put(kVar, jVar);
        androidx.work.j jVar2 = (androidx.work.j) linkedHashMap.get(this.f12596d);
        if (jVar2 == null) {
            this.f12596d = kVar;
        } else {
            this.f12601i.f12592c.notify(intExtra, notification);
            if (Build.VERSION.SDK_INT >= 29) {
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    i2 |= ((androidx.work.j) ((Map.Entry) it.next()).getValue()).b;
                }
                jVar = new androidx.work.j(jVar2.f12825a, jVar2.f12826c, i2);
            } else {
                jVar = jVar2;
            }
        }
        SystemForegroundService systemForegroundService = this.f12601i;
        int i3 = jVar.f12825a;
        int i4 = jVar.b;
        Notification notification2 = jVar.f12826c;
        systemForegroundService.getClass();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 31) {
            u0.l(systemForegroundService, i3, notification2, i4);
        } else if (i5 >= 29) {
            androidx.camera.camera2.internal.compat.a.r(systemForegroundService, i3, notification2, i4);
        } else {
            systemForegroundService.startForeground(i3, notification2);
        }
    }

    @Override // androidx.work.impl.constraints.g
    public final void e(s sVar, androidx.work.impl.constraints.c cVar) {
        if (cVar instanceof b) {
            String str = sVar.f12654a;
            r.e().a(f12593j, "Constraints unmet for WorkSpec " + str);
            k kVarE = in.swiggy.android.feature.logout.a.E(sVar);
            int i2 = ((b) cVar).f12531a;
            q qVar = this.f12594a;
            qVar.f12702d.a(new o(qVar.f12704f, new androidx.work.impl.k(kVarE), true, i2));
        }
    }

    public final void f() {
        this.f12601i = null;
        synchronized (this.f12595c) {
            try {
                Iterator it = this.f12599g.values().iterator();
                while (it.hasNext()) {
                    ((g1) it.next()).e(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f12594a.f12704f.f(this);
    }

    public final void g(int i2) {
        r.e().f(f12593j, "Foreground service timed out, FGS type: " + i2);
        for (Map.Entry entry : this.f12597e.entrySet()) {
            if (((androidx.work.j) entry.getValue()).b == i2) {
                k kVar = (k) entry.getKey();
                q qVar = this.f12594a;
                qVar.f12702d.a(new o(qVar.f12704f, new androidx.work.impl.k(kVar), true, -128));
            }
        }
        SystemForegroundService systemForegroundService = this.f12601i;
        if (systemForegroundService != null) {
            systemForegroundService.f12591a = true;
            r.e().a(SystemForegroundService.f12590d, "Shutting down.");
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf();
        }
    }
}
