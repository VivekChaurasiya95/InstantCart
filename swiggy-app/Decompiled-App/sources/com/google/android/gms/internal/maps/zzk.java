package com.google.android.gms.internal.maps;

import android.graphics.Bitmap;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.a;
import com.google.android.gms.maps.model.PinConfig;

/* JADX INFO: loaded from: classes4.dex */
public interface zzk extends IInterface {
    a zzd() throws RemoteException;

    a zze(float f2) throws RemoteException;

    a zzf(String str) throws RemoteException;

    a zzg(Bitmap bitmap) throws RemoteException;

    a zzh(String str) throws RemoteException;

    a zzi(String str) throws RemoteException;

    a zzj(PinConfig pinConfig) throws RemoteException;

    a zzk(int i2) throws RemoteException;
}
