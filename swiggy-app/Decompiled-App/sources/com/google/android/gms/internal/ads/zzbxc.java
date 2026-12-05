package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.f;
import com.google.android.gms.ads.internal.util.client.zzr;
import com.google.android.gms.dynamic.b;
import in.swiggy.android.feature.fingerprint.e;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbxc {
    public static final zzbwq zza(Context context, String str, zzbpl zzbplVar) {
        try {
            IBinder iBinderZze = ((zzbwu) e.y0(context, "com.google.android.gms.ads.rewarded.ChimeraRewardedAdCreatorImpl", new f() { // from class: com.google.android.gms.internal.ads.zzbxb
                @Override // com.google.android.gms.ads.internal.util.client.f
                public final Object zza(Object obj) {
                    IBinder iBinder = (IBinder) obj;
                    if (iBinder == null) {
                        return null;
                    }
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCreator");
                    return iInterfaceQueryLocalInterface instanceof zzbwu ? (zzbwu) iInterfaceQueryLocalInterface : new zzbwu(iBinder);
                }
            })).zze(new b(context), str, zzbplVar, 251815200);
            if (iBinderZze == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderZze.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
            return iInterfaceQueryLocalInterface instanceof zzbwq ? (zzbwq) iInterfaceQueryLocalInterface : new zzbwo(iBinderZze);
        } catch (RemoteException e2) {
            e = e2;
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e);
            return null;
        } catch (zzr e3) {
            e = e3;
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e);
            return null;
        }
    }
}
