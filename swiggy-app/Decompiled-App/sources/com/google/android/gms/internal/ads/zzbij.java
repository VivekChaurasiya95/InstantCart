package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.d;
import com.google.android.gms.ads.internal.client.j0;
import com.google.android.gms.ads.internal.client.o2;
import com.google.android.gms.ads.internal.util.client.c;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.dynamic.b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbij extends zzbhq {
    private final d zza;

    public zzbij(d dVar) {
    }

    public static /* bridge */ /* synthetic */ d zzc(zzbij zzbijVar) {
        zzbijVar.getClass();
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbhr
    public final void zze(j0 j0Var, com.google.android.gms.dynamic.a aVar) {
        if (j0Var == null || aVar == null) {
            return;
        }
        Context context = (Context) b.k(aVar);
        com.google.android.gms.ads.admanager.b bVar = new com.google.android.gms.ads.admanager.b(context);
        c0.j(context, "Context cannot be null");
        try {
            if (j0Var.zzi() instanceof o2) {
                o2 o2Var = (o2) j0Var.zzi();
                bVar.setAdListener(o2Var != null ? o2Var.f20115a : null);
            }
        } catch (RemoteException e2) {
            e.d("", e2);
        }
        try {
            if (j0Var.zzj() instanceof zzazi) {
                zzazi zzaziVar = (zzazi) j0Var.zzj();
                bVar.setAppEventListener(zzaziVar != null ? zzaziVar.zzb() : null);
            }
        } catch (RemoteException e3) {
            e.d("", e3);
        }
        c.f20218a.post(new zzbii(this, bVar, j0Var));
    }
}
