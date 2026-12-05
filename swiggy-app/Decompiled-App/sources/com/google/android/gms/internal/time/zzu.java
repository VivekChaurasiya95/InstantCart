package com.google.android.gms.internal.time;

import android.content.Context;
import com.bumptech.glide.d;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.time.a;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class zzu implements zzax {
    private final zzao zza;
    private final zzbp zzb;
    private final zzbn zzc;
    private final Object zzd;
    private final zzau zze;
    private boolean zzf;

    public zzu(Context context, zzao zzaoVar, zzk zzkVar, Executor executor) {
        zzbr zzbrVar = new zzbr(context, zzkVar);
        zzbn zzbnVar = new zzbn(zzkVar);
        zzau zzauVar = new zzau(executor, zzcb.zza("BasicInternalTimeSignalSupplier"));
        this.zzd = new Object();
        this.zzb = zzbrVar;
        Objects.requireNonNull(zzaoVar);
        this.zza = zzaoVar;
        this.zzc = zzbnVar;
        this.zze = zzauVar;
    }

    public final String toString() {
        String str;
        synchronized (this.zzd) {
            str = "BasicInternalTimeSignalSupplier{parentInitializer=" + String.valueOf(this.zza) + ", tickerFactory=" + String.valueOf(this.zzc) + ", internalListenersManager=" + String.valueOf(this.zze) + ", timeSignalResultReceiver=" + String.valueOf(this.zzb) + ", disposed=" + this.zzf + "}";
        }
        return str;
    }

    @Override // com.google.android.gms.internal.time.zzax
    public final Task zza() {
        synchronized (this.zzd) {
            try {
                if (this.zzf) {
                    return d.J(null);
                }
                zzb();
                return this.zza.zzb();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzb() {
        synchronized (this.zzd) {
            this.zze.zze();
            this.zzb.zza();
            this.zzf = true;
        }
    }

    public final void zzc(zzq zzqVar) {
        synchronized (this.zzd) {
            try {
                if (this.zzf) {
                    return;
                }
                zzbn zzbnVar = this.zzc;
                zzo zzoVarZzc = zzqVar.zzc();
                zzaw zzawVar = new zzaw(zzqVar.zza(), zzqVar.zzb(), new a(zzbnVar.zza(zzoVarZzc.zza()), zzoVarZzc.zzb()), zzqVar.zze(), zzqVar.zzd());
                zzaw zzawVar2 = (zzaw) this.zze.zzc();
                if (zzawVar2 != null) {
                    a aVarZza = zzawVar2.zza();
                    a aVarZza2 = zzawVar.zza();
                    if (aVarZza.f21823a != aVarZza2.f21823a) {
                        throw new IllegalArgumentException("Ticks must be from the same origin");
                    }
                    if (aVarZza.b > aVarZza2.b) {
                        return;
                    }
                }
                this.zze.zzf(zzawVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.time.zzax
    public final void zzd(zzbc zzbcVar) {
        synchronized (this.zzd) {
            try {
                if (this.zzf) {
                    throw new IllegalStateException("dispose() has been called");
                }
                if (this.zze.zzb() != 0) {
                    throw new IllegalStateException("Listener already set");
                }
                zzau zzauVar = this.zze;
                Objects.requireNonNull(zzbcVar);
                zzauVar.zzd(zzbcVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zze() {
        this.zzb.zzb(null, new androidx.core.util.a() { // from class: com.google.android.gms.internal.time.zzt
            @Override // androidx.core.util.a
            public final void accept(Object obj) {
                this.zza.zzc((zzq) obj);
            }
        });
    }
}
