package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class PointOfInterest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PointOfInterest> CREATOR = new com.google.android.gms.identity.intents.model.a(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f21254a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21255c;

    public PointOfInterest(LatLng latLng, String str, String str2) {
        this.f21254a = latLng;
        this.b = str;
        this.f21255c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 2, this.f21254a, i2, false);
        x.Y0(parcel, 3, this.b, false);
        x.Y0(parcel, 4, this.f21255c, false);
        x.f1(iE1, parcel);
    }
}
