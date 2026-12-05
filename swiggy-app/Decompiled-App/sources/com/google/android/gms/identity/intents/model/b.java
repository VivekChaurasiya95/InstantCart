package com.google.android.gms.identity.intents.model;

import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.core.impl.utils.p;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.internal.location.zzd;
import com.google.android.gms.location.ActivityRecognitionResult;
import com.google.android.gms.location.ActivityTransitionEvent;
import com.google.android.gms.location.ActivityTransitionResult;
import com.google.android.gms.location.DetectedActivity;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStates;
import com.google.android.gms.location.SleepSegmentEvent;
import com.google.android.gms.location.zzac;
import com.google.android.gms.location.zzaj;
import com.google.android.gms.maps.StreetViewPanoramaOptions;
import com.google.android.gms.maps.model.Cap;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.FeatureStyle;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.StampStyle;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewPanoramaLink;
import com.google.android.gms.maps.model.StreetViewPanoramaLocation;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;
import com.google.android.gms.maps.model.StreetViewSource;
import com.google.android.gms.maps.model.StrokeStyle;
import com.google.android.gms.maps.model.StyleSpan;
import com.google.android.gms.maps.model.Tile;
import com.google.android.gms.maps.model.VisibleRegion;
import com.google.android.gms.measurement.internal.zzak;
import com.google.android.gms.measurement.internal.zzbc;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzp;
import com.google.android.gms.signin.internal.zaa;
import com.google.android.gms.signin.internal.zai;
import com.google.android.material.badge.BadgeDrawable$SavedState;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21078a;

    public /* synthetic */ b(int i2) {
        this.f21078a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i2 = this.f21078a;
        float fX = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        String strW = null;
        zat zatVar = null;
        Intent intent = null;
        Bundle bundleR = null;
        StreetViewPanoramaCamera streetViewPanoramaCamera = null;
        StreetViewPanoramaLink[] streetViewPanoramaLinkArr = null;
        Float fY = null;
        String strW2 = null;
        LatLng latLng = null;
        Integer numB0 = null;
        LatLng latLng2 = null;
        byte[] bArrS = null;
        ArrayList arrayListA = null;
        ArrayList arrayListA2 = null;
        Status status = null;
        switch (i2) {
            case 0:
                int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW3 = null;
                String strW4 = null;
                String strW5 = null;
                String strW6 = null;
                String strW7 = null;
                String strW8 = null;
                String strW9 = null;
                String strW10 = null;
                String strW11 = null;
                String strW12 = null;
                String strW13 = null;
                String strW14 = null;
                String strW15 = null;
                boolean zT = false;
                while (parcel.dataPosition() < iM0) {
                    int i3 = parcel.readInt();
                    boolean z = zT;
                    switch ((char) i3) {
                        case 2:
                            strW = in.swiggy.android.feature.logout.a.w(i3, parcel);
                            break;
                        case 3:
                            strW3 = in.swiggy.android.feature.logout.a.w(i3, parcel);
                            break;
                        case 4:
                            strW4 = in.swiggy.android.feature.logout.a.w(i3, parcel);
                            break;
                        case 5:
                            strW5 = in.swiggy.android.feature.logout.a.w(i3, parcel);
                            break;
                        case 6:
                            strW6 = in.swiggy.android.feature.logout.a.w(i3, parcel);
                            break;
                        case 7:
                            strW7 = in.swiggy.android.feature.logout.a.w(i3, parcel);
                            break;
                        case '\b':
                            strW8 = in.swiggy.android.feature.logout.a.w(i3, parcel);
                            break;
                        case '\t':
                            strW9 = in.swiggy.android.feature.logout.a.w(i3, parcel);
                            break;
                        case '\n':
                            strW10 = in.swiggy.android.feature.logout.a.w(i3, parcel);
                            break;
                        case 11:
                            strW11 = in.swiggy.android.feature.logout.a.w(i3, parcel);
                            break;
                        case '\f':
                            strW12 = in.swiggy.android.feature.logout.a.w(i3, parcel);
                            break;
                        case '\r':
                            strW13 = in.swiggy.android.feature.logout.a.w(i3, parcel);
                            break;
                        case 14:
                            zT = in.swiggy.android.feature.logout.a.T(i3, parcel);
                            continue;
                        case 15:
                            strW14 = in.swiggy.android.feature.logout.a.w(i3, parcel);
                            break;
                        case 16:
                            strW15 = in.swiggy.android.feature.logout.a.w(i3, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i3, parcel);
                            break;
                    }
                    zT = z;
                }
                in.swiggy.android.feature.logout.a.B(iM0, parcel);
                UserAddress userAddress = new UserAddress();
                userAddress.f21065a = strW;
                userAddress.b = strW3;
                userAddress.f21066c = strW4;
                userAddress.f21067d = strW5;
                userAddress.f21068e = strW6;
                userAddress.f21069f = strW7;
                userAddress.f21070g = strW8;
                userAddress.f21071h = strW9;
                userAddress.f21072i = strW10;
                userAddress.f21073j = strW11;
                userAddress.f21074k = strW12;
                userAddress.f21075l = strW13;
                userAddress.f21076m = zT;
                userAddress.n = strW14;
                userAddress.o = strW15;
                return userAddress;
            case 1:
                int iM1 = in.swiggy.android.feature.logout.a.m0(parcel);
                LocationSettingsStates locationSettingsStates = null;
                while (parcel.dataPosition() < iM1) {
                    int i4 = parcel.readInt();
                    char c2 = (char) i4;
                    if (c2 == 1) {
                        status = (Status) in.swiggy.android.feature.logout.a.v(parcel, i4, Status.CREATOR);
                    } else if (c2 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i4, parcel);
                    } else {
                        locationSettingsStates = (LocationSettingsStates) in.swiggy.android.feature.logout.a.v(parcel, i4, LocationSettingsStates.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM1, parcel);
                return new LocationSettingsResult(status, locationSettingsStates);
            case 2:
                int iM2 = in.swiggy.android.feature.logout.a.m0(parcel);
                long jC0 = -1;
                long jC1 = -1;
                int iA0 = 1;
                int iA1 = 1;
                while (parcel.dataPosition() < iM2) {
                    int i5 = parcel.readInt();
                    char c3 = (char) i5;
                    if (c3 == 1) {
                        iA0 = in.swiggy.android.feature.logout.a.a0(i5, parcel);
                    } else if (c3 == 2) {
                        iA1 = in.swiggy.android.feature.logout.a.a0(i5, parcel);
                    } else if (c3 == 3) {
                        jC0 = in.swiggy.android.feature.logout.a.c0(i5, parcel);
                    } else if (c3 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i5, parcel);
                    } else {
                        jC1 = in.swiggy.android.feature.logout.a.c0(i5, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM2, parcel);
                return new zzac(iA0, iA1, jC0, jC1);
            case 3:
                int iM3 = in.swiggy.android.feature.logout.a.m0(parcel);
                long jC2 = 0;
                long jC3 = 0;
                int iA2 = 0;
                int iA3 = 0;
                int iA4 = 0;
                while (parcel.dataPosition() < iM3) {
                    int i6 = parcel.readInt();
                    char c4 = (char) i6;
                    if (c4 == 1) {
                        jC2 = in.swiggy.android.feature.logout.a.c0(i6, parcel);
                    } else if (c4 == 2) {
                        jC3 = in.swiggy.android.feature.logout.a.c0(i6, parcel);
                    } else if (c4 == 3) {
                        iA2 = in.swiggy.android.feature.logout.a.a0(i6, parcel);
                    } else if (c4 == 4) {
                        iA3 = in.swiggy.android.feature.logout.a.a0(i6, parcel);
                    } else if (c4 != 5) {
                        in.swiggy.android.feature.logout.a.i0(i6, parcel);
                    } else {
                        iA4 = in.swiggy.android.feature.logout.a.a0(i6, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM3, parcel);
                return new SleepSegmentEvent(iA2, iA3, jC2, jC3, iA4);
            case 4:
                int iM4 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA5 = 0;
                int iA6 = 0;
                int iA7 = 0;
                int iA8 = 0;
                while (parcel.dataPosition() < iM4) {
                    int i7 = parcel.readInt();
                    char c5 = (char) i7;
                    if (c5 == 1) {
                        iA8 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                    } else if (c5 == 2) {
                        iA5 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                    } else if (c5 == 3) {
                        iA6 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                    } else if (c5 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i7, parcel);
                    } else {
                        iA7 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM4, parcel);
                return new zzaj(iA8, iA5, iA6, iA7);
            case 5:
                int iM5 = in.swiggy.android.feature.logout.a.m0(parcel);
                Bundle bundleR2 = null;
                int iA9 = 0;
                long jC4 = 0;
                long jC5 = 0;
                long j2 = 0;
                while (parcel.dataPosition() < iM5) {
                    int i8 = parcel.readInt();
                    long j3 = j2;
                    char c6 = (char) i8;
                    if (c6 == 1) {
                        arrayListA2 = in.swiggy.android.feature.logout.a.A(parcel, i8, DetectedActivity.CREATOR);
                    } else if (c6 == 2) {
                        jC5 = in.swiggy.android.feature.logout.a.c0(i8, parcel);
                    } else if (c6 == 3) {
                        jC4 = in.swiggy.android.feature.logout.a.c0(i8, parcel);
                    } else if (c6 == 4) {
                        iA9 = in.swiggy.android.feature.logout.a.a0(i8, parcel);
                    } else if (c6 != 5) {
                        in.swiggy.android.feature.logout.a.i0(i8, parcel);
                    } else {
                        bundleR2 = in.swiggy.android.feature.logout.a.r(i8, parcel);
                    }
                    j2 = j3;
                }
                long j4 = j2;
                in.swiggy.android.feature.logout.a.B(iM5, parcel);
                ActivityRecognitionResult activityRecognitionResult = new ActivityRecognitionResult();
                c0.b(arrayListA2 != null && arrayListA2.size() > 0, "Must have at least 1 detected activity");
                c0.b(jC5 > j4 && jC4 > j4, "Must set times");
                activityRecognitionResult.f21079a = arrayListA2;
                activityRecognitionResult.b = jC5;
                activityRecognitionResult.f21080c = jC4;
                activityRecognitionResult.f21081d = iA9;
                activityRecognitionResult.f21082e = bundleR2;
                return activityRecognitionResult;
            case 6:
                int iM6 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA10 = 0;
                long jC6 = 0;
                int iA11 = 0;
                while (parcel.dataPosition() < iM6) {
                    int i9 = parcel.readInt();
                    char c7 = (char) i9;
                    if (c7 == 1) {
                        iA11 = in.swiggy.android.feature.logout.a.a0(i9, parcel);
                    } else if (c7 == 2) {
                        iA10 = in.swiggy.android.feature.logout.a.a0(i9, parcel);
                    } else if (c7 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i9, parcel);
                    } else {
                        jC6 = in.swiggy.android.feature.logout.a.c0(i9, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM6, parcel);
                return new ActivityTransitionEvent(iA11, iA10, jC6);
            case 7:
                int iM7 = in.swiggy.android.feature.logout.a.m0(parcel);
                Bundle bundleR3 = null;
                while (parcel.dataPosition() < iM7) {
                    int i10 = parcel.readInt();
                    char c8 = (char) i10;
                    if (c8 == 1) {
                        arrayListA = in.swiggy.android.feature.logout.a.A(parcel, i10, ActivityTransitionEvent.CREATOR);
                    } else if (c8 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i10, parcel);
                    } else {
                        bundleR3 = in.swiggy.android.feature.logout.a.r(i10, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM7, parcel);
                return new ActivityTransitionResult(arrayListA, bundleR3);
            case 8:
                int iM8 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA12 = 0;
                int iA13 = 0;
                while (parcel.dataPosition() < iM8) {
                    int i11 = parcel.readInt();
                    char c9 = (char) i11;
                    if (c9 == 1) {
                        iA13 = in.swiggy.android.feature.logout.a.a0(i11, parcel);
                    } else if (c9 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i11, parcel);
                    } else {
                        iA12 = in.swiggy.android.feature.logout.a.a0(i11, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM8, parcel);
                DetectedActivity detectedActivity = new DetectedActivity();
                detectedActivity.f21099a = iA13;
                detectedActivity.b = iA12;
                return detectedActivity;
            case 9:
                int iM9 = in.swiggy.android.feature.logout.a.m0(parcel);
                long jC7 = Long.MAX_VALUE;
                String strW16 = null;
                zzd zzdVar = null;
                int iA14 = 0;
                boolean zT2 = false;
                while (parcel.dataPosition() < iM9) {
                    int i12 = parcel.readInt();
                    char c10 = (char) i12;
                    if (c10 == 1) {
                        jC7 = in.swiggy.android.feature.logout.a.c0(i12, parcel);
                    } else if (c10 == 2) {
                        iA14 = in.swiggy.android.feature.logout.a.a0(i12, parcel);
                    } else if (c10 == 3) {
                        zT2 = in.swiggy.android.feature.logout.a.T(i12, parcel);
                    } else if (c10 == 4) {
                        strW16 = in.swiggy.android.feature.logout.a.w(i12, parcel);
                    } else if (c10 != 5) {
                        in.swiggy.android.feature.logout.a.i0(i12, parcel);
                    } else {
                        zzdVar = (zzd) in.swiggy.android.feature.logout.a.v(parcel, i12, zzd.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM9, parcel);
                return new LastLocationRequest(jC7, iA14, zT2, strW16, zzdVar);
            case 10:
                int iM10 = in.swiggy.android.feature.logout.a.m0(parcel);
                List listA = LocationResult.b;
                while (parcel.dataPosition() < iM10) {
                    int i13 = parcel.readInt();
                    if (((char) i13) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i13, parcel);
                    } else {
                        listA = in.swiggy.android.feature.logout.a.A(parcel, i13, Location.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM10, parcel);
                return new LocationResult(listA);
            case 11:
                int iM11 = in.swiggy.android.feature.logout.a.m0(parcel);
                float fX2 = 0.0f;
                while (parcel.dataPosition() < iM11) {
                    int i14 = parcel.readInt();
                    char c11 = (char) i14;
                    if (c11 == 2) {
                        fX = in.swiggy.android.feature.logout.a.X(i14, parcel);
                    } else if (c11 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i14, parcel);
                    } else {
                        fX2 = in.swiggy.android.feature.logout.a.X(i14, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM11, parcel);
                return new StreetViewPanoramaOrientation(fX, fX2);
            case 12:
                int iM12 = in.swiggy.android.feature.logout.a.m0(parcel);
                float fX3 = 0.0f;
                StampStyle stampStyle = null;
                int iA15 = 0;
                int iA16 = 0;
                boolean zT3 = false;
                while (parcel.dataPosition() < iM12) {
                    int i15 = parcel.readInt();
                    char c12 = (char) i15;
                    if (c12 == 2) {
                        fX3 = in.swiggy.android.feature.logout.a.X(i15, parcel);
                    } else if (c12 == 3) {
                        iA15 = in.swiggy.android.feature.logout.a.a0(i15, parcel);
                    } else if (c12 == 4) {
                        iA16 = in.swiggy.android.feature.logout.a.a0(i15, parcel);
                    } else if (c12 == 5) {
                        zT3 = in.swiggy.android.feature.logout.a.T(i15, parcel);
                    } else if (c12 != 6) {
                        in.swiggy.android.feature.logout.a.i0(i15, parcel);
                    } else {
                        stampStyle = (StampStyle) in.swiggy.android.feature.logout.a.v(parcel, i15, StampStyle.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM12, parcel);
                return new StrokeStyle(fX3, iA15, iA16, zT3, stampStyle);
            case 13:
                int iM13 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA17 = 0;
                int iA18 = 0;
                while (parcel.dataPosition() < iM13) {
                    int i16 = parcel.readInt();
                    char c13 = (char) i16;
                    if (c13 == 2) {
                        iA18 = in.swiggy.android.feature.logout.a.a0(i16, parcel);
                    } else if (c13 == 3) {
                        iA17 = in.swiggy.android.feature.logout.a.a0(i16, parcel);
                    } else if (c13 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i16, parcel);
                    } else {
                        bArrS = in.swiggy.android.feature.logout.a.s(i16, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM13, parcel);
                return new Tile(iA18, bArrS, iA17);
            case 14:
                int iM14 = in.swiggy.android.feature.logout.a.m0(parcel);
                LatLng latLng3 = null;
                LatLng latLng4 = null;
                LatLng latLng5 = null;
                LatLng latLng6 = null;
                LatLngBounds latLngBounds = null;
                while (parcel.dataPosition() < iM14) {
                    int i17 = parcel.readInt();
                    char c14 = (char) i17;
                    if (c14 == 2) {
                        latLng3 = (LatLng) in.swiggy.android.feature.logout.a.v(parcel, i17, LatLng.CREATOR);
                    } else if (c14 == 3) {
                        latLng4 = (LatLng) in.swiggy.android.feature.logout.a.v(parcel, i17, LatLng.CREATOR);
                    } else if (c14 == 4) {
                        latLng5 = (LatLng) in.swiggy.android.feature.logout.a.v(parcel, i17, LatLng.CREATOR);
                    } else if (c14 == 5) {
                        latLng6 = (LatLng) in.swiggy.android.feature.logout.a.v(parcel, i17, LatLng.CREATOR);
                    } else if (c14 != 6) {
                        in.swiggy.android.feature.logout.a.i0(i17, parcel);
                    } else {
                        latLngBounds = (LatLngBounds) in.swiggy.android.feature.logout.a.v(parcel, i17, LatLngBounds.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM14, parcel);
                return new VisibleRegion(latLng3, latLng4, latLng5, latLng6, latLngBounds);
            case 15:
                int iM15 = in.swiggy.android.feature.logout.a.m0(parcel);
                double dV = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                float fX4 = 0.0f;
                ArrayList arrayListA3 = null;
                int iA19 = 0;
                boolean zT4 = false;
                boolean zT5 = false;
                int iA20 = 0;
                while (parcel.dataPosition() < iM15) {
                    int i18 = parcel.readInt();
                    switch ((char) i18) {
                        case 2:
                            latLng2 = (LatLng) in.swiggy.android.feature.logout.a.v(parcel, i18, LatLng.CREATOR);
                            break;
                        case 3:
                            dV = in.swiggy.android.feature.logout.a.V(i18, parcel);
                            break;
                        case 4:
                            fX = in.swiggy.android.feature.logout.a.X(i18, parcel);
                            break;
                        case 5:
                            iA20 = in.swiggy.android.feature.logout.a.a0(i18, parcel);
                            break;
                        case 6:
                            iA19 = in.swiggy.android.feature.logout.a.a0(i18, parcel);
                            break;
                        case 7:
                            fX4 = in.swiggy.android.feature.logout.a.X(i18, parcel);
                            break;
                        case '\b':
                            zT4 = in.swiggy.android.feature.logout.a.T(i18, parcel);
                            break;
                        case '\t':
                            zT5 = in.swiggy.android.feature.logout.a.T(i18, parcel);
                            break;
                        case '\n':
                            arrayListA3 = in.swiggy.android.feature.logout.a.A(parcel, i18, PatternItem.CREATOR);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i18, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM15, parcel);
                CircleOptions circleOptions = new CircleOptions();
                circleOptions.f21206a = latLng2;
                circleOptions.b = dV;
                circleOptions.f21207c = fX;
                circleOptions.f21208d = iA20;
                circleOptions.f21209e = iA19;
                circleOptions.f21210f = fX4;
                circleOptions.f21211g = zT4;
                circleOptions.f21212h = zT5;
                circleOptions.f21213i = arrayListA3;
                return circleOptions;
            case 16:
                int iM16 = in.swiggy.android.feature.logout.a.m0(parcel);
                Integer numB1 = null;
                Float fY2 = null;
                Float fY3 = null;
                while (parcel.dataPosition() < iM16) {
                    int i19 = parcel.readInt();
                    char c15 = (char) i19;
                    if (c15 == 1) {
                        numB0 = in.swiggy.android.feature.logout.a.b0(i19, parcel);
                    } else if (c15 == 2) {
                        numB1 = in.swiggy.android.feature.logout.a.b0(i19, parcel);
                    } else if (c15 == 3) {
                        fY2 = in.swiggy.android.feature.logout.a.Y(i19, parcel);
                    } else if (c15 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i19, parcel);
                    } else {
                        fY3 = in.swiggy.android.feature.logout.a.Y(i19, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM16, parcel);
                return new FeatureStyle(numB0, numB1, fY2, fY3);
            case 17:
                int iM17 = in.swiggy.android.feature.logout.a.m0(parcel);
                LatLng latLng7 = null;
                while (parcel.dataPosition() < iM17) {
                    int i20 = parcel.readInt();
                    char c16 = (char) i20;
                    if (c16 == 2) {
                        latLng = (LatLng) in.swiggy.android.feature.logout.a.v(parcel, i20, LatLng.CREATOR);
                    } else if (c16 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i20, parcel);
                    } else {
                        latLng7 = (LatLng) in.swiggy.android.feature.logout.a.v(parcel, i20, LatLng.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM17, parcel);
                return new LatLngBounds(latLng, latLng7);
            case 18:
                int iM18 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM18) {
                    int i21 = parcel.readInt();
                    if (((char) i21) != 2) {
                        in.swiggy.android.feature.logout.a.i0(i21, parcel);
                    } else {
                        strW2 = in.swiggy.android.feature.logout.a.w(i21, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM18, parcel);
                return new MapStyleOptions(strW2);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                int iM19 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA21 = 0;
                while (parcel.dataPosition() < iM19) {
                    int i22 = parcel.readInt();
                    char c17 = (char) i22;
                    if (c17 == 2) {
                        iA21 = in.swiggy.android.feature.logout.a.a0(i22, parcel);
                    } else if (c17 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i22, parcel);
                    } else {
                        fY = in.swiggy.android.feature.logout.a.Y(i22, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM19, parcel);
                return new PatternItem(iA21, fY);
            case 20:
                int iM20 = in.swiggy.android.feature.logout.a.m0(parcel);
                float fX5 = 0.0f;
                float fX6 = 0.0f;
                ArrayList arrayListA4 = null;
                Cap cap = null;
                Cap cap2 = null;
                ArrayList arrayListA5 = null;
                ArrayList arrayListA6 = null;
                int iA22 = 0;
                boolean zT6 = false;
                boolean zT7 = false;
                boolean zT8 = false;
                int iA23 = 0;
                while (parcel.dataPosition() < iM20) {
                    int i23 = parcel.readInt();
                    switch ((char) i23) {
                        case 2:
                            arrayListA4 = in.swiggy.android.feature.logout.a.A(parcel, i23, LatLng.CREATOR);
                            break;
                        case 3:
                            fX5 = in.swiggy.android.feature.logout.a.X(i23, parcel);
                            break;
                        case 4:
                            iA22 = in.swiggy.android.feature.logout.a.a0(i23, parcel);
                            break;
                        case 5:
                            fX6 = in.swiggy.android.feature.logout.a.X(i23, parcel);
                            break;
                        case 6:
                            zT6 = in.swiggy.android.feature.logout.a.T(i23, parcel);
                            break;
                        case 7:
                            zT7 = in.swiggy.android.feature.logout.a.T(i23, parcel);
                            break;
                        case '\b':
                            zT8 = in.swiggy.android.feature.logout.a.T(i23, parcel);
                            break;
                        case '\t':
                            cap = (Cap) in.swiggy.android.feature.logout.a.v(parcel, i23, Cap.CREATOR);
                            break;
                        case '\n':
                            cap2 = (Cap) in.swiggy.android.feature.logout.a.v(parcel, i23, Cap.CREATOR);
                            break;
                        case 11:
                            iA23 = in.swiggy.android.feature.logout.a.a0(i23, parcel);
                            break;
                        case '\f':
                            arrayListA5 = in.swiggy.android.feature.logout.a.A(parcel, i23, PatternItem.CREATOR);
                            break;
                        case '\r':
                            arrayListA6 = in.swiggy.android.feature.logout.a.A(parcel, i23, StyleSpan.CREATOR);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i23, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM20, parcel);
                return new PolylineOptions(arrayListA4, fX5, iA22, fX6, zT6, zT7, zT8, cap, cap2, iA23, arrayListA5, arrayListA6);
            case 21:
                int iM21 = in.swiggy.android.feature.logout.a.m0(parcel);
                float fX7 = 0.0f;
                float fX8 = 0.0f;
                while (parcel.dataPosition() < iM21) {
                    int i24 = parcel.readInt();
                    char c18 = (char) i24;
                    if (c18 == 2) {
                        fX = in.swiggy.android.feature.logout.a.X(i24, parcel);
                    } else if (c18 == 3) {
                        fX7 = in.swiggy.android.feature.logout.a.X(i24, parcel);
                    } else if (c18 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i24, parcel);
                    } else {
                        fX8 = in.swiggy.android.feature.logout.a.X(i24, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM21, parcel);
                return new StreetViewPanoramaCamera(fX, fX7, fX8);
            case 22:
                int iM22 = in.swiggy.android.feature.logout.a.m0(parcel);
                LatLng latLng8 = null;
                String strW17 = null;
                while (parcel.dataPosition() < iM22) {
                    int i25 = parcel.readInt();
                    char c19 = (char) i25;
                    if (c19 == 2) {
                        streetViewPanoramaLinkArr = (StreetViewPanoramaLink[]) in.swiggy.android.feature.logout.a.z(parcel, i25, StreetViewPanoramaLink.CREATOR);
                    } else if (c19 == 3) {
                        latLng8 = (LatLng) in.swiggy.android.feature.logout.a.v(parcel, i25, LatLng.CREATOR);
                    } else if (c19 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i25, parcel);
                    } else {
                        strW17 = in.swiggy.android.feature.logout.a.w(i25, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM22, parcel);
                return new StreetViewPanoramaLocation(streetViewPanoramaLinkArr, latLng8, strW17);
            case 23:
                int iM23 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW18 = null;
                LatLng latLng9 = null;
                Integer numB2 = null;
                StreetViewSource streetViewSource = null;
                byte bU = 0;
                byte bU2 = 0;
                byte bU3 = 0;
                byte bU4 = 0;
                byte bU5 = 0;
                while (parcel.dataPosition() < iM23) {
                    int i26 = parcel.readInt();
                    switch ((char) i26) {
                        case 2:
                            streetViewPanoramaCamera = (StreetViewPanoramaCamera) in.swiggy.android.feature.logout.a.v(parcel, i26, StreetViewPanoramaCamera.CREATOR);
                            break;
                        case 3:
                            strW18 = in.swiggy.android.feature.logout.a.w(i26, parcel);
                            break;
                        case 4:
                            latLng9 = (LatLng) in.swiggy.android.feature.logout.a.v(parcel, i26, LatLng.CREATOR);
                            break;
                        case 5:
                            numB2 = in.swiggy.android.feature.logout.a.b0(i26, parcel);
                            break;
                        case 6:
                            bU5 = in.swiggy.android.feature.logout.a.U(i26, parcel);
                            break;
                        case 7:
                            bU = in.swiggy.android.feature.logout.a.U(i26, parcel);
                            break;
                        case '\b':
                            bU2 = in.swiggy.android.feature.logout.a.U(i26, parcel);
                            break;
                        case '\t':
                            bU3 = in.swiggy.android.feature.logout.a.U(i26, parcel);
                            break;
                        case '\n':
                            bU4 = in.swiggy.android.feature.logout.a.U(i26, parcel);
                            break;
                        case 11:
                            streetViewSource = (StreetViewSource) in.swiggy.android.feature.logout.a.v(parcel, i26, StreetViewSource.CREATOR);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i26, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM23, parcel);
                StreetViewPanoramaOptions streetViewPanoramaOptions = new StreetViewPanoramaOptions();
                Boolean bool = Boolean.TRUE;
                streetViewPanoramaOptions.f21184e = bool;
                streetViewPanoramaOptions.f21185f = bool;
                streetViewPanoramaOptions.f21186g = bool;
                streetViewPanoramaOptions.f21187h = bool;
                streetViewPanoramaOptions.f21189j = StreetViewSource.b;
                streetViewPanoramaOptions.f21181a = streetViewPanoramaCamera;
                streetViewPanoramaOptions.f21182c = latLng9;
                streetViewPanoramaOptions.f21183d = numB2;
                streetViewPanoramaOptions.b = strW18;
                streetViewPanoramaOptions.f21184e = p.X(bU5);
                streetViewPanoramaOptions.f21185f = p.X(bU);
                streetViewPanoramaOptions.f21186g = p.X(bU2);
                streetViewPanoramaOptions.f21187h = p.X(bU3);
                streetViewPanoramaOptions.f21188i = p.X(bU4);
                streetViewPanoramaOptions.f21189j = streetViewSource;
                return streetViewPanoramaOptions;
            case 24:
                int iM24 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM24) {
                    int i27 = parcel.readInt();
                    if (((char) i27) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i27, parcel);
                    } else {
                        bundleR = in.swiggy.android.feature.logout.a.r(i27, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM24, parcel);
                return new zzak(bundleR);
            case 25:
                int iM25 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW19 = null;
                zzbc zzbcVar = null;
                String strW20 = null;
                long jC8 = 0;
                while (parcel.dataPosition() < iM25) {
                    int i28 = parcel.readInt();
                    char c20 = (char) i28;
                    if (c20 == 2) {
                        strW19 = in.swiggy.android.feature.logout.a.w(i28, parcel);
                    } else if (c20 == 3) {
                        zzbcVar = (zzbc) in.swiggy.android.feature.logout.a.v(parcel, i28, zzbc.CREATOR);
                    } else if (c20 == 4) {
                        strW20 = in.swiggy.android.feature.logout.a.w(i28, parcel);
                    } else if (c20 != 5) {
                        in.swiggy.android.feature.logout.a.i0(i28, parcel);
                    } else {
                        jC8 = in.swiggy.android.feature.logout.a.c0(i28, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM25, parcel);
                return new zzbh(strW19, zzbcVar, strW20, jC8);
            case 26:
                int iM26 = in.swiggy.android.feature.logout.a.m0(parcel);
                long jC9 = -2147483648L;
                String strW21 = "";
                String strW22 = strW21;
                String strW23 = strW22;
                String strW24 = strW23;
                boolean zT9 = true;
                boolean zT10 = true;
                int iA24 = 100;
                String strW25 = null;
                String strW26 = null;
                String strW27 = null;
                String strW28 = null;
                String strW29 = null;
                String strW30 = null;
                String strW31 = null;
                Boolean boolValueOf = null;
                ArrayList arrayListY = null;
                String strW32 = null;
                String strW33 = null;
                String strW34 = null;
                long jC10 = 0;
                long jC11 = 0;
                boolean zT11 = false;
                long jC12 = 0;
                long jC13 = 0;
                int iA25 = 0;
                boolean zT12 = false;
                long jC14 = 0;
                boolean zT13 = false;
                long jC15 = 0;
                int iA26 = 0;
                long jC16 = 0;
                while (parcel.dataPosition() < iM26) {
                    int i29 = parcel.readInt();
                    switch ((char) i29) {
                        case 2:
                            strW25 = in.swiggy.android.feature.logout.a.w(i29, parcel);
                            break;
                        case 3:
                            strW26 = in.swiggy.android.feature.logout.a.w(i29, parcel);
                            break;
                        case 4:
                            strW27 = in.swiggy.android.feature.logout.a.w(i29, parcel);
                            break;
                        case 5:
                            strW28 = in.swiggy.android.feature.logout.a.w(i29, parcel);
                            break;
                        case 6:
                            jC10 = in.swiggy.android.feature.logout.a.c0(i29, parcel);
                            break;
                        case 7:
                            jC11 = in.swiggy.android.feature.logout.a.c0(i29, parcel);
                            break;
                        case '\b':
                            strW29 = in.swiggy.android.feature.logout.a.w(i29, parcel);
                            break;
                        case '\t':
                            zT9 = in.swiggy.android.feature.logout.a.T(i29, parcel);
                            break;
                        case '\n':
                            zT11 = in.swiggy.android.feature.logout.a.T(i29, parcel);
                            break;
                        case 11:
                            jC9 = in.swiggy.android.feature.logout.a.c0(i29, parcel);
                            break;
                        case '\f':
                            strW30 = in.swiggy.android.feature.logout.a.w(i29, parcel);
                            break;
                        case '\r':
                            jC12 = in.swiggy.android.feature.logout.a.c0(i29, parcel);
                            break;
                        case 14:
                            jC13 = in.swiggy.android.feature.logout.a.c0(i29, parcel);
                            break;
                        case 15:
                            iA25 = in.swiggy.android.feature.logout.a.a0(i29, parcel);
                            break;
                        case 16:
                            zT10 = in.swiggy.android.feature.logout.a.T(i29, parcel);
                            break;
                        case 17:
                        case 20:
                        case '!':
                        default:
                            in.swiggy.android.feature.logout.a.i0(i29, parcel);
                            break;
                        case 18:
                            zT12 = in.swiggy.android.feature.logout.a.T(i29, parcel);
                            break;
                        case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            strW31 = in.swiggy.android.feature.logout.a.w(i29, parcel);
                            break;
                        case 21:
                            int iE0 = in.swiggy.android.feature.logout.a.e0(i29, parcel);
                            if (iE0 != 0) {
                                in.swiggy.android.feature.logout.a.o0(parcel, iE0, 4);
                                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                            } else {
                                boolValueOf = null;
                            }
                            break;
                        case 22:
                            jC14 = in.swiggy.android.feature.logout.a.c0(i29, parcel);
                            break;
                        case 23:
                            arrayListY = in.swiggy.android.feature.logout.a.y(i29, parcel);
                            break;
                        case 24:
                            strW32 = in.swiggy.android.feature.logout.a.w(i29, parcel);
                            break;
                        case 25:
                            strW21 = in.swiggy.android.feature.logout.a.w(i29, parcel);
                            break;
                        case 26:
                            strW22 = in.swiggy.android.feature.logout.a.w(i29, parcel);
                            break;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            strW33 = in.swiggy.android.feature.logout.a.w(i29, parcel);
                            break;
                        case 28:
                            zT13 = in.swiggy.android.feature.logout.a.T(i29, parcel);
                            break;
                        case 29:
                            jC15 = in.swiggy.android.feature.logout.a.c0(i29, parcel);
                            break;
                        case 30:
                            iA24 = in.swiggy.android.feature.logout.a.a0(i29, parcel);
                            break;
                        case 31:
                            strW23 = in.swiggy.android.feature.logout.a.w(i29, parcel);
                            break;
                        case ' ':
                            iA26 = in.swiggy.android.feature.logout.a.a0(i29, parcel);
                            break;
                        case '\"':
                            jC16 = in.swiggy.android.feature.logout.a.c0(i29, parcel);
                            break;
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            strW34 = in.swiggy.android.feature.logout.a.w(i29, parcel);
                            break;
                        case '$':
                            strW24 = in.swiggy.android.feature.logout.a.w(i29, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM26, parcel);
                return new zzp(strW25, strW26, strW27, strW28, jC10, jC11, strW29, zT9, zT11, jC9, strW30, jC12, jC13, iA25, zT10, zT12, strW31, boolValueOf, jC14, arrayListY, strW32, strW21, strW22, strW33, zT13, jC15, iA24, strW23, iA26, jC16, strW34, strW24);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                int iM27 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA27 = 0;
                int iA28 = 0;
                while (parcel.dataPosition() < iM27) {
                    int i30 = parcel.readInt();
                    char c21 = (char) i30;
                    if (c21 == 1) {
                        iA28 = in.swiggy.android.feature.logout.a.a0(i30, parcel);
                    } else if (c21 == 2) {
                        iA27 = in.swiggy.android.feature.logout.a.a0(i30, parcel);
                    } else if (c21 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i30, parcel);
                    } else {
                        intent = (Intent) in.swiggy.android.feature.logout.a.v(parcel, i30, Intent.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM27, parcel);
                return new zaa(iA28, iA27, intent);
            case 28:
                int iM28 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA29 = 0;
                while (parcel.dataPosition() < iM28) {
                    int i31 = parcel.readInt();
                    char c22 = (char) i31;
                    if (c22 == 1) {
                        iA29 = in.swiggy.android.feature.logout.a.a0(i31, parcel);
                    } else if (c22 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i31, parcel);
                    } else {
                        zatVar = (zat) in.swiggy.android.feature.logout.a.v(parcel, i31, zat.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM28, parcel);
                return new zai(iA29, zatVar);
            default:
                BadgeDrawable$SavedState badgeDrawable$SavedState = new BadgeDrawable$SavedState();
                badgeDrawable$SavedState.f21897c = 255;
                badgeDrawable$SavedState.f21898d = -1;
                badgeDrawable$SavedState.f21896a = parcel.readInt();
                badgeDrawable$SavedState.b = parcel.readInt();
                badgeDrawable$SavedState.f21897c = parcel.readInt();
                badgeDrawable$SavedState.f21898d = parcel.readInt();
                badgeDrawable$SavedState.f21899e = parcel.readInt();
                badgeDrawable$SavedState.f21900f = parcel.readString();
                badgeDrawable$SavedState.f21901g = parcel.readInt();
                badgeDrawable$SavedState.f21903i = parcel.readInt();
                badgeDrawable$SavedState.f21905k = parcel.readInt();
                badgeDrawable$SavedState.f21906l = parcel.readInt();
                badgeDrawable$SavedState.f21907m = parcel.readInt();
                badgeDrawable$SavedState.n = parcel.readInt();
                badgeDrawable$SavedState.f21904j = parcel.readInt() != 0;
                return badgeDrawable$SavedState;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f21078a) {
            case 0:
                return new UserAddress[i2];
            case 1:
                return new LocationSettingsResult[i2];
            case 2:
                return new zzac[i2];
            case 3:
                return new SleepSegmentEvent[i2];
            case 4:
                return new zzaj[i2];
            case 5:
                return new ActivityRecognitionResult[i2];
            case 6:
                return new ActivityTransitionEvent[i2];
            case 7:
                return new ActivityTransitionResult[i2];
            case 8:
                return new DetectedActivity[i2];
            case 9:
                return new LastLocationRequest[i2];
            case 10:
                return new LocationResult[i2];
            case 11:
                return new StreetViewPanoramaOrientation[i2];
            case 12:
                return new StrokeStyle[i2];
            case 13:
                return new Tile[i2];
            case 14:
                return new VisibleRegion[i2];
            case 15:
                return new CircleOptions[i2];
            case 16:
                return new FeatureStyle[i2];
            case 17:
                return new LatLngBounds[i2];
            case 18:
                return new MapStyleOptions[i2];
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new PatternItem[i2];
            case 20:
                return new PolylineOptions[i2];
            case 21:
                return new StreetViewPanoramaCamera[i2];
            case 22:
                return new StreetViewPanoramaLocation[i2];
            case 23:
                return new StreetViewPanoramaOptions[i2];
            case 24:
                return new zzak[i2];
            case 25:
                return new zzbh[i2];
            case 26:
                return new zzp[i2];
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new zaa[i2];
            case 28:
                return new zai[i2];
            default:
                return new BadgeDrawable$SavedState[i2];
        }
    }
}
