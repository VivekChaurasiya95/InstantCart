package com.google.android.gms.internal.time;

import android.annotation.SuppressLint;
import com.bumptech.glide.d;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.time.b;
import com.google.android.gms.time.trustedtime.a;
import com.google.android.gms.time.trustedtime.c;
import defpackage.e;
import j$.time.Instant;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbt implements b {
    private final zzax zza;
    private final zzs zzb;
    private final Object zzc = new Object();
    private final zzbc zzd;
    private boolean zze;

    public zzbt(zzax zzaxVar, zzs zzsVar) {
        Objects.requireNonNull(zzaxVar);
        this.zza = zzaxVar;
        Objects.requireNonNull(zzsVar);
        this.zzb = zzsVar;
        zzbc zzbcVar = new zzbc() { // from class: com.google.android.gms.internal.time.zzbs
            @Override // com.google.android.gms.internal.time.zzbc
            public final void zza(zzaw zzawVar) {
                zzbt.zza(this.zza, zzawVar);
            }
        };
        this.zzd = zzbcVar;
        zzaxVar.zzd(zzbcVar);
    }

    public static /* synthetic */ void zza(zzbt zzbtVar, zzaw zzawVar) {
        synchronized (zzbtVar.zzc) {
            try {
                if (zzbtVar.zze) {
                    return;
                }
                zzbo zzboVar = new zzbo(zzawVar);
                zzs zzsVar = zzbtVar.zzb;
                Objects.requireNonNull(zzsVar);
                zzsVar.zzf(zzboVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void zzb() {
        if (this.zze) {
            e.f("dispose() has been called");
        }
    }

    @Override // com.google.android.gms.time.b
    public final void addTimeSignalListener(com.google.android.gms.time.trustedtime.b bVar) {
        synchronized (this.zzc) {
            zzb();
            this.zzb.zzd(bVar);
        }
    }

    @Override // com.google.android.gms.time.b
    @SuppressLint({"NewApi"})
    public final Instant computeCurrentInstant() {
        a aVarComputeCurrentInstant;
        c latestTimeSignal = getLatestTimeSignal();
        if (latestTimeSignal == null || (aVarComputeCurrentInstant = latestTimeSignal.computeCurrentInstant()) == null) {
            return null;
        }
        return Instant.ofEpochMilli(aVarComputeCurrentInstant.b);
    }

    @Override // com.google.android.gms.time.b
    public final Long computeCurrentUnixEpochMillis() {
        a aVarComputeCurrentInstant;
        c latestTimeSignal = getLatestTimeSignal();
        if (latestTimeSignal == null || (aVarComputeCurrentInstant = latestTimeSignal.computeCurrentInstant()) == null) {
            return null;
        }
        return Long.valueOf(aVarComputeCurrentInstant.b);
    }

    @Override // com.google.android.gms.time.b
    public final Task<Void> dispose() {
        synchronized (this.zzc) {
            try {
                if (this.zze) {
                    return d.J(null);
                }
                this.zzb.zze();
                this.zze = true;
                return this.zza.zza();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void finalize() throws Throwable {
        synchronized (this.zzc) {
            try {
                if (!this.zze) {
                    ((zzec) zzaj.zza.zzf()).zzl("TrustedTimeClientAdapter.finalize() causing dispose()");
                    dispose();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        super.finalize();
    }

    @Override // com.google.android.gms.time.b
    public final c getLatestTimeSignal() {
        c cVar;
        synchronized (this.zzc) {
            zzb();
            cVar = (c) this.zzb.zzc();
        }
        return cVar;
    }

    @Override // com.google.android.gms.time.b
    public final void removeTimeSignalListener(com.google.android.gms.time.trustedtime.b bVar) {
        synchronized (this.zzc) {
            zzb();
            this.zzb.zzg(bVar);
        }
    }

    public final String toString() {
        String str;
        synchronized (this.zzc) {
            str = "TrustedTimeClientAdapter{internalTimeSignalSupplier=" + String.valueOf(this.zza) + ", apiListenersManager=" + String.valueOf(this.zzb) + ", disposed=" + this.zze + "}";
        }
        return str;
    }
}
