package com.google.android.gms.internal.ads;

import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;
import defpackage.w;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzgxk implements Iterable<Byte>, Serializable {
    public static final zzgxk zzb = new zzgxh(zzgzf.zzb);
    private int zza = 0;

    static {
        int i2 = zzgwx.zza;
    }

    private static zzgxk zzc(Iterator it, int i2) {
        if (i2 <= 0) {
            c.t(l.j(i2, "length (", ") must be >= 1"));
            return null;
        }
        if (i2 == 1) {
            return (zzgxk) it.next();
        }
        int i3 = i2 >>> 1;
        zzgxk zzgxkVarZzc = zzc(it, i3);
        zzgxk zzgxkVarZzc2 = zzc(it, i2 - i3);
        if (Integer.MAX_VALUE - zzgxkVarZzc.zzd() >= zzgxkVarZzc2.zzd()) {
            return zzhav.zzC(zzgxkVarZzc, zzgxkVarZzc2);
        }
        c.t(w.g(zzgxkVarZzc.zzd(), zzgxkVarZzc2.zzd(), "ByteString would be too long: ", "+"));
        return null;
    }

    public static int zzq(int i2, int i3, int i4) {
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

    public static zzgxi zzt() {
        return new zzgxi(128);
    }

    public static zzgxk zzu(Iterable iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? zzb : zzc(iterable.iterator(), size);
    }

    public static zzgxk zzv(byte[] bArr, int i2, int i3) {
        zzq(i2, i2 + i3, bArr.length);
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return new zzgxh(bArr2);
    }

    public static zzgxk zzw(String str) {
        return new zzgxh(str.getBytes(zzgzf.zza));
    }

    public static void zzy(int i2, int i3) {
        if (((i3 - (i2 + 1)) | i2) < 0) {
            if (i2 >= 0) {
                throw new ArrayIndexOutOfBoundsException(w.g(i2, i3, "Index > length: ", ", "));
            }
            throw new ArrayIndexOutOfBoundsException(l.i(i2, "Index < 0: "));
        }
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzi = this.zza;
        if (iZzi == 0) {
            int iZzd = zzd();
            iZzi = zzi(iZzd, 0, iZzd);
            if (iZzi == 0) {
                iZzi = 1;
            }
            this.zza = iZzi;
        }
        return iZzi;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return l.v(androidx.activity.a.r(zzd(), "<ByteString@", hexString, " size=", " contents=\""), zzd() <= 50 ? zzhbg.zza(this) : zzhbg.zza(zzk(0, 47)).concat("..."), "\">");
    }

    public final byte[] zzA() {
        int iZzd = zzd();
        if (iZzd == 0) {
            return zzgzf.zzb;
        }
        byte[] bArr = new byte[iZzd];
        zze(bArr, 0, 0, iZzd);
        return bArr;
    }

    public abstract byte zza(int i2);

    public abstract byte zzb(int i2);

    public abstract int zzd();

    public abstract void zze(byte[] bArr, int i2, int i3, int i4);

    public abstract int zzf();

    public abstract boolean zzh();

    public abstract int zzi(int i2, int i3, int i4);

    public abstract int zzj(int i2, int i3, int i4);

    public abstract zzgxk zzk(int i2, int i3);

    public abstract zzgxq zzl();

    public abstract String zzm(Charset charset);

    public abstract ByteBuffer zzn();

    public abstract void zzo(zzgxb zzgxbVar) throws IOException;

    public abstract boolean zzp();

    public final int zzr() {
        return this.zza;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: zzs, reason: merged with bridge method [inline-methods] */
    public zzgxf iterator() {
        return new zzgxc(this);
    }

    public final String zzx() {
        return zzd() == 0 ? "" : zzm(zzgzf.zza);
    }

    @Deprecated
    public final void zzz(byte[] bArr, int i2, int i3, int i4) {
        zzq(0, i4, zzd());
        zzq(i3, i3 + i4, bArr.length);
        if (i4 > 0) {
            zze(bArr, 0, i3, i4);
        }
    }
}
