package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.rewarded.b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbxa implements b {
    private final zzbwn zza;

    public zzbxa(zzbwn zzbwnVar) {
        this.zza = zzbwnVar;
    }

    @Override // com.google.android.gms.ads.rewarded.b
    public final int getAmount() {
        zzbwn zzbwnVar = this.zza;
        if (zzbwnVar != null) {
            try {
                return zzbwnVar.zze();
            } catch (RemoteException e2) {
                e.f("Could not forward getAmount to RewardItem", e2);
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.ads.rewarded.b
    public final String getType() {
        zzbwn zzbwnVar = this.zza;
        if (zzbwnVar != null) {
            try {
                return zzbwnVar.zzf();
            } catch (RemoteException e2) {
                e.f("Could not forward getType to RewardItem", e2);
            }
        }
        return null;
    }
}
