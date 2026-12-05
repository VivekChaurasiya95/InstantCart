package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.utils.p;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewSource;
import in.swiggy.android.mndutils.m;

/* JADX INFO: loaded from: classes4.dex */
public final class StreetViewPanoramaOptions extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<StreetViewPanoramaOptions> CREATOR = new com.google.android.gms.identity.intents.model.b(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public StreetViewPanoramaCamera f21181a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LatLng f21182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f21183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f21184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f21185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f21186g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f21187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f21188i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public StreetViewSource f21189j;

    public final String toString() {
        m mVar = new m(this);
        mVar.l(this.b, "PanoramaId");
        mVar.l(this.f21182c, "Position");
        mVar.l(this.f21183d, "Radius");
        mVar.l(this.f21189j, "Source");
        mVar.l(this.f21181a, "StreetViewPanoramaCamera");
        mVar.l(this.f21184e, "UserNavigationEnabled");
        mVar.l(this.f21185f, "ZoomGesturesEnabled");
        mVar.l(this.f21186g, "PanningGesturesEnabled");
        mVar.l(this.f21187h, "StreetNamesEnabled");
        mVar.l(this.f21188i, "UseViewLifecycleInFragment");
        return mVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 2, this.f21181a, i2, false);
        x.Y0(parcel, 3, this.b, false);
        x.X0(parcel, 4, this.f21182c, i2, false);
        x.V0(parcel, 5, this.f21183d);
        byte bW = p.W(this.f21184e);
        x.d1(parcel, 6, 4);
        parcel.writeInt(bW);
        byte bW2 = p.W(this.f21185f);
        x.d1(parcel, 7, 4);
        parcel.writeInt(bW2);
        byte bW3 = p.W(this.f21186g);
        x.d1(parcel, 8, 4);
        parcel.writeInt(bW3);
        byte bW4 = p.W(this.f21187h);
        x.d1(parcel, 9, 4);
        parcel.writeInt(bW4);
        byte bW5 = p.W(this.f21188i);
        x.d1(parcel, 10, 4);
        parcel.writeInt(bW5);
        x.X0(parcel, 11, this.f21189j, i2, false);
        x.f1(iE1, parcel);
    }
}
