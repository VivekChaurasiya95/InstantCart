package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.mndutils.m;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class StreetViewPanoramaCamera extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<StreetViewPanoramaCamera> CREATOR = new com.google.android.gms.identity.intents.model.b(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f21278a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f21279c;

    public StreetViewPanoramaCamera(float f2, float f3, float f4) {
        boolean z = false;
        if (f3 >= -90.0f && f3 <= 90.0f) {
            z = true;
        }
        c0.b(z, "Tilt needs to be between -90 and 90 inclusive: " + f3);
        this.f21278a = ((double) f2) <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0.0f : f2;
        this.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO + f3;
        this.f21279c = (((double) f4) <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? (f4 % 360.0f) + 360.0f : f4) % 360.0f;
        new StreetViewPanoramaOrientation(f3, f4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaCamera)) {
            return false;
        }
        StreetViewPanoramaCamera streetViewPanoramaCamera = (StreetViewPanoramaCamera) obj;
        return Float.floatToIntBits(this.f21278a) == Float.floatToIntBits(streetViewPanoramaCamera.f21278a) && Float.floatToIntBits(this.b) == Float.floatToIntBits(streetViewPanoramaCamera.b) && Float.floatToIntBits(this.f21279c) == Float.floatToIntBits(streetViewPanoramaCamera.f21279c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f21278a), Float.valueOf(this.b), Float.valueOf(this.f21279c)});
    }

    public final String toString() {
        m mVar = new m(this);
        mVar.l(Float.valueOf(this.f21278a), "zoom");
        mVar.l(Float.valueOf(this.b), "tilt");
        mVar.l(Float.valueOf(this.f21279c), "bearing");
        return mVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 2, 4);
        parcel.writeFloat(this.f21278a);
        x.d1(parcel, 3, 4);
        parcel.writeFloat(this.b);
        x.d1(parcel, 4, 4);
        parcel.writeFloat(this.f21279c);
        x.f1(iE1, parcel);
    }
}
