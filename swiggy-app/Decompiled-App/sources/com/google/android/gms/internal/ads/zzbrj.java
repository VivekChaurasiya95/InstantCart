package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.v1;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.dynamic.b;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbrj extends zzayl implements zzbrk {
    public zzbrj() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    public static zzbrk zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
        return iInterfaceQueryLocalInterface instanceof zzbrk ? (zzbrk) iInterfaceQueryLocalInterface : new zzbri(iBinder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.google.android.gms.internal.ads.zzbrj, com.google.android.gms.internal.ads.zzbrk] */
    /* JADX WARN: Type inference failed for: r5v11, types: [com.google.android.gms.internal.ads.zzbrh] */
    /* JADX WARN: Type inference failed for: r5v15, types: [com.google.android.gms.internal.ads.zzbre] */
    /* JADX WARN: Type inference failed for: r5v19, types: [com.google.android.gms.internal.ads.zzbrh] */
    /* JADX WARN: Type inference failed for: r5v21, types: [com.google.android.gms.internal.ads.zzbqy] */
    /* JADX WARN: Type inference failed for: r5v24, types: [com.google.android.gms.internal.ads.zzbre] */
    /* JADX WARN: Type inference failed for: r5v28, types: [com.google.android.gms.internal.ads.zzbqv] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.android.gms.internal.ads.zzbqy] */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.google.android.gms.internal.ads.zzbrb] */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.google.android.gms.internal.ads.zzbrn] */
    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        IInterface zzbqtVar = null;
        if (i2 == 1) {
            com.google.android.gms.dynamic.a aVarD = b.d(parcel.readStrongBinder());
            String string = parcel.readString();
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) zzaym.zza(parcel, creator);
            Bundle bundle2 = (Bundle) zzaym.zza(parcel, creator);
            zzr zzrVar = (zzr) zzaym.zza(parcel, zzr.CREATOR);
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
                zzbqtVar = iInterfaceQueryLocalInterface instanceof zzbrn ? (zzbrn) iInterfaceQueryLocalInterface : new zzbrl(strongBinder);
            }
            zzaym.zzc(parcel);
            zzh(aVarD, string, bundle, bundle2, zzrVar, zzbqtVar);
            parcel2.writeNoException();
        } else if (i2 == 2) {
            zzbrz zzbrzVarZzf = zzf();
            parcel2.writeNoException();
            zzaym.zze(parcel2, zzbrzVarZzf);
        } else if (i2 == 3) {
            zzbrz zzbrzVarZzg = zzg();
            parcel2.writeNoException();
            zzaym.zze(parcel2, zzbrzVarZzg);
        } else if (i2 == 5) {
            v1 v1VarZze = zze();
            parcel2.writeNoException();
            zzaym.zzf(parcel2, v1VarZze);
        } else if (i2 == 10) {
            b.d(parcel.readStrongBinder());
            zzaym.zzc(parcel);
            parcel2.writeNoException();
        } else if (i2 != 11) {
            switch (i2) {
                case 13:
                    String string2 = parcel.readString();
                    String string3 = parcel.readString();
                    zzm zzmVar = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                    com.google.android.gms.dynamic.a aVarD2 = b.d(parcel.readStrongBinder());
                    IBinder strongBinder2 = parcel.readStrongBinder();
                    if (strongBinder2 != null) {
                        IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                        zzbqtVar = iInterfaceQueryLocalInterface2 instanceof zzbqy ? (zzbqy) iInterfaceQueryLocalInterface2 : new zzbqw(strongBinder2);
                    }
                    ?? r5 = zzbqtVar;
                    zzbpr zzbprVarZzb = zzbpq.zzb(parcel.readStrongBinder());
                    zzr zzrVar2 = (zzr) zzaym.zza(parcel, zzr.CREATOR);
                    zzaym.zzc(parcel);
                    zzj(string2, string3, zzmVar, aVarD2, r5, zzbprVarZzb, zzrVar2);
                    parcel2.writeNoException();
                    break;
                case 14:
                    String string4 = parcel.readString();
                    String string5 = parcel.readString();
                    zzm zzmVar2 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                    com.google.android.gms.dynamic.a aVarD3 = b.d(parcel.readStrongBinder());
                    IBinder strongBinder3 = parcel.readStrongBinder();
                    if (strongBinder3 != null) {
                        IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
                        zzbqtVar = iInterfaceQueryLocalInterface3 instanceof zzbrb ? (zzbrb) iInterfaceQueryLocalInterface3 : new zzbqz(strongBinder3);
                    }
                    zzbpr zzbprVarZzb2 = zzbpq.zzb(parcel.readStrongBinder());
                    zzaym.zzc(parcel);
                    zzl(string4, string5, zzmVar2, aVarD3, zzbqtVar, zzbprVarZzb2);
                    parcel2.writeNoException();
                    break;
                case 15:
                    com.google.android.gms.dynamic.a aVarD4 = b.d(parcel.readStrongBinder());
                    zzaym.zzc(parcel);
                    boolean zZzs = zzs(aVarD4);
                    parcel2.writeNoException();
                    parcel2.writeInt(zZzs ? 1 : 0);
                    break;
                case 16:
                    String string6 = parcel.readString();
                    String string7 = parcel.readString();
                    zzm zzmVar3 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                    com.google.android.gms.dynamic.a aVarD5 = b.d(parcel.readStrongBinder());
                    IBinder strongBinder4 = parcel.readStrongBinder();
                    if (strongBinder4 != null) {
                        IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                        zzbqtVar = iInterfaceQueryLocalInterface4 instanceof zzbrh ? (zzbrh) iInterfaceQueryLocalInterface4 : new zzbrf(strongBinder4);
                    }
                    zzbpr zzbprVarZzb3 = zzbpq.zzb(parcel.readStrongBinder());
                    zzaym.zzc(parcel);
                    zzp(string6, string7, zzmVar3, aVarD5, zzbqtVar, zzbprVarZzb3);
                    parcel2.writeNoException();
                    break;
                case 17:
                    com.google.android.gms.dynamic.a aVarD6 = b.d(parcel.readStrongBinder());
                    zzaym.zzc(parcel);
                    boolean zZzt = zzt(aVarD6);
                    parcel2.writeNoException();
                    parcel2.writeInt(zZzt ? 1 : 0);
                    break;
                case 18:
                    String string8 = parcel.readString();
                    String string9 = parcel.readString();
                    zzm zzmVar4 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                    com.google.android.gms.dynamic.a aVarD7 = b.d(parcel.readStrongBinder());
                    IBinder strongBinder5 = parcel.readStrongBinder();
                    if (strongBinder5 != null) {
                        IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                        zzbqtVar = iInterfaceQueryLocalInterface5 instanceof zzbre ? (zzbre) iInterfaceQueryLocalInterface5 : new zzbrc(strongBinder5);
                    }
                    zzbpr zzbprVarZzb4 = zzbpq.zzb(parcel.readStrongBinder());
                    zzaym.zzc(parcel);
                    zzm(string8, string9, zzmVar4, aVarD7, zzbqtVar, zzbprVarZzb4);
                    parcel2.writeNoException();
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    String string10 = parcel.readString();
                    zzaym.zzc(parcel);
                    zzq(string10);
                    parcel2.writeNoException();
                    break;
                case 20:
                    String string11 = parcel.readString();
                    String string12 = parcel.readString();
                    zzm zzmVar5 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                    com.google.android.gms.dynamic.a aVarD8 = b.d(parcel.readStrongBinder());
                    IBinder strongBinder6 = parcel.readStrongBinder();
                    if (strongBinder6 != null) {
                        IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                        zzbqtVar = iInterfaceQueryLocalInterface6 instanceof zzbrh ? (zzbrh) iInterfaceQueryLocalInterface6 : new zzbrf(strongBinder6);
                    }
                    zzbpr zzbprVarZzb5 = zzbpq.zzb(parcel.readStrongBinder());
                    zzaym.zzc(parcel);
                    zzo(string11, string12, zzmVar5, aVarD8, zzbqtVar, zzbprVarZzb5);
                    parcel2.writeNoException();
                    break;
                case 21:
                    String string13 = parcel.readString();
                    String string14 = parcel.readString();
                    zzm zzmVar6 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                    com.google.android.gms.dynamic.a aVarD9 = b.d(parcel.readStrongBinder());
                    IBinder strongBinder7 = parcel.readStrongBinder();
                    if (strongBinder7 != null) {
                        IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                        zzbqtVar = iInterfaceQueryLocalInterface7 instanceof zzbqy ? (zzbqy) iInterfaceQueryLocalInterface7 : new zzbqw(strongBinder7);
                    }
                    ?? r6 = zzbqtVar;
                    zzbpr zzbprVarZzb6 = zzbpq.zzb(parcel.readStrongBinder());
                    zzr zzrVar3 = (zzr) zzaym.zza(parcel, zzr.CREATOR);
                    zzaym.zzc(parcel);
                    zzk(string13, string14, zzmVar6, aVarD9, r6, zzbprVarZzb6, zzrVar3);
                    parcel2.writeNoException();
                    break;
                case 22:
                    String string15 = parcel.readString();
                    String string16 = parcel.readString();
                    zzm zzmVar7 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                    com.google.android.gms.dynamic.a aVarD10 = b.d(parcel.readStrongBinder());
                    IBinder strongBinder8 = parcel.readStrongBinder();
                    if (strongBinder8 != null) {
                        IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                        zzbqtVar = iInterfaceQueryLocalInterface8 instanceof zzbre ? (zzbre) iInterfaceQueryLocalInterface8 : new zzbrc(strongBinder8);
                    }
                    zzbpr zzbprVarZzb7 = zzbpq.zzb(parcel.readStrongBinder());
                    zzbfv zzbfvVar = (zzbfv) zzaym.zza(parcel, zzbfv.CREATOR);
                    zzaym.zzc(parcel);
                    zzn(string15, string16, zzmVar7, aVarD10, zzbqtVar, zzbprVarZzb7, zzbfvVar);
                    parcel2.writeNoException();
                    break;
                case 23:
                    String string17 = parcel.readString();
                    String string18 = parcel.readString();
                    zzm zzmVar8 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                    com.google.android.gms.dynamic.a aVarD11 = b.d(parcel.readStrongBinder());
                    IBinder strongBinder9 = parcel.readStrongBinder();
                    if (strongBinder9 != null) {
                        IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback");
                        zzbqtVar = iInterfaceQueryLocalInterface9 instanceof zzbqv ? (zzbqv) iInterfaceQueryLocalInterface9 : new zzbqt(strongBinder9);
                    }
                    zzbpr zzbprVarZzb8 = zzbpq.zzb(parcel.readStrongBinder());
                    zzaym.zzc(parcel);
                    zzi(string17, string18, zzmVar8, aVarD11, zzbqtVar, zzbprVarZzb8);
                    parcel2.writeNoException();
                    break;
                case 24:
                    com.google.android.gms.dynamic.a aVarD12 = b.d(parcel.readStrongBinder());
                    zzaym.zzc(parcel);
                    boolean zZzr = zzr(aVarD12);
                    parcel2.writeNoException();
                    parcel2.writeInt(zZzr ? 1 : 0);
                    break;
                default:
                    return false;
            }
        } else {
            parcel.createStringArray();
            zzaym.zzc(parcel);
            parcel2.writeNoException();
        }
        return true;
    }
}
