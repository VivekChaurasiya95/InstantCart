package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Bundle;
import defpackage.e;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzu extends zzcc {
    private zzki zza;
    private float zzb;
    private int zzc;
    private zzki zzd;
    private int zze;
    private int zzf;
    private zzbk zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private Bundle zzl;
    private int zzm;
    private zzco zzn;
    private zzby zzo;
    private short zzp;

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcc zza(boolean z) {
        this.zzh = z;
        this.zzp = (short) (this.zzp | 16);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcc zzb(Bundle bundle) {
        this.zzl = bundle;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcc zzc(zzby zzbyVar) {
        this.zzo = zzbyVar;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcc zzd(List list) {
        this.zza = zzki.zzk(list);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcc zze(int i2) {
        this.zzi = i2;
        this.zzp = (short) (this.zzp | 32);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcc zzf(int i2) {
        this.zzp = (short) (this.zzp | 1024);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcc zzg(int i2) {
        this.zzp = (short) (this.zzp | 512);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcc zzh(int i2) {
        this.zzk = i2;
        this.zzp = (short) (this.zzp | 128);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcc zzi(int i2) {
        this.zzj = i2;
        this.zzp = (short) (this.zzp | 64);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcc zzj(int i2) {
        this.zzm = i2;
        this.zzp = (short) (this.zzp | 256);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcc zzk(List list) {
        this.zzd = zzki.zzk(list);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcc zzl(zzbk zzbkVar) {
        this.zzg = zzbkVar;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcc zzm(int i2) {
        this.zzf = i2;
        this.zzp = (short) (this.zzp | 8);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcc zzn(int i2) {
        this.zze = i2;
        this.zzp = (short) (this.zzp | 4);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcc zzo(float f2) {
        this.zzb = f2;
        this.zzp = (short) (this.zzp | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcc zzp(int i2) {
        this.zzc = i2;
        this.zzp = (short) (this.zzp | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcc zzq(zzco zzcoVar) {
        this.zzn = zzcoVar;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcc
    public final zzcd zzr() {
        if (this.zzp == 2047 && this.zza != null && this.zzd != null) {
            return new zzcd(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, (zzbe) null, this.zzj, this.zzk, (String) null, this.zzl, this.zzm, this.zzn, 0, this.zzo, 0);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" messages");
        }
        if ((this.zzp & 1) == 0) {
            sb.append(" temperature");
        }
        if ((this.zzp & 2) == 0) {
            sb.append(" topK");
        }
        if (this.zzd == null) {
            sb.append(" stopTokensList");
        }
        if ((this.zzp & 4) == 0) {
            sb.append(" targetReplyLengthMin");
        }
        if ((this.zzp & 8) == 0) {
            sb.append(" targetReplyLengthMax");
        }
        if ((this.zzp & 16) == 0) {
            sb.append(" applySafetyFilter");
        }
        if ((this.zzp & 32) == 0) {
            sb.append(" numSamples");
        }
        if ((this.zzp & 64) == 0) {
            sb.append(" preferredImageWidth");
        }
        if ((this.zzp & 128) == 0) {
            sb.append(" preferredImageHeight");
        }
        if ((this.zzp & 256) == 0) {
            sb.append(" rngSeed");
        }
        if ((this.zzp & 512) == 0) {
            sb.append(" overrideRequestKind");
        }
        if ((this.zzp & 1024) == 0) {
            sb.append(" numSoftTokens");
        }
        e.f("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
