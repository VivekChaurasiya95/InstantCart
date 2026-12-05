package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.mndutils.m;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class StreetViewPanoramaOrientation extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<StreetViewPanoramaOrientation> CREATOR = new com.google.android.gms.identity.intents.model.b(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f21283a;
    public final float b;

    public StreetViewPanoramaOrientation(float f2, float f3) {
        boolean z = false;
        if (f2 >= -90.0f && f2 <= 90.0f) {
            z = true;
        }
        c0.b(z, "Tilt needs to be between -90 and 90 inclusive: " + f2);
        this.f21283a = f2 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.b = (((double) f3) <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? (f3 % 360.0f) + 360.0f : f3) % 360.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaOrientation)) {
            return false;
        }
        StreetViewPanoramaOrientation streetViewPanoramaOrientation = (StreetViewPanoramaOrientation) obj;
        return Float.floatToIntBits(this.f21283a) == Float.floatToIntBits(streetViewPanoramaOrientation.f21283a) && Float.floatToIntBits(this.b) == Float.floatToIntBits(streetViewPanoramaOrientation.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f21283a), Float.valueOf(this.b)});
    }

    public final String toString() {
        m mVar = new m(this);
        mVar.l(Float.valueOf(this.f21283a), "tilt");
        mVar.l(Float.valueOf(this.b), "bearing");
        return mVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 2, 4);
        parcel.writeFloat(this.f21283a);
        x.d1(parcel, 3, 4);
        parcel.writeFloat(this.b);
        x.f1(iE1, parcel);
    }
}
