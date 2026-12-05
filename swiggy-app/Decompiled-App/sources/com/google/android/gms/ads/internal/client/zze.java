package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zze extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zze> CREATOR = new com.google.android.exoplayer2.scheduler.a(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20159a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zze f20161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IBinder f20162e;

    public zze(int i2, String str, String str2, zze zzeVar, IBinder iBinder) {
        this.f20159a = i2;
        this.b = str;
        this.f20160c = str2;
        this.f20161d = zzeVar;
        this.f20162e = iBinder;
    }

    public final com.google.android.gms.ads.a a() {
        com.google.android.gms.ads.a aVar = null;
        zze zzeVar = this.f20161d;
        if (zzeVar != null) {
            String str = zzeVar.f20160c;
            aVar = new com.google.android.gms.ads.a(zzeVar.f20159a, zzeVar.b, str, null);
        }
        return new com.google.android.gms.ads.a(this.f20159a, this.b, this.f20160c, aVar);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20159a);
        com.facebook.internal.x.Y0(parcel, 2, this.b, false);
        com.facebook.internal.x.Y0(parcel, 3, this.f20160c, false);
        com.facebook.internal.x.X0(parcel, 4, this.f20161d, i2, false);
        com.facebook.internal.x.T0(parcel, 5, this.f20162e);
        com.facebook.internal.x.f1(iE1, parcel);
    }

    public final com.google.android.gms.ads.l x1() {
        com.google.android.gms.ads.a aVar;
        s1 q1Var;
        zze zzeVar = this.f20161d;
        if (zzeVar == null) {
            aVar = null;
        } else {
            aVar = new com.google.android.gms.ads.a(zzeVar.f20159a, zzeVar.b, zzeVar.f20160c, null);
        }
        IBinder iBinder = this.f20162e;
        if (iBinder == null) {
            q1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            q1Var = iInterfaceQueryLocalInterface instanceof s1 ? (s1) iInterfaceQueryLocalInterface : new q1(iBinder);
        }
        return new com.google.android.gms.ads.l(this.f20159a, this.b, this.f20160c, aVar, q1Var != null ? new com.google.android.gms.ads.u(q1Var) : null);
    }
}
