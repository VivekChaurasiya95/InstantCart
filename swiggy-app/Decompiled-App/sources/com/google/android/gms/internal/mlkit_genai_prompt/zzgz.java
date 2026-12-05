package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.ParcelFileDescriptor;
import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes4.dex */
final class zzgz extends zzhn {
    private final zzki zza;
    private final ParcelFileDescriptor zzb;

    public /* synthetic */ zzgz(zzki zzkiVar, ParcelFileDescriptor parcelFileDescriptor, zzgy zzgyVar) {
        this.zza = zzkiVar;
        this.zzb = parcelFileDescriptor;
    }

    public final boolean equals(Object obj) {
        ParcelFileDescriptor parcelFileDescriptor;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzhn) {
            zzhn zzhnVar = (zzhn) obj;
            if (this.zza.equals(zzhnVar.zzb()) && ((parcelFileDescriptor = this.zzb) != null ? parcelFileDescriptor.equals(zzhnVar.zza()) : zzhnVar.zza() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        ParcelFileDescriptor parcelFileDescriptor = this.zzb;
        return (parcelFileDescriptor == null ? 0 : parcelFileDescriptor.hashCode()) ^ (iHashCode * 1000003);
    }

    public final String toString() {
        return l.q("LlmPrefixParam{promptPrefix=", this.zza.toString(), ", cacheFileToRead=", String.valueOf(this.zzb), "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhn
    public final ParcelFileDescriptor zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhn
    public final zzki zzb() {
        return this.zza;
    }
}
