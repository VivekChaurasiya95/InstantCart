package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.ads.h5.b;
import com.google.android.gms.ads.internal.client.f;
import com.google.android.gms.ads.internal.client.r;
import com.google.android.gms.ads.internal.client.u;
import com.google.android.gms.ads.internal.client.v;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes4.dex */
public final class zzblc {
    private final Context zza;
    private final b zzb;
    private zzbky zzc;

    public zzblc(Context context, b bVar) {
        c0.i(context);
        c0.i(bVar);
        this.zza = context;
        this.zzb = bVar;
        zzbcv.zza(context);
    }

    public static final boolean zzc(String str) {
        zzbcm zzbcmVar = zzbcv.zzkj;
        v vVar = v.f20136d;
        if (((Boolean) vVar.f20138c.zzb(zzbcmVar)).booleanValue()) {
            c0.i(str);
            if (str.length() > ((Integer) vVar.f20138c.zzb(zzbcv.zzkl)).intValue()) {
                e.b("H5 GMSG exceeds max length");
                return false;
            }
            Uri uri = Uri.parse(str);
            if ("gmsg".equals(uri.getScheme()) && "mobileads.google.com".equals(uri.getHost()) && "/h5ads".equals(uri.getPath())) {
                return true;
            }
        }
        return false;
    }

    private final void zzd() {
        if (this.zzc != null) {
            return;
        }
        Context context = this.zza;
        r rVar = u.f20132e.b;
        zzbph zzbphVar = new zzbph();
        b bVar = this.zzb;
        rVar.getClass();
        this.zzc = (zzbky) new f(context, zzbphVar, bVar).d(context, false);
    }

    public final void zza() {
        if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzkj)).booleanValue()) {
            zzd();
            zzbky zzbkyVar = this.zzc;
            if (zzbkyVar != null) {
                try {
                    zzbkyVar.zze();
                } catch (RemoteException e2) {
                    e.g("#007 Could not call remote method.", e2);
                }
            }
        }
    }

    public final boolean zzb(String str) {
        if (!zzc(str)) {
            return false;
        }
        zzd();
        zzbky zzbkyVar = this.zzc;
        if (zzbkyVar == null) {
            return false;
        }
        try {
            zzbkyVar.zzf(str);
            return true;
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
            return true;
        }
    }
}
