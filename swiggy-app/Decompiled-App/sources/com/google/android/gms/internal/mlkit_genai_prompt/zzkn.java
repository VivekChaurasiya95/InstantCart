package com.google.android.gms.internal.mlkit_genai_prompt;

import java.io.Serializable;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class zzkn extends zzjc implements Serializable {
    public static final /* synthetic */ int zza = 0;
    private static final zzkn zzb;
    private static final zzkn zzc;
    private final transient zzki zzd;

    static {
        int i2 = zzki.zzd;
        zzb = new zzkn(zzld.zza, null);
        zzc = new zzkn(zzki.zzm(zzlb.zza()), null);
    }

    public zzkn(zzki zzkiVar) {
        this.zzd = zzkiVar;
    }

    public static zzkn zza() {
        return zzc;
    }

    public static zzkn zzb() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlc
    public final /* bridge */ /* synthetic */ Set zzc() {
        zzki zzkiVar = this.zzd;
        if (zzkiVar.isEmpty()) {
            return zzlj.zza;
        }
        int i2 = zzlb.zzc;
        return new zzlk(zzkiVar, zzla.zza);
    }

    private zzkn(zzki zzkiVar, zzkn zzknVar) {
        this.zzd = zzkiVar;
    }
}
