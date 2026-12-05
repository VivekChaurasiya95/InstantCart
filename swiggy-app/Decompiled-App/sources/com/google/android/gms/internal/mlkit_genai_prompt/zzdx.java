package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.ParcelFileDescriptor;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class zzdx extends zzax {
    final /* synthetic */ Executor zza;
    final /* synthetic */ zzea zzb;

    public zzdx(zzea zzeaVar, Executor executor) {
        this.zza = executor;
        Objects.requireNonNull(zzeaVar);
        this.zzb = zzeaVar;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzay
    public final void zzd(ParcelFileDescriptor parcelFileDescriptor) {
        zzea zzeaVar = this.zzb;
        new zzgh(parcelFileDescriptor, zzeaVar.zzi(), this.zza).zzb(zzeaVar.zzp());
    }
}
