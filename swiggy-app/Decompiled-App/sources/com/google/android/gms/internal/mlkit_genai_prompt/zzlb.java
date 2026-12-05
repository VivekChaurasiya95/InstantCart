package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.gson.internal.c;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzlb implements Serializable {
    public static final /* synthetic */ int zzc = 0;
    private static final zzlb zzd = new zzlb(zzjx.zzb, zzjv.zzb);
    final zzjy zza;
    final zzjy zzb;

    private zzlb(zzjy zzjyVar, zzjy zzjyVar2) {
        this.zza = zzjyVar;
        this.zzb = zzjyVar2;
        if (zzjyVar.compareTo(zzjyVar2) > 0 || zzjyVar == zzjv.zzb || zzjyVar2 == zzjx.zzb) {
            c.t("Invalid range: ".concat(zze(zzjyVar, zzjyVar2)));
            throw null;
        }
    }

    public static zzlb zza() {
        return zzd;
    }

    private static String zze(zzjy zzjyVar, zzjy zzjyVar2) {
        StringBuilder sb = new StringBuilder(16);
        zzjyVar.zzc(sb);
        sb.append("..");
        zzjyVar2.zzd(sb);
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzlb) {
            zzlb zzlbVar = (zzlb) obj;
            if (this.zza.equals(zzlbVar.zza) && this.zzb.equals(zzlbVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        return zze(this.zza, this.zzb);
    }

    public final zzlb zzb(zzlb zzlbVar) {
        zzjy zzjyVar = this.zza;
        zzjy zzjyVar2 = zzlbVar.zza;
        int iCompareTo = zzjyVar.compareTo(zzjyVar2);
        zzjy zzjyVar3 = this.zzb;
        zzjy zzjyVar4 = zzlbVar.zzb;
        int iCompareTo2 = zzjyVar3.compareTo(zzjyVar4);
        if (iCompareTo >= 0 && iCompareTo2 <= 0) {
            return this;
        }
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return zzlbVar;
        }
        if (iCompareTo < 0) {
            zzjyVar = zzjyVar2;
        }
        if (iCompareTo2 > 0) {
            zzjyVar3 = zzjyVar4;
        }
        zziw.zzf(zzjyVar.compareTo(zzjyVar3) <= 0, "intersection is undefined for disconnected ranges %s and %s", this, zzlbVar);
        return new zzlb(zzjyVar, zzjyVar3);
    }

    public final zzlb zzc(zzlb zzlbVar) {
        zzjy zzjyVar = this.zza;
        zzjy zzjyVar2 = zzlbVar.zza;
        int iCompareTo = zzjyVar.compareTo(zzjyVar2);
        zzjy zzjyVar3 = this.zzb;
        zzjy zzjyVar4 = zzlbVar.zzb;
        int iCompareTo2 = zzjyVar3.compareTo(zzjyVar4);
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return this;
        }
        if (iCompareTo >= 0 && iCompareTo2 <= 0) {
            return zzlbVar;
        }
        if (iCompareTo > 0) {
            zzjyVar = zzjyVar2;
        }
        if (iCompareTo2 < 0) {
            zzjyVar3 = zzjyVar4;
        }
        return new zzlb(zzjyVar, zzjyVar3);
    }

    public final boolean zzd() {
        return this.zza.equals(this.zzb);
    }
}
