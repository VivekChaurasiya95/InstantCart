package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import in.swiggy.android.mndutils.m;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class StreetViewPanoramaLocation extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<StreetViewPanoramaLocation> CREATOR = new com.google.android.gms.identity.intents.model.b(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StreetViewPanoramaLink[] f21281a;
    public final LatLng b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21282c;

    public StreetViewPanoramaLocation(StreetViewPanoramaLink[] streetViewPanoramaLinkArr, LatLng latLng, String str) {
        this.f21281a = streetViewPanoramaLinkArr;
        this.b = latLng;
        this.f21282c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaLocation)) {
            return false;
        }
        StreetViewPanoramaLocation streetViewPanoramaLocation = (StreetViewPanoramaLocation) obj;
        return this.f21282c.equals(streetViewPanoramaLocation.f21282c) && this.b.equals(streetViewPanoramaLocation.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.f21282c});
    }

    public final String toString() {
        m mVar = new m(this);
        mVar.l(this.f21282c, "panoId");
        mVar.l(this.b.toString(), "position");
        return mVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.b1(parcel, 2, this.f21281a, i2);
        x.X0(parcel, 3, this.b, i2, false);
        x.Y0(parcel, 4, this.f21282c, false);
        x.f1(iE1, parcel);
    }
}
