package com.google.android.gms.internal.time;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class zzfj extends zzfm {
    private final zzet zza;
    private final zzet zzb;
    private final int[] zzc;
    private final int zzd;

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    public /* synthetic */ zzfj(zzet zzetVar, zzet zzetVar2, zzfl zzflVar) {
        super(null);
        this.zza = zzetVar;
        this.zzb = zzetVar2;
        int iZza = zzetVar2.zza();
        zzhf.zzc(iZza <= 28, "metadata size too large");
        int[] iArr = new int[iZza];
        this.zzc = iArr;
        long j2 = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < iArr.length) {
            zzdq zzdqVarZzi = zzi(i2);
            long jZzc = zzdqVarZzi.zzc() | j2;
            if (jZzc == j2) {
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        i4 = -1;
                        break;
                    } else if (zzdqVarZzi.equals(zzi(iArr[i4] & 31))) {
                        break;
                    } else {
                        i4++;
                    }
                }
                if (i4 != -1) {
                    iArr[i4] = zzdqVarZzi.zzi() ? iArr[i4] | (1 << (i2 + 4)) : i2;
                } else {
                    iArr[i3] = i2;
                    i3++;
                }
            } else {
                iArr[i3] = i2;
                i3++;
            }
            i2++;
            j2 = jZzc;
        }
        this.zzd = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzdq zzi(int i2) {
        zzet zzetVar = this.zza;
        int iZza = zzetVar.zza();
        return i2 >= iZza ? this.zzb.zzb(i2 - iZza) : zzetVar.zzb(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzj(int i2) {
        zzet zzetVar = this.zza;
        int iZza = zzetVar.zza();
        return i2 >= iZza ? this.zzb.zzd(i2 - iZza) : zzetVar.zzd(i2);
    }

    @Override // com.google.android.gms.internal.time.zzfm
    public final int zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.time.zzfm
    public final Set zzb() {
        return new zzfh(this);
    }

    @Override // com.google.android.gms.internal.time.zzfm
    public final void zzc(zzfb zzfbVar, Object obj) {
        for (int i2 = 0; i2 < this.zzd; i2++) {
            int i3 = this.zzc[i2];
            zzdq zzdqVarZzi = zzi(i3 & 31);
            if (zzdqVarZzi.zzi()) {
                zzfbVar.zzb(zzdqVarZzi, new zzfi(this, zzdqVarZzi, i3, null), obj);
            } else {
                zzfbVar.zza(zzdqVarZzi, zzdqVarZzi.zze(zzj(i3)), obj);
            }
        }
    }
}
