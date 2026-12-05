package com.google.android.gms.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.utils.p;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import in.swiggy.android.mndutils.m;

/* JADX INFO: loaded from: classes4.dex */
public final class GoogleMapOptions extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new com.google.android.gms.identity.intents.model.a(23);
    public static final Integer u = Integer.valueOf(Color.argb(255, 236, 233, 225));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f21168a;
    public Boolean b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CameraPosition f21170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f21171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f21172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f21173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f21174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f21175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Boolean f21176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Boolean f21177k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Boolean f21178l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Boolean f21179m;
    public Boolean q;
    public int t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21169c = -1;
    public Float n = null;
    public Float o = null;
    public LatLngBounds p = null;
    public Integer r = null;
    public String s = null;

    public static GoogleMapOptions a(Context context, AttributeSet attributeSet) {
        String string;
        LatLngBounds latLngBounds = null;
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, j.MapAttrs);
        GoogleMapOptions googleMapOptions = new GoogleMapOptions();
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_mapType)) {
            googleMapOptions.f21169c = typedArrayObtainAttributes.getInt(j.MapAttrs_mapType, -1);
        }
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_zOrderOnTop)) {
            googleMapOptions.f21168a = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(j.MapAttrs_zOrderOnTop, false));
        }
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_useViewLifecycle)) {
            googleMapOptions.b = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(j.MapAttrs_useViewLifecycle, false));
        }
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_uiCompass)) {
            googleMapOptions.f21172f = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(j.MapAttrs_uiCompass, true));
        }
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_uiRotateGestures)) {
            googleMapOptions.f21176j = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(j.MapAttrs_uiRotateGestures, true));
        }
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_uiScrollGesturesDuringRotateOrZoom)) {
            googleMapOptions.q = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(j.MapAttrs_uiScrollGesturesDuringRotateOrZoom, true));
        }
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_uiScrollGestures)) {
            googleMapOptions.f21173g = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(j.MapAttrs_uiScrollGestures, true));
        }
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_uiTiltGestures)) {
            googleMapOptions.f21175i = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(j.MapAttrs_uiTiltGestures, true));
        }
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_uiZoomGestures)) {
            googleMapOptions.f21174h = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(j.MapAttrs_uiZoomGestures, true));
        }
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_uiZoomControls)) {
            googleMapOptions.f21171e = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(j.MapAttrs_uiZoomControls, true));
        }
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_liteMode)) {
            googleMapOptions.f21177k = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(j.MapAttrs_liteMode, false));
        }
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_uiMapToolbar)) {
            googleMapOptions.f21178l = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(j.MapAttrs_uiMapToolbar, true));
        }
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_ambientEnabled)) {
            googleMapOptions.f21179m = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(j.MapAttrs_ambientEnabled, false));
        }
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_cameraMinZoomPreference)) {
            googleMapOptions.n = Float.valueOf(typedArrayObtainAttributes.getFloat(j.MapAttrs_cameraMinZoomPreference, Float.NEGATIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_cameraMinZoomPreference)) {
            googleMapOptions.o = Float.valueOf(typedArrayObtainAttributes.getFloat(j.MapAttrs_cameraMaxZoomPreference, Float.POSITIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_backgroundColor)) {
            googleMapOptions.r = Integer.valueOf(typedArrayObtainAttributes.getColor(j.MapAttrs_backgroundColor, u.intValue()));
        }
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_mapId) && (string = typedArrayObtainAttributes.getString(j.MapAttrs_mapId)) != null && !string.isEmpty()) {
            googleMapOptions.s = string;
        }
        if (typedArrayObtainAttributes.hasValue(j.MapAttrs_mapColorScheme)) {
            googleMapOptions.t = typedArrayObtainAttributes.getInt(j.MapAttrs_mapColorScheme, 0);
        }
        TypedArray typedArrayObtainAttributes2 = context.getResources().obtainAttributes(attributeSet, j.MapAttrs);
        boolean zHasValue = typedArrayObtainAttributes2.hasValue(j.MapAttrs_latLngBoundsSouthWestLatitude);
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Float fValueOf = zHasValue ? Float.valueOf(typedArrayObtainAttributes2.getFloat(j.MapAttrs_latLngBoundsSouthWestLatitude, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) : null;
        Float fValueOf2 = typedArrayObtainAttributes2.hasValue(j.MapAttrs_latLngBoundsSouthWestLongitude) ? Float.valueOf(typedArrayObtainAttributes2.getFloat(j.MapAttrs_latLngBoundsSouthWestLongitude, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) : null;
        Float fValueOf3 = typedArrayObtainAttributes2.hasValue(j.MapAttrs_latLngBoundsNorthEastLatitude) ? Float.valueOf(typedArrayObtainAttributes2.getFloat(j.MapAttrs_latLngBoundsNorthEastLatitude, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) : null;
        Float fValueOf4 = typedArrayObtainAttributes2.hasValue(j.MapAttrs_latLngBoundsNorthEastLongitude) ? Float.valueOf(typedArrayObtainAttributes2.getFloat(j.MapAttrs_latLngBoundsNorthEastLongitude, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) : null;
        typedArrayObtainAttributes2.recycle();
        if (fValueOf != null && fValueOf2 != null && fValueOf3 != null && fValueOf4 != null) {
            latLngBounds = new LatLngBounds(new LatLng(fValueOf.floatValue(), fValueOf2.floatValue()), new LatLng(fValueOf3.floatValue(), fValueOf4.floatValue()));
        }
        googleMapOptions.p = latLngBounds;
        TypedArray typedArrayObtainAttributes3 = context.getResources().obtainAttributes(attributeSet, j.MapAttrs);
        LatLng latLng = new LatLng(typedArrayObtainAttributes3.hasValue(j.MapAttrs_cameraTargetLat) ? typedArrayObtainAttributes3.getFloat(j.MapAttrs_cameraTargetLat, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : 0.0f, typedArrayObtainAttributes3.hasValue(j.MapAttrs_cameraTargetLng) ? typedArrayObtainAttributes3.getFloat(j.MapAttrs_cameraTargetLng, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : 0.0f);
        float f3 = typedArrayObtainAttributes3.hasValue(j.MapAttrs_cameraZoom) ? typedArrayObtainAttributes3.getFloat(j.MapAttrs_cameraZoom, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : 0.0f;
        float f4 = typedArrayObtainAttributes3.hasValue(j.MapAttrs_cameraBearing) ? typedArrayObtainAttributes3.getFloat(j.MapAttrs_cameraBearing, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : 0.0f;
        if (typedArrayObtainAttributes3.hasValue(j.MapAttrs_cameraTilt)) {
            f2 = typedArrayObtainAttributes3.getFloat(j.MapAttrs_cameraTilt, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        typedArrayObtainAttributes3.recycle();
        googleMapOptions.f21170d = new CameraPosition(latLng, f3, f2, f4);
        typedArrayObtainAttributes.recycle();
        return googleMapOptions;
    }

    public final String toString() {
        m mVar = new m(this);
        mVar.l(Integer.valueOf(this.f21169c), "MapType");
        mVar.l(this.f21177k, "LiteMode");
        mVar.l(this.f21170d, "Camera");
        mVar.l(this.f21172f, "CompassEnabled");
        mVar.l(this.f21171e, "ZoomControlsEnabled");
        mVar.l(this.f21173g, "ScrollGesturesEnabled");
        mVar.l(this.f21174h, "ZoomGesturesEnabled");
        mVar.l(this.f21175i, "TiltGesturesEnabled");
        mVar.l(this.f21176j, "RotateGesturesEnabled");
        mVar.l(this.q, "ScrollGesturesEnabledDuringRotateOrZoom");
        mVar.l(this.f21178l, "MapToolbarEnabled");
        mVar.l(this.f21179m, "AmbientEnabled");
        mVar.l(this.n, "MinZoomPreference");
        mVar.l(this.o, "MaxZoomPreference");
        mVar.l(this.r, "BackgroundColor");
        mVar.l(this.p, "LatLngBoundsForCameraTarget");
        mVar.l(this.f21168a, "ZOrderOnTop");
        mVar.l(this.b, "UseViewLifecycleInFragment");
        mVar.l(Integer.valueOf(this.t), "mapColorScheme");
        return mVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        byte bW = p.W(this.f21168a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(bW);
        byte bW2 = p.W(this.b);
        x.d1(parcel, 3, 4);
        parcel.writeInt(bW2);
        int i3 = this.f21169c;
        x.d1(parcel, 4, 4);
        parcel.writeInt(i3);
        x.X0(parcel, 5, this.f21170d, i2, false);
        byte bW3 = p.W(this.f21171e);
        x.d1(parcel, 6, 4);
        parcel.writeInt(bW3);
        byte bW4 = p.W(this.f21172f);
        x.d1(parcel, 7, 4);
        parcel.writeInt(bW4);
        byte bW5 = p.W(this.f21173g);
        x.d1(parcel, 8, 4);
        parcel.writeInt(bW5);
        byte bW6 = p.W(this.f21174h);
        x.d1(parcel, 9, 4);
        parcel.writeInt(bW6);
        byte bW7 = p.W(this.f21175i);
        x.d1(parcel, 10, 4);
        parcel.writeInt(bW7);
        byte bW8 = p.W(this.f21176j);
        x.d1(parcel, 11, 4);
        parcel.writeInt(bW8);
        byte bW9 = p.W(this.f21177k);
        x.d1(parcel, 12, 4);
        parcel.writeInt(bW9);
        byte bW10 = p.W(this.f21178l);
        x.d1(parcel, 14, 4);
        parcel.writeInt(bW10);
        byte bW11 = p.W(this.f21179m);
        x.d1(parcel, 15, 4);
        parcel.writeInt(bW11);
        x.S0(parcel, 16, this.n);
        x.S0(parcel, 17, this.o);
        x.X0(parcel, 18, this.p, i2, false);
        byte bW12 = p.W(this.q);
        x.d1(parcel, 19, 4);
        parcel.writeInt(bW12);
        x.V0(parcel, 20, this.r);
        x.Y0(parcel, 21, this.s, false);
        int i4 = this.t;
        x.d1(parcel, 23, 4);
        parcel.writeInt(i4);
        x.f1(iE1, parcel);
    }
}
