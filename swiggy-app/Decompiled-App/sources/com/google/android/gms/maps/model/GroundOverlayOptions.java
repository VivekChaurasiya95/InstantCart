package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class GroundOverlayOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GroundOverlayOptions> CREATOR = new com.google.android.gms.identity.intents.model.a(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f21222a;
    public LatLng b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f21223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f21224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LatLngBounds f21225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f21226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f21227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f21228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f21229i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f21230j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f21231k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f21232l;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.T0(parcel, 2, this.f21222a.f21300a.asBinder());
        x.X0(parcel, 3, this.b, i2, false);
        float f2 = this.f21223c;
        x.d1(parcel, 4, 4);
        parcel.writeFloat(f2);
        float f3 = this.f21224d;
        x.d1(parcel, 5, 4);
        parcel.writeFloat(f3);
        x.X0(parcel, 6, this.f21225e, i2, false);
        float f4 = this.f21226f;
        x.d1(parcel, 7, 4);
        parcel.writeFloat(f4);
        float f5 = this.f21227g;
        x.d1(parcel, 8, 4);
        parcel.writeFloat(f5);
        boolean z = this.f21228h;
        x.d1(parcel, 9, 4);
        parcel.writeInt(z ? 1 : 0);
        float f6 = this.f21229i;
        x.d1(parcel, 10, 4);
        parcel.writeFloat(f6);
        float f7 = this.f21230j;
        x.d1(parcel, 11, 4);
        parcel.writeFloat(f7);
        float f8 = this.f21231k;
        x.d1(parcel, 12, 4);
        parcel.writeFloat(f8);
        boolean z2 = this.f21232l;
        x.d1(parcel, 13, 4);
        parcel.writeInt(z2 ? 1 : 0);
        x.f1(iE1, parcel);
    }
}
