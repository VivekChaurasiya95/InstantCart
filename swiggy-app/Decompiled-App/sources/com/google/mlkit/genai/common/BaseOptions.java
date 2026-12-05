package com.google.mlkit.genai.common;

import com.google.android.gms.internal.mlkit_genai_common.zzb;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseOptions {
    public abstract Integer getTargetVersion();

    public int getTargetVersionOrDefault() {
        return ((Integer) zzb.zzb(getTargetVersion()).zza(-1)).intValue();
    }
}
