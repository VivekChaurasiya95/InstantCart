package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException;
import com.google.android.gms.dynamic.b;
import com.google.android.gms.dynamic.c;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbti extends c {
    public zzbti() {
        super("com.google.android.gms.ads.AdOverlayCreatorImpl");
    }

    @Override // com.google.android.gms.dynamic.c
    public final /* synthetic */ Object getRemoteCreator(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
        return iInterfaceQueryLocalInterface instanceof zzbto ? (zzbto) iInterfaceQueryLocalInterface : new zzbtm(iBinder);
    }

    public final zzbtl zza(Activity activity) {
        try {
            IBinder iBinderZze = ((zzbto) getRemoteCreatorInstance(activity)).zze(new b(activity));
            if (iBinderZze == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderZze.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
            return iInterfaceQueryLocalInterface instanceof zzbtl ? (zzbtl) iInterfaceQueryLocalInterface : new zzbtj(iBinderZze);
        } catch (RemoteException e2) {
            e.f("Could not create remote AdOverlay.", e2);
            return null;
        } catch (RemoteCreator$RemoteCreatorException e3) {
            e.f("Could not create remote AdOverlay.", e3);
            return null;
        }
    }
}
