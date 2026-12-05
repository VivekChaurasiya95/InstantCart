package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.ParcelFileDescriptor;
import defpackage.e;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzgx extends zzhm {
    private zzki zza;
    private ParcelFileDescriptor zzb;

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhm
    public final zzhm zza(ParcelFileDescriptor parcelFileDescriptor) {
        this.zzb = parcelFileDescriptor;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhm
    public final zzhm zzb(List list) {
        this.zza = zzki.zzk(list);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhm
    public final zzhn zzc() {
        zzki zzkiVar = this.zza;
        zzgy zzgyVar = null;
        if (zzkiVar != null) {
            return new zzgz(zzkiVar, this.zzb, zzgyVar);
        }
        e.f("Missing required properties: promptPrefix");
        return null;
    }
}
