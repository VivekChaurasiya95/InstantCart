package com.google.android.gms.internal.mlkit_genai_prompt;

import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class zzpo implements zzpe {

    @NotNull
    public static final zzpo zza = new zzpo();

    private zzpo() {
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzpe
    public final /* bridge */ /* synthetic */ zzpd zza(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        String string = jSONObject.getString("name");
        string.getClass();
        String string2 = jSONObject.getString("path");
        string2.getClass();
        String string3 = jSONObject.getString("prompt_prefix");
        string3.getClass();
        return new zzpn(string, string2, string3);
    }
}
