package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.f;
import com.google.android.gms.ads.internal.util.client.zzr;
import in.swiggy.android.feature.fingerprint.e;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbfo {
    private final Context zza;

    public zzbfo(Context context) {
        this.zza = context;
    }

    public final void zza(zzbup zzbupVar) {
        try {
            ((zzbfp) e.y0(this.zza, "com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy", new f() { // from class: com.google.android.gms.internal.ads.zzbfn
                @Override // com.google.android.gms.ads.internal.util.client.f
                public final Object zza(Object obj) {
                    IBinder iBinder = (IBinder) obj;
                    if (iBinder == null) {
                        return null;
                    }
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
                    return iInterfaceQueryLocalInterface instanceof zzbfp ? (zzbfp) iInterfaceQueryLocalInterface : new zzbfp(iBinder);
                }
            })).zze(zzbupVar);
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.e("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e2.getMessage())));
        } catch (zzr e3) {
            com.google.android.gms.ads.internal.util.client.e.e("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e3.getMessage())));
        }
    }
}
