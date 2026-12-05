package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import androidx.core.provider.j;
import com.google.android.gms.measurement.internal.f1;
import com.google.android.gms.measurement.internal.g;
import com.google.android.gms.measurement.internal.g3;
import com.google.android.gms.measurement.internal.h0;
import com.google.android.gms.measurement.internal.u3;
import com.google.common.util.concurrent.h;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(24)
public final class AppMeasurementJobService extends JobService implements g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f21310a;

    @Override // com.google.android.gms.measurement.internal.g3
    public final void a(Intent intent) {
    }

    @Override // com.google.android.gms.measurement.internal.g3
    public final void b(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    public final g c() {
        if (this.f21310a == null) {
            this.f21310a = new g(this, 5);
        }
        return this.f21310a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        h0 h0Var = f1.a((Service) c().b, null, null).f21418i;
        f1.d(h0Var);
        h0Var.o.b("Local AppMeasurementService is starting up");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        h0 h0Var = f1.a((Service) c().b, null, null).f21418i;
        f1.d(h0Var);
        h0Var.o.b("Local AppMeasurementService is shutting down");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        g gVarC = c();
        if (intent == null) {
            gVarC.h().f21443g.b("onRebind called with null intent");
            return;
        }
        gVarC.getClass();
        gVarC.h().o.c("onRebind called. action", intent.getAction());
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        g gVarC = c();
        h0 h0Var = f1.a((Service) gVarC.b, null, null).f21418i;
        f1.d(h0Var);
        String string = jobParameters.getExtras().getString("action");
        h0Var.o.c("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        j jVar = new j(12);
        jVar.b = gVarC;
        jVar.f9835c = h0Var;
        jVar.f9836d = jobParameters;
        u3 u3VarE = u3.e((Service) gVarC.b);
        u3VarE.zzl().E(new h(19, u3VarE, jVar));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        g gVarC = c();
        if (intent == null) {
            gVarC.h().f21443g.b("onUnbind called with null intent");
            return true;
        }
        gVarC.getClass();
        gVarC.h().o.c("onUnbind called for intent. action", intent.getAction());
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.g3
    public final boolean zza(int i2) {
        throw new UnsupportedOperationException();
    }
}
