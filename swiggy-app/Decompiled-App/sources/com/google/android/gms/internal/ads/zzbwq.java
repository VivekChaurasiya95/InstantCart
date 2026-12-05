package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.l1;
import com.google.android.gms.ads.internal.client.n1;
import com.google.android.gms.ads.internal.client.s1;
import com.google.android.gms.ads.internal.client.zzm;

/* JADX INFO: loaded from: classes4.dex */
public interface zzbwq extends IInterface {
    Bundle zzb() throws RemoteException;

    s1 zzc() throws RemoteException;

    zzbwn zzd() throws RemoteException;

    String zze() throws RemoteException;

    String zzf() throws RemoteException;

    void zzg(zzm zzmVar, zzbwx zzbwxVar) throws RemoteException;

    void zzh(zzm zzmVar, zzbwx zzbwxVar) throws RemoteException;

    void zzi(boolean z) throws RemoteException;

    void zzj(l1 l1Var) throws RemoteException;

    void zzk(n1 n1Var) throws RemoteException;

    void zzl(zzbwt zzbwtVar) throws RemoteException;

    void zzm(zzbxe zzbxeVar) throws RemoteException;

    void zzn(com.google.android.gms.dynamic.a aVar) throws RemoteException;

    void zzo(com.google.android.gms.dynamic.a aVar, boolean z) throws RemoteException;

    boolean zzp() throws RemoteException;

    void zzq(zzbwy zzbwyVar) throws RemoteException;
}
