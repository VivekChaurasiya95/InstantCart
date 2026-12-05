package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.dynamic.b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbft extends zzbgf {
    private final Drawable zza;
    private final Uri zzb;
    private final double zzc;
    private final int zzd;
    private final int zze;

    public zzbft(Drawable drawable, Uri uri, double d2, int i2, int i3) {
        this.zza = drawable;
        this.zzb = uri;
        this.zzc = d2;
        this.zzd = i2;
        this.zze = i3;
    }

    @Override // com.google.android.gms.internal.ads.zzbgg
    public final double zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzbgg
    public final int zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzbgg
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbgg
    public final Uri zze() throws RemoteException {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbgg
    public final com.google.android.gms.dynamic.a zzf() throws RemoteException {
        return new b(this.zza);
    }
}
