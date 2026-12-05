package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbh extends zzm implements IInterface {
    public zzbh(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.aicore.aidl.ILLMService");
    }

    public final int zzd() throws RemoteException {
        Parcel parcelZzb = zzb(4, zza());
        int i2 = parcelZzb.readInt();
        parcelZzb.recycle();
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzas zze(zzcd zzcdVar, boolean z, zzbo zzboVar) throws RemoteException {
        zzas zzaqVar;
        Parcel parcelZza = zza();
        zzo.zzc(parcelZza, zzcdVar);
        parcelZza.writeInt(1);
        parcelZza.writeStrongBinder(zzboVar);
        Parcel parcelZzb = zzb(7, parcelZza);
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
    public final zzas zzf(zzbm zzbmVar) throws RemoteException {
        zzas zzaqVar;
        Parcel parcelZza = zza();
        int i2 = zzo.zza;
        parcelZza.writeStrongBinder(zzbmVar);
        Parcel parcelZzb = zzb(5, parcelZza);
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
    public final zzas zzg(zzcd zzcdVar, zzbg zzbgVar) throws RemoteException {
        zzas zzaqVar;
        Parcel parcelZza = zza();
        zzo.zzc(parcelZza, zzcdVar);
        parcelZza.writeStrongBinder(zzbgVar);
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
}
