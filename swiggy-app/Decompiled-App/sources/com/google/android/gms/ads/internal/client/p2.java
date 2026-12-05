package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzayl;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbmq;

/* JADX INFO: loaded from: classes4.dex */
public final class p2 extends zzayl implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.ads.c f20117a;
    public final zzbmq b;

    public p2(com.google.android.gms.ads.c cVar, zzbmq zzbmqVar) {
        super("com.google.android.gms.ads.internal.client.IAdLoadCallback");
        this.f20117a = cVar;
        this.b = zzbmqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) {
        zzbmq zzbmqVar;
        com.google.android.gms.ads.c cVar = this.f20117a;
        if (i2 != 1) {
            if (i2 != 2) {
                return false;
            }
            zze zzeVar = (zze) zzaym.zza(parcel, zze.CREATOR);
            zzaym.zzc(parcel);
            if (cVar != null) {
                com.google.ads.mediation.c cVar2 = (com.google.ads.mediation.c) cVar;
                cVar2.b.onAdFailedToLoad(cVar2.f16603a, zzeVar.x1());
            }
        } else if (cVar != null && (zzbmqVar = this.b) != null) {
            cVar.a(zzbmqVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
