package com.google.android.gms.measurement.internal;

import android.app.AlarmManager;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.zzct;

/* JADX INFO: loaded from: classes4.dex */
public final class m3 extends p3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AlarmManager f21530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k3 f21531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f21532g;

    public m3(u3 u3Var) {
        super(u3Var);
        this.f21530e = (AlarmManager) ((f1) this.b).f21411a.getSystemService("alarm");
    }

    @Override // com.google.android.gms.measurement.internal.p3
    public final boolean B() {
        f1 f1Var = (f1) this.b;
        AlarmManager alarmManager = this.f21530e;
        if (alarmManager != null) {
            Context context = f1Var.f21411a;
            alarmManager.cancel(zzct.zza(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), zzct.zza));
        }
        JobScheduler jobScheduler = (JobScheduler) f1Var.f21411a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(D());
        }
        return false;
    }

    public final void C() {
        f1 f1Var = (f1) this.b;
        z();
        zzj().o.b("Unscheduling upload");
        AlarmManager alarmManager = this.f21530e;
        if (alarmManager != null) {
            Context context = f1Var.f21411a;
            alarmManager.cancel(zzct.zza(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), zzct.zza));
        }
        E().a();
        JobScheduler jobScheduler = (JobScheduler) f1Var.f21411a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(D());
        }
    }

    public final int D() {
        if (this.f21532g == null) {
            this.f21532g = Integer.valueOf(("measurement" + ((f1) this.b).f21411a.getPackageName()).hashCode());
        }
        return this.f21532g.intValue();
    }

    public final m E() {
        if (this.f21531f == null) {
            this.f21531f = new k3(this, this.f21537c.f21669l, 1);
        }
        return this.f21531f;
    }
}
