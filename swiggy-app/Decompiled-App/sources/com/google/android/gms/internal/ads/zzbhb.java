package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.dynamic.b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbhb {
    private final zzbha zza;

    public zzbhb(zzbha zzbhaVar) {
        Context context;
        this.zza = zzbhaVar;
        try {
            context = (Context) b.k(zzbhaVar.zzh());
        } catch (RemoteException | NullPointerException e2) {
            e.d("", e2);
            context = null;
        }
        if (context != null) {
            try {
                this.zza.zzs(new b(new com.google.android.gms.ads.formats.a(context)));
            } catch (RemoteException e3) {
                e.d("", e3);
            }
        }
    }

    public final zzbha zza() {
        return this.zza;
    }

    public final String zzb() {
        try {
            return this.zza.zzi();
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }
}
