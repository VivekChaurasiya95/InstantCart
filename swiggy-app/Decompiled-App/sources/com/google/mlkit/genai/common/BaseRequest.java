package com.google.mlkit.genai.common;

import com.google.android.gms.internal.mlkit_genai_common.zzb;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseRequest {

    @Target({ElementType.TYPE_PARAMETER, ElementType.TYPE_USE})
    public @interface OverrideRequestKind {
    }

    public abstract Integer getOverrideRequestKind();

    public int getOverrideRequestKindOrDefault() {
        return ((Integer) zzb.zzb(getOverrideRequestKind()).zza(0)).intValue();
    }
}
