package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzfve implements Serializable, zzfvd {
    private final List zza;

    public final boolean equals(Object obj) {
        if (obj instanceof zzfve) {
            return this.zza.equals(((zzfve) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z = true;
        for (Object obj : this.zza) {
            if (!z) {
                sb.append(',');
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfvd
    public final boolean zza(Object obj) {
        int i2 = 0;
        while (true) {
            List list = this.zza;
            if (i2 >= list.size()) {
                return true;
            }
            if (!((zzfvd) list.get(i2)).zza(obj)) {
                return false;
            }
            i2++;
        }
    }
}
