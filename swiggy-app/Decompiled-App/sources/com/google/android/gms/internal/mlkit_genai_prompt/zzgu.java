package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.gson.internal.c;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
final class zzgu extends zzhi {
    private final zzki zza;

    public zzgu(zzki zzkiVar) {
        if (zzkiVar != null) {
            this.zza = zzkiVar;
        } else {
            c.s("Null citationSources");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzhi) {
            return this.zza.equals(((zzhi) obj).zza());
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    public final String toString() {
        return w.D("CitationMetadata{citationSources=", this.zza.toString(), "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhi
    public final zzki zza() {
        return this.zza;
    }
}
