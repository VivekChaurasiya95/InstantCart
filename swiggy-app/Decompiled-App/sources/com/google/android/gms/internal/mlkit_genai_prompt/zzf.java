package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
public final class zzf extends zzaoo implements zzapo {
    private static final zzf zzb;
    private int zzd = 0;
    private Object zze;

    static {
        zzf zzfVar = new zzf();
        zzb = zzfVar;
        zzaoo.zzt(zzf.class, zzfVar);
    }

    private zzf() {
    }

    public static zzf zzc() {
        return zzb;
    }

    public static zzf zzd(byte[] bArr, zzaob zzaobVar) throws zzaou {
        return (zzf) zzaoo.zzm(zzb, bArr, zzaobVar);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaoo
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaoo.zzq(zzb, "\u0001\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zze", "zzd", zzl.class, zzc.class});
        }
        if (i3 == 3) {
            return new zzf();
        }
        zze zzeVar = null;
        if (i3 == 4) {
            return new zzd(zzeVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }

    public final zzl zze() {
        return this.zzd == 1 ? (zzl) this.zze : zzl.zzf();
    }

    public final boolean zzf() {
        return this.zzd == 1;
    }
}
