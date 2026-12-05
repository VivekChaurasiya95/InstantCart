package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Arrays;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class zzpc {
    @NotNull
    public static final String zza() {
        zzpk zzpkVar = zzpk.zza;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = UUID.randomUUID().toString();
        string.getClass();
        return String.format("cache_%s_%s", Arrays.copyOf(new Object[]{Long.valueOf(jCurrentTimeMillis), string.substring(0, 8)}, 2));
    }
}
