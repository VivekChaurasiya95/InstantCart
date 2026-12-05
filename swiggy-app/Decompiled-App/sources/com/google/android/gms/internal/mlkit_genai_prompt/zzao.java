package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzao extends zzn implements zzap {
    public zzao() {
        super("com.google.android.apps.aicore.aidl.IAiCoreServiceProviderCallback");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzn
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzak zzaiVar;
        if (i2 != 2) {
            if (i2 != 3) {
                return false;
            }
            int i4 = parcel.readInt();
            String string = parcel.readString();
            zzo.zzb(parcel);
            zzb(i4, string);
            return true;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            zzaiVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.apps.aicore.aidl.IAICoreService");
            zzaiVar = iInterfaceQueryLocalInterface instanceof zzak ? (zzak) iInterfaceQueryLocalInterface : new zzai(strongBinder);
        }
        zzo.zzb(parcel);
        zzc(zzaiVar);
        return true;
    }
}
