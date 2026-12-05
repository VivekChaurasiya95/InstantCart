package com.google.android.gms.internal.auth;

import android.net.Uri;
import androidx.collection.z0;

/* JADX INFO: loaded from: classes4.dex */
public final class zzci {
    private final z0 zza;

    public zzci(z0 z0Var) {
        this.zza = z0Var;
    }

    public final String zza(Uri uri, String str, String str2, String str3) {
        z0 z0Var;
        if (uri != null) {
            z0Var = (z0) this.zza.get(uri.toString());
        } else {
            z0Var = null;
        }
        if (z0Var == null) {
            return null;
        }
        return (String) z0Var.get("".concat(str3));
    }
}
