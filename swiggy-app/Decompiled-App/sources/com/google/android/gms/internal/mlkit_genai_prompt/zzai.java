package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzai extends zzm implements zzak {
    public zzai(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.aicore.aidl.IAICoreService");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzak
    public final int zzd() throws RemoteException {
        Parcel parcelZzb = zzb(11, zza());
        int i2 = parcelZzb.readInt();
        parcelZzb.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzak
    public final int zze(zzp zzpVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzo.zzc(parcelZza, zzpVar);
        Parcel parcelZzb = zzb(39, parcelZza);
        int i2 = parcelZzb.readInt();
        parcelZzb.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzak
    public final int zzf(zzp zzpVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzo.zzc(parcelZza, zzpVar);
        Parcel parcelZzb = zzb(3, parcelZza);
        int i2 = parcelZzb.readInt();
        parcelZzb.recycle();
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzak
    public final int zzg(zzp zzpVar, zzbd zzbdVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzo.zzc(parcelZza, zzpVar);
        parcelZza.writeStrongBinder(zzbdVar);
        Parcel parcelZzb = zzb(7, parcelZza);
        int i2 = parcelZzb.readInt();
        parcelZzb.recycle();
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzak
    public final int zzh(zzp zzpVar, zzbc zzbcVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzo.zzc(parcelZza, zzpVar);
        parcelZza.writeStrongBinder(zzbcVar);
        Parcel parcelZzb = zzb(12, parcelZza);
        int i2 = parcelZzb.readInt();
        parcelZzb.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzak
    public final zzp zzi(int i2, int i3) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i2);
        parcelZza.writeInt(-1);
        Parcel parcelZzb = zzb(32, parcelZza);
        zzp zzpVar = (zzp) zzo.zza(parcelZzb, zzp.CREATOR);
        parcelZzb.recycle();
        return zzpVar;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzak
    public final zzav zzj(zzp zzpVar) throws RemoteException {
        zzav zzavVar;
        Parcel parcelZza = zza();
        zzo.zzc(parcelZza, zzpVar);
        Parcel parcelZzb = zzb(35, parcelZza);
        IBinder strongBinder = parcelZzb.readStrongBinder();
        if (strongBinder == null) {
            zzavVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.apps.aicore.aidl.ICortanaService");
            zzavVar = iInterfaceQueryLocalInterface instanceof zzav ? (zzav) iInterfaceQueryLocalInterface : new zzav(strongBinder);
        }
        parcelZzb.recycle();
        return zzavVar;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzak
    public final zzbh zzk(zzp zzpVar) throws RemoteException {
        zzbh zzbhVar;
        Parcel parcelZza = zza();
        zzo.zzc(parcelZza, zzpVar);
        Parcel parcelZzb = zzb(5, parcelZza);
        IBinder strongBinder = parcelZzb.readStrongBinder();
        if (strongBinder == null) {
            zzbhVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.apps.aicore.aidl.ILLMService");
            zzbhVar = iInterfaceQueryLocalInterface instanceof zzbh ? (zzbh) iInterfaceQueryLocalInterface : new zzbh(strongBinder);
        }
        parcelZzb.recycle();
        return zzbhVar;
    }
}
