package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzayl;
import com.google.android.gms.internal.ads.zzaym;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends zzayl implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.ads.k f20139a;

    public w(com.google.android.gms.ads.k kVar) {
        super("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
        this.f20139a = kVar;
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) {
        com.google.android.gms.ads.k kVar = this.f20139a;
        if (i2 == 1) {
            zze zzeVar = (zze) zzaym.zza(parcel, zze.CREATOR);
            zzaym.zzc(parcel);
            if (kVar != null) {
                zzeVar.getClass();
            }
        } else if (i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4 && i2 != 5) {
                    return false;
                }
            } else if (kVar != null) {
                com.google.ads.mediation.d dVar = (com.google.ads.mediation.d) kVar;
                dVar.b.onAdClosed(dVar.f16604a);
            }
        } else if (kVar != null) {
            com.google.ads.mediation.d dVar2 = (com.google.ads.mediation.d) kVar;
            dVar2.b.onAdOpened(dVar2.f16604a);
        }
        parcel2.writeNoException();
        return true;
    }
}
