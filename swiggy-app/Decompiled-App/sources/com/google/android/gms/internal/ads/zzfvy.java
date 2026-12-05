package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfvy {
    public static zzfvu zza(zzfvu zzfvuVar) {
        if ((zzfvuVar instanceof zzfvx) || (zzfvuVar instanceof zzfvv)) {
            return zzfvuVar;
        }
        return zzfvuVar instanceof Serializable ? new zzfvv(zzfvuVar) : new zzfvx(zzfvuVar);
    }
}
