package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends zza {
    public i(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final com.google.android.gms.dynamic.a d(com.google.android.gms.dynamic.b bVar, String str, int i2) {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, bVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i2);
        return androidx.compose.ui.unit.a.d(zzB(2, parcelZza));
    }

    public final int k(com.google.android.gms.dynamic.b bVar, String str, boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, bVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(z ? 1 : 0);
        Parcel parcelZzB = zzB(3, parcelZza);
        int i2 = parcelZzB.readInt();
        parcelZzB.recycle();
        return i2;
    }

    public final com.google.android.gms.dynamic.a q(com.google.android.gms.dynamic.b bVar, String str, int i2) {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, bVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i2);
        return androidx.compose.ui.unit.a.d(zzB(4, parcelZza));
    }

    public final int r(com.google.android.gms.dynamic.b bVar, String str, boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, bVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(z ? 1 : 0);
        Parcel parcelZzB = zzB(5, parcelZza);
        int i2 = parcelZzB.readInt();
        parcelZzB.recycle();
        return i2;
    }

    public final com.google.android.gms.dynamic.a u(com.google.android.gms.dynamic.b bVar, String str, boolean z, long j2) {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, bVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(z ? 1 : 0);
        parcelZza.writeLong(j2);
        return androidx.compose.ui.unit.a.d(zzB(7, parcelZza));
    }

    public final com.google.android.gms.dynamic.a v(com.google.android.gms.dynamic.b bVar, String str, int i2, com.google.android.gms.dynamic.b bVar2) {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, bVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i2);
        zzc.zze(parcelZza, bVar2);
        return androidx.compose.ui.unit.a.d(zzB(8, parcelZza));
    }

    public final int zzi() throws RemoteException {
        Parcel parcelZzB = zzB(6, zza());
        int i2 = parcelZzB.readInt();
        parcelZzB.recycle();
        return i2;
    }
}
