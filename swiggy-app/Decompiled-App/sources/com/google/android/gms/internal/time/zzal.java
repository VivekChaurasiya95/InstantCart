package com.google.android.gms.internal.time;

import androidx.camera.camera2.internal.l;
import com.bumptech.glide.d;
import com.google.android.gms.tasks.Task;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzal implements zzax {
    private final String zza;
    private final zzau zzb;
    private final zzbc zzc;
    private final Object zzd;
    private boolean zze;
    private final zzbi zzf;

    public zzal(zzbi zzbiVar) {
        zzau zzauVar = new zzau(zzhl.zza(), zzcb.zza("DelegatingInternalTimeSignalSupplier"));
        String strJ = l.j(System.identityHashCode(this), "DelegatingInternalTimeSignalSupplier[", "]");
        this.zza = strJ;
        this.zzd = new Object();
        Objects.requireNonNull(zzbiVar);
        this.zzf = zzbiVar;
        this.zzb = zzauVar;
        zzbc zzbcVar = new zzbc() { // from class: com.google.android.gms.internal.time.zzak
            @Override // com.google.android.gms.internal.time.zzbc
            public final void zza(zzaw zzawVar) {
                zzal.zzb(this.zza, zzawVar);
            }
        };
        this.zzc = zzbcVar;
        zzbiVar.zzb(zzbcVar);
        ((zzec) zzaj.zza.zzf()).zzm("%s: Construction complete", strJ);
    }

    public static /* synthetic */ void zzb(zzal zzalVar, zzaw zzawVar) {
        synchronized (zzalVar.zzd) {
            try {
                if (zzalVar.zze) {
                    ((zzec) zzaj.zza.zzf()).zzn("%s: Discarding timeSignal=%s, instance is disposed()", zzalVar.zza, zzawVar);
                    return;
                }
                ((zzec) zzaj.zza.zzf()).zzn("%s: Notifying listener about timeSignal=%s", zzalVar.zza, zzawVar);
                zzau zzauVar = zzalVar.zzb;
                Objects.requireNonNull(zzauVar);
                zzauVar.zzf(zzawVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        String str;
        synchronized (this.zzd) {
            str = "DelegatingInternalTimeSignalSupplier{supplierIdentity='" + this.zza + "', sharedTimeSignalSupplier=" + String.valueOf(this.zzf) + ", internalListenersManager=" + String.valueOf(this.zzb) + ", sharedTimeSignalSupplierListener=" + String.valueOf(this.zzc) + ", disposed=" + this.zze + "}";
        }
        return str;
    }

    @Override // com.google.android.gms.internal.time.zzax
    public final Task zza() {
        ((zzec) zzaj.zza.zzf()).zzm("%s: dispose() called", this.zza);
        synchronized (this.zzd) {
            try {
                if (this.zze) {
                    return d.J(null);
                }
                this.zzb.zze();
                this.zze = true;
                this.zzf.zzc(this.zzc);
                return this.zzf.zza();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.time.zzax
    public final void zzd(zzbc zzbcVar) {
        ((zzec) zzaj.zza.zzf()).zzn("%s: Adding listener %s", this.zza, zzbcVar);
        synchronized (this.zzd) {
            try {
                if (this.zze) {
                    throw new IllegalStateException("dispose() has been called");
                }
                if (this.zzb.zzb() != 0) {
                    throw new IllegalStateException("listener already set");
                }
                zzau zzauVar = this.zzb;
                Objects.requireNonNull(zzbcVar);
                zzauVar.zzd(zzbcVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
