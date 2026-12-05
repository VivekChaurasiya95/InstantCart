package com.google.android.gms.internal.mlkit_genai_prompt;

import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class zzrq implements zzpe {

    @NotNull
    public static final zzrq zza = new zzrq();

    private zzrq() {
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzpe
    public final /* bridge */ /* synthetic */ zzpd zza(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        String string = jSONObject.getString("id");
        string.getClass();
        String string2 = jSONObject.getString("path");
        string2.getClass();
        return new zzrp(string, string2, jSONObject.getLong("last_access_time"));
    }
}
