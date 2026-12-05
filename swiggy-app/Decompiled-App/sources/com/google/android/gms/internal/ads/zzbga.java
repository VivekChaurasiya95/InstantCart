package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.b;
import com.google.android.gms.ads.internal.util.client.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbga {
    private final zzbfz zza;
    private final List zzb = new ArrayList();
    private String zzc;

    public zzbga(zzbfz zzbfzVar) {
        zzbgg zzbgeVar;
        this.zza = zzbfzVar;
        try {
            this.zzc = zzbfzVar.zzg();
        } catch (RemoteException e2) {
            e.d("", e2);
            this.zzc = "";
        }
        try {
            for (Object obj : zzbfzVar.zzh()) {
                if (obj instanceof IBinder) {
                    IBinder iBinder = (IBinder) obj;
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                    zzbgeVar = iInterfaceQueryLocalInterface instanceof zzbgg ? (zzbgg) iInterfaceQueryLocalInterface : new zzbge(iBinder);
                } else {
                    zzbgeVar = null;
                }
                if (zzbgeVar != null) {
                    this.zzb.add(new zzbgh(zzbgeVar));
                }
            }
        } catch (RemoteException e3) {
            e.d("", e3);
        }
    }

    public final List<b> getImages() {
        return this.zzb;
    }

    public final CharSequence getText() {
        return this.zzc;
    }
}
