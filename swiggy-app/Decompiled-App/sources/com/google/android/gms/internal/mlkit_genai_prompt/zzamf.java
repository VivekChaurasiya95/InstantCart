package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes.dex */
final class zzamf extends zzamj {
    private final String zza;
    private final boolean zzb;
    private final int zzc;

    public /* synthetic */ zzamf(String str, boolean z, int i2, zzame zzameVar) {
        this.zza = str;
        this.zzb = z;
        this.zzc = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzamj) {
            zzamj zzamjVar = (zzamj) obj;
            if (this.zza.equals(zzamjVar.zzb()) && this.zzb == zzamjVar.zzc() && this.zzc == zzamjVar.zza()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        return this.zzc ^ (((iHashCode * 1000003) ^ (true != this.zzb ? 1237 : 1231)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MLKitLoggingOptions{libraryName=");
        sb.append(this.zza);
        sb.append(", enableFirelog=");
        sb.append(this.zzb);
        sb.append(", firelogEventType=");
        return l.r(sb, this.zzc, "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzamj
    public final int zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzamj
    public final String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzamj
    public final boolean zzc() {
        return this.zzb;
    }
}
