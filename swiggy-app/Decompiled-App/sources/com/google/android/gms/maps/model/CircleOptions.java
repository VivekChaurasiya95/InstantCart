package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class CircleOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<CircleOptions> CREATOR = new com.google.android.gms.identity.intents.model.b(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LatLng f21206a = null;
    public double b = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f21207c = 10.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21208d = -16777216;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21209e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f21210f = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21211g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f21212h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f21213i = null;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 2, this.f21206a, i2, false);
        double d2 = this.b;
        x.d1(parcel, 3, 8);
        parcel.writeDouble(d2);
        float f2 = this.f21207c;
        x.d1(parcel, 4, 4);
        parcel.writeFloat(f2);
        int i3 = this.f21208d;
        x.d1(parcel, 5, 4);
        parcel.writeInt(i3);
        int i4 = this.f21209e;
        x.d1(parcel, 6, 4);
        parcel.writeInt(i4);
        float f3 = this.f21210f;
        x.d1(parcel, 7, 4);
        parcel.writeFloat(f3);
        boolean z = this.f21211g;
        x.d1(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f21212h;
        x.d1(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        x.c1(parcel, 10, this.f21213i, false);
        x.f1(iE1, parcel);
    }
}
