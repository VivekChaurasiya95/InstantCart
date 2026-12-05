package com.google.android.gms.internal.time;

import android.content.Context;
import android.os.RemoteException;
import androidx.compose.ui.graphics.b;
import com.bumptech.glide.d;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.ApiMetadata;
import com.google.android.gms.common.api.ComplianceOptions;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.api.internal.w;
import com.google.android.gms.common.api.internal.x;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.time.c;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class zzah extends k implements zzao {
    static final i zza;
    public static final /* synthetic */ int zzb = 0;
    private static final h zzc;
    private static final a zzd;
    private final Object zze;
    private Task zzf;
    private boolean zzg;

    static {
        h hVar = new h();
        zzc = hVar;
        zzad zzadVar = new zzad();
        zzd = zzadVar;
        zza = new i("TrustedTime.API", zzadVar, hVar);
    }

    public zzah(Context context, i iVar) {
        super(context, null, iVar, e.d1, j.f20687c);
        this.zze = new Object();
    }

    public static Task zza(final zzah zzahVar, Executor executor, Task task) {
        if (!task.r()) {
            return zzca.zza(task);
        }
        final zzag zzagVar = (zzag) task.n();
        synchronized (zzahVar.zze) {
            try {
                if (zzahVar.zzg) {
                    zzagVar.zza();
                    return d.I(new IllegalStateException("dispose() called"));
                }
                w wVarBuilder = x.builder();
                wVarBuilder.f20673c = new Feature[]{c.f21824a};
                wVarBuilder.f20674d = 29822;
                wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.time.zzac
                    @Override // com.google.android.gms.common.api.internal.s
                    public final void accept(Object obj, Object obj2) throws RemoteException {
                        zzbu zzbuVar = (zzbu) obj;
                        zzaf zzafVar = new zzaf(this.zza, (com.google.android.gms.tasks.i) obj2);
                        zzbuVar.getContext();
                        ComplianceOptions complianceOptions = new ComplianceOptions(-1, -1, 0, true);
                        zzat zzatVar = (zzat) zzbuVar.getService();
                        ApiMetadata apiMetadata = new ApiMetadata(complianceOptions, false);
                        apiMetadata.f20580c = false;
                        zzatVar.zzc(zzafVar, apiMetadata);
                    }
                };
                return zzahVar.doRead(wVarBuilder.a()).l(executor, new com.google.android.gms.tasks.c() { // from class: com.google.android.gms.internal.time.zzv
                    @Override // com.google.android.gms.tasks.c
                    public final Object then(Task task2) {
                        int i2 = zzah.zzb;
                        zzag zzagVar2 = zzagVar;
                        if (!task2.r()) {
                            zzagVar2.zza();
                            return zzca.zza(task2);
                        }
                        zzu zzuVar = zzagVar2.zzb;
                        if (zzuVar == null) {
                            zzagVar2.zza();
                            return d.I(new IllegalStateException("taskChainState.timeSignalSupplier unexpectedly null"));
                        }
                        zzq zzqVar = (zzq) task2.n();
                        if (zzqVar != null) {
                            zzuVar.zzc(zzqVar);
                        }
                        return d.J(zzagVar2);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        String str;
        synchronized (this.zze) {
            str = "BasicInternalTimeSignalSupplierInitializer{task=" + String.valueOf(this.zzf) + ", disposed=" + this.zzg + "}";
        }
        return str;
    }

    @Override // com.google.android.gms.internal.time.zzao
    public final Task zzb() {
        synchronized (this.zze) {
            try {
                if (this.zzg) {
                    return d.J(null);
                }
                this.zzg = true;
                this.zzf = null;
                return d.J(null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.time.zzay
    public final Task zzc() {
        Task task;
        synchronized (this.zze) {
            try {
                if (this.zzg) {
                    throw new IllegalStateException("dispose() has been called");
                }
                if (this.zzf == null) {
                    w wVarBuilder = x.builder();
                    wVarBuilder.f20673c = new Feature[]{c.f21824a};
                    wVarBuilder.f20674d = 29801;
                    wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.time.zzab
                        @Override // com.google.android.gms.common.api.internal.s
                        public final void accept(Object obj, Object obj2) throws RemoteException {
                            zzbu zzbuVar = (zzbu) obj;
                            zzae zzaeVar = new zzae(this.zza, (com.google.android.gms.tasks.i) obj2);
                            zzbuVar.getContext();
                            ComplianceOptions complianceOptions = new ComplianceOptions(-1, -1, 0, true);
                            zzat zzatVar = (zzat) zzbuVar.getService();
                            ApiMetadata apiMetadata = new ApiMetadata(complianceOptions, false);
                            apiMetadata.f20580c = false;
                            zzatVar.zzd(zzaeVar, apiMetadata);
                        }
                    };
                    Task taskDoRead = doRead(wVarBuilder.a());
                    final zzag zzagVar = new zzag();
                    final Executor executorZza = zzhl.zza();
                    this.zzf = taskDoRead.l(executorZza, new com.google.android.gms.tasks.c(this) { // from class: com.google.android.gms.internal.time.zzw
                        @Override // com.google.android.gms.tasks.c
                        public final Object then(Task task2) {
                            int i2 = zzah.zzb;
                            zzag zzagVar2 = zzagVar;
                            if (task2.r()) {
                                zzagVar2.zza = (zzk) task2.n();
                                return d.J(zzagVar2);
                            }
                            zzagVar2.zza();
                            return zzca.zza(task2);
                        }
                    }).l(executorZza, new com.google.android.gms.tasks.c() { // from class: com.google.android.gms.internal.time.zzx
                        @Override // com.google.android.gms.tasks.c
                        public final Object then(Task task2) {
                            if (!task2.r()) {
                                return zzca.zza(task2);
                            }
                            zzag zzagVar2 = (zzag) task2.n();
                            zzk zzkVar = zzagVar2.zza;
                            if (zzkVar == null) {
                                zzagVar2.zza();
                                return d.I(new IllegalStateException("taskChainState.globalState unexpectedly null"));
                            }
                            zzah zzahVar = this.zza;
                            Context applicationContext = zzahVar.getApplicationContext();
                            zzagVar2.zzb = new zzu(applicationContext, zzahVar, zzkVar, b.d(applicationContext));
                            return d.J(zzagVar2);
                        }
                    }).l(executorZza, new com.google.android.gms.tasks.c() { // from class: com.google.android.gms.internal.time.zzy
                        @Override // com.google.android.gms.tasks.c
                        public final Object then(Task task2) {
                            return this.zza.zze(task2);
                        }
                    }).l(executorZza, new com.google.android.gms.tasks.c() { // from class: com.google.android.gms.internal.time.zzz
                        @Override // com.google.android.gms.tasks.c
                        public final Object then(Task task2) {
                            return zzah.zza(this.zza, executorZza, task2);
                        }
                    }).l(executorZza, new com.google.android.gms.tasks.c() { // from class: com.google.android.gms.internal.time.zzaa
                        @Override // com.google.android.gms.tasks.c
                        public final Object then(Task task2) {
                            return this.zza.zzd(task2);
                        }
                    });
                }
                task = this.zzf;
            } catch (Throwable th) {
                throw th;
            }
        }
        return task;
    }

    public final Task zzd(Task task) {
        if (!task.r()) {
            return zzca.zza(task);
        }
        zzag zzagVar = (zzag) task.n();
        synchronized (this.zze) {
            try {
                zzu zzuVar = zzagVar.zzb;
                if (zzuVar == null) {
                    zzagVar.zza();
                    return d.I(new IllegalStateException("taskChainState.timeSignalSupplier unexpectedly null"));
                }
                if (!this.zzg) {
                    return d.J(zzuVar);
                }
                zzagVar.zza();
                return d.I(new IllegalStateException("dispose() called"));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Task zze(Task task) {
        if (!task.r()) {
            return zzca.zza(task);
        }
        zzag zzagVar = (zzag) task.n();
        synchronized (this.zze) {
            try {
                if (this.zzg) {
                    zzagVar.zza();
                    return d.I(new IllegalStateException("dispose() called"));
                }
                zzu zzuVar = zzagVar.zzb;
                if (zzuVar == null) {
                    zzagVar.zza();
                    return d.I(new IllegalStateException("taskChainState.timeSignalSupplier unexpectedly null"));
                }
                zzuVar.zze();
                return d.J(zzagVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
