package com.google.android.gms.analytics;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import com.google.android.gms.internal.gtm.zzfo;
import com.google.android.gms.internal.gtm.zzfp;

/* JADX INFO: loaded from: classes4.dex */
public final class AnalyticsService extends Service implements zzfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public zzfp f20277a;

    public final zzfp a() {
        if (this.f20277a == null) {
            this.f20277a = new zzfp(this);
        }
        return this.f20277a;
    }

    @Override // com.google.android.gms.internal.gtm.zzfo
    public final boolean callServiceStopSelfResult(int i2) {
        return stopSelfResult(i2);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        a();
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        a().zze();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        a().zzf();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        a().zza(intent, i2, i3);
        return 2;
    }

    @Override // com.google.android.gms.internal.gtm.zzfo
    public final void zza(JobParameters jobParameters, boolean z) {
        throw new UnsupportedOperationException();
    }
}
