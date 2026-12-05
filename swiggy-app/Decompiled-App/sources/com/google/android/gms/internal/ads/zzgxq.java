package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.d;
import com.google.gson.internal.c;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzgxq {
    private static volatile int zza = 100;
    public static final /* synthetic */ int zze = 0;
    int zzb;
    final int zzc = zza;
    zzgxr zzd;

    private zzgxq() {
    }

    public static int zzD(int i2) {
        return (i2 >>> 1) ^ (-(i2 & 1));
    }

    public static int zzE(int i2, InputStream inputStream) throws IOException {
        if ((i2 & 128) == 0) {
            return i2;
        }
        int i3 = i2 & 127;
        int i4 = 7;
        while (i4 < 32) {
            int i5 = inputStream.read();
            if (i5 == -1) {
                d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            i3 |= (i5 & 127) << i4;
            if ((i5 & 128) == 0) {
                return i3;
            }
            i4 += 7;
        }
        while (i4 < 64) {
            int i6 = inputStream.read();
            if (i6 == -1) {
                d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if ((i6 & 128) == 0) {
                return i3;
            }
            i4 += 7;
        }
        d.g("CodedInputStream encountered a malformed varint.");
        return 0;
    }

    public static long zzF(long j2) {
        return (j2 >>> 1) ^ (-(1 & j2));
    }

    public static zzgxq zzG(InputStream inputStream, int i2) {
        if (inputStream != null) {
            return new zzgxn(inputStream, 4096, null);
        }
        byte[] bArr = zzgzf.zzb;
        int length = bArr.length;
        return zzH(bArr, 0, 0, false);
    }

    public static zzgxq zzH(byte[] bArr, int i2, int i3, boolean z) {
        zzgxl zzgxlVar = new zzgxl(bArr, i2, i3, z, null);
        try {
            zzgxlVar.zzd(i3);
            return zzgxlVar;
        } catch (zzgzh e2) {
            c.q(e2);
            return null;
        }
    }

    public abstract boolean zzA() throws IOException;

    public abstract boolean zzB() throws IOException;

    public abstract double zza() throws IOException;

    public abstract float zzb() throws IOException;

    public abstract int zzc();

    public abstract int zzd(int i2) throws zzgzh;

    public abstract int zze() throws IOException;

    public abstract int zzf() throws IOException;

    public abstract int zzg() throws IOException;

    public abstract int zzj() throws IOException;

    public abstract int zzk() throws IOException;

    public abstract int zzl() throws IOException;

    public abstract int zzm() throws IOException;

    public abstract long zzn() throws IOException;

    public abstract long zzo() throws IOException;

    public abstract long zzs() throws IOException;

    public abstract long zzt() throws IOException;

    public abstract long zzu() throws IOException;

    public abstract zzgxk zzv() throws IOException;

    public abstract String zzw() throws IOException;

    public abstract String zzx() throws IOException;

    public abstract void zzy(int i2) throws zzgzh;

    public abstract void zzz(int i2);

    public /* synthetic */ zzgxq(zzgxp zzgxpVar) {
    }
}
