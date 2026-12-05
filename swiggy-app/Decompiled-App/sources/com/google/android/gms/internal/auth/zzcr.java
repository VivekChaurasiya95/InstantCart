package com.google.android.gms.internal.auth;

import android.net.Uri;
import androidx.collection.g;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcr {
    private static final g zza = new g(0);

    public static synchronized Uri zza(String str) {
        g gVar = zza;
        Uri uri = (Uri) gVar.get("com.google.android.gms.auth_account");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));
        gVar.put("com.google.android.gms.auth_account", uri2);
        return uri2;
    }
}
