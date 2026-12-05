package com.google.android.gms.internal.mlkit_genai_prompt;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class zzrp implements zzpd {

    @NotNull
    private final String zza;

    @NotNull
    private final String zzb;
    private final long zzc;

    public zzrp(@NotNull String str, @NotNull String str2, long j2) {
        str.getClass();
        str2.getClass();
        this.zza = str;
        this.zzb = str2;
        this.zzc = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzrp)) {
            return false;
        }
        zzrp zzrpVar = (zzrp) obj;
        return Intrinsics.e(this.zza, zzrpVar.zza) && Intrinsics.e(this.zzb, zzrpVar.zzb) && this.zzc == zzrpVar.zzc;
    }

    public final int hashCode() {
        int iHashCode = this.zzb.hashCode() + (this.zza.hashCode() * 31);
        long j2 = this.zzc;
        return (iHashCode * 31) + ((int) (j2 ^ (j2 >>> 32)));
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("ImplicitCacheMetadata(name=");
        sb.append(this.zza);
        sb.append(", path=");
        sb.append(this.zzb);
        sb.append(", lastAccessTime=");
        return w.i(this.zzc, ")", sb);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzpd
    @NotNull
    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzpd
    @NotNull
    public final String zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzpd
    @NotNull
    public final JSONObject zzc() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", this.zza);
        jSONObject.put("path", this.zzb);
        jSONObject.put("last_access_time", this.zzc);
        return jSONObject;
    }

    public final long zzd() {
        return this.zzc;
    }
}
