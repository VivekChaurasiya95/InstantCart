package com.google.android.gms.internal.measurement;

import androidx.camera.camera2.internal.l;
import com.airbnb.lottie.compose.a;

/* JADX INFO: loaded from: classes4.dex */
final class zzce extends zzcm {
    private final String zzc;
    private final boolean zzd;
    private final boolean zze;
    private final zzcc zzf;
    private final zzcb zzg;
    private final zzco zzh;

    private zzce(String str, boolean z, boolean z2, zzcc zzccVar, zzcb zzcbVar, zzco zzcoVar) {
        this.zzc = str;
        this.zzd = z;
        this.zze = z2;
        this.zzf = null;
        this.zzg = null;
        this.zzh = zzcoVar;
    }

    public final boolean equals(Object obj) {
        zzcc zzccVar;
        zzcb zzcbVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcm) {
            zzcm zzcmVar = (zzcm) obj;
            if (this.zzc.equals(zzcmVar.zzd()) && this.zzd == zzcmVar.zze() && this.zze == zzcmVar.zzf() && ((zzccVar = this.zzf) != null ? zzccVar.equals(zzcmVar.zza()) : zzcmVar.zza() == null) && ((zzcbVar = this.zzg) != null ? zzcbVar.equals(zzcmVar.zzb()) : zzcmVar.zzb() == null) && this.zzh.equals(zzcmVar.zzc())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((this.zzc.hashCode() ^ 1000003) * 1000003) ^ (this.zzd ? 1231 : 1237)) * 1000003) ^ (this.zze ? 1231 : 1237)) * 1000003;
        zzcc zzccVar = this.zzf;
        int iHashCode2 = (iHashCode ^ (zzccVar == null ? 0 : zzccVar.hashCode())) * 1000003;
        zzcb zzcbVar = this.zzg;
        return this.zzh.hashCode() ^ ((iHashCode2 ^ (zzcbVar != null ? zzcbVar.hashCode() : 0)) * 1000003);
    }

    public final String toString() {
        String str = this.zzc;
        boolean z = this.zzd;
        boolean z2 = this.zze;
        String strValueOf = String.valueOf(this.zzf);
        String strValueOf2 = String.valueOf(this.zzg);
        String strValueOf3 = String.valueOf(this.zzh);
        StringBuilder sbR = a.r("FileComplianceOptions{fileOwner=", str, ", hasDifferentDmaOwner=", z, ", skipChecks=");
        androidx.compose.ui.unit.a.B(sbR, z2, ", dataForwardingNotAllowedResolver=", strValueOf, ", multipleProductIdGroupsResolver=");
        return l.w(sbR, strValueOf2, ", filePurpose=", strValueOf3, "}");
    }

    @Override // com.google.android.gms.internal.measurement.zzcm
    public final zzcc zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.zzcm
    public final zzcb zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.measurement.zzcm
    public final zzco zzc() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.zzcm
    public final String zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzcm
    public final boolean zze() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzcm
    public final boolean zzf() {
        return this.zze;
    }
}
