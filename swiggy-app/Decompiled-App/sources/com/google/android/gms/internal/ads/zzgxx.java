package com.google.android.gms.internal.ads;

import defpackage.e;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzgxx extends zzgxb {
    private static final Logger zza = Logger.getLogger(zzgxx.class.getName());
    private static final boolean zzb = zzhbp.zzA();
    public static final /* synthetic */ int zzf = 0;
    zzgxy zze;

    public /* synthetic */ zzgxx(zzgxw zzgxwVar) {
    }

    public static int zzA(zzhad zzhadVar, zzhaw zzhawVar) {
        int iZzaM = ((zzgwt) zzhadVar).zzaM(zzhawVar);
        return zzD(iZzaM) + iZzaM;
    }

    public static int zzB(int i2) {
        if (i2 > 4096) {
            return 4096;
        }
        return i2;
    }

    public static int zzC(String str) {
        int length;
        try {
            length = zzhbu.zze(str);
        } catch (zzhbt unused) {
            length = str.getBytes(zzgzf.zza).length;
        }
        return zzD(length) + length;
    }

    public static int zzD(int i2) {
        return (352 - (Integer.numberOfLeadingZeros(i2) * 9)) >>> 6;
    }

    public static int zzE(long j2) {
        return (640 - (Long.numberOfLeadingZeros(j2) * 9)) >>> 6;
    }

    @Deprecated
    public static int zzy(int i2, zzhad zzhadVar, zzhaw zzhawVar) {
        int iZzD = zzD(i2 << 3);
        return ((zzgwt) zzhadVar).zzaM(zzhawVar) + iZzD + iZzD;
    }

    public static int zzz(zzhad zzhadVar) {
        int iZzaY = zzhadVar.zzaY();
        return zzD(iZzaY) + iZzaY;
    }

    public final void zzF() {
        if (zzb() == 0) {
            return;
        }
        e.f("Did not write as much data as expected.");
    }

    public final void zzG(String str, zzhbt zzhbtVar) throws IOException {
        zza.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzhbtVar);
        byte[] bytes = str.getBytes(zzgzf.zza);
        try {
            int length = bytes.length;
            zzu(length);
            zza(bytes, 0, length);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzgxu(e2);
        }
    }

    public abstract void zzK() throws IOException;

    public abstract void zzL(byte b) throws IOException;

    public abstract void zzM(int i2, boolean z) throws IOException;

    public abstract void zzN(int i2, zzgxk zzgxkVar) throws IOException;

    @Override // com.google.android.gms.internal.ads.zzgxb
    public abstract void zza(byte[] bArr, int i2, int i3) throws IOException;

    public abstract int zzb();

    public abstract void zzh(int i2, int i3) throws IOException;

    public abstract void zzi(int i2) throws IOException;

    public abstract void zzj(int i2, long j2) throws IOException;

    public abstract void zzk(long j2) throws IOException;

    public abstract void zzl(int i2, int i3) throws IOException;

    public abstract void zzm(int i2) throws IOException;

    public abstract void zzn(int i2, zzhad zzhadVar, zzhaw zzhawVar) throws IOException;

    public abstract void zzo(int i2, zzhad zzhadVar) throws IOException;

    public abstract void zzp(int i2, zzgxk zzgxkVar) throws IOException;

    public abstract void zzq(int i2, String str) throws IOException;

    public abstract void zzs(int i2, int i3) throws IOException;

    public abstract void zzt(int i2, int i3) throws IOException;

    public abstract void zzu(int i2) throws IOException;

    public abstract void zzv(int i2, long j2) throws IOException;

    public abstract void zzw(long j2) throws IOException;

    private zzgxx() {
        throw null;
    }
}
