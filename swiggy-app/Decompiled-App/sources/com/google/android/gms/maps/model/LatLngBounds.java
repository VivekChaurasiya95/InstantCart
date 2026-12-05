package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import in.swiggy.android.mndutils.m;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class LatLngBounds extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new com.google.android.gms.identity.intents.model.b(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f21234a;
    public final LatLng b;

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        c0.j(latLng, "southwest must not be null.");
        c0.j(latLng2, "northeast must not be null.");
        double d2 = latLng2.f21233a;
        double d3 = latLng.f21233a;
        c0.c(d2 >= d3, "southern latitude exceeds northern latitude (%s > %s)", Double.valueOf(d3), Double.valueOf(d2));
        this.f21234a = latLng;
        this.b = latLng2;
    }

    public final LatLng a() {
        LatLng latLng = this.f21234a;
        double d2 = latLng.f21233a;
        LatLng latLng2 = this.b;
        double d3 = d2 + latLng2.f21233a;
        double d4 = latLng2.b;
        double d5 = latLng.b;
        if (d5 > d4) {
            d4 += 360.0d;
        }
        return new LatLng(d3 / 2.0d, (d4 + d5) / 2.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.f21234a.equals(latLngBounds.f21234a) && this.b.equals(latLngBounds.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21234a, this.b});
    }

    public final String toString() {
        m mVar = new m(this);
        mVar.l(this.f21234a, "southwest");
        mVar.l(this.b, "northeast");
        return mVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 2, this.f21234a, i2, false);
        x.X0(parcel, 3, this.b, i2, false);
        x.f1(iE1, parcel);
    }
}
