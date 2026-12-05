package com.google.android.gms.internal.measurement;

import androidx.work.impl.model.p;
import java.io.IOException;
import java.util.Arrays;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zznw {
    private static final zznw zza = new zznw(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zznw(int i2, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i2;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zznw zzc() {
        return zza;
    }

    public static zznw zzd() {
        return new zznw();
    }

    private final void zzf() {
        if (this.zzf) {
            return;
        }
        p.k();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zznw)) {
            return false;
        }
        zznw zznwVar = (zznw) obj;
        int i2 = this.zzb;
        if (i2 == zznwVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zznwVar.zzc;
            for (int i3 = 0; i3 < i2; i3++) {
                if (iArr[i3] == iArr2[i3]) {
                }
            }
            Object[] objArr = this.zzd;
            Object[] objArr2 = zznwVar.zzd;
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
        int i3 = (i2 + 527) * 31;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i3 + i4) * 31;
        Object[] objArr = this.zzd;
        int i7 = this.zzb;
        for (int i8 = 0; i8 < i7; i8++) {
            iHashCode = (iHashCode * 31) + objArr[i8].hashCode();
        }
        return i6 + iHashCode;
    }

    public final int zza() {
        int iZzg;
        int i2 = this.zze;
        if (i2 != -1) {
            return i2;
        }
        int iZza = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                iZzg = zzkl.zzg(i5, ((Long) this.zzd[i3]).longValue());
            } else if (i6 == 1) {
                iZzg = zzkl.zzc(i5, ((Long) this.zzd[i3]).longValue());
            } else if (i6 != 2) {
                if (i6 == 3) {
                    iZza = ((zznw) this.zzd[i3]).zza() + (zzkl.zzi(i5) << 1) + iZza;
                } else {
                    if (i6 != 5) {
                        a.v(zzlk.zza());
                        return 0;
                    }
                    iZzg = zzkl.zzf(i5, ((Integer) this.zzd[i3]).intValue());
                }
            } else {
                iZzg = zzkl.zzc(i5, (zzjs) this.zzd[i3]);
            }
            iZza = iZzg + iZza;
        }
        this.zze = iZza;
        return iZza;
    }

    public final void zzb(zzos zzosVar) throws IOException {
        if (this.zzb == 0) {
            return;
        }
        if (zzosVar.zza() == 1) {
            for (int i2 = 0; i2 < this.zzb; i2++) {
                zza(this.zzc[i2], this.zzd[i2], zzosVar);
            }
            return;
        }
        for (int i3 = this.zzb - 1; i3 >= 0; i3--) {
            zza(this.zzc[i3], this.zzd[i3], zzosVar);
        }
    }

    public final void zze() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    private zznw() {
        this(0, new int[8], new Object[8], true);
    }

    public final int zzb() {
        int i2 = this.zze;
        if (i2 != -1) {
            return i2;
        }
        int iZzd = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            iZzd += zzkl.zzd(this.zzc[i3] >>> 3, (zzjs) this.zzd[i3]);
        }
        this.zze = iZzd;
        return iZzd;
    }

    public final zznw zza(zznw zznwVar) {
        if (zznwVar.equals(zza)) {
            return this;
        }
        zzf();
        int i2 = this.zzb + zznwVar.zzb;
        zza(i2);
        System.arraycopy(zznwVar.zzc, 0, this.zzc, this.zzb, zznwVar.zzb);
        System.arraycopy(zznwVar.zzd, 0, this.zzd, this.zzb, zznwVar.zzb);
        this.zzb = i2;
        return this;
    }

    public static zznw zza(zznw zznwVar, zznw zznwVar2) {
        int i2 = zznwVar.zzb + zznwVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zznwVar.zzc, i2);
        System.arraycopy(zznwVar2.zzc, 0, iArrCopyOf, zznwVar.zzb, zznwVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zznwVar.zzd, i2);
        System.arraycopy(zznwVar2.zzd, 0, objArrCopyOf, zznwVar.zzb, zznwVar2.zzb);
        return new zznw(i2, iArrCopyOf, objArrCopyOf, true);
    }

    private final void zza(int i2) {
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

    public final void zza(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < this.zzb; i3++) {
            zzmm.zza(sb, i2, String.valueOf(this.zzc[i3] >>> 3), this.zzd[i3]);
        }
    }

    public final void zza(int i2, Object obj) {
        zzf();
        zza(this.zzb + 1);
        int[] iArr = this.zzc;
        int i3 = this.zzb;
        iArr[i3] = i2;
        this.zzd[i3] = obj;
        this.zzb = i3 + 1;
    }

    public final void zza(zzos zzosVar) throws IOException {
        if (zzosVar.zza() == 2) {
            for (int i2 = this.zzb - 1; i2 >= 0; i2--) {
                zzosVar.zza(this.zzc[i2] >>> 3, this.zzd[i2]);
            }
            return;
        }
        for (int i3 = 0; i3 < this.zzb; i3++) {
            zzosVar.zza(this.zzc[i3] >>> 3, this.zzd[i3]);
        }
    }

    private static void zza(int i2, Object obj, zzos zzosVar) throws IOException {
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            zzosVar.zzb(i3, ((Long) obj).longValue());
            return;
        }
        if (i4 == 1) {
            zzosVar.zza(i3, ((Long) obj).longValue());
            return;
        }
        if (i4 == 2) {
            zzosVar.zza(i3, (zzjs) obj);
            return;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                zzosVar.zzb(i3, ((Integer) obj).intValue());
                return;
            } else {
                a.n(zzlk.zza());
                return;
            }
        }
        if (zzosVar.zza() == 1) {
            zzosVar.zzb(i3);
            ((zznw) obj).zzb(zzosVar);
            zzosVar.zza(i3);
        } else {
            zzosVar.zza(i3);
            ((zznw) obj).zzb(zzosVar);
            zzosVar.zzb(i3);
        }
    }
}
