package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzayl;
import com.google.android.gms.internal.ads.zzaym;

/* JADX INFO: loaded from: classes4.dex */
public final class n2 extends zzayl implements n1 {
    public n2() {
        super("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
    }

    public static n1 d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
        return iInterfaceQueryLocalInterface instanceof n1 ? (n1) iInterfaceQueryLocalInterface : new m1(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) {
        if (i2 == 1) {
            zzaym.zzc(parcel);
            parcel2.writeNoException();
        } else {
            if (i2 != 2) {
                return false;
            }
            parcel2.writeNoException();
            int i4 = zzaym.zza;
            parcel2.writeInt(1);
        }
        return true;
    }
}
