package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzanp implements Iterable, Serializable {
    public static final zzanp zza = new zzann(zzaot.zza);
    private int zzb = 0;

    static {
        int i2 = zzand.zza;
    }

    public static int zzi(int i2, int i3, int i4) {
        int i5 = i3 - i2;
        if ((i2 | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        if (i2 < 0) {
            kotlinx.io.a.i(l.j(i2, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i3 < i2) {
            kotlinx.io.a.i(w.g(i2, i3, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        kotlinx.io.a.i(w.g(i3, i4, "End index: ", " >= "));
        return 0;
    }

    public static zzanp zzj(byte[] bArr, int i2, int i3) {
        try {
            zzi(i2, i2 + i3, bArr.length);
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArr, i2, bArr2, 0, i3);
            return new zzann(bArr2);
        } catch (zzaou e2) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e2);
        }
    }

    public static /* bridge */ /* synthetic */ boolean zzk(byte[] bArr, int i2, byte[] bArr2, int i3, int i4) {
        int i5 = i2 + i4;
        zzi(i2, i5, bArr.length);
        zzi(i3, i4 + i3, bArr2.length);
        while (i2 < i5) {
            if (bArr[i2] != bArr2[i3]) {
                return false;
            }
            i2++;
            i3++;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzanp)) {
            return false;
        }
        zzanp zzanpVar = (zzanp) obj;
        int iZzd = zzd();
        if (iZzd != zzanpVar.zzd()) {
            return false;
        }
        if (iZzd == 0) {
            return true;
        }
        int i2 = this.zzb;
        int i3 = zzanpVar.zzb;
        if (i2 == 0 || i3 == 0 || i2 == i3) {
            return zzg(zzanpVar);
        }
        return false;
    }

    public final int hashCode() {
        int iZzc = this.zzb;
        if (iZzc == 0) {
            int iZzd = zzd();
            iZzc = zzc(iZzd, 0, iZzd);
            if (iZzc == 0) {
                iZzc = 1;
            }
            this.zzb = iZzc;
        }
        return iZzc;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzani(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return l.v(androidx.activity.a.r(zzd(), "<ByteString@", hexString, " size=", " contents=\""), zzd() <= 50 ? zzaqg.zza(zzl()) : zzaqg.zza(zze(0, 47).zzl()).concat("..."), "\">");
    }

    public abstract byte zza(int i2);

    public abstract int zzc(int i2, int i3, int i4);

    public abstract int zzd();

    public abstract zzanp zze(int i2, int i3);

    public abstract void zzf(byte[] bArr, int i2, int i3, int i4);

    public abstract boolean zzg(zzanp zzanpVar);

    public final byte[] zzl() {
        int iZzd = zzd();
        if (iZzd == 0) {
            return zzaot.zza;
        }
        byte[] bArr = new byte[iZzd];
        zzf(bArr, 0, 0, iZzd);
        return bArr;
    }
}
