package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class zzqi implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Float.valueOf(((zzho) obj2).zza()).compareTo(Float.valueOf(((zzho) obj).zza()));
    }
}
