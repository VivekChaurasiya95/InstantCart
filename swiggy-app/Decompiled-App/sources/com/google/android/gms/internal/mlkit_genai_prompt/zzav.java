package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzav extends zzm implements IInterface {
    public zzav(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.aicore.aidl.ICortanaService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzas zzd(zzbm zzbmVar) throws RemoteException {
        zzas zzaqVar;
        Parcel parcelZza = zza();
        int i2 = zzo.zza;
        parcelZza.writeStrongBinder(zzbmVar);
        Parcel parcelZzb = zzb(3, parcelZza);
        IBinder strongBinder = parcelZzb.readStrongBinder();
        if (strongBinder == null) {
            zzaqVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.apps.aicore.aidl.ICancellationCallback");
            zzaqVar = iInterfaceQueryLocalInterface instanceof zzas ? (zzas) iInterfaceQueryLocalInterface : new zzaq(strongBinder);
        }
        parcelZzb.recycle();
        return zzaqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzas zze(zzae zzaeVar, zzau zzauVar) throws RemoteException {
        zzas zzaqVar;
        Parcel parcelZza = zza();
        zzo.zzc(parcelZza, zzaeVar);
        parcelZza.writeStrongBinder(zzauVar);
        Parcel parcelZzb = zzb(2, parcelZza);
        IBinder strongBinder = parcelZzb.readStrongBinder();
        if (strongBinder == null) {
            zzaqVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.apps.aicore.aidl.ICancellationCallback");
            zzaqVar = iInterfaceQueryLocalInterface instanceof zzas ? (zzas) iInterfaceQueryLocalInterface : new zzaq(strongBinder);
        }
        parcelZzb.recycle();
        return zzaqVar;
    }
}
