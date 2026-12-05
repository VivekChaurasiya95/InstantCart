package com.google.android.gms.internal.gtm;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzud implements Iterable, Serializable {
    private static final Comparator zza;
    public static final zzud zzb = new zzua(zzye.zzd);
    private static final zzuc zzd;
    private int zzc = 0;

    static {
        int i2 = zzto.zza;
        zzd = new zzuc(null);
        zza = new zztv();
    }

    public static int zzj(int i2, int i3, int i4) {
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

    public static zzud zzl(byte[] bArr, int i2, int i3) {
        zzj(i2, i2 + i3, bArr.length);
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return new zzua(bArr2);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZze = this.zzc;
        if (iZze == 0) {
            int iZzd = zzd();
            iZze = zze(iZzd, 0, iZzd);
            if (iZze == 0) {
                iZze = 1;
            }
            this.zzc = iZze;
        }
        return iZze;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zztu(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return l.v(androidx.activity.a.r(zzd(), "<ByteString@", hexString, " size=", " contents=\""), zzd() <= 50 ? zzaai.zza(this) : zzaai.zza(zzf(0, 47)).concat("..."), "\">");
    }

    public abstract byte zza(int i2);

    public abstract byte zzb(int i2);

    public abstract int zzd();

    public abstract int zze(int i2, int i3, int i4);

    public abstract zzud zzf(int i2, int i3);

    public abstract String zzg(Charset charset);

    public abstract void zzh(zztt zzttVar) throws IOException;

    public abstract boolean zzi();

    public final int zzk() {
        return this.zzc;
    }

    public final String zzm(Charset charset) {
        return zzd() == 0 ? "" : zzg(charset);
    }
}
