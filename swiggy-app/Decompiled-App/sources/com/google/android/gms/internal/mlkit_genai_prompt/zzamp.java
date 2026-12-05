package com.google.android.gms.internal.mlkit_genai_prompt;

import com.amazon.identity.auth.device.authorization.RegionUtil;
import com.google.android.gms.common.internal.c0;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public final class zzamp implements zzamg {
    private final zzaey zza;
    private zzaki zzb = new zzaki();

    private zzamp(zzaey zzaeyVar, int i2) {
        this.zza = zzaeyVar;
        zzamy.zza();
    }

    public static zzamg zze(zzaey zzaeyVar) {
        return new zzamp(zzaeyVar, 0);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzamg
    public final zzamg zza(zzaex zzaexVar) {
        this.zza.zzb(zzaexVar);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzamg
    public final zzamg zzb(zzaki zzakiVar) {
        this.zzb = zzakiVar;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzamg
    public final String zzc() {
        zzakk zzakkVarZzf = this.zza.zzh().zzf();
        if (zzakkVarZzf == null || zzix.zzd(zzakkVarZzf.zzk())) {
            return RegionUtil.REGION_STRING_NA;
        }
        String strZzk = zzakkVarZzf.zzk();
        c0.i(strZzk);
        return strZzk;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzamg
    public final byte[] zzd(int i2, boolean z) {
        this.zzb.zzf(Boolean.valueOf(1 == (i2 ^ 1)));
        this.zzb.zze(Boolean.FALSE);
        zzakk zzakkVarZzm = this.zzb.zzm();
        zzaey zzaeyVar = this.zza;
        zzaeyVar.zzg(zzakkVarZzm);
        zzamy.zza();
        if (i2 == 0) {
            return new JsonDataEncoderBuilder().configureWith(zzacu.zza).ignoreNullValues(true).build().encode(zzaeyVar.zzh()).getBytes(StandardCharsets.UTF_8);
        }
        zzafa zzafaVarZzh = zzaeyVar.zzh();
        zznw zznwVar = new zznw();
        zzacu.zza.configure(zznwVar);
        return zznwVar.zza().zza(zzafaVarZzh);
    }
}
