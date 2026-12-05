package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.RemoteException;
import com.google.common.util.concurrent.j;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public abstract class zzfz implements ServiceConnection {
    protected final Object zza;
    protected zznh zzb;
    protected zzgm zzc;
    final /* synthetic */ zzgd zzd;

    public zzfz(zzgd zzgdVar) {
        Objects.requireNonNull(zzgdVar);
        this.zzd = zzgdVar;
        this.zza = new Object();
        this.zzc = new zzgm();
        zze();
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        zzd(zzcx.zzb(603, "AiCore service binding died.", null));
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        zzd(zzcx.zzb(605, "AiCore service returns null on binding.", null));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.zza) {
            this.zzc.zzd();
            this.zzb.zzl(zzcx.zzb(602, "AiCore service disconnected.", null));
            zze();
        }
    }

    public final j zza() {
        zznh zznhVar;
        synchronized (this.zza) {
            try {
                if (this.zzb.isCancelled()) {
                    zze();
                }
                zznhVar = this.zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zznhVar;
    }

    public abstract void zzb();

    public final void zzc(zzak zzakVar) {
        synchronized (this.zza) {
            this.zzb.zzk(zzcq.zzb(zzakVar, this.zzc));
            zzgd zzgdVar = this.zzd;
            if (!zzgd.zzs(zzgdVar)) {
                try {
                    zzakVar.asBinder().linkToDeath(zzgdVar, 0);
                } catch (RemoteException e2) {
                    zzd(zzcx.zzb(6, "AICore service died before linking death recipient.", e2));
                }
            }
        }
    }

    public final void zzd(zzcx zzcxVar) {
        synchronized (this.zza) {
            this.zzb.zzl(zzcxVar);
        }
        this.zzd.zzq();
    }

    public final void zze() {
        synchronized (this.zza) {
            this.zzb = zznh.zza();
            this.zzc = new zzgm();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004e A[Catch: all -> 0x0032, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000d, B:10:0x0015, B:12:0x001d, B:22:0x003a, B:23:0x0044, B:24:0x004e, B:25:0x0057, B:26:0x0063), top: B:30:0x0003, inners: #3, #3 }] */
    public final void zzf() {
        synchronized (this.zza) {
            zznh zznhVar = this.zzb;
            if (zznhVar == null || !zznhVar.isDone()) {
                this.zzd.zza.unbindService(this);
                this.zzc.zzd();
            } else if (this.zzb.isCancelled()) {
                LogInstrumentation.i(zzgd.zzc, "Service context future was cancelled, no need to unlinkToDeath.");
                this.zzd.zza.unbindService(this);
                this.zzc.zzd();
            } else {
                zzgd zzgdVar = this.zzd;
                if (zzgd.zzs(zzgdVar)) {
                    LogInstrumentation.i(zzgd.zzc, "Service context future was cancelled, no need to unlinkToDeath.");
                } else {
                    try {
                        ((zzcq) zzmp.zzh(this.zzb)).zza().asBinder().unlinkToDeath(zzgdVar, 0);
                    } catch (NoSuchElementException e2) {
                        LogInstrumentation.w(zzgd.zzc, "Attempted to unlink a death recipient that was not registered. This is safe to ignore.", e2);
                    } catch (RuntimeException e3) {
                        e = e3;
                        LogInstrumentation.e(zzgd.zzc, "Failed to get service for unbind, unable to call unlinkToDeath. Cause: ", e);
                    } catch (ExecutionException e4) {
                        e = e4;
                        LogInstrumentation.e(zzgd.zzc, "Failed to get service for unbind, unable to call unlinkToDeath. Cause: ", e);
                    }
                }
                this.zzd.zza.unbindService(this);
                this.zzc.zzd();
            }
            throw th;
        }
    }

    public final boolean zzg(Intent intent) {
        zzgd zzgdVar = this.zzd;
        return zzgdVar.zza.bindService(intent, this, true == zzgdVar.zzh ? 65 : 1);
    }
}
