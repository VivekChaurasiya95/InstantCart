package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.appsflyer.attribution.RequestError;
import com.google.android.gms.internal.ads.zzayl;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzazi;
import com.google.android.gms.internal.ads.zzbai;
import com.google.android.gms.internal.ads.zzbap;
import com.google.android.gms.internal.ads.zzbdp;
import com.google.android.gms.internal.ads.zzbtt;
import com.google.android.gms.internal.ads.zzbtw;
import com.google.android.gms.internal.ads.zzbwc;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class i2 extends zzayl implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a0 f20101a;

    public i2() {
        super("com.google.android.gms.ads.internal.client.IAdManager");
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void A0(boolean z) {
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void e0(zzfw zzfwVar) {
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void j(o2 o2Var) {
        this.f20101a = o2Var;
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void l(zzr zzrVar) {
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void n0(boolean z) {
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final boolean t(zzm zzmVar) {
        com.google.android.gms.ads.internal.util.client.e.c("This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date.");
        com.google.android.gms.ads.internal.util.client.c.f20218a.post(new androidx.appcompat.app.y(this, 18));
        return false;
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void zzB() {
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) {
        a0 zVar = null;
        switch (i2) {
            case 1:
                parcel2.writeNoException();
                zzaym.zzf(parcel2, null);
                return true;
            case 2:
                parcel2.writeNoException();
                return true;
            case 3:
                parcel2.writeNoException();
                int i4 = zzaym.zza;
                parcel2.writeInt(0);
                return true;
            case 4:
                zzm zzmVar = (zzm) zzaym.zza(parcel, zzm.CREATOR);
                zzaym.zzc(parcel);
                t(zzmVar);
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 5:
                parcel2.writeNoException();
                return true;
            case 6:
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    zVar = iInterfaceQueryLocalInterface instanceof a0 ? (a0) iInterfaceQueryLocalInterface : new z(strongBinder);
                }
                zzaym.zzc(parcel);
                this.f20101a = zVar;
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
                    if (iInterfaceQueryLocalInterface2 instanceof r0) {
                    } else {
                        new p0(strongBinder2);
                    }
                }
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 9:
                parcel2.writeNoException();
                return true;
            case 10:
                parcel2.writeNoException();
                return true;
            case 11:
                parcel2.writeNoException();
                return true;
            case 12:
                parcel2.writeNoException();
                zzaym.zze(parcel2, null);
                return true;
            case 13:
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 14:
                zzbtt.zzb(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 15:
                zzbtw.zzb(parcel.readStrongBinder());
                parcel.readString();
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 16:
            case 17:
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
            case 28:
            default:
                return false;
            case 18:
                parcel2.writeNoException();
                parcel2.writeString(null);
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                zzbdp.zzb(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 20:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdClickListener");
                    if (iInterfaceQueryLocalInterface3 instanceof y) {
                    } else {
                        new x(strongBinder3, "com.google.android.gms.ads.internal.client.IAdClickListener");
                    }
                }
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 21:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null && !(strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider") instanceof t0)) {
                    new t0(strongBinder4);
                }
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 22:
                zzaym.zzg(parcel);
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 23:
                parcel2.writeNoException();
                int i5 = zzaym.zza;
                parcel2.writeInt(0);
                return true;
            case 24:
                zzbwc.zzb(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 25:
                parcel.readString();
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 26:
                parcel2.writeNoException();
                zzaym.zzf(parcel2, null);
                return true;
            case 29:
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 30:
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 31:
                parcel2.writeNoException();
                parcel2.writeString(null);
                return true;
            case 32:
                parcel2.writeNoException();
                zzaym.zzf(parcel2, null);
                return true;
            case 33:
                parcel2.writeNoException();
                zzaym.zzf(parcel2, null);
                return true;
            case 34:
                zzaym.zzg(parcel);
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                parcel2.writeNoException();
                parcel2.writeString(null);
                return true;
            case 36:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                    if (iInterfaceQueryLocalInterface4 instanceof m0) {
                    } else {
                        new l0(strongBinder5);
                    }
                }
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 37:
                Bundle bundle = new Bundle();
                parcel2.writeNoException();
                zzaym.zze(parcel2, bundle);
                return true;
            case 38:
                parcel.readString();
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 39:
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 40:
                zzbap.zze(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case RequestError.NO_DEV_KEY /* 41 */:
                parcel2.writeNoException();
                zzaym.zzf(parcel2, null);
                return true;
            case 42:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
                    if (iInterfaceQueryLocalInterface5 instanceof n1) {
                    } else {
                        new m1(strongBinder6);
                    }
                }
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 43:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoadCallback");
                    if (iInterfaceQueryLocalInterface6 instanceof c0) {
                    } else {
                        new b0(strongBinder7, "com.google.android.gms.ads.internal.client.IAdLoadCallback");
                    }
                }
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 44:
                com.google.android.gms.dynamic.b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 45:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
                    if (iInterfaceQueryLocalInterface7 instanceof v0) {
                    } else {
                        new u0(strongBinder8, "com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
                    }
                }
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 46:
                parcel2.writeNoException();
                int i6 = zzaym.zza;
                parcel2.writeInt(0);
                return true;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final zzr zzg() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final a0 zzi() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final r0 zzj() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final s1 zzk() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final v1 zzl() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final com.google.android.gms.dynamic.a zzn() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final String zzr() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void zzx() {
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void zzz() {
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void C(com.google.android.gms.dynamic.b bVar) {
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void a0(w wVar) {
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void j0(s sVar) {
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void s(zzazi zzaziVar) {
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void w(n2 n2Var) {
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void z(zzbai zzbaiVar) {
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void J(zzm zzmVar, p2 p2Var) {
    }
}
