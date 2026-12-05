package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.ParcelFileDescriptor;
import defpackage.e;

/* JADX INFO: loaded from: classes4.dex */
final class zzdp extends zzdy {
    private ParcelFileDescriptor zza;
    private int zzb;
    private int zzc;
    private int zzd;
    private String zze;
    private int zzf;
    private byte zzg;
    private int zzh;
    private zzoc zzi;

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdy
    public final zzdy zza(ParcelFileDescriptor parcelFileDescriptor) {
        this.zza = parcelFileDescriptor;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdy
    public final zzdy zzb(int i2) {
        this.zzd = 1;
        this.zzg = (byte) (this.zzg | 8);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdy
    public final zzdy zzc(int i2) {
        this.zzg = (byte) (this.zzg | 64);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdy
    public final zzdy zzd(int i2) {
        this.zzg = (byte) (this.zzg | 32);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdy
    public final zzdy zze(int i2) {
        this.zzg = (byte) (this.zzg | 16);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdy
    public final zzdy zzf(String str) {
        this.zze = str;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdy
    public final zzdy zzg(int i2) {
        this.zzc = 500;
        this.zzg = (byte) (this.zzg | 4);
        return this;
    }

    public final zzdy zzh(float f2) {
        this.zzg = (byte) (this.zzg | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdy
    public final zzdy zzi(int i2) {
        this.zzf = -1;
        this.zzg = (byte) (this.zzg | (-128));
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdy
    public final zzdy zzj(int i2) {
        this.zzb = 1;
        this.zzg = (byte) (this.zzg | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdy
    public final zzea zzk() {
        ParcelFileDescriptor parcelFileDescriptor;
        int i2;
        if (this.zzg == -1 && (parcelFileDescriptor = this.zza) != null && (i2 = this.zzh) != 0) {
            return new zzdr(null, parcelFileDescriptor, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.zzb, this.zzc, this.zzd, null, 0, 0, 0, i2, this.zze, null, this.zzf, this.zzi, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" cortanaStateFileDescriptorToWrite");
        }
        if ((this.zzg & 1) == 0) {
            sb.append(" temperature");
        }
        if ((this.zzg & 2) == 0) {
            sb.append(" topK");
        }
        if ((this.zzg & 4) == 0) {
            sb.append(" targetReplyLengthMax");
        }
        if ((this.zzg & 8) == 0) {
            sb.append(" numSamples");
        }
        if ((this.zzg & 16) == 0) {
            sb.append(" preferredImageWidth");
        }
        if ((this.zzg & 32) == 0) {
            sb.append(" preferredImageHeight");
        }
        if ((this.zzg & 64) == 0) {
            sb.append(" numSoftTokens");
        }
        if (this.zzh == 0) {
            sb.append(" cortanaType");
        }
        if ((this.zzg & 128) == 0) {
            sb.append(" tokenOffset");
        }
        e.f("Missing required properties:".concat(sb.toString()));
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdy
    public final zzdy zzl(int i2) {
        this.zzh = i2;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdy
    public final zzdy zzm(zzoc zzocVar) {
        this.zzi = zzocVar;
        return this;
    }
}
