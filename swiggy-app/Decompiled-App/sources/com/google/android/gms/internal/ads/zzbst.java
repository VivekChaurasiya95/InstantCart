package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.nativead.c;
import com.google.android.gms.dynamic.b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbst extends c {
    private final zzbgg zza;
    private final Drawable zzb;
    private final Uri zzc;
    private final double zzd;
    private final int zze;
    private final int zzf;

    public zzbst(zzbgg zzbggVar) {
        Drawable drawable;
        double dZzb;
        int iZzd;
        this.zza = zzbggVar;
        Uri uriZze = null;
        try {
            com.google.android.gms.dynamic.a aVarZzf = zzbggVar.zzf();
            drawable = aVarZzf != null ? (Drawable) b.k(aVarZzf) : null;
        } catch (RemoteException e2) {
            e.d("", e2);
        }
        this.zzb = drawable;
        try {
            uriZze = this.zza.zze();
        } catch (RemoteException e3) {
            e.d("", e3);
        }
        this.zzc = uriZze;
        try {
            dZzb = this.zza.zzb();
        } catch (RemoteException e4) {
            e.d("", e4);
            dZzb = 1.0d;
        }
        this.zzd = dZzb;
        int iZzc = -1;
        try {
            iZzd = this.zza.zzd();
        } catch (RemoteException e5) {
            e.d("", e5);
            iZzd = -1;
        }
        this.zze = iZzd;
        try {
            iZzc = this.zza.zzc();
        } catch (RemoteException e6) {
            e.d("", e6);
        }
        this.zzf = iZzc;
    }

    @Override // com.google.android.gms.ads.nativead.c
    public final Drawable getDrawable() {
        return this.zzb;
    }

    public final double getScale() {
        return this.zzd;
    }

    public final Uri getUri() {
        return this.zzc;
    }

    public final int zza() {
        return this.zzf;
    }

    public final int zzb() {
        return this.zze;
    }
}
