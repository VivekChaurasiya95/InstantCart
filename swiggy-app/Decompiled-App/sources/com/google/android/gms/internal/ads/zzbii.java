package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.ads.admanager.b;
import com.google.android.gms.ads.internal.client.b2;
import com.google.android.gms.ads.internal.client.j0;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.j;

/* JADX INFO: loaded from: classes4.dex */
final class zzbii implements Runnable {
    final /* synthetic */ b zza;
    final /* synthetic */ j0 zzb;
    final /* synthetic */ zzbij zzc;

    public zzbii(zzbij zzbijVar, b bVar, j0 j0Var) {
        this.zza = bVar;
        this.zzb = j0Var;
        this.zzc = zzbijVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.zza;
        j0 j0Var = this.zzb;
        b2 b2Var = bVar.f20226a;
        b2Var.getClass();
        try {
            com.google.android.gms.dynamic.a aVarZzn = j0Var.zzn();
            if (aVarZzn != null && ((View) com.google.android.gms.dynamic.b.k(aVarZzn)).getParent() == null) {
                ((j) b2Var.f20071m).addView((View) com.google.android.gms.dynamic.b.k(aVarZzn));
                b2Var.f20069k = j0Var;
                zzbij.zzc(this.zzc);
                throw null;
            }
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
        e.e("Could not bind.");
    }
}
