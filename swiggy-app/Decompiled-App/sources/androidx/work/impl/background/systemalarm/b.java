package androidx.work.impl.background.systemalarm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.widget.s0;
import androidx.work.NetworkType;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.model.i;
import androidx.work.impl.model.j;
import androidx.work.impl.model.k;
import androidx.work.impl.model.m;
import androidx.work.r;
import androidx.work.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements androidx.work.impl.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f12453f = r.g("CommandHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12454a;
    public final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f12455c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f12456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.work.impl.model.e f12457e;

    public b(Context context, s sVar, androidx.work.impl.model.e eVar) {
        this.f12454a = context;
        this.f12456d = sVar;
        this.f12457e = eVar;
    }

    public static k b(Intent intent) {
        return new k(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void d(Intent intent, k kVar) {
        intent.putExtra("KEY_WORKSPEC_ID", kVar.f12632a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", kVar.b);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x038e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Intent intent, int i2, h hVar) {
        List<androidx.work.impl.k> listO;
        String action = intent.getAction();
        int i3 = 2;
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            r.e().a(f12453f, "Handling constraints changed " + intent);
            Context context = this.f12454a;
            d dVar = new d(context, this.f12456d, i2, hVar);
            ArrayList<androidx.work.impl.model.s> arrayListH = hVar.f12480e.f12701c.D().h();
            String str = c.f12458a;
            Iterator it = arrayListH.iterator();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            while (it.hasNext()) {
                androidx.work.e eVar = ((androidx.work.impl.model.s) it.next()).f12662j;
                z |= eVar.f12381e;
                z2 |= eVar.f12379c;
                z3 |= eVar.f12382f;
                z4 |= eVar.f12378a != NetworkType.NOT_REQUIRED;
                if (z && z2 && z3 && z4) {
                    break;
                }
            }
            String str2 = ConstraintProxyUpdateReceiver.f12448a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z2).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z4);
            context.sendBroadcast(intent2);
            ArrayList<androidx.work.impl.model.s> arrayList = new ArrayList(arrayListH.size());
            dVar.f12460a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (androidx.work.impl.model.s sVar : arrayListH) {
                if (jCurrentTimeMillis >= sVar.a() && (!sVar.c() || dVar.f12461c.a(sVar))) {
                    arrayList.add(sVar);
                }
            }
            for (androidx.work.impl.model.s sVar2 : arrayList) {
                String str3 = sVar2.f12654a;
                k kVarE = in.swiggy.android.feature.logout.a.E(sVar2);
                Intent intent3 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                d(intent3, kVarE);
                r.e().a(d.f12459d, "Creating a delay_met command for workSpec with id (" + str3 + ")");
                ((androidx.work.impl.utils.taskexecutor.c) hVar.b).f12778d.execute(new s0(hVar, intent3, dVar.b, i3));
            }
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            r.e().a(f12453f, "Handling reschedule " + intent + ", " + i2);
            hVar.f12480e.i();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            r.e().c(f12453f, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            Context context2 = this.f12454a;
            k kVarB = b(intent);
            r rVarE = r.e();
            String str4 = f12453f;
            rVarE.a(str4, "Handling schedule work for " + kVarB);
            WorkDatabase workDatabase = hVar.f12480e.f12701c;
            workDatabase.c();
            try {
                androidx.work.impl.model.s sVarJ = workDatabase.D().j(kVarB.f12632a);
                if (sVarJ == null) {
                    r.e().h(str4, "Skipping scheduling " + kVarB + " because it's no longer in the DB");
                    return;
                }
                if (sVarJ.b.isFinished()) {
                    r.e().h(str4, "Skipping scheduling " + kVarB + "because it is finished.");
                    return;
                }
                long jA = sVarJ.a();
                if (sVarJ.c()) {
                    r.e().a(str4, "Opportunistically setting an alarm for " + kVarB + "at " + jA);
                    a.b(context2, workDatabase, kVarB, jA);
                    Intent intent4 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                    intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                    ((androidx.work.impl.utils.taskexecutor.c) hVar.b).f12778d.execute(new s0(hVar, intent4, i2, i3));
                } else {
                    r.e().a(str4, "Setting up Alarms for " + kVarB + "at " + jA);
                    a.b(context2, workDatabase, kVarB, jA);
                }
                workDatabase.v();
                return;
            } finally {
                workDatabase.r();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            synchronized (this.f12455c) {
                try {
                    k kVarB2 = b(intent);
                    r rVarE2 = r.e();
                    String str5 = f12453f;
                    rVarE2.a(str5, "Handing delay met for " + kVarB2);
                    if (this.b.containsKey(kVarB2)) {
                        r.e().a(str5, "WorkSpec " + kVarB2 + " is is already being handled for ACTION_DELAY_MET");
                    } else {
                        f fVar = new f(this.f12454a, i2, hVar, this.f12457e.p(kVarB2));
                        this.b.put(kVarB2, fVar);
                        fVar.d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                r.e().h(f12453f, "Ignoring intent " + intent);
                return;
            }
            k kVarB3 = b(intent);
            boolean z5 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
            r.e().a(f12453f, "Handling onExecutionCompleted " + intent + ", " + i2);
            c(kVarB3, z5);
            return;
        }
        androidx.work.impl.model.e eVar2 = this.f12457e;
        Bundle extras2 = intent.getExtras();
        String string = extras2.getString("KEY_WORKSPEC_ID");
        if (extras2.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i4 = extras2.getInt("KEY_WORKSPEC_GENERATION");
            ArrayList arrayList2 = new ArrayList(1);
            androidx.work.impl.k kVarN = eVar2.n(new k(string, i4));
            listO = arrayList2;
            if (kVarN != null) {
                arrayList2.add(kVarN);
                listO = arrayList2;
            }
        } else {
            listO = eVar2.o(string);
        }
        for (androidx.work.impl.k kVar : listO) {
            r.e().a(f12453f, "Handing stopWork work for " + string);
            m mVar = hVar.f12485j;
            mVar.getClass();
            kVar.getClass();
            mVar.o(kVar, -512);
            k kVar2 = kVar.f12610a;
            Context context3 = this.f12454a;
            WorkDatabase workDatabase2 = hVar.f12480e.f12701c;
            String str6 = a.f12452a;
            j jVarA = workDatabase2.A();
            androidx.work.impl.model.h hVarA = jVarA.A(kVar2);
            if (hVarA != null) {
                a.a(context3, kVar2, hVarA.f12627c);
                r.e().a(a.f12452a, "Removing SystemIdInfo for workSpecId (" + kVar2 + ")");
                String str7 = kVar2.f12632a;
                int i5 = kVar2.b;
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) jVarA.f12629a;
                workDatabase_Impl.b();
                i iVar = (i) jVarA.f12630c;
                androidx.sqlite.db.framework.h hVarG = iVar.g();
                hVarG.n0(1, str7);
                hVarG.b(2, i5);
                workDatabase_Impl.c();
                try {
                    hVarG.a();
                    workDatabase_Impl.v();
                    workDatabase_Impl.r();
                    iVar.p(hVarG);
                } catch (Throwable th2) {
                    workDatabase_Impl.r();
                    throw th2;
                }
            }
            hVar.c(kVar2, false);
        }
    }

    @Override // androidx.work.impl.a
    public final void c(k kVar, boolean z) {
        synchronized (this.f12455c) {
            try {
                f fVar = (f) this.b.remove(kVar);
                this.f12457e.n(kVar);
                if (fVar != null) {
                    fVar.f(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
