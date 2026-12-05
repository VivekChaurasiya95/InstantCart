package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.gson.internal.c;
import defpackage.e;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzt extends zzad {
    private zzki zza;
    private int zzb;
    private int zzc;
    private int zzd;
    private zzay zze;
    private zzki zzf;
    private String zzg;
    private String zzh;
    private int zzi;
    private int zzj;
    private short zzk;

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzad
    public final zzad zza(zzay zzayVar) {
        this.zze = zzayVar;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzad
    public final zzad zzb(zzki zzkiVar) {
        if (zzkiVar != null) {
            this.zzf = zzkiVar;
            return this;
        }
        c.s("Null cortanaStateFileDescriptorsToRead");
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzad
    public final zzad zzc(String str) {
        this.zzg = str;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzad
    public final zzad zzd(List list) {
        this.zza = zzki.zzk(list);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzad
    public final zzad zze(int i2) {
        this.zzd = i2;
        this.zzk = (short) (this.zzk | 8);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzad
    public final zzad zzf(int i2) {
        this.zzk = (short) (this.zzk | 128);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzad
    public final zzad zzg(int i2) {
        this.zzk = (short) (this.zzk | 32);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzad
    public final zzad zzh(int i2) {
        this.zzk = (short) (this.zzk | 16);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzad
    public final zzad zzi(int i2) {
        this.zzj = 1;
        this.zzk = (short) (this.zzk | 256);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzad
    public final zzad zzj(String str) {
        this.zzh = str;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzad
    public final zzad zzk(int i2) {
        this.zzc = i2;
        this.zzk = (short) (this.zzk | 4);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzad
    public final zzad zzl(float f2) {
        this.zzk = (short) (this.zzk | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzad
    public final zzad zzm(int i2) {
        this.zzi = i2;
        this.zzk = (short) (this.zzk | 64);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzad
    public final zzad zzn(int i2) {
        this.zzb = i2;
        this.zzk = (short) (this.zzk | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzad
    public final zzae zzo() {
        if (this.zzk == 511 && this.zza != null && this.zzf != null && this.zzg != null) {
            return new zzae(this.zza, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.zzb, this.zzc, (zzaz) null, this.zzd, this.zze, this.zzf, 0, 0, (String) null, this.zzg, this.zzh, (String) null, this.zzi, 0, this.zzj);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" messages");
        }
        if ((this.zzk & 1) == 0) {
            sb.append(" temperature");
        }
        if ((this.zzk & 2) == 0) {
            sb.append(" topK");
        }
        if ((this.zzk & 4) == 0) {
            sb.append(" targetReplyLengthMax");
        }
        if ((this.zzk & 8) == 0) {
            sb.append(" numSamples");
        }
        if (this.zzf == null) {
            sb.append(" cortanaStateFileDescriptorsToRead");
        }
        if ((this.zzk & 16) == 0) {
            sb.append(" preferredImageWidth");
        }
        if ((this.zzk & 32) == 0) {
            sb.append(" preferredImageHeight");
        }
        if (this.zzg == null) {
            sb.append(" cortanaType");
        }
        if ((this.zzk & 64) == 0) {
            sb.append(" tokenOffset");
        }
        if ((this.zzk & 128) == 0) {
            sb.append(" numSoftTokens");
        }
        if ((this.zzk & 256) == 0) {
            sb.append(" safetyClassificationMode");
        }
        e.f("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
