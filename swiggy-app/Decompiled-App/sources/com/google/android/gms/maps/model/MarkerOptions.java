package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public class MarkerOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<MarkerOptions> CREATOR = new com.google.android.gms.identity.intents.model.a(19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LatLng f21236a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f21238d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21241g;
    public float n;
    public View p;
    public int q;
    public String r;
    public float s;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f21239e = 0.5f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f21240f = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f21242h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f21243i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f21244j = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f21245k = 0.5f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f21246l = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f21247m = 1.0f;
    public int o = 0;

    public MarkerOptions a(float f2) {
        this.f21239e = 0.5f;
        this.f21240f = f2;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 2, this.f21236a, i2, false);
        x.Y0(parcel, 3, this.b, false);
        x.Y0(parcel, 4, this.f21237c, false);
        b bVar = this.f21238d;
        x.T0(parcel, 5, bVar == null ? null : bVar.f21300a.asBinder());
        float f2 = this.f21239e;
        x.d1(parcel, 6, 4);
        parcel.writeFloat(f2);
        float f3 = this.f21240f;
        x.d1(parcel, 7, 4);
        parcel.writeFloat(f3);
        boolean z = this.f21241g;
        x.d1(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f21242h;
        x.d1(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.f21243i;
        x.d1(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f4 = this.f21244j;
        x.d1(parcel, 11, 4);
        parcel.writeFloat(f4);
        float f5 = this.f21245k;
        x.d1(parcel, 12, 4);
        parcel.writeFloat(f5);
        float f6 = this.f21246l;
        x.d1(parcel, 13, 4);
        parcel.writeFloat(f6);
        float f7 = this.f21247m;
        x.d1(parcel, 14, 4);
        parcel.writeFloat(f7);
        float f8 = this.n;
        x.d1(parcel, 15, 4);
        parcel.writeFloat(f8);
        int i3 = this.o;
        x.d1(parcel, 17, 4);
        parcel.writeInt(i3);
        x.T0(parcel, 18, new com.google.android.gms.dynamic.b(this.p).asBinder());
        int i4 = this.q;
        x.d1(parcel, 19, 4);
        parcel.writeInt(i4);
        x.Y0(parcel, 20, this.r, false);
        float f9 = this.s;
        x.d1(parcel, 21, 4);
        parcel.writeFloat(f9);
        x.f1(iE1, parcel);
    }

    public MarkerOptions x1(LatLng latLng) {
        if (latLng != null) {
            this.f21236a = latLng;
            return this;
        }
        com.google.gson.internal.c.t("latlng cannot be null - a position is required.");
        return null;
    }
}
