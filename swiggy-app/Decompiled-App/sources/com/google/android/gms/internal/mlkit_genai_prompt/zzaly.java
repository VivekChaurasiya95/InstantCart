package com.google.android.gms.internal.mlkit_genai_prompt;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.common.util.concurrent.j;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.genai.common.DownloadCallback;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.genai.common.StreamingCallback;
import com.google.mlkit.genai.common.internal.GenAiUtils;
import j$.time.Duration;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzaly implements AutoCloseable {
    private final zzcr zza;
    private final int zzb;
    private final zzalv zzc;
    private volatile zzcz zzd;
    private zzcy zze;
    private boolean zzf = true;

    public zzaly(ExecutorService executorService, int i2, int i3, zzalv zzalvVar) {
        zzct zzctVarZzb = zzcw.zzb(MlKitContext.getInstance().getApplicationContext());
        zzctVarZzb.zzc(Duration.ofMinutes(10L));
        if (executorService != null) {
            zzctVarZzb.zzf(executorService);
        }
        this.zza = new zzgd(zzctVarZzb.zzg());
        this.zzb = i2;
        this.zzc = zzalvVar;
        zzalvVar.zzd();
    }

    private static int zzb(zzcz zzczVar) {
        if (zzczVar != null) {
            return zzczVar.zze();
        }
        return -1;
    }

    @SuppressLint({"WrongConstant"})
    private final j zzc(j jVar, final zzalx zzalxVar) {
        return zzmp.zza(jVar, Throwable.class, new zzmf() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzali
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
            public final j zza(Object obj) {
                GenAiException genAiException;
                GenAiException genAiException2;
                Throwable th = (Throwable) obj;
                if (th instanceof GenAiException) {
                    genAiException2 = (GenAiException) th;
                } else {
                    if (th instanceof zzcx) {
                        zzcx zzcxVar = (zzcx) th;
                        genAiException = new GenAiException(zzcxVar, zzcxVar.zza());
                    } else {
                        genAiException = th instanceof CancellationException ? new GenAiException(zzix.zzc(th.getMessage()), th, 7) : new GenAiException(zzix.zzc(th.getMessage()), th, 0);
                    }
                    genAiException2 = genAiException;
                }
                zzalxVar.zza(genAiException2);
                return zzmp.zzb(genAiException2);
            }
        }, this.zza.zzf());
    }

    private final synchronized j zze() {
        if (this.zzd != null) {
            return zzmp.zzc(this.zzd);
        }
        zzcr zzcrVar = this.zza;
        if (GenAiUtils.isAiCoreCompatible(zzcrVar.zza())) {
            return zzmp.zzf(zzcrVar.zzb(this.zzb, -1), new zzip() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzalj
                @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzip
                public final Object zza(Object obj) {
                    zzcz zzczVar = (zzcz) obj;
                    this.zza.zzd = zzczVar;
                    return zzczVar;
                }
            }, zzcrVar.zzf());
        }
        return zzmp.zzb(new GenAiException(null, GenAiException.ErrorCode.AICORE_INCOMPATIBLE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final /* synthetic */ j zzg(Object obj, zzcy zzcyVar) throws Exception {
        try {
            return zzcyVar.zza(zzd(obj, null), true);
        } catch (GenAiException e2) {
            return zzmp.zzb(e2);
        }
    }

    public static /* synthetic */ zzcy zzi(zzaly zzalyVar, zzcz zzczVar) {
        zzcy zzcyVarZza = zzalyVar.zza(zzalyVar.zza, zzczVar);
        zzalyVar.zze = zzcyVarZza;
        return zzcyVarZza;
    }

    public static /* synthetic */ zzdk zzk(zzaly zzalyVar, long j2, Object obj, zzdk zzdkVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j2;
        zzajd zzajdVar = new zzajd();
        zzajdVar.zzb(zzaew.NO_ERROR);
        zzajdVar.zzc(Integer.valueOf(zzb(zzalyVar.zzd)));
        zzajdVar.zzf(Boolean.valueOf(zzalyVar.zzf));
        zzajdVar.zzg(Long.valueOf(jElapsedRealtime));
        zzalyVar.zzf = false;
        zzalyVar.zzc.zzc(zzajdVar, obj, zzdkVar.zza(), Duration.ofMillis(jElapsedRealtime));
        return zzdkVar;
    }

    public static /* synthetic */ j zzn(zzaly zzalyVar, zzcz zzczVar) {
        return zzczVar != null ? zzalyVar.zza.zzc(zzczVar) : zzmp.zzc(0);
    }

    public static /* synthetic */ Object zzv(zzaly zzalyVar, AtomicLong atomicLong, long j2, Object obj, Object obj2) {
        zzajd zzajdVar = new zzajd();
        zzajdVar.zzb(zzaew.NO_ERROR);
        zzajdVar.zzc(Integer.valueOf(zzb(zzalyVar.zzd)));
        zzajdVar.zzf(Boolean.valueOf(zzalyVar.zzf));
        zzajdVar.zzd(Long.valueOf(atomicLong.get()));
        zzajdVar.zzg(Long.valueOf(SystemClock.elapsedRealtime() - j2));
        zzalyVar.zzf = false;
        Object objZzf = zzalyVar.zzf(obj2);
        zzalyVar.zzc.zzf(zzajdVar, obj, objZzf);
        return objZzf;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.zza.close();
        this.zzf = true;
        this.zzc.zza();
    }

    public abstract zzcy zza(zzcr zzcrVar, zzcz zzczVar);

    public abstract Object zzd(Object obj, StreamingCallback streamingCallback) throws GenAiException;

    public abstract Object zzf(Object obj);

    public final j zzo() {
        zzcr zzcrVar = this.zza;
        return !GenAiUtils.isAiCoreCompatible(zzcrVar.zza()) ? zzmp.zzc(0) : zzc(zzmp.zzg(zze(), new zzmf() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzalr
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
            public final j zza(Object obj) {
                return zzaly.zzn(this.zza, (zzcz) obj);
            }
        }, zzcrVar.zzf()), zzalx.zzb);
    }

    public final j zzp(@NonNull final DownloadCallback downloadCallback) {
        return zzc(zzmp.zzg(zze(), new zzmf() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzalq
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
            public final j zza(Object obj) {
                zzaly zzalyVar = this.zza;
                return zzalyVar.zza.zze((zzcz) obj, new zzalt(zzalyVar, downloadCallback));
            }
        }, this.zza.zzf()), zzalx.zzb);
    }

    public final j zzq() {
        zzcy zzcyVar = this.zze;
        return zzcyVar != null ? zzmp.zzc(zzcyVar) : zzmp.zzf(zze(), new zzip() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzalf
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzip
            public final Object zza(Object obj) {
                return zzaly.zzi(this.zza, (zzcz) obj);
            }
        }, this.zza.zzf());
    }

    public final j zzr() {
        return zzc(zzmp.zzg(zze(), new zzmf() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzals
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
            public final j zza(Object obj) {
                zzcz zzczVar = (zzcz) obj;
                if (zzczVar == null) {
                    return zzmp.zzb(new IllegalStateException("Failed to get base model name. aiFeature is null."));
                }
                String strZzi = zzczVar.zzi();
                return ("nano-v4-full".equals(strZzi) && zzczVar.zzb() == 646) ? zzmp.zzc("nano-v4-fast") : zzmp.zzc(strZzi);
            }
        }, this.zza.zzf()), zzalx.zzb);
    }

    public final j zzs(final Object obj) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        j jVarZzq = zzq();
        zzmf zzmfVar = new zzmf() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzalk
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
            public final j zza(Object obj2) {
                return this.zza.zzg(obj, (zzcy) obj2);
            }
        };
        zzcr zzcrVar = this.zza;
        return zzc(zzmp.zzf(zzmp.zzg(jVarZzq, zzmfVar, zzcrVar.zzf()), new zzip() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzall
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzip
            public final Object zza(Object obj2) {
                zzdk zzdkVar = (zzdk) obj2;
                zzaly.zzk(this.zza, jElapsedRealtime, obj, zzdkVar);
                return zzdkVar;
            }
        }, zzcrVar.zzf()), new zzalx() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzalm
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzalx
            public final void zza(GenAiException genAiException) {
                zzaly zzalyVar = this.zza;
                zzalyVar.zzc.zzb(zzaly.zzb(zzalyVar.zzd), genAiException.getErrorCode());
            }
        });
    }

    public final j zzt() {
        return zzc(zzmp.zzg(zzq(), new zzmf() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzalg
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
            public final j zza(Object obj) {
                return ((zzcy) obj).zzb();
            }
        }, this.zza.zzf()), zzalx.zzb);
    }

    public final j zzu(final Object obj, final StreamingCallback streamingCallback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final AtomicLong atomicLong = new AtomicLong();
        final StreamingCallback streamingCallback2 = streamingCallback != null ? new StreamingCallback() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzaln
            @Override // com.google.mlkit.genai.common.StreamingCallback
            public final void onNewText(String str) {
                atomicLong.compareAndSet(0L, SystemClock.elapsedRealtime() - jElapsedRealtime);
                streamingCallback.onNewText(str);
            }
        } : null;
        j jVarZzq = zzq();
        zzmf zzmfVar = new zzmf() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzalh
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmf
            public final j zza(Object obj2) {
                return ((zzcy) obj2).zzc(this.zza.zzd(obj, streamingCallback2));
            }
        };
        zzcr zzcrVar = this.zza;
        return zzc(zzmp.zzf(zzmp.zzg(jVarZzq, zzmfVar, zzcrVar.zzf()), new zzip() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzalo
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzip
            public final Object zza(Object obj2) {
                return zzaly.zzv(this.zza, atomicLong, jElapsedRealtime, obj, obj2);
            }
        }, zzcrVar.zzf()), new zzalx() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzalp
            @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzalx
            public final void zza(GenAiException genAiException) {
                zzaly zzalyVar = this.zza;
                zzalyVar.zzc.zze(zzaly.zzb(zzalyVar.zzd), genAiException.getErrorCode());
            }
        });
    }

    public final ExecutorService zzw() {
        return this.zza.zzf();
    }
}
