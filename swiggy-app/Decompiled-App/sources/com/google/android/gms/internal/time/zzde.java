package com.google.android.gms.internal.time;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class zzde extends zzet {
    private Object[] zza = new Object[8];
    private int zzb = 0;

    private final int zzh(zzdq zzdqVar) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            if (this.zza[i2 + i2].equals(zzdqVar)) {
                return i2;
            }
        }
        return -1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata{");
        for (int i2 = 0; i2 < this.zzb; i2++) {
            sb.append(" '");
            sb.append(zzb(i2));
            sb.append("': ");
            sb.append(zzd(i2));
        }
        sb.append(" }");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.time.zzet
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.time.zzet
    public final zzdq zzb(int i2) {
        if (i2 < this.zzb) {
            return (zzdq) this.zza[i2 + i2];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.google.android.gms.internal.time.zzet
    public final Object zzc(zzdq zzdqVar) {
        int iZzh = zzh(zzdqVar);
        if (iZzh != -1) {
            return zzdqVar.zze(this.zza[iZzh + iZzh + 1]);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.time.zzet
    public final Object zzd(int i2) {
        if (i2 < this.zzb) {
            return this.zza[i2 + i2 + 1];
        }
        throw new IndexOutOfBoundsException();
    }

    public final void zze(zzdq zzdqVar, Object obj) {
        int iZzh;
        if (!zzdqVar.zzi() && (iZzh = zzh(zzdqVar)) != -1) {
            zzhf.zza(obj, "metadata value");
            this.zza[iZzh + iZzh + 1] = obj;
            return;
        }
        int i2 = this.zzb + 1;
        Object[] objArr = this.zza;
        int length = objArr.length;
        if (i2 + i2 > length) {
            this.zza = Arrays.copyOf(objArr, length + length);
        }
        Object[] objArr2 = this.zza;
        int i3 = this.zzb;
        zzhf.zza(zzdqVar, "metadata key");
        objArr2[i3 + i3] = zzdqVar;
        Object[] objArr3 = this.zza;
        int i4 = this.zzb;
        zzhf.zza(obj, "metadata value");
        objArr3[i4 + i4 + 1] = obj;
        this.zzb++;
    }

    public final void zzf(zzdq zzdqVar) {
        int i2;
        int iZzh = zzh(zzdqVar);
        if (iZzh >= 0) {
            int i3 = iZzh + iZzh;
            int i4 = i3 + 2;
            while (true) {
                i2 = this.zzb;
                if (i4 >= i2 + i2) {
                    break;
                }
                Object obj = this.zza[i4];
                if (!obj.equals(zzdqVar)) {
                    Object[] objArr = this.zza;
                    objArr[i3] = obj;
                    objArr[i3 + 1] = objArr[i4 + 1];
                    i3 += 2;
                }
                i4 += 2;
            }
            this.zzb = i2 - ((i4 - i3) >> 1);
            while (i3 < i4) {
                this.zza[i3] = null;
                i3++;
            }
        }
    }
}
