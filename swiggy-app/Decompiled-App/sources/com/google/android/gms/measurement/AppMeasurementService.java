package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.f1;
import com.google.android.gms.measurement.internal.g;
import com.google.android.gms.measurement.internal.g3;
import com.google.android.gms.measurement.internal.h0;
import com.google.android.gms.measurement.internal.h1;
import com.google.android.gms.measurement.internal.o2;
import com.google.android.gms.measurement.internal.u3;
import com.google.common.util.concurrent.h;

/* JADX INFO: loaded from: classes4.dex */
public final class AppMeasurementService extends Service implements g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f21312a;

    @Override // com.google.android.gms.measurement.internal.g3
    public final void a(Intent intent) {
        SparseArray sparseArray = WakefulBroadcastReceiver.f10839a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra == 0) {
            return;
        }
        SparseArray sparseArray2 = WakefulBroadcastReceiver.f10839a;
        synchronized (sparseArray2) {
            try {
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) sparseArray2.get(intExtra);
                if (wakeLock != null) {
                    wakeLock.release();
                    sparseArray2.remove(intExtra);
                } else {
                    Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.g3
    public final void b(JobParameters jobParameters) {
        throw new UnsupportedOperationException();
    }

    public final g c() {
        if (this.f21312a == null) {
            this.f21312a = new g(this, 5);
        }
        return this.f21312a;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        g gVarC = c();
        if (intent == null) {
            gVarC.h().f21443g.b("onBind called with null intent");
            return null;
        }
        gVarC.getClass();
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new h1(u3.e((Service) gVarC.b));
        }
        gVarC.h().f21446j.c("onBind received unknown action", action);
        return null;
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

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        g gVarC = c();
        h0 h0Var = f1.a((Service) gVarC.b, null, null).f21418i;
        f1.d(h0Var);
        if (intent == null) {
            h0Var.f21446j.b("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        h0Var.o.a(Integer.valueOf(i3), "Local AppMeasurementService called. startId, action", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        o2 o2Var = new o2(1);
        o2Var.f21547c = gVarC;
        o2Var.b = i3;
        o2Var.f21548d = h0Var;
        o2Var.f21549e = intent;
        u3 u3VarE = u3.e((Service) gVarC.b);
        u3VarE.zzl().E(new h(19, u3VarE, o2Var));
        return 2;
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
        return stopSelfResult(i2);
    }
}
