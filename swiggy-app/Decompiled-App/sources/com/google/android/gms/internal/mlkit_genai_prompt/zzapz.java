package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzapz extends zzaqe {
    public zzapz() {
        super(null);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaqe
    public final void zza() {
        if (!zzj()) {
            for (int i2 = 0; i2 < zzc(); i2++) {
                Map.Entry entryZzg = zzg(i2);
                if (((zzaof) ((zzaqa) entryZzg).zza()).zzd()) {
                    entryZzg.setValue(Collections.unmodifiableList((List) entryZzg.getValue()));
                }
            }
            for (Map.Entry entry : zzd()) {
                if (((zzaof) entry.getKey()).zzd()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.zza();
    }
}
