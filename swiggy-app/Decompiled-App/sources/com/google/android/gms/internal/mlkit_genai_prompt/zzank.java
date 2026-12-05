package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.gson.internal.c;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
final class zzank extends zzanm {
    private final byte[] zzb;
    private final int zzc;
    private final int zzd;

    public zzank(byte[] bArr, int i2, int i3) {
        super(null);
        zzanp.zzi(i2, i2 + i3, bArr.length);
        this.zzb = bArr;
        this.zzc = i2;
        this.zzd = i3;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanp
    public final byte zza(int i2) {
        return this.zzb[this.zzc + i2];
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanp
    public final int zzc(int i2, int i3, int i4) {
        return zzaot.zzb(i2, this.zzb, this.zzc, i4);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanp
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanp
    public final zzanp zze(int i2, int i3) {
        int iZzi = zzanp.zzi(i2, i3, this.zzd);
        return iZzi == 0 ? zzanp.zza : new zzank(this.zzb, this.zzc + i2, iZzi);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanp
    public final void zzf(byte[] bArr, int i2, int i3, int i4) {
        System.arraycopy(this.zzb, this.zzc, bArr, 0, i4);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanp
    public final boolean zzg(zzanp zzanpVar) {
        boolean z = zzanpVar instanceof zzann;
        if (!z && !(zzanpVar instanceof zzank)) {
            return zzanpVar.zzg(this);
        }
        int i2 = this.zzd;
        if (i2 > zzanpVar.zzd()) {
            throw new IllegalArgumentException("Length too large: " + i2 + i2);
        }
        if (i2 > zzanpVar.zzd()) {
            c.t(w.g(i2, zzanpVar.zzd(), "Ran off end of other: 0, ", ", "));
            return false;
        }
        if (z) {
            return zzanp.zzk(this.zzb, this.zzc, ((zzann) zzanpVar).zzb, 0, i2);
        }
        if (zzanpVar instanceof zzank) {
            zzank zzankVar = (zzank) zzanpVar;
            return zzanp.zzk(this.zzb, this.zzc, zzankVar.zzb, zzankVar.zzc, i2);
        }
        zzanp zzanpVarZze = zzanpVar.zze(0, i2);
        int i3 = this.zzc;
        return zzanpVarZze.equals(zze(i3, i2 + i3));
    }
}
