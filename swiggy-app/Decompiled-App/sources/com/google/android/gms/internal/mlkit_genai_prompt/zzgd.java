package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.ComponentName;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.UserManager;
import androidx.concurrent.futures.k;
import com.google.common.util.concurrent.j;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.network.interceptors.v;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public final class zzgd implements IBinder.DeathRecipient, zzcr {
    public static final /* synthetic */ int zzb = 0;
    private static final String zzc = "zzgd";
    private static final ComponentName zzd;
    private static final ComponentName zze;
    protected final Context zza;
    private final zzmz zzf;
    private final Executor zzg;
    private final boolean zzh;
    private final long zzi;
    private final ScheduledExecutorService zzj;
    private final UserManager zzk;
    private final boolean zzl;
    private final Object zzm = new Object();
    private zzfz zzn;
    private ScheduledFuture zzo;

    static {
        ComponentName componentName = new ComponentName("com.google.android.aicore", "com.google.android.apps.aicore.service.multiuser.AiCoreMultiUserService");
        zzd = componentName;
        zze = new ComponentName(componentName.getPackageName(), "com.google.android.apps.aicore.service.AiCoreService");
    }

    public zzgd(zzcw zzcwVar) {
        Context contextZza = zzcwVar.zza();
        this.zza = contextZza;
        this.zzf = zznf.zza(zzcwVar.zzf());
        this.zzg = zzcwVar.zze();
        this.zzh = zzcwVar.zzh();
        this.zzi = zzcwVar.zzc().toMillis();
        this.zzj = zzcwVar.zzg();
        this.zzk = (UserManager) contextZza.getSystemService(LogSubCategory.Action.USER);
        this.zzl = ((Boolean) zzcwVar.zzd().orElse(Boolean.TRUE)).booleanValue();
    }

    public static /* synthetic */ j zzk(int i2, int i3, zzak zzakVar) throws Exception {
        try {
            if (zzakVar.zzd() < 6) {
                return zzmp.zzb(zzcx.zzf(8, "getFeatureOrControl is not supported before AICoreVersion V7", null));
            }
            zzp zzpVarZzi = zzakVar.zzi(i2, -1);
            if (zzpVarZzi != null) {
                return zzmp.zzc(zzcz.zzg(zzpVarZzi));
            }
            Locale locale = Locale.ENGLISH;
            return zzmp.zzb(zzcx.zzd("Feature " + i2 + " is not available."));
        } catch (RemoteException e2) {
            LogInstrumentation.e(zzc, "AiCore service failed to get feature.", e2);
            return zzmp.zzb(zzcx.zzf(6, "AiCore service failed to get feature.", e2));
        }
    }

    public static /* synthetic */ j zzl(zzcz zzczVar, zzak zzakVar) throws Exception {
        try {
            return zzmp.zzc(Integer.valueOf(zzakVar.zzf(zzczVar.zzf())));
        } catch (RemoteException e2) {
            LogInstrumentation.e(zzc, "AiCore service failed to get feature status for ".concat(zzczVar.zzj()), e2);
            return zzmp.zzb(zzcx.zzf(6, "AiCore service failed to get feature status for ".concat(zzczVar.zzj()), e2));
        }
    }

    public static /* synthetic */ Object zzm(zzgd zzgdVar, zzcq zzcqVar, zzcz zzczVar, zzdj zzdjVar, androidx.concurrent.futures.j jVar) {
        try {
            if (zzcqVar.zza().zzd() > 0) {
                zzcqVar.zza().zzh(zzczVar.zzf(), new zzft(zzgdVar, zzdjVar, zzczVar, jVar));
            } else {
                zzcqVar.zza().zzg(zzczVar.zzf(), new zzfy(zzgdVar, zzdjVar, zzczVar, jVar));
            }
            return "requestDownloadableFeatureFuture";
        } catch (RemoteException e2) {
            LogInstrumentation.e(zzc, "AiCore service failed to download feature ".concat(zzczVar.zzj()), e2);
            jVar.d(zzcx.zzc(6, "AICore service failed to download feature ".concat(zzczVar.zzj()), e2));
            return "requestDownloadableFeatureFuture";
        } catch (RuntimeException e3) {
            LogInstrumentation.e(zzc, "AiCore service failed to download feature due to runtime error ".concat(zzczVar.zzj()), e3);
            jVar.d(zzcx.zzc(0, "AICore service failed to download feature due to runtime error ".concat(zzczVar.zzj()), e3));
            return "requestDownloadableFeatureFuture";
        }
    }

    public static /* synthetic */ void zzp(zzgd zzgdVar) {
        LogInstrumentation.i(zzc, "Cleaning up due to autoUnbind.");
        zzgdVar.zzq();
    }

    public static /* bridge */ /* synthetic */ boolean zzs(zzgd zzgdVar) {
        UserManager userManager = zzgdVar.zzk;
        return userManager != null && userManager.isSystemUser();
    }

    public static final ComponentName zzt() {
        return zzd;
    }

    private final zzfz zzu() {
        synchronized (this.zzm) {
            try {
                zzv();
                zzfz zzfzVar = this.zzn;
                if (zzfzVar != null) {
                    return zzfzVar;
                }
                zzgb zzgbVar = new zzgb(this, null);
                this.zzn = zzgbVar;
                zzgbVar.zzb();
                return zzgbVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void zzv() {
        long j2 = this.zzi;
        if (j2 <= 0) {
            return;
        }
        synchronized (this.zzm) {
            try {
                ScheduledFuture scheduledFuture = this.zzo;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.zzo = this.zzj.schedule(new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzfo
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzgd.zzp(this.zza);
                    }
                }, j2, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied(IBinder iBinder) {
        LogInstrumentation.i(zzc, "Binder died for component: ".concat(String.valueOf(iBinder)));
        zzq();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcr, java.lang.AutoCloseable
    public final void close() {
        zzq();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcr
    public final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcr
    public final j zzb(final int i2, int i3) {
        final int i4 = -1;
        return zzmp.zzg(zzj(), new zzmf(i2, i4) { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzfi
            public final /* synthetic */ int zza;

            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
            public final j zza(Object obj) {
                return zzgd.zzk(this.zza, -1, (zzak) obj);
            }
        }, this.zzf);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcr
    public final j zzc(final zzcz zzczVar) {
        return zzmp.zzg(zzj(), new zzmf() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzfk
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
            public final j zza(Object obj) {
                return zzgd.zzl(zzczVar, (zzak) obj);
            }
        }, this.zzf);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcr
    public final j zzd() {
        return zzu().zza();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcr
    public final j zze(final zzcz zzczVar, final zzdj zzdjVar) {
        return zzmp.zzg(zzu().zza(), new zzmf() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzfn
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
            public final j zza(Object obj) {
                final zzcq zzcqVar = (zzcq) obj;
                final zzcz zzczVar2 = zzczVar;
                final zzgd zzgdVar = this.zza;
                final zzdj zzdjVar2 = zzdjVar;
                return zzcqVar.zzc().zza(v.p(new k() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzfl
                    @Override // androidx.concurrent.futures.k
                    public final Object attachCompleter(androidx.concurrent.futures.j jVar) {
                        return zzgd.zzm(zzgdVar, zzcqVar, zzczVar2, zzdjVar2, jVar);
                    }
                }), new zziy() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzfm
                    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zziy
                    public final Object zza() {
                        int i2 = zzgd.zzb;
                        return zzcx.zzc(6, "AICore service disconnected", null);
                    }
                });
            }
        }, this.zzf);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcr
    public final zzmz zzf() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcr
    public final Executor zzg() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcr
    public final boolean zzh() {
        return this.zzl;
    }

    public final j zzj() {
        zzv();
        return (zzmi) zzmp.zzf(zzmi.zzv(zzu().zza()), new zzip() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzfj
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzip
            public final Object zza(Object obj) {
                return ((zzcq) obj).zza();
            }
        }, zznf.zzb());
    }

    public final void zzq() {
        synchronized (this.zzm) {
            try {
                zzfz zzfzVar = this.zzn;
                if (zzfzVar != null) {
                    zzfzVar.zzf();
                    this.zzn = null;
                }
                ScheduledFuture scheduledFuture = this.zzo;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    this.zzo = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
    }
}
