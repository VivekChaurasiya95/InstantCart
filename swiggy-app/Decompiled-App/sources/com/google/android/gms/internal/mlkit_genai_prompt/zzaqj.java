package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.work.impl.model.p;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaqj {
    private static final zzaqj zza = new zzaqj(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private boolean zze;

    private zzaqj(int i2, int[] iArr, Object[] objArr, boolean z) {
        this.zzb = i2;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = z;
    }

    public static zzaqj zza() {
        return zza;
    }

    public static zzaqj zzc(zzaqj zzaqjVar, zzaqj zzaqjVar2) {
        int i2 = zzaqjVar.zzb + zzaqjVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzaqjVar.zzc, i2);
        System.arraycopy(zzaqjVar2.zzc, 0, iArrCopyOf, zzaqjVar.zzb, zzaqjVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzaqjVar.zzd, i2);
        System.arraycopy(zzaqjVar2.zzd, 0, objArrCopyOf, zzaqjVar.zzb, zzaqjVar2.zzb);
        return new zzaqj(i2, iArrCopyOf, objArrCopyOf, true);
    }

    public static zzaqj zzd() {
        return new zzaqj(0, new int[8], new Object[8], true);
    }

    private final void zzi(int i2) {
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
        if (obj == null || !(obj instanceof zzaqj)) {
            return false;
        }
        zzaqj zzaqjVar = (zzaqj) obj;
        int i2 = this.zzb;
        if (i2 == zzaqjVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzaqjVar.zzc;
            for (int i3 = 0; i3 < i2; i3++) {
                if (iArr[i3] == iArr2[i3]) {
                }
            }
            Object[] objArr = this.zzd;
            Object[] objArr2 = zzaqjVar.zzd;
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

    public final zzaqj zzb(zzaqj zzaqjVar) {
        if (zzaqjVar.equals(zza)) {
            return this;
        }
        zze();
        int i2 = this.zzb + zzaqjVar.zzb;
        zzi(i2);
        System.arraycopy(zzaqjVar.zzc, 0, this.zzc, this.zzb, zzaqjVar.zzb);
        System.arraycopy(zzaqjVar.zzd, 0, this.zzd, this.zzb, zzaqjVar.zzb);
        this.zzb = i2;
        return this;
    }

    public final void zze() {
        if (this.zze) {
            return;
        }
        p.k();
    }

    public final void zzf() {
        if (this.zze) {
            this.zze = false;
        }
    }

    public final void zzg(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < this.zzb; i3++) {
            zzapp.zzb(sb, i2, String.valueOf(this.zzc[i3] >>> 3), this.zzd[i3]);
        }
    }

    public final void zzh(int i2, Object obj) {
        zze();
        zzi(this.zzb + 1);
        int[] iArr = this.zzc;
        int i3 = this.zzb;
        iArr[i3] = i2;
        this.zzd[i3] = obj;
        this.zzb = i3 + 1;
    }

    private zzaqj() {
        this(0, new int[8], new Object[8], true);
    }
}
