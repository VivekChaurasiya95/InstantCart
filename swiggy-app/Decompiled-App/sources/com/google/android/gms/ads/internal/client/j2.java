package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzayl;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbma;
import com.google.android.gms.internal.ads.zzbmb;
import com.google.android.gms.internal.ads.zzbph;
import com.google.android.gms.internal.ads.zzbpk;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class j2 extends zzayl implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public zzbmb f20106a;

    @Override // com.google.android.gms.ads.internal.client.a1
    public final void B(String str) {
    }

    @Override // com.google.android.gms.ads.internal.client.a1
    public final void h(c2 c2Var) {
        this.f20106a = c2Var;
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) {
        switch (i2) {
            case 1:
                zzk();
                parcel2.writeNoException();
                return true;
            case 2:
                parcel.readFloat();
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 3:
                parcel.readString();
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 4:
                zzaym.zzg(parcel);
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 5:
                com.google.android.gms.dynamic.b.d(parcel.readStrongBinder());
                parcel.readString();
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 6:
                parcel.readString();
                com.google.android.gms.dynamic.b.d(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 7:
                parcel2.writeNoException();
                parcel2.writeFloat(1.0f);
                return true;
            case 8:
                parcel2.writeNoException();
                int i4 = zzaym.zza;
                parcel2.writeInt(0);
                return true;
            case 9:
                parcel2.writeNoException();
                parcel2.writeString("");
                return true;
            case 10:
                parcel.readString();
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 11:
                zzbpk.zzf(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 12:
                zzbmb zzbmbVarZzc = zzbma.zzc(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                this.f20106a = zzbmbVarZzc;
                parcel2.writeNoException();
                return true;
            case 13:
                List list = Collections.EMPTY_LIST;
                parcel2.writeNoException();
                parcel2.writeTypedList(list);
                return true;
            case 14:
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 15:
                parcel2.writeNoException();
                return true;
            case 16:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null && !(strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener") instanceof j1)) {
                    new j1(strongBinder, "com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener");
                }
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 17:
                zzaym.zzg(parcel);
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 18:
                parcel.readString();
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.a1
    public final float zze() {
        return 1.0f;
    }

    @Override // com.google.android.gms.ads.internal.client.a1
    public final List zzg() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.google.android.gms.ads.internal.client.a1
    public final void zzk() {
        com.google.android.gms.ads.internal.util.client.e.c("The initialization is not processed because MobileAdsSettingsManager is not created successfully.");
        com.google.android.gms.ads.internal.util.client.c.f20218a.post(new androidx.appcompat.app.y(this, 19));
    }

    @Override // com.google.android.gms.ads.internal.client.a1
    public final boolean zzv() {
        return false;
    }

    @Override // com.google.android.gms.ads.internal.client.a1
    public final void p(com.google.android.gms.dynamic.b bVar) {
    }

    @Override // com.google.android.gms.ads.internal.client.a1
    public final void t0(zzbph zzbphVar) {
    }
}
