package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.common.zza;

/* JADX INFO: loaded from: classes4.dex */
public final class q0 extends zza implements r0 {
    @Override // com.google.android.gms.common.internal.r0
    public final com.google.android.gms.dynamic.a zzd() {
        return androidx.compose.ui.unit.a.d(zzB(1, zza()));
    }

    @Override // com.google.android.gms.common.internal.r0
    public final int zze() throws RemoteException {
        Parcel parcelZzB = zzB(2, zza());
        int i2 = parcelZzB.readInt();
        parcelZzB.recycle();
        return i2;
    }
}
