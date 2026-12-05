package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.v1;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: loaded from: classes4.dex */
public interface zzbrk extends IInterface {
    v1 zze() throws RemoteException;

    zzbrz zzf() throws RemoteException;

    zzbrz zzg() throws RemoteException;

    void zzh(com.google.android.gms.dynamic.a aVar, String str, Bundle bundle, Bundle bundle2, zzr zzrVar, zzbrn zzbrnVar) throws RemoteException;

    void zzi(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbqv zzbqvVar, zzbpr zzbprVar) throws RemoteException;

    void zzj(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbqy zzbqyVar, zzbpr zzbprVar, zzr zzrVar) throws RemoteException;

    void zzk(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbqy zzbqyVar, zzbpr zzbprVar, zzr zzrVar) throws RemoteException;

    void zzl(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbrb zzbrbVar, zzbpr zzbprVar) throws RemoteException;

    void zzm(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbre zzbreVar, zzbpr zzbprVar) throws RemoteException;

    void zzn(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbre zzbreVar, zzbpr zzbprVar, zzbfv zzbfvVar) throws RemoteException;

    void zzo(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbrh zzbrhVar, zzbpr zzbprVar) throws RemoteException;

    void zzp(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbrh zzbrhVar, zzbpr zzbprVar) throws RemoteException;

    void zzq(String str) throws RemoteException;

    boolean zzr(com.google.android.gms.dynamic.a aVar) throws RemoteException;

    boolean zzs(com.google.android.gms.dynamic.a aVar) throws RemoteException;

    boolean zzt(com.google.android.gms.dynamic.a aVar) throws RemoteException;
}
