package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.nativead.h;
import com.google.android.gms.dynamic.b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbss implements h {
    private final zzbha zza;

    public zzbss(zzbha zzbhaVar) {
        this.zza = zzbhaVar;
        try {
            zzbhaVar.zzm();
        } catch (RemoteException e2) {
            e.d("", e2);
        }
    }

    public final void setView(View view) {
        try {
            this.zza.zzp(new b(view));
        } catch (RemoteException e2) {
            e.d("", e2);
        }
    }

    public final boolean start() {
        try {
            return this.zza.zzt();
        } catch (RemoteException e2) {
            e.d("", e2);
            return false;
        }
    }
}
