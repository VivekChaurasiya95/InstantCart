package com.google.android.gms.internal.measurement;

import android.net.Uri;
import androidx.camera.camera2.internal.l;
import androidx.collection.z0;

/* JADX INFO: loaded from: classes4.dex */
public final class zzig implements zzil {
    private final z0 zza;

    public zzig(z0 z0Var) {
        this.zza = z0Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0019 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x001b  */
    /* JADX WARN: Code duplicated, block: B:8:0x000e  */
    @Override // com.google.android.gms.internal.measurement.zzil
    public final String zza(Uri uri, String str, String str2, String str3) {
        z0 z0Var;
        if (uri == null) {
            if (str == null) {
                z0Var = null;
            }
            if (z0Var == null) {
                return null;
            }
            if (str2 != null) {
                str3 = l.o(str2, str3);
            }
            return (String) z0Var.get(str3);
        }
        str = uri.toString();
        z0 z0Var2 = this.zza;
        if (z0Var2 == null) {
            z0Var = null;
        } else {
            z0Var = (z0) z0Var2.get(str);
        }
        if (z0Var == null) {
            return null;
        }
        if (str2 != null) {
            str3 = l.o(str2, str3);
        }
        return (String) z0Var.get(str3);
    }
}
