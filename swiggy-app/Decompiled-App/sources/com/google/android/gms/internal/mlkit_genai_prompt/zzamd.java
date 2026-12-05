package com.google.android.gms.internal.mlkit_genai_prompt;

import defpackage.e;

/* JADX INFO: loaded from: classes.dex */
final class zzamd extends zzami {
    private String zza;
    private boolean zzb;
    private int zzc;
    private byte zzd;

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzami
    public final zzami zza(boolean z) {
        this.zzb = true;
        this.zzd = (byte) (1 | this.zzd);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzami
    public final zzami zzb(int i2) {
        this.zzc = 1;
        this.zzd = (byte) (this.zzd | 2);
        return this;
    }

    public final zzami zzc(String str) {
        this.zza = "genai-prompt";
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzami
    public final zzamj zzd() {
        String str;
        zzame zzameVar = null;
        if (this.zzd == 3 && (str = this.zza) != null) {
            return new zzamf(str, this.zzb, this.zzc, zzameVar);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" libraryName");
        }
        if ((this.zzd & 1) == 0) {
            sb.append(" enableFirelog");
        }
        if ((this.zzd & 2) == 0) {
            sb.append(" firelogEventType");
        }
        e.f("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
