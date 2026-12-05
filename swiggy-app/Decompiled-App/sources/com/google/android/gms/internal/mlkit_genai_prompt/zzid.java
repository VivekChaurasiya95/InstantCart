package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzid extends zzaoo implements zzapo {
    private static final zzid zzb;
    private int zzd;
    private long zze;
    private zzaos zzf = zzaoo.zzn();
    private zzany zzg;
    private float zzh;

    static {
        zzid zzidVar = new zzid();
        zzb = zzidVar;
        zzaoo.zzt(zzid.class, zzidVar);
    }

    private zzid() {
    }

    public static zzid zze() {
        return zzb;
    }

    public static zzid zzf(byte[] bArr, zzaob zzaobVar) throws zzaou {
        return (zzid) zzaoo.zzm(zzb, bArr, zzaobVar);
    }

    public final float zza() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaoo
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaoo.zzq(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဃ\u0000\u0002\u001b\u0003ဉ\u0001\u0004ခ\u0002", new Object[]{"zzd", "zze", "zzf", zzib.class, "zzg", "zzh"});
        }
        if (i3 == 3) {
            return new zzid();
        }
        zzie zzieVar = null;
        if (i3 == 4) {
            return new zzic(zzieVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }

    public final long zzc() {
        return this.zze;
    }

    public final zzany zzg() {
        zzany zzanyVar = this.zzg;
        return zzanyVar == null ? zzany.zzd() : zzanyVar;
    }

    public final List zzh() {
        return this.zzf;
    }
}
