package com.google.android.gms.internal.ads;

import androidx.work.impl.model.p;
import com.google.android.exoplayer2.extractor.mp3.d;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhbj {
    private static final zzhbj zza = new zzhbj(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzhbj(int i2, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i2;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzhbj zzc() {
        return zza;
    }

    public static zzhbj zze(zzhbj zzhbjVar, zzhbj zzhbjVar2) {
        int i2 = zzhbjVar.zzb + zzhbjVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzhbjVar.zzc, i2);
        System.arraycopy(zzhbjVar2.zzc, 0, iArrCopyOf, zzhbjVar.zzb, zzhbjVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzhbjVar.zzd, i2);
        System.arraycopy(zzhbjVar2.zzd, 0, objArrCopyOf, zzhbjVar.zzb, zzhbjVar2.zzb);
        return new zzhbj(i2, iArrCopyOf, objArrCopyOf, true);
    }

    public static zzhbj zzf() {
        return new zzhbj();
    }

    private final void zzn(int i2) {
        int[] iArr = this.zzc;
        if (i2 > iArr.length) {
            int i3 = this.zzb;
            int i4 = (i3 / 2) + i3;
            if (i4 >= i2) {
                i2 = i4;
            }
            if (i2 < 8) {
                i2 = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i2);
            this.zzd = Arrays.copyOf(this.zzd, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzhbj)) {
            return false;
        }
        zzhbj zzhbjVar = (zzhbj) obj;
        int i2 = this.zzb;
        if (i2 == zzhbjVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzhbjVar.zzc;
            for (int i3 = 0; i3 < i2; i3++) {
                if (iArr[i3] == iArr2[i3]) {
                }
            }
            Object[] objArr = this.zzd;
            Object[] objArr2 = zzhbjVar.zzd;
            int i4 = this.zzb;
            for (int i5 = 0; i5 < i4; i5++) {
                if (objArr[i5].equals(objArr2[i5])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.zzb;
        int i3 = i2 + 527;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = ((i3 * 31) + i4) * 31;
        Object[] objArr = this.zzd;
        int i7 = this.zzb;
        for (int i8 = 0; i8 < i7; i8++) {
            iHashCode = (iHashCode * 31) + objArr[i8].hashCode();
        }
        return i6 + iHashCode;
    }

    public final int zza() {
        int iZzD;
        int iZzE;
        int iZzD2;
        int i2 = this.zze;
        if (i2 != -1) {
            return i2;
        }
        int iZzD3 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 == 2) {
                        int i7 = i5 << 3;
                        zzgxk zzgxkVar = (zzgxk) this.zzd[i3];
                        int iZzD4 = zzgxx.zzD(i7);
                        int iZzd = zzgxkVar.zzd();
                        iZzD3 = zzgxx.zzD(iZzd) + iZzd + iZzD4 + iZzD3;
                    } else if (i6 == 3) {
                        int iZzD5 = zzgxx.zzD(i5 << 3);
                        iZzD = iZzD5 + iZzD5;
                        iZzE = ((zzhbj) this.zzd[i3]).zza();
                    } else {
                        if (i6 != 5) {
                            kotlinx.io.a.v(new zzgzg("Protocol message tag had invalid wire type."));
                            return 0;
                        }
                        ((Integer) this.zzd[i3]).getClass();
                        iZzD2 = zzgxx.zzD(i5 << 3) + 4;
                    }
                } else {
                    ((Long) this.zzd[i3]).getClass();
                    iZzD2 = zzgxx.zzD(i5 << 3) + 8;
                }
                iZzD3 = iZzD2 + iZzD3;
            } else {
                int i8 = i5 << 3;
                long jLongValue = ((Long) this.zzd[i3]).longValue();
                iZzD = zzgxx.zzD(i8);
                iZzE = zzgxx.zzE(jLongValue);
            }
            iZzD3 = iZzE + iZzD + iZzD3;
        }
        this.zze = iZzD3;
        return iZzD3;
    }

    public final int zzb() {
        int i2 = this.zze;
        if (i2 != -1) {
            return i2;
        }
        int iA = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3] >>> 3;
            zzgxk zzgxkVar = (zzgxk) this.zzd[i3];
            int iZzD = zzgxx.zzD(8);
            int iZzD2 = zzgxx.zzD(i4) + zzgxx.zzD(16);
            int iZzD3 = zzgxx.zzD(24);
            int iZzd = zzgxkVar.zzd();
            iA = androidx.activity.a.a(iZzD + iZzD, iZzD2, a.a(iZzd, iZzd, iZzD3), iA);
        }
        this.zze = iA;
        return iA;
    }

    public final zzhbj zzd(zzhbj zzhbjVar) {
        if (zzhbjVar.equals(zza)) {
            return this;
        }
        zzg();
        int i2 = this.zzb + zzhbjVar.zzb;
        zzn(i2);
        System.arraycopy(zzhbjVar.zzc, 0, this.zzc, this.zzb, zzhbjVar.zzb);
        System.arraycopy(zzhbjVar.zzd, 0, this.zzd, this.zzb, zzhbjVar.zzb);
        this.zzb = i2;
        return this;
    }

    public final void zzg() {
        if (this.zzf) {
            return;
        }
        p.k();
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    public final void zzi(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < this.zzb; i3++) {
            zzhaf.zzb(sb, i2, String.valueOf(this.zzc[i3] >>> 3), this.zzd[i3]);
        }
    }

    public final void zzj(int i2, Object obj) {
        zzg();
        zzn(this.zzb + 1);
        int[] iArr = this.zzc;
        int i3 = this.zzb;
        iArr[i3] = i2;
        this.zzd[i3] = obj;
        this.zzb = i3 + 1;
    }

    public final void zzk(zzhbx zzhbxVar) throws IOException {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzhbxVar.zzw(this.zzc[i2] >>> 3, this.zzd[i2]);
        }
    }

    public final void zzl(zzhbx zzhbxVar) throws IOException {
        if (this.zzb != 0) {
            for (int i2 = 0; i2 < this.zzb; i2++) {
                int i3 = this.zzc[i2];
                Object obj = this.zzd[i2];
                int i4 = i3 & 7;
                int i5 = i3 >>> 3;
                if (i4 == 0) {
                    zzhbxVar.zzt(i5, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    zzhbxVar.zzm(i5, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    zzhbxVar.zzd(i5, (zzgxk) obj);
                } else if (i4 == 3) {
                    zzhbxVar.zzF(i5);
                    ((zzhbj) obj).zzl(zzhbxVar);
                    zzhbxVar.zzh(i5);
                } else {
                    if (i4 != 5) {
                        kotlinx.io.a.n(new zzgzg("Protocol message tag had invalid wire type."));
                        return;
                    }
                    zzhbxVar.zzk(i5, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final boolean zzm(int i2, zzgxq zzgxqVar) throws IOException {
        int iZzl;
        zzg();
        int i3 = i2 & 7;
        if (i3 == 0) {
            zzj(i2, Long.valueOf(zzgxqVar.zzo()));
            return true;
        }
        if (i3 == 1) {
            zzj(i2, Long.valueOf(zzgxqVar.zzn()));
            return true;
        }
        if (i3 == 2) {
            zzj(i2, zzgxqVar.zzv());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                zzgxqVar.zzy(0);
                return false;
            }
            if (i3 == 5) {
                zzj(i2, Integer.valueOf(zzgxqVar.zzf()));
                return true;
            }
            d.c();
            return false;
        }
        zzhbj zzhbjVar = new zzhbj();
        do {
            iZzl = zzgxqVar.zzl();
            if (iZzl == 0) {
                break;
            }
        } while (zzhbjVar.zzm(iZzl, zzgxqVar));
        zzgxqVar.zzy(4 | ((i2 >>> 3) << 3));
        zzj(i2, zzhbjVar);
        return true;
    }

    private zzhbj() {
        this(0, new int[8], new Object[8], true);
    }
}
