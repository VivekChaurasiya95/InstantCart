package com.google.android.gms.internal.mlkit_genai_prompt;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes4.dex */
final class zzgw extends zzhl {
    private final String zza;
    private final Bitmap zzb;
    private final int zzc;

    public zzgw(int i2, String str, Bitmap bitmap, Uri uri, Uri uri2, zzhk zzhkVar, int i3) {
        this.zza = str;
        this.zzb = bitmap;
        this.zzc = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzhl) {
            zzhl zzhlVar = (zzhl) obj;
            zzhlVar.zza();
            String str = this.zza;
            if (str != null ? str.equals(zzhlVar.zzg()) : zzhlVar.zzg() == null) {
                Bitmap bitmap = this.zzb;
                if (bitmap != null ? bitmap.equals(zzhlVar.zzc()) : zzhlVar.zzc() == null) {
                    zzhlVar.zzd();
                    zzhlVar.zze();
                    zzhlVar.zzf();
                    if (this.zzc == zzhlVar.zzb()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        Bitmap bitmap = this.zzb;
        return this.zzc ^ ((((iHashCode ^ (-721379959)) * 1000003) ^ (bitmap != null ? bitmap.hashCode() : 0)) * 1525764945);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzb);
        StringBuilder sb = new StringBuilder("LlmMessage{role=0, message=");
        androidx.compose.ui.unit.a.z(sb, this.zza, ", bitmap=", strValueOf, ", imageEmbedding=null, uriToWrite=null, audio=null, type=");
        return l.r(sb, this.zzc, "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhl
    public final int zza() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhl
    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhl
    public final Bitmap zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhl
    public final Uri zzd() {
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhl
    public final Uri zze() {
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhl
    public final zzhk zzf() {
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhl
    public final String zzg() {
        return this.zza;
    }
}
