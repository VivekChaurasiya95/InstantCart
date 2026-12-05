package com.google.android.gms.auth.account;

import android.accounts.Account;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.auth.zzb;
import com.google.android.gms.internal.auth.zzc;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends zzb {
    @Override // com.google.android.gms.internal.auth.zzb
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 != 1) {
            if (i2 != 2) {
                return false;
            }
            int i4 = zzc.zza;
            int i5 = parcel.readInt();
            zzc.zzb(parcel);
            zzc(i5 != 0);
        } else {
            Account account = (Account) zzc.zza(parcel, Account.CREATOR);
            zzc.zzb(parcel);
            zzb(account);
        }
        return true;
    }

    public abstract void zzb(Account account);

    public abstract void zzc(boolean z);
}
