package com.google.android.gms.internal.time;

import androidx.camera.camera2.internal.l;
import com.google.android.gms.time.a;
import defpackage.w;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaw {
    private final zzg zza;
    private final zzi zzb;
    private final a zzc;
    private final zzco zzd;
    private final zzco zze;

    public zzaw(zzg zzgVar, zzi zziVar, a aVar, List list, List list2) {
        Objects.requireNonNull(zzgVar);
        this.zza = zzgVar;
        Objects.requireNonNull(zziVar);
        this.zzb = zziVar;
        Objects.requireNonNull(aVar);
        this.zzc = aVar;
        this.zze = zzco.zzj(list);
        this.zzd = zzco.zzj(list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzaw)) {
            return false;
        }
        zzaw zzawVar = (zzaw) obj;
        return Objects.equals(this.zza, zzawVar.zza) && Objects.equals(this.zzb, zzawVar.zzb) && Objects.equals(this.zzc, zzawVar.zzc) && Objects.equals(this.zzd, zzawVar.zzd) && Objects.equals(this.zze, zzawVar.zze);
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }

    public final String toString() {
        zzco zzcoVar = this.zze;
        zzco zzcoVar2 = this.zzd;
        a aVar = this.zzc;
        zzi zziVar = this.zzb;
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(zziVar);
        String strValueOf3 = String.valueOf(aVar);
        String strValueOf4 = String.valueOf(zzcoVar2);
        String strValueOf5 = String.valueOf(zzcoVar);
        StringBuilder sbW = w.w("InternalTimeSignal{estimatedError=", strValueOf, ", currentTime=", strValueOf2, ", acquisitionTicks=");
        androidx.compose.ui.unit.a.z(sbW, strValueOf3, ", futureUnixEpochClockAdjustments=", strValueOf4, ", pastUnixEpochClockAdjustments=");
        return l.v(sbW, strValueOf5, "}");
    }

    public final a zza() {
        return this.zzc;
    }

    public final zzg zzb() {
        return this.zza;
    }

    public final zzi zzc() {
        return this.zzb;
    }

    public final zzco zzd() {
        return this.zzd;
    }

    public final zzco zze() {
        return this.zze;
    }
}
