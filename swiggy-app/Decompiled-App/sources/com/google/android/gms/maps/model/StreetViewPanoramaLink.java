package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.mndutils.m;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class StreetViewPanoramaLink extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<StreetViewPanoramaLink> CREATOR = new com.google.android.gms.identity.intents.model.a(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21280a;
    public final float b;

    public StreetViewPanoramaLink(String str, float f2) {
        this.f21280a = str;
        this.b = (((double) f2) <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? (f2 % 360.0f) + 360.0f : f2) % 360.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaLink)) {
            return false;
        }
        StreetViewPanoramaLink streetViewPanoramaLink = (StreetViewPanoramaLink) obj;
        return this.f21280a.equals(streetViewPanoramaLink.f21280a) && Float.floatToIntBits(this.b) == Float.floatToIntBits(streetViewPanoramaLink.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21280a, Float.valueOf(this.b)});
    }

    public final String toString() {
        m mVar = new m(this);
        mVar.l(this.f21280a, "panoId");
        mVar.l(Float.valueOf(this.b), "bearing");
        return mVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 2, this.f21280a, false);
        x.d1(parcel, 3, 4);
        parcel.writeFloat(this.b);
        x.f1(iE1, parcel);
    }
}
