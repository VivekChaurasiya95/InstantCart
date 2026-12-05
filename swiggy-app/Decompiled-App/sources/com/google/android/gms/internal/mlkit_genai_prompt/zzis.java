package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class zzis {
    private final String zza;
    private final zzir zzb;
    private zzir zzc;

    public /* synthetic */ zzis(String str, zzit zzitVar) {
        zzir zzirVar = new zzir();
        this.zzb = zzirVar;
        this.zzc = zzirVar;
        str.getClass();
        this.zza = str;
    }

    private final zzir zzd() {
        zzir zzirVar = new zzir();
        this.zzc.zzc = zzirVar;
        this.zzc = zzirVar;
        return zzirVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.zza);
        sb.append('{');
        zzir zzirVar = this.zzb.zzc;
        String str = "";
        while (zzirVar != null) {
            Object obj = zzirVar.zzb;
            sb.append(str);
            String str2 = zzirVar.zza;
            if (str2 != null) {
                sb.append(str2);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            zzirVar = zzirVar.zzc;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }

    public final zzis zza(String str, int i2) {
        String strValueOf = String.valueOf(i2);
        zziq zziqVar = new zziq(null);
        this.zzc.zzc = zziqVar;
        this.zzc = zziqVar;
        zziqVar.zzb = strValueOf;
        zziqVar.zza = str;
        return this;
    }

    public final zzis zzb(String str, Object obj) {
        zzir zzirVarZzd = zzd();
        zzirVarZzd.zzb = obj;
        zzirVarZzd.zza = str;
        return this;
    }

    public final zzis zzc(Object obj) {
        zzd().zzb = obj;
        return this;
    }
}
