package com.google.android.gms.internal.measurement;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzjs implements Serializable, Iterable<Byte> {
    public static final zzjs zza = new zzkb(zzle.zzb);
    private static final zzjv zzb = new zzke();
    private int zzc = 0;

    static {
        new zzju();
    }

    public static int zza(int i2, int i3, int i4) {
        int i5 = i3 - i2;
        if ((i2 | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        if (i2 < 0) {
            a.i(l.j(i2, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i3 < i2) {
            a.i(w.g(i2, i3, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        a.i(w.g(i3, i4, "End index: ", " >= "));
        return 0;
    }

    public static zzjs zzb(byte[] bArr) {
        return new zzkb(bArr);
    }

    public static zzjx zzc(int i2) {
        return new zzjx(i2);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzb = this.zzc;
        if (iZzb == 0) {
            int iZzb2 = zzb();
            iZzb = zzb(iZzb2, 0, iZzb2);
            if (iZzb == 0) {
                iZzb = 1;
            }
            this.zzc = iZzb;
        }
        return iZzb;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new zzjr(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return l.v(androidx.activity.a.r(zzb(), "<ByteString@", hexString, " size=", " contents=\""), zzb() <= 50 ? zznt.zza(this) : l.o(zznt.zza(zza(0, 47)), "..."), "\">");
    }

    public abstract byte zza(int i2);

    public abstract zzjs zza(int i2, int i3);

    public abstract void zza(zzjp zzjpVar) throws IOException;

    public abstract byte zzb(int i2);

    public abstract int zzb();

    public abstract int zzb(int i2, int i3, int i4);

    public static /* synthetic */ int zza(byte b) {
        return b & 255;
    }

    public final int zza() {
        return this.zzc;
    }

    public static zzjs zza(byte[] bArr) {
        return zza(bArr, 0, bArr.length);
    }

    public static zzjs zza(byte[] bArr, int i2, int i3) {
        zza(i2, i2 + i3, bArr.length);
        return new zzkb(zzb.zza(bArr, i2, i3));
    }

    public static zzjs zza(String str) {
        return new zzkb(str.getBytes(zzle.zza));
    }
}
