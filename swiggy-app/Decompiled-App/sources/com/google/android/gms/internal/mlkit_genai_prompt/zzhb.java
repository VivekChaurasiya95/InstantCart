package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.gson.internal.c;
import defpackage.e;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzhb extends zzhq {
    private zzki zza;
    private float zzb;
    private int zzc;
    private zzki zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private zzdm zzl;
    private zzhn zzm;
    private short zzn;
    private zzqb zzo;

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhq
    public final zzhq zza(zzhn zzhnVar) {
        this.zzm = zzhnVar;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhq
    public final zzhq zzb(List list) {
        this.zza = zzki.zzk(list);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhq
    public final zzhq zzc(int i2) {
        this.zzg = i2;
        this.zzn = (short) (this.zzn | 16);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhq
    public final zzhq zzd(int i2) {
        this.zzn = (short) (this.zzn | 256);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhq
    public final zzhq zze(int i2) {
        this.zzn = (short) (this.zzn | 1024);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhq
    public final zzhq zzf(int i2) {
        this.zzj = i2;
        this.zzn = (short) (this.zzn | 128);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhq
    public final zzhq zzg(int i2) {
        this.zzi = i2;
        this.zzn = (short) (this.zzn | 64);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhq
    public final zzhq zzh(int i2) {
        this.zzk = i2;
        this.zzn = (short) (this.zzn | 512);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhq
    public final zzhq zzi(boolean z) {
        this.zzh = true;
        this.zzn = (short) (this.zzn | 32);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhq
    public final zzhq zzj(List list) {
        this.zzd = zzki.zzk(list);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhq
    public final zzhq zzk(int i2) {
        this.zzf = i2;
        this.zzn = (short) (this.zzn | 8);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhq
    public final zzhq zzl(int i2) {
        this.zze = i2;
        this.zzn = (short) (this.zzn | 4);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhq
    public final zzhq zzm(float f2) {
        this.zzb = f2;
        this.zzn = (short) (this.zzn | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhq
    public final zzhq zzn(int i2) {
        this.zzc = i2;
        this.zzn = (short) (this.zzn | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhq
    public final zzhq zzo(zzdm zzdmVar) {
        if (zzdmVar != null) {
            this.zzl = zzdmVar;
            return this;
        }
        c.s("Null userProperties");
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhq
    public final zzhr zzp() {
        zzki zzkiVar;
        zzki zzkiVar2;
        zzdm zzdmVar;
        if (this.zzn == 2047 && (zzkiVar = this.zza) != null && (zzkiVar2 = this.zzd) != null && (zzdmVar = this.zzl) != null) {
            return new zzhd(zzkiVar, this.zzb, this.zzc, zzkiVar2, this.zze, this.zzf, this.zzg, this.zzo, this.zzh, this.zzi, this.zzj, 0, null, null, null, this.zzk, zzdmVar, 0, this.zzm, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" messages");
        }
        if ((this.zzn & 1) == 0) {
            sb.append(" temperature");
        }
        if ((this.zzn & 2) == 0) {
            sb.append(" topK");
        }
        if (this.zzd == null) {
            sb.append(" stopTokensList");
        }
        if ((this.zzn & 4) == 0) {
            sb.append(" targetReplyLengthMin");
        }
        if ((this.zzn & 8) == 0) {
            sb.append(" targetReplyLengthMax");
        }
        if ((this.zzn & 16) == 0) {
            sb.append(" numSamples");
        }
        if ((this.zzn & 32) == 0) {
            sb.append(" shouldApplySafetyFilter");
        }
        if ((this.zzn & 64) == 0) {
            sb.append(" preferredImageWidth");
        }
        if ((this.zzn & 128) == 0) {
            sb.append(" preferredImageHeight");
        }
        if ((this.zzn & 256) == 0) {
            sb.append(" numSoftTokens");
        }
        if ((this.zzn & 512) == 0) {
            sb.append(" rngSeed");
        }
        if (this.zzl == null) {
            sb.append(" userProperties");
        }
        if ((this.zzn & 1024) == 0) {
            sb.append(" overrideRequestKind");
        }
        e.f("Missing required properties:".concat(sb.toString()));
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhq
    public final zzhq zzq(zzqb zzqbVar) {
        this.zzo = zzqbVar;
        return this;
    }
}
