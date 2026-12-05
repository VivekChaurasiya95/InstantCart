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
public final class CameraPosition extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<CameraPosition> CREATOR = new com.google.android.gms.identity.intents.model.a(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f21201a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f21202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f21203d;

    public CameraPosition(LatLng latLng, float f2, float f3, float f4) {
        c0.j(latLng, "camera target must not be null.");
        boolean z = false;
        if (f3 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f3 <= 90.0f) {
            z = true;
        }
        c0.c(z, "Tilt needs to be between 0 and 90 inclusive: %s", Float.valueOf(f3));
        this.f21201a = latLng;
        this.b = f2;
        this.f21202c = f3 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f21203d = (((double) f4) <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? (f4 % 360.0f) + 360.0f : f4) % 360.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return this.f21201a.equals(cameraPosition.f21201a) && Float.floatToIntBits(this.b) == Float.floatToIntBits(cameraPosition.b) && Float.floatToIntBits(this.f21202c) == Float.floatToIntBits(cameraPosition.f21202c) && Float.floatToIntBits(this.f21203d) == Float.floatToIntBits(cameraPosition.f21203d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21201a, Float.valueOf(this.b), Float.valueOf(this.f21202c), Float.valueOf(this.f21203d)});
    }

    public final String toString() {
        m mVar = new m(this);
        mVar.l(this.f21201a, "target");
        mVar.l(Float.valueOf(this.b), "zoom");
        mVar.l(Float.valueOf(this.f21202c), "tilt");
        mVar.l(Float.valueOf(this.f21203d), "bearing");
        return mVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 2, this.f21201a, i2, false);
        x.d1(parcel, 3, 4);
        parcel.writeFloat(this.b);
        x.d1(parcel, 4, 4);
        parcel.writeFloat(this.f21202c);
        x.d1(parcel, 5, 4);
        parcel.writeFloat(this.f21203d);
        x.f1(iE1, parcel);
    }
}
