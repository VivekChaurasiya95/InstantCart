package com.google.android.gms.internal.ads;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.v1;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface zzbha extends IInterface {
    v1 zze() throws RemoteException;

    zzbgd zzf() throws RemoteException;

    zzbgg zzg(String str) throws RemoteException;

    com.google.android.gms.dynamic.a zzh() throws RemoteException;

    String zzi() throws RemoteException;

    String zzj(String str) throws RemoteException;

    List zzk() throws RemoteException;

    void zzl() throws RemoteException;

    void zzm() throws RemoteException;

    void zzn(String str) throws RemoteException;

    void zzo() throws RemoteException;

    void zzp(com.google.android.gms.dynamic.a aVar) throws RemoteException;

    boolean zzq() throws RemoteException;

    boolean zzr(com.google.android.gms.dynamic.a aVar) throws RemoteException;

    boolean zzs(com.google.android.gms.dynamic.a aVar) throws RemoteException;

    boolean zzt() throws RemoteException;
}
