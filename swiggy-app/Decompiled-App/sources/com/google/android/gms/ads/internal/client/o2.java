package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzayl;
import com.google.android.gms.internal.ads.zzaym;

/* JADX INFO: loaded from: classes4.dex */
public final class o2 extends zzayl implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.ads.b f20115a;

    public o2(com.google.android.gms.ads.b bVar) {
        super("com.google.android.gms.ads.internal.client.IAdListener");
        this.f20115a = bVar;
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) {
        com.google.android.gms.ads.b bVar = this.f20115a;
        switch (i2) {
            case 1:
                if (bVar != null) {
                    bVar.b();
                }
                break;
            case 2:
                parcel.readInt();
                zzaym.zzc(parcel);
                break;
            case 3:
            case 9:
                break;
            case 4:
                if (bVar != null) {
                    bVar.e();
                }
                break;
            case 5:
                if (bVar != null) {
                    bVar.f();
                }
                break;
            case 6:
                if (bVar != null) {
                    bVar.a();
                }
                break;
            case 7:
                if (bVar != null) {
                    bVar.d();
                }
                break;
            case 8:
                zze zzeVar = (zze) zzaym.zza(parcel, zze.CREATOR);
                zzaym.zzc(parcel);
                if (bVar != null) {
                    bVar.c(zzeVar.x1());
                }
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.ads.internal.client.a0
    public final void zze(int i2) {
    }
}
