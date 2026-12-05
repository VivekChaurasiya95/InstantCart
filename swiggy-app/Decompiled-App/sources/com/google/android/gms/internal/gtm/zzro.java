package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class zzro extends zzxv implements zzzh {
    private static final zzro zza;
    private int zzd;
    private long zze;
    private zzac zzf;
    private zzak zzg;
    private byte zzh = 2;

    static {
        zzro zzroVar = new zzro();
        zza = zzroVar;
        zzxv.zzan(zzro.class, zzroVar);
    }

    private zzro() {
    }

    public static zzrn zze() {
        return (zzrn) zza.zzY();
    }

    public static zzro zzg(InputStream inputStream, zzxf zzxfVar) throws IOException {
        return (zzro) zzxv.zzae(zza, inputStream, zzxfVar);
    }

    public static /* synthetic */ void zzh(zzro zzroVar, long j2) {
        zzroVar.zzd |= 1;
        zzroVar.zze = j2;
    }

    public static /* synthetic */ void zzi(zzro zzroVar, zzac zzacVar) {
        zzacVar.getClass();
        zzroVar.zzf = zzacVar;
        zzroVar.zzd |= 2;
    }

    public static /* synthetic */ void zzj(zzro zzroVar, zzak zzakVar) {
        zzakVar.getClass();
        zzroVar.zzg = zzakVar;
        zzroVar.zzd |= 4;
    }

    public final long zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.gtm.zzxv
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i3 == 2) {
            return zzxv.zzak(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔂ\u0000\u0002ᔉ\u0001\u0003ᐉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i3 == 3) {
            return new zzro();
        }
        zzrm zzrmVar = null;
        if (i3 == 4) {
            return new zzrn(zzrmVar);
        }
        if (i3 == 5) {
            return zza;
        }
        this.zzh = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final zzac zzc() {
        zzac zzacVar = this.zzf;
        return zzacVar == null ? zzac.zzk() : zzacVar;
    }

    public final zzak zzd() {
        zzak zzakVar = this.zzg;
        return zzakVar == null ? zzak.zzf() : zzakVar;
    }

    public final boolean zzk() {
        return (this.zzd & 2) != 0;
    }

    public final boolean zzl() {
        return (this.zzd & 4) != 0;
    }
}
