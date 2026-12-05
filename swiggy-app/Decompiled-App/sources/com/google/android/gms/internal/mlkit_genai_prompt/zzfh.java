package com.google.android.gms.internal.mlkit_genai_prompt;

import android.app.ActivityManager;
import android.os.RemoteException;
import androidx.concurrent.futures.k;
import com.google.common.util.concurrent.j;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.network.interceptors.v;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public abstract class zzfh implements zzcy {
    public static final /* synthetic */ int zzc = 0;
    private static final String zzd = "zzfh";
    protected final zzcz zza;
    protected final zzmz zzb;
    private final zzcr zze;
    private final zzdj zzf;
    private final Executor zzg;
    private final Object zzh = new Object();
    private j zzi;
    private j zzj;
    private j zzk;

    public zzfh(zzcr zzcrVar, zzcz zzczVar, zzdj zzdjVar) {
        this.zze = zzcrVar;
        this.zza = zzczVar;
        this.zzf = zzdjVar;
        this.zzb = zzcrVar.zzf();
        this.zzg = zzcrVar.zzg();
    }

    private final j zzf() {
        synchronized (this.zzh) {
            try {
                j jVar = this.zzj;
                zzcr zzcrVar = this.zze;
                if (jVar != zzcrVar.zzd() || this.zzi == null) {
                    this.zzi = (zzmi) zzmp.zzg(zzmi.zzv(zzcrVar.zzd()), new zzmf() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzez
                        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
                        public final j zza(Object obj) {
                            try {
                                return zzmp.zzc(Integer.valueOf(((zzcq) obj).zza().zze(this.zza.zza.zzf())));
                            } catch (RemoteException e2) {
                                return zzmp.zzb(zzcx.zzb(6, "Failed to connect to AICore service.", e2));
                            }
                        }
                    }, this.zzb);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return (zzmi) zzmp.zzg(zzmi.zzv(this.zzi), new zzmf() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzeq
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
            public final j zza(Object obj) {
                return zzfh.zzi(this.zza, (Integer) obj);
            }
        }, this.zzb);
    }

    public static /* synthetic */ j zzi(final zzfh zzfhVar, Integer num) {
        if (num.intValue() == 0 || num.intValue() == 2147483646) {
            return zzfhVar.zzv();
        }
        final int iIntValue = num.intValue();
        return (zzmi) zzmp.zzg(zzmi.zzv(zzmp.zze(new Callable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzdn
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                return Boolean.valueOf(runningAppProcessInfo.importance <= iIntValue);
            }
        }, zzfhVar.zze.zzf())), new zzmf() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzej
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
            public final j zza(Object obj) {
                return zzfh.zzl(this.zza, (Boolean) obj);
            }
        }, zzfhVar.zzb);
    }

    public static /* synthetic */ j zzk(final zzfh zzfhVar, final zzdj zzdjVar, Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            Executor executor = zzfhVar.zzg;
            final zzcx zzcxVarZzc = zzcx.zzc(0, "Feature is unavailable.", null);
            executor.execute(new Runnable(zzfhVar, zzdjVar, zzcxVarZzc) { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzex
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
            return zzmp.zzb(zzcxVarZzc);
        }
        if (iIntValue == 1 || iIntValue == 2) {
            return zzfhVar.zze.zze(zzfhVar.zza, zzdjVar);
        }
        if (iIntValue != 3) {
            return zzmp.zzb(zzcx.zzc(0, "Unexpected feature status: ".concat(String.valueOf(num)), null));
        }
        zzcz zzczVar = zzfhVar.zza;
        LogInstrumentation.i(zzd, "Feature " + zzczVar.zzj() + " is downloaded and ready.");
        zzfhVar.zzg.execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzew
            @Override // java.lang.Runnable
            public final void run() {
                zzdjVar.zza(this.zza.zza);
            }
        });
        return zzmp.zzd();
    }

    public static /* synthetic */ j zzl(zzfh zzfhVar, Boolean bool) {
        return !bool.booleanValue() ? zzmp.zzb(zzcx.zzb(30, "Request blocked due to background use.", null)) : zzfhVar.zzv();
    }

    public static /* synthetic */ j zzm(zzfh zzfhVar, zzcq zzcqVar) {
        try {
            return zzmp.zzc(new zzge(zzfhVar.zzg(zzcqVar.zza()), zzcqVar.zzc()));
        } catch (RemoteException e2) {
            LogInstrumentation.e(zzd, "Failed to initialize service.", e2);
            return zzmp.zzb(zzcx.zze(6, "Failed to initialize service.", e2));
        } catch (RuntimeException e3) {
            LogInstrumentation.e(zzd, "Failed to initialize service.", e3);
            return zzmp.zzb(zzcx.zze(0, "Failed to initialize service.", e3));
        }
    }

    public static /* synthetic */ Object zzn(zzfh zzfhVar, zzfg zzfgVar, androidx.concurrent.futures.j jVar) {
        try {
            final zzas zzasVarZzd = zzfhVar.zzd(zzfgVar.zzb(), new zzfd(zzfhVar, jVar));
            jVar.a(new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzet
                @Override // java.lang.Runnable
                public final void run() {
                    zzfh.zzt(zzasVarZzd);
                }
            }, zzfhVar.zzb);
            return "prepareInferenceEngineFuture";
        } catch (RemoteException e2) {
            LogInstrumentation.e(zzd, "Failed to prepare inference engine.", e2);
            jVar.d(zzcx.zzf(6, "Failed to prepare inference engine.", e2));
            return null;
        } catch (RuntimeException e3) {
            LogInstrumentation.e(zzd, "Failed to prepare inference engine.", e3);
            jVar.d(zzcx.zzf(0, "Failed to prepare inference engine.", e3));
            return null;
        }
    }

    public static /* synthetic */ Object zzo(zzfh zzfhVar, zzfg zzfgVar, Object obj, androidx.concurrent.futures.j jVar) {
        try {
            final zzas zzasVarZze = zzfhVar.zze(zzfgVar.zzb(), obj, new zzff(zzfhVar, jVar));
            jVar.a(new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzfa
                @Override // java.lang.Runnable
                public final void run() {
                    zzfh.zzu(zzasVarZze);
                }
            }, zzfhVar.zzb);
            return "runInferenceFuture";
        } catch (RemoteException e2) {
            LogInstrumentation.e(zzd, "Failed to run inference.", e2);
            jVar.d(zzcx.zze(6, "Failed to run inference.", e2));
            return null;
        } catch (RuntimeException e3) {
            LogInstrumentation.e(zzd, "Failed to run inference.", e3);
            jVar.d(zzcx.zze(0, "Failed to run inference.", e3));
            return null;
        }
    }

    public static /* synthetic */ Object zzp(zzfh zzfhVar, Object obj, boolean z, zzfg zzfgVar, androidx.concurrent.futures.j jVar) {
        try {
            final zzas zzasVarZzh = zzfhVar.zzh(obj, true, zzfgVar.zzb(), new zzfc(zzfhVar, jVar));
            jVar.a(new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzek
                @Override // java.lang.Runnable
                public final void run() {
                    zzfh.zzs(zzasVarZzh);
                }
            }, zzfhVar.zzb);
            return "getTokenInfoFuture";
        } catch (RemoteException e2) {
            LogInstrumentation.e(zzd, "Failed to tokenize the input query.", e2);
            jVar.d(zzcx.zzg(6, "Failed to tokenize the input query.", e2));
            return null;
        } catch (RuntimeException e3) {
            LogInstrumentation.e(zzd, "Failed to tokenize the input query.", e3);
            jVar.d(zzcx.zzg(0, "Failed to tokenize the input query.", e3));
            return null;
        }
    }

    public static /* synthetic */ void zzs(zzas zzasVar) {
        try {
            zzasVar.zzd();
        } catch (RemoteException e2) {
            LogInstrumentation.w(zzd, "Failed to cancel tokenization request", e2);
        }
    }

    public static /* synthetic */ void zzt(zzas zzasVar) {
        try {
            zzasVar.zzd();
        } catch (RemoteException e2) {
            LogInstrumentation.w(zzd, "Failed to cancel preparation of inference engine", e2);
        }
    }

    public static /* synthetic */ void zzu(zzas zzasVar) {
        try {
            zzasVar.zzd();
        } catch (RemoteException e2) {
            LogInstrumentation.w(zzd, "Failed to cancel inference", e2);
        }
    }

    private final j zzv() {
        j jVarZzd;
        j jVar;
        synchronized (this.zzh) {
            try {
                j jVar2 = this.zzj;
                zzcr zzcrVar = this.zze;
                if (jVar2 == zzcrVar.zzd() && (jVar = this.zzk) != null) {
                    return jVar;
                }
                final zzdj zzdjVar = this.zzf;
                if (zzcrVar.zzh()) {
                    jVarZzd = (zzmi) zzmp.zzg(zzmi.zzv(zzcrVar.zzc(this.zza)), new zzmf() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzep
                        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
                        public final j zza(Object obj) {
                            return zzfh.zzk(this.zza, zzdjVar, (Integer) obj);
                        }
                    }, this.zzb);
                } else {
                    LogInstrumentation.i(zzd, "Auto-download is disabled, skipping download.");
                    jVarZzd = zzmp.zzd();
                }
                zzmi zzmiVarZzv = zzmi.zzv(jVarZzd);
                zzmf zzmfVar = new zzmf() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzfb
                    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
                    public final j zza(Object obj) {
                        return this.zza.zze.zzd();
                    }
                };
                zzmz zzmzVar = this.zzb;
                zzmi zzmiVar = (zzmi) zzmp.zzg((zzmi) zzmp.zzg(zzmiVarZzv, zzmfVar, zzmzVar), new zzmf() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzei
                    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
                    public final j zza(Object obj) {
                        return zzfh.zzm(this.zza, (zzcq) obj);
                    }
                }, zzmzVar);
                this.zzk = zzmiVar;
                this.zzj = zzcrVar.zzd();
                zzmp.zzi(zzmiVar, new zzfe(this), zznf.zzb());
                return zzmiVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcy
    public final j zza(final Object obj, boolean z) {
        final boolean z2 = true;
        return zzmp.zzg(zzf(), new zzmf(obj, z2) { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzeu
            public final /* synthetic */ Object zzb;

            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
            public final j zza(Object obj2) {
                zzfg zzfgVar = (zzfg) obj2;
                return zzfgVar.zza().zza(v.p(new k(this.zzb, true, zzfgVar) { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzel
                    public final /* synthetic */ Object zzb;
                    public final /* synthetic */ zzfg zzc;

                    {
                        this.zzc = zzfgVar;
                    }

                    @Override // androidx.concurrent.futures.k
                    public final Object attachCompleter(androidx.concurrent.futures.j jVar) {
                        return zzfh.zzp(this.zza, this.zzb, true, this.zzc, jVar);
                    }
                }), new zziy() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzem
                    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zziy
                    public final Object zza() {
                        return zzcx.zzg(6, "AICore service disconnected", null);
                    }
                });
            }
        }, this.zzb);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcy
    public final j zzb() {
        return zzmp.zzg(zzf(), new zzmf() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzey
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
            public final j zza(Object obj) {
                final zzfg zzfgVar = (zzfg) obj;
                final zzfh zzfhVar = this.zza;
                return zzfgVar.zza().zza(v.p(new k() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzer
                    @Override // androidx.concurrent.futures.k
                    public final Object attachCompleter(androidx.concurrent.futures.j jVar) {
                        return zzfh.zzn(zzfhVar, zzfgVar, jVar);
                    }
                }), new zziy() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzes
                    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zziy
                    public final Object zza() {
                        return zzcx.zzf(6, "AICore service disconnected", null);
                    }
                });
            }
        }, this.zzb);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcy
    public final j zzc(final Object obj) {
        return zzmp.zzg(zzf(), new zzmf() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzev
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
            public final j zza(Object obj2) {
                final zzfg zzfgVar = (zzfg) obj2;
                final zzfh zzfhVar = this.zza;
                final Object obj3 = obj;
                return zzfgVar.zza().zza(v.p(new k() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzen
                    @Override // androidx.concurrent.futures.k
                    public final Object attachCompleter(androidx.concurrent.futures.j jVar) {
                        return zzfh.zzo(zzfhVar, zzfgVar, obj3, jVar);
                    }
                }), new zziy() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzeo
                    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zziy
                    public final Object zza() {
                        return zzcx.zzf(6, "AICore service disconnected", null);
                    }
                });
            }
        }, this.zzb);
    }

    public abstract zzas zzd(Object obj, zzbm zzbmVar) throws RemoteException;

    public abstract zzas zze(Object obj, Object obj2, zzgo zzgoVar) throws RemoteException;

    public abstract Object zzg(zzak zzakVar) throws RemoteException;

    public zzas zzh(Object obj, boolean z, Object obj2, zzbo zzboVar) throws RemoteException {
        LogInstrumentation.w(zzd, "getTokenInfo() is not supported.");
        zzboVar.zzb(8);
        return new zzgn();
    }
}
