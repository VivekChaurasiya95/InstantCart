package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import in.swiggy.android.mndutils.m;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class VisibleRegion extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<VisibleRegion> CREATOR = new com.google.android.gms.identity.intents.model.b(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f21296a;
    public final LatLng b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LatLng f21297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LatLng f21298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LatLngBounds f21299e;

    public VisibleRegion(LatLng latLng, LatLng latLng2, LatLng latLng3, LatLng latLng4, LatLngBounds latLngBounds) {
        this.f21296a = latLng;
        this.b = latLng2;
        this.f21297c = latLng3;
        this.f21298d = latLng4;
        this.f21299e = latLngBounds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisibleRegion)) {
            return false;
        }
        VisibleRegion visibleRegion = (VisibleRegion) obj;
        return this.f21296a.equals(visibleRegion.f21296a) && this.b.equals(visibleRegion.b) && this.f21297c.equals(visibleRegion.f21297c) && this.f21298d.equals(visibleRegion.f21298d) && this.f21299e.equals(visibleRegion.f21299e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21296a, this.b, this.f21297c, this.f21298d, this.f21299e});
    }

    public final String toString() {
        m mVar = new m(this);
        mVar.l(this.f21296a, "nearLeft");
        mVar.l(this.b, "nearRight");
        mVar.l(this.f21297c, "farLeft");
        mVar.l(this.f21298d, "farRight");
        mVar.l(this.f21299e, "latLngBounds");
        return mVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 2, this.f21296a, i2, false);
        x.X0(parcel, 3, this.b, i2, false);
        x.X0(parcel, 4, this.f21297c, i2, false);
        x.X0(parcel, 5, this.f21298d, i2, false);
        x.X0(parcel, 6, this.f21299e, i2, false);
        x.f1(iE1, parcel);
    }
}
