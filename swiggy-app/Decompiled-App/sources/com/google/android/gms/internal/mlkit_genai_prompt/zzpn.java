package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class zzpn implements zzpd {

    @NotNull
    private final String zza;

    @NotNull
    private final String zzb;

    @NotNull
    private final String zzc;

    public zzpn(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzpn)) {
            return false;
        }
        zzpn zzpnVar = (zzpn) obj;
        return Intrinsics.e(this.zza, zzpnVar.zza) && Intrinsics.e(this.zzb, zzpnVar.zzb) && Intrinsics.e(this.zzc, zzpnVar.zzc);
    }

    public final int hashCode() {
        int iHashCode = this.zzb.hashCode() + (this.zza.hashCode() * 31);
        return this.zzc.hashCode() + (iHashCode * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("ExplicitCacheMetadata(name=");
        sb.append(this.zza);
        sb.append(", path=");
        sb.append(this.zzb);
        sb.append(", promptPrefix=");
        return l.v(sb, this.zzc, ")");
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
        jSONObject.put("name", this.zza);
        jSONObject.put("path", this.zzb);
        jSONObject.put("prompt_prefix", this.zzc);
        return jSONObject;
    }

    @NotNull
    public final String zzd() {
        return this.zzc;
    }
}
