package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.gson.internal.c;
import defpackage.w;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class zzann extends zzanm {
    private final byte[] zzb;

    public zzann(byte[] bArr) {
        super(null);
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanp
    public final byte zza(int i2) {
        return this.zzb[i2];
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanp
    public final int zzc(int i2, int i3, int i4) {
        return zzaot.zzb(i2, this.zzb, 0, i4);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanp
    public final int zzd() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanp
    public final zzanp zze(int i2, int i3) {
        byte[] bArr = this.zzb;
        int iZzi = zzanp.zzi(0, i3, bArr.length);
        return iZzi == 0 ? zzanp.zza : new zzank(bArr, 0, iZzi);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanp
    public final void zzf(byte[] bArr, int i2, int i3, int i4) {
        System.arraycopy(this.zzb, 0, bArr, 0, i4);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanp
    public final boolean zzg(zzanp zzanpVar) {
        boolean z = zzanpVar instanceof zzann;
        if (z) {
            return Arrays.equals(this.zzb, ((zzann) zzanpVar).zzb);
        }
        boolean z2 = zzanpVar instanceof zzank;
        if (!z2) {
            return zzanpVar.zzg(this);
        }
        byte[] bArr = this.zzb;
        int iZzd = zzanpVar.zzd();
        int length = bArr.length;
        if (length > iZzd) {
            throw new IllegalArgumentException("Length too large: " + length + length);
        }
        if (length > zzanpVar.zzd()) {
            c.t(w.g(length, zzanpVar.zzd(), "Ran off end of other: 0, ", ", "));
            return false;
        }
        if (z) {
            return zzanp.zzk(bArr, 0, ((zzann) zzanpVar).zzb, 0, length);
        }
        if (!z2) {
            return zzanpVar.zze(0, length).equals(zze(0, length));
        }
        zzank zzankVar = (zzank) zzanpVar;
        return zzanp.zzk(bArr, 0, zzankVar.zzb, zzankVar.zzc, length);
    }
}
