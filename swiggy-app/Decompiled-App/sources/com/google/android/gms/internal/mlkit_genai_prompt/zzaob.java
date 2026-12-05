package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaob {
    static final zzaob zza = new zzaob(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private static volatile zzaob zzd;
    private final Map zze;

    public zzaob() {
        this.zze = new HashMap();
    }

    public static zzaob zza() {
        zzaob zzaobVar = zzd;
        if (zzaobVar != null) {
            return zzaobVar;
        }
        synchronized (zzaob.class) {
            try {
                zzaob zzaobVar2 = zzd;
                if (zzaobVar2 != null) {
                    return zzaobVar2;
                }
                int i2 = zzand.zza;
                zzaob zzaobVarZzb = zzaoi.zzb(zzaob.class);
                zzd = zzaobVarZzb;
                return zzaobVarZzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzaon zzb(zzapn zzapnVar, int i2) {
        return (zzaon) this.zze.get(new zzaoa(zzapnVar, i2));
    }

    public zzaob(boolean z) {
        this.zze = Collections.EMPTY_MAP;
    }
}
