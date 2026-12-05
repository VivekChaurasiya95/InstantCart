package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.v1;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.dynamic.b;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import java.util.ArrayList;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbpn extends zzayl implements zzbpo {
    public zzbpn() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzbpr zzbppVar;
        zzbpr zzbppVar2;
        zzbpr zzbppVar3;
        zzbpr zzbppVar4;
        zzbpr zzbppVar5;
        zzbpr zzbppVar6;
        zzbpr zzbppVar7;
        zzbpr zzbppVar8;
        zzbpr zzbppVar9 = null;
        switch (i2) {
            case 1:
                com.google.android.gms.dynamic.a aVarD = b.d(parcel.readStrongBinder());
                zzr zzrVar = (zzr) zzaym.zza(parcel, zzr.CREATOR);
                zzm zzmVar = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                String string = parcel.readString();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzbppVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbppVar = iInterfaceQueryLocalInterface instanceof zzbpr ? (zzbpr) iInterfaceQueryLocalInterface : new zzbpp(strongBinder);
                }
                zzaym.zzc(parcel);
                zzu(aVarD, zzrVar, zzmVar, string, zzbppVar);
                parcel2.writeNoException();
                return true;
            case 2:
                com.google.android.gms.dynamic.a aVarZzn = zzn();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, aVarZzn);
                return true;
            case 3:
                com.google.android.gms.dynamic.a aVarD2 = b.d(parcel.readStrongBinder());
                zzm zzmVar2 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                String string2 = parcel.readString();
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 == null) {
                    zzbppVar2 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbppVar2 = iInterfaceQueryLocalInterface2 instanceof zzbpr ? (zzbpr) iInterfaceQueryLocalInterface2 : new zzbpp(strongBinder2);
                }
                zzaym.zzc(parcel);
                zzx(aVarD2, zzmVar2, string2, zzbppVar2);
                parcel2.writeNoException();
                return true;
            case 4:
                zzI();
                parcel2.writeNoException();
                return true;
            case 5:
                zzo();
                parcel2.writeNoException();
                return true;
            case 6:
                com.google.android.gms.dynamic.a aVarD3 = b.d(parcel.readStrongBinder());
                zzr zzrVar2 = (zzr) zzaym.zza(parcel, zzr.CREATOR);
                zzm zzmVar3 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 == null) {
                    zzbppVar3 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbppVar3 = iInterfaceQueryLocalInterface3 instanceof zzbpr ? (zzbpr) iInterfaceQueryLocalInterface3 : new zzbpp(strongBinder3);
                }
                zzaym.zzc(parcel);
                zzv(aVarD3, zzrVar2, zzmVar3, string3, string4, zzbppVar3);
                parcel2.writeNoException();
                return true;
            case 7:
                com.google.android.gms.dynamic.a aVarD4 = b.d(parcel.readStrongBinder());
                zzm zzmVar4 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 == null) {
                    zzbppVar4 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbppVar4 = iInterfaceQueryLocalInterface4 instanceof zzbpr ? (zzbpr) iInterfaceQueryLocalInterface4 : new zzbpp(strongBinder4);
                }
                zzaym.zzc(parcel);
                zzy(aVarD4, zzmVar4, string5, string6, zzbppVar4);
                parcel2.writeNoException();
                return true;
            case 8:
                zzE();
                parcel2.writeNoException();
                return true;
            case 9:
                zzF();
                parcel2.writeNoException();
                return true;
            case 10:
                com.google.android.gms.dynamic.a aVarD5 = b.d(parcel.readStrongBinder());
                zzm zzmVar5 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                String string7 = parcel.readString();
                zzbwi zzbwiVarZzb = zzbwh.zzb(parcel.readStrongBinder());
                String string8 = parcel.readString();
                zzaym.zzc(parcel);
                zzp(aVarD5, zzmVar5, string7, zzbwiVarZzb, string8);
                parcel2.writeNoException();
                return true;
            case 11:
                zzm zzmVar6 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                String string9 = parcel.readString();
                zzaym.zzc(parcel);
                zzs(zzmVar6, string9);
                parcel2.writeNoException();
                return true;
            case 12:
                zzL();
                parcel2.writeNoException();
                return true;
            case 13:
                boolean zZzN = zzN();
                parcel2.writeNoException();
                int i4 = zzaym.zza;
                parcel2.writeInt(zZzN ? 1 : 0);
                return true;
            case 14:
                com.google.android.gms.dynamic.a aVarD6 = b.d(parcel.readStrongBinder());
                zzm zzmVar7 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 == null) {
                    zzbppVar5 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbppVar5 = iInterfaceQueryLocalInterface5 instanceof zzbpr ? (zzbpr) iInterfaceQueryLocalInterface5 : new zzbpp(strongBinder5);
                }
                zzbfv zzbfvVar = (zzbfv) zzaym.zza(parcel, zzbfv.CREATOR);
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                zzaym.zzc(parcel);
                zzz(aVarD6, zzmVar7, string10, string11, zzbppVar5, zzbfvVar, arrayListCreateStringArrayList);
                parcel2.writeNoException();
                return true;
            case 15:
                parcel2.writeNoException();
                zzaym.zzf(parcel2, null);
                return true;
            case 16:
                parcel2.writeNoException();
                zzaym.zzf(parcel2, null);
                return true;
            case 17:
                Bundle bundleZze = zze();
                parcel2.writeNoException();
                zzaym.zze(parcel2, bundleZze);
                return true;
            case 18:
                Bundle bundleZzf = zzf();
                parcel2.writeNoException();
                zzaym.zze(parcel2, bundleZzf);
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Bundle bundleZzg = zzg();
                parcel2.writeNoException();
                zzaym.zze(parcel2, bundleZzg);
                return true;
            case 20:
                zzm zzmVar8 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                zzaym.zzc(parcel);
                zzB(zzmVar8, string12, string13);
                parcel2.writeNoException();
                return true;
            case 21:
                com.google.android.gms.dynamic.a aVarD7 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzD(aVarD7);
                parcel2.writeNoException();
                return true;
            case 22:
                parcel2.writeNoException();
                int i5 = zzaym.zza;
                parcel2.writeInt(0);
                return true;
            case 23:
                com.google.android.gms.dynamic.a aVarD8 = b.d(parcel.readStrongBinder());
                zzbwi zzbwiVarZzb2 = zzbwh.zzb(parcel.readStrongBinder());
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                zzaym.zzc(parcel);
                zzr(aVarD8, zzbwiVarZzb2, arrayListCreateStringArrayList2);
                parcel2.writeNoException();
                return true;
            case 24:
                zzbha zzbhaVarZzi = zzi();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, zzbhaVarZzi);
                return true;
            case 25:
                boolean zZzg = zzaym.zzg(parcel);
                zzaym.zzc(parcel);
                zzG(zZzg);
                parcel2.writeNoException();
                return true;
            case 26:
                v1 v1VarZzh = zzh();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, v1VarZzh);
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                zzbqa zzbqaVarZzk = zzk();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, zzbqaVarZzk);
                return true;
            case 28:
                com.google.android.gms.dynamic.a aVarD9 = b.d(parcel.readStrongBinder());
                zzm zzmVar9 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                String string14 = parcel.readString();
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 == null) {
                    zzbppVar6 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbppVar6 = iInterfaceQueryLocalInterface6 instanceof zzbpr ? (zzbpr) iInterfaceQueryLocalInterface6 : new zzbpp(strongBinder6);
                }
                zzaym.zzc(parcel);
                zzA(aVarD9, zzmVar9, string14, zzbppVar6);
                parcel2.writeNoException();
                return true;
            case 29:
            default:
                return false;
            case 30:
                com.google.android.gms.dynamic.a aVarD10 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzK(aVarD10);
                parcel2.writeNoException();
                return true;
            case 31:
                com.google.android.gms.dynamic.a aVarD11 = b.d(parcel.readStrongBinder());
                zzbly zzblyVarZzb = zzblx.zzb(parcel.readStrongBinder());
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(zzbme.CREATOR);
                zzaym.zzc(parcel);
                zzq(aVarD11, zzblyVarZzb, arrayListCreateTypedArrayList);
                parcel2.writeNoException();
                return true;
            case 32:
                com.google.android.gms.dynamic.a aVarD12 = b.d(parcel.readStrongBinder());
                zzm zzmVar10 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                String string15 = parcel.readString();
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 == null) {
                    zzbppVar7 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbppVar7 = iInterfaceQueryLocalInterface7 instanceof zzbpr ? (zzbpr) iInterfaceQueryLocalInterface7 : new zzbpp(strongBinder7);
                }
                zzaym.zzc(parcel);
                zzC(aVarD12, zzmVar10, string15, zzbppVar7);
                parcel2.writeNoException();
                return true;
            case 33:
                zzbrz zzbrzVarZzl = zzl();
                parcel2.writeNoException();
                zzaym.zze(parcel2, zzbrzVarZzl);
                return true;
            case 34:
                zzbrz zzbrzVarZzm = zzm();
                parcel2.writeNoException();
                zzaym.zze(parcel2, zzbrzVarZzm);
                return true;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                com.google.android.gms.dynamic.a aVarD13 = b.d(parcel.readStrongBinder());
                zzr zzrVar3 = (zzr) zzaym.zza(parcel, zzr.CREATOR);
                zzm zzmVar11 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                String string16 = parcel.readString();
                String string17 = parcel.readString();
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 == null) {
                    zzbppVar8 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbppVar8 = iInterfaceQueryLocalInterface8 instanceof zzbpr ? (zzbpr) iInterfaceQueryLocalInterface8 : new zzbpp(strongBinder8);
                }
                zzaym.zzc(parcel);
                zzw(aVarD13, zzrVar3, zzmVar11, string16, string17, zzbppVar8);
                parcel2.writeNoException();
                return true;
            case 36:
                zzbpu zzbpuVarZzj = zzj();
                parcel2.writeNoException();
                zzaym.zzf(parcel2, zzbpuVarZzj);
                return true;
            case 37:
                com.google.android.gms.dynamic.a aVarD14 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzJ(aVarD14);
                parcel2.writeNoException();
                return true;
            case 38:
                com.google.android.gms.dynamic.a aVarD15 = b.d(parcel.readStrongBinder());
                zzm zzmVar12 = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                String string18 = parcel.readString();
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbppVar9 = iInterfaceQueryLocalInterface9 instanceof zzbpr ? (zzbpr) iInterfaceQueryLocalInterface9 : new zzbpp(strongBinder9);
                }
                zzaym.zzc(parcel);
                zzt(aVarD15, zzmVar12, string18, zzbppVar9);
                parcel2.writeNoException();
                return true;
            case 39:
                com.google.android.gms.dynamic.a aVarD16 = b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                zzH(aVarD16);
                parcel2.writeNoException();
                return true;
        }
    }
}
