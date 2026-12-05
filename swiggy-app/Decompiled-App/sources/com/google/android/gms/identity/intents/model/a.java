package com.google.android.gms.identity.intents.model;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import android.view.View;
import androidx.camera.core.impl.utils.p;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.identity.intents.UserAddressRequest;
import com.google.android.gms.internal.location.zzd;
import com.google.android.gms.internal.location.zzdh;
import com.google.android.gms.internal.maps.zzay;
import com.google.android.gms.location.ActivityTransition;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationSettingsStates;
import com.google.android.gms.location.SleepClassifyEvent;
import com.google.android.gms.location.SleepSegmentRequest;
import com.google.android.gms.location.zzac;
import com.google.android.gms.location.zzaj;
import com.google.android.gms.location.zzb;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.Cap;
import com.google.android.gms.maps.model.FeatureLayerOptions;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PointOfInterest;
import com.google.android.gms.maps.model.StampStyle;
import com.google.android.gms.maps.model.StreetViewPanoramaLink;
import com.google.android.gms.maps.model.StreetViewSource;
import com.google.android.gms.maps.model.StrokeStyle;
import com.google.android.gms.maps.model.StyleSpan;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzbc;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zznk;
import com.google.android.gms.measurement.internal.zzok;
import com.google.android.gms.signin.internal.zag;
import com.google.android.gms.signin.internal.zak;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.genai.common.GenAiException;
import java.util.ArrayList;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21077a;

    public /* synthetic */ a(int i2) {
        this.f21077a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        View view;
        int i2 = this.f21077a;
        double dV = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        long jC0 = 0;
        switch (i2) {
            case 0:
                int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW = null;
                while (parcel.dataPosition() < iM0) {
                    int i3 = parcel.readInt();
                    if (((char) i3) != 2) {
                        in.swiggy.android.feature.logout.a.i0(i3, parcel);
                    } else {
                        strW = in.swiggy.android.feature.logout.a.w(i3, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM0, parcel);
                CountrySpecification countrySpecification = new CountrySpecification();
                countrySpecification.f21064a = strW;
                return countrySpecification;
            case 1:
                int iM1 = in.swiggy.android.feature.logout.a.m0(parcel);
                ArrayList arrayListA = null;
                while (parcel.dataPosition() < iM1) {
                    int i4 = parcel.readInt();
                    if (((char) i4) != 2) {
                        in.swiggy.android.feature.logout.a.i0(i4, parcel);
                    } else {
                        arrayListA = in.swiggy.android.feature.logout.a.A(parcel, i4, CountrySpecification.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM1, parcel);
                UserAddressRequest userAddressRequest = new UserAddressRequest();
                userAddressRequest.f21063a = arrayListA;
                return userAddressRequest;
            case 2:
                int iM2 = in.swiggy.android.feature.logout.a.m0(parcel);
                boolean zT = false;
                boolean zT2 = false;
                boolean zT3 = false;
                boolean zT4 = false;
                boolean zT5 = false;
                boolean zT6 = false;
                while (parcel.dataPosition() < iM2) {
                    int i5 = parcel.readInt();
                    switch ((char) i5) {
                        case 1:
                            zT = in.swiggy.android.feature.logout.a.T(i5, parcel);
                            break;
                        case 2:
                            zT2 = in.swiggy.android.feature.logout.a.T(i5, parcel);
                            break;
                        case 3:
                            zT3 = in.swiggy.android.feature.logout.a.T(i5, parcel);
                            break;
                        case 4:
                            zT4 = in.swiggy.android.feature.logout.a.T(i5, parcel);
                            break;
                        case 5:
                            zT5 = in.swiggy.android.feature.logout.a.T(i5, parcel);
                            break;
                        case 6:
                            zT6 = in.swiggy.android.feature.logout.a.T(i5, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i5, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM2, parcel);
                return new LocationSettingsStates(zT, zT2, zT3, zT4, zT5, zT6);
            case 3:
                int iM3 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA0 = 0;
                int iA1 = 0;
                int iA2 = 0;
                int iA3 = 0;
                int iA4 = 0;
                int iA5 = 0;
                int iA6 = 0;
                boolean zT7 = false;
                int iA7 = 0;
                while (parcel.dataPosition() < iM3) {
                    int i6 = parcel.readInt();
                    switch ((char) i6) {
                        case 1:
                            iA0 = in.swiggy.android.feature.logout.a.a0(i6, parcel);
                            break;
                        case 2:
                            iA1 = in.swiggy.android.feature.logout.a.a0(i6, parcel);
                            break;
                        case 3:
                            iA2 = in.swiggy.android.feature.logout.a.a0(i6, parcel);
                            break;
                        case 4:
                            iA3 = in.swiggy.android.feature.logout.a.a0(i6, parcel);
                            break;
                        case 5:
                            iA4 = in.swiggy.android.feature.logout.a.a0(i6, parcel);
                            break;
                        case 6:
                            iA5 = in.swiggy.android.feature.logout.a.a0(i6, parcel);
                            break;
                        case 7:
                            iA6 = in.swiggy.android.feature.logout.a.a0(i6, parcel);
                            break;
                        case '\b':
                            zT7 = in.swiggy.android.feature.logout.a.T(i6, parcel);
                            break;
                        case '\t':
                            iA7 = in.swiggy.android.feature.logout.a.a0(i6, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i6, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM3, parcel);
                return new SleepClassifyEvent(iA0, iA1, iA2, iA3, iA4, iA5, iA6, zT7, iA7);
            case 4:
                int iM4 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA8 = 0;
                ArrayList arrayListA2 = null;
                while (parcel.dataPosition() < iM4) {
                    int i7 = parcel.readInt();
                    char c2 = (char) i7;
                    if (c2 == 1) {
                        arrayListA2 = in.swiggy.android.feature.logout.a.A(parcel, i7, zzaj.CREATOR);
                    } else if (c2 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i7, parcel);
                    } else {
                        iA8 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM4, parcel);
                return new SleepSegmentRequest(iA8, arrayListA2);
            case 5:
                int iM5 = in.swiggy.android.feature.logout.a.m0(parcel);
                boolean zT8 = false;
                boolean zT9 = false;
                WorkSource workSource = null;
                String strW2 = null;
                int[] iArrU = null;
                String strW3 = null;
                String strW4 = null;
                long jC1 = 0;
                long jC2 = 0;
                while (parcel.dataPosition() < iM5) {
                    int i8 = parcel.readInt();
                    switch ((char) i8) {
                        case 1:
                            jC1 = in.swiggy.android.feature.logout.a.c0(i8, parcel);
                            break;
                        case 2:
                            zT8 = in.swiggy.android.feature.logout.a.T(i8, parcel);
                            break;
                        case 3:
                            workSource = (WorkSource) in.swiggy.android.feature.logout.a.v(parcel, i8, WorkSource.CREATOR);
                            break;
                        case 4:
                            strW2 = in.swiggy.android.feature.logout.a.w(i8, parcel);
                            break;
                        case 5:
                            iArrU = in.swiggy.android.feature.logout.a.u(i8, parcel);
                            break;
                        case 6:
                            zT9 = in.swiggy.android.feature.logout.a.T(i8, parcel);
                            break;
                        case 7:
                            strW3 = in.swiggy.android.feature.logout.a.w(i8, parcel);
                            break;
                        case '\b':
                            jC2 = in.swiggy.android.feature.logout.a.c0(i8, parcel);
                            break;
                        case '\t':
                            strW4 = in.swiggy.android.feature.logout.a.w(i8, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i8, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM5, parcel);
                return new zzb(jC1, zT8, workSource, strW2, iArrU, zT9, strW3, jC2, strW4);
            case 6:
                int iA9 = 0;
                int iM6 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA10 = 0;
                while (parcel.dataPosition() < iM6) {
                    int i9 = parcel.readInt();
                    char c3 = (char) i9;
                    if (c3 == 1) {
                        iA10 = in.swiggy.android.feature.logout.a.a0(i9, parcel);
                    } else if (c3 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i9, parcel);
                    } else {
                        iA9 = in.swiggy.android.feature.logout.a.a0(i9, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM6, parcel);
                return new ActivityTransition(iA10, iA9);
            case 7:
                String strW5 = null;
                int iM7 = in.swiggy.android.feature.logout.a.m0(parcel);
                ArrayList arrayListA3 = null;
                String strW6 = null;
                ArrayList arrayListA4 = null;
                while (parcel.dataPosition() < iM7) {
                    int i10 = parcel.readInt();
                    char c4 = (char) i10;
                    if (c4 == 1) {
                        arrayListA4 = in.swiggy.android.feature.logout.a.A(parcel, i10, ActivityTransition.CREATOR);
                    } else if (c4 == 2) {
                        strW5 = in.swiggy.android.feature.logout.a.w(i10, parcel);
                    } else if (c4 == 3) {
                        arrayListA3 = in.swiggy.android.feature.logout.a.A(parcel, i10, ClientIdentity.CREATOR);
                    } else if (c4 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i10, parcel);
                    } else {
                        strW6 = in.swiggy.android.feature.logout.a.w(i10, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM7, parcel);
                return new ActivityTransitionRequest(strW5, strW6, arrayListA4, arrayListA3);
            case 8:
                int iM8 = in.swiggy.android.feature.logout.a.m0(parcel);
                WorkSource workSource2 = new WorkSource();
                long jC3 = Long.MAX_VALUE;
                long jC4 = Long.MAX_VALUE;
                int iA11 = 0;
                boolean zT10 = false;
                int iA12 = 0;
                String strW7 = null;
                zzd zzdVar = null;
                int iA13 = 102;
                while (parcel.dataPosition() < iM8) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            jC3 = in.swiggy.android.feature.logout.a.c0(i11, parcel);
                            break;
                        case 2:
                            iA11 = in.swiggy.android.feature.logout.a.a0(i11, parcel);
                            break;
                        case 3:
                            iA13 = in.swiggy.android.feature.logout.a.a0(i11, parcel);
                            break;
                        case 4:
                            jC4 = in.swiggy.android.feature.logout.a.c0(i11, parcel);
                            break;
                        case 5:
                            zT10 = in.swiggy.android.feature.logout.a.T(i11, parcel);
                            break;
                        case 6:
                            workSource2 = (WorkSource) in.swiggy.android.feature.logout.a.v(parcel, i11, WorkSource.CREATOR);
                            break;
                        case 7:
                            iA12 = in.swiggy.android.feature.logout.a.a0(i11, parcel);
                            break;
                        case '\b':
                            strW7 = in.swiggy.android.feature.logout.a.w(i11, parcel);
                            break;
                        case '\t':
                            zzdVar = (zzd) in.swiggy.android.feature.logout.a.v(parcel, i11, zzd.CREATOR);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i11, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM8, parcel);
                return new CurrentLocationRequest(jC3, iA11, iA13, jC4, zT10, iA12, strW7, workSource2, zzdVar);
            case 9:
                String strW8 = null;
                int iM9 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW9 = "";
                int iA14 = 0;
                ArrayList arrayListA5 = null;
                while (parcel.dataPosition() < iM9) {
                    int i12 = parcel.readInt();
                    char c5 = (char) i12;
                    if (c5 == 1) {
                        arrayListA5 = in.swiggy.android.feature.logout.a.A(parcel, i12, zzdh.CREATOR);
                    } else if (c5 == 2) {
                        iA14 = in.swiggy.android.feature.logout.a.a0(i12, parcel);
                    } else if (c5 == 3) {
                        strW9 = in.swiggy.android.feature.logout.a.w(i12, parcel);
                    } else if (c5 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i12, parcel);
                    } else {
                        strW8 = in.swiggy.android.feature.logout.a.w(i12, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM9, parcel);
                return new GeofencingRequest(iA14, strW9, strW8, arrayListA5);
            case 10:
                int iM10 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA15 = 1000;
                zzac[] zzacVarArr = null;
                long jC5 = 0;
                int iA16 = 1;
                int iA17 = 1;
                while (parcel.dataPosition() < iM10) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 1:
                            iA16 = in.swiggy.android.feature.logout.a.a0(i13, parcel);
                            break;
                        case 2:
                            iA17 = in.swiggy.android.feature.logout.a.a0(i13, parcel);
                            break;
                        case 3:
                            jC5 = in.swiggy.android.feature.logout.a.c0(i13, parcel);
                            break;
                        case 4:
                            iA15 = in.swiggy.android.feature.logout.a.a0(i13, parcel);
                            break;
                        case 5:
                            zzacVarArr = (zzac[]) in.swiggy.android.feature.logout.a.z(parcel, i13, zzac.CREATOR);
                            break;
                        case 6:
                            in.swiggy.android.feature.logout.a.T(i13, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i13, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM10, parcel);
                return new LocationAvailability(iA15, iA16, iA17, jC5, zzacVarArr);
            case 11:
                float fX = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                int iM11 = in.swiggy.android.feature.logout.a.m0(parcel);
                float fX2 = 0.0f;
                LatLng latLng = null;
                float fX3 = 0.0f;
                while (parcel.dataPosition() < iM11) {
                    int i14 = parcel.readInt();
                    char c6 = (char) i14;
                    if (c6 == 2) {
                        latLng = (LatLng) in.swiggy.android.feature.logout.a.v(parcel, i14, LatLng.CREATOR);
                    } else if (c6 == 3) {
                        fX3 = in.swiggy.android.feature.logout.a.X(i14, parcel);
                    } else if (c6 == 4) {
                        fX = in.swiggy.android.feature.logout.a.X(i14, parcel);
                    } else if (c6 != 5) {
                        in.swiggy.android.feature.logout.a.i0(i14, parcel);
                    } else {
                        fX2 = in.swiggy.android.feature.logout.a.X(i14, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM11, parcel);
                return new CameraPosition(latLng, fX3, fX, fX2);
            case 12:
                int iM12 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA18 = 0;
                while (parcel.dataPosition() < iM12) {
                    int i15 = parcel.readInt();
                    if (((char) i15) != 2) {
                        in.swiggy.android.feature.logout.a.i0(i15, parcel);
                    } else {
                        iA18 = in.swiggy.android.feature.logout.a.a0(i15, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM12, parcel);
                return new StreetViewSource(iA18);
            case 13:
                int iM13 = in.swiggy.android.feature.logout.a.m0(parcel);
                StrokeStyle strokeStyle = null;
                while (parcel.dataPosition() < iM13) {
                    int i16 = parcel.readInt();
                    char c7 = (char) i16;
                    if (c7 == 2) {
                        strokeStyle = (StrokeStyle) in.swiggy.android.feature.logout.a.v(parcel, i16, StrokeStyle.CREATOR);
                    } else if (c7 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i16, parcel);
                    } else {
                        dV = in.swiggy.android.feature.logout.a.V(i16, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM13, parcel);
                return new StyleSpan(strokeStyle, dV);
            case 14:
                int iM14 = in.swiggy.android.feature.logout.a.m0(parcel);
                boolean zT11 = false;
                IBinder iBinderZ = null;
                float fX4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                boolean zT12 = true;
                float fX5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                while (parcel.dataPosition() < iM14) {
                    int i17 = parcel.readInt();
                    char c8 = (char) i17;
                    if (c8 == 2) {
                        iBinderZ = in.swiggy.android.feature.logout.a.Z(i17, parcel);
                    } else if (c8 == 3) {
                        zT11 = in.swiggy.android.feature.logout.a.T(i17, parcel);
                    } else if (c8 == 4) {
                        fX5 = in.swiggy.android.feature.logout.a.X(i17, parcel);
                    } else if (c8 == 5) {
                        zT12 = in.swiggy.android.feature.logout.a.T(i17, parcel);
                    } else if (c8 != 6) {
                        in.swiggy.android.feature.logout.a.i0(i17, parcel);
                    } else {
                        fX4 = in.swiggy.android.feature.logout.a.X(i17, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM14, parcel);
                TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
                tileOverlayOptions.b = true;
                tileOverlayOptions.f21294d = true;
                tileOverlayOptions.f21295e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                tileOverlayOptions.f21292a = zzay.zzc(iBinderZ);
                tileOverlayOptions.b = zT11;
                tileOverlayOptions.f21293c = fX5;
                tileOverlayOptions.f21294d = zT12;
                tileOverlayOptions.f21295e = fX4;
                return tileOverlayOptions;
            case 15:
                int iM15 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA19 = 0;
                IBinder iBinderZ2 = null;
                Float fY = null;
                while (parcel.dataPosition() < iM15) {
                    int i18 = parcel.readInt();
                    char c9 = (char) i18;
                    if (c9 == 2) {
                        iA19 = in.swiggy.android.feature.logout.a.a0(i18, parcel);
                    } else if (c9 == 3) {
                        iBinderZ2 = in.swiggy.android.feature.logout.a.Z(i18, parcel);
                    } else if (c9 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i18, parcel);
                    } else {
                        fY = in.swiggy.android.feature.logout.a.Y(i18, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM15, parcel);
                return new Cap(iA19, iBinderZ2 == null ? null : new com.google.android.gms.maps.model.b(com.google.android.gms.dynamic.b.d(iBinderZ2)), fY);
            case 16:
                String strW10 = null;
                int iM16 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW11 = null;
                while (parcel.dataPosition() < iM16) {
                    int i19 = parcel.readInt();
                    char c10 = (char) i19;
                    if (c10 == 1) {
                        strW11 = in.swiggy.android.feature.logout.a.w(i19, parcel);
                    } else if (c10 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i19, parcel);
                    } else {
                        strW10 = in.swiggy.android.feature.logout.a.w(i19, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM16, parcel);
                return new FeatureLayerOptions(strW11, strW10);
            case 17:
                LatLng latLng2 = null;
                int iM17 = in.swiggy.android.feature.logout.a.m0(parcel);
                LatLngBounds latLngBounds = null;
                IBinder iBinderZ3 = null;
                boolean zT13 = false;
                boolean zT14 = false;
                float fX6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float fX7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float fX8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float fX9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float fX10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float fX11 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float fX12 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                while (parcel.dataPosition() < iM17) {
                    int i20 = parcel.readInt();
                    switch ((char) i20) {
                        case 2:
                            iBinderZ3 = in.swiggy.android.feature.logout.a.Z(i20, parcel);
                            break;
                        case 3:
                            latLng2 = (LatLng) in.swiggy.android.feature.logout.a.v(parcel, i20, LatLng.CREATOR);
                            break;
                        case 4:
                            fX6 = in.swiggy.android.feature.logout.a.X(i20, parcel);
                            break;
                        case 5:
                            fX7 = in.swiggy.android.feature.logout.a.X(i20, parcel);
                            break;
                        case 6:
                            latLngBounds = (LatLngBounds) in.swiggy.android.feature.logout.a.v(parcel, i20, LatLngBounds.CREATOR);
                            break;
                        case 7:
                            fX8 = in.swiggy.android.feature.logout.a.X(i20, parcel);
                            break;
                        case '\b':
                            fX9 = in.swiggy.android.feature.logout.a.X(i20, parcel);
                            break;
                        case '\t':
                            zT13 = in.swiggy.android.feature.logout.a.T(i20, parcel);
                            break;
                        case '\n':
                            fX10 = in.swiggy.android.feature.logout.a.X(i20, parcel);
                            break;
                        case 11:
                            fX11 = in.swiggy.android.feature.logout.a.X(i20, parcel);
                            break;
                        case '\f':
                            fX12 = in.swiggy.android.feature.logout.a.X(i20, parcel);
                            break;
                        case '\r':
                            zT14 = in.swiggy.android.feature.logout.a.T(i20, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i20, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM17, parcel);
                GroundOverlayOptions groundOverlayOptions = new GroundOverlayOptions();
                groundOverlayOptions.f21228h = true;
                groundOverlayOptions.f21229i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                groundOverlayOptions.f21230j = 0.5f;
                groundOverlayOptions.f21231k = 0.5f;
                groundOverlayOptions.f21232l = false;
                groundOverlayOptions.f21222a = new com.google.android.gms.maps.model.b(com.google.android.gms.dynamic.b.d(iBinderZ3));
                groundOverlayOptions.b = latLng2;
                groundOverlayOptions.f21223c = fX6;
                groundOverlayOptions.f21224d = fX7;
                groundOverlayOptions.f21225e = latLngBounds;
                groundOverlayOptions.f21226f = fX8;
                groundOverlayOptions.f21227g = fX9;
                groundOverlayOptions.f21228h = zT13;
                groundOverlayOptions.f21229i = fX10;
                groundOverlayOptions.f21230j = fX11;
                groundOverlayOptions.f21231k = fX12;
                groundOverlayOptions.f21232l = zT14;
                return groundOverlayOptions;
            case 18:
                int iM18 = in.swiggy.android.feature.logout.a.m0(parcel);
                double dV2 = 0.0d;
                while (parcel.dataPosition() < iM18) {
                    int i21 = parcel.readInt();
                    char c11 = (char) i21;
                    if (c11 == 2) {
                        dV = in.swiggy.android.feature.logout.a.V(i21, parcel);
                    } else if (c11 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i21, parcel);
                    } else {
                        dV2 = in.swiggy.android.feature.logout.a.V(i21, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM18, parcel);
                return new LatLng(dV, dV2);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                int iM19 = in.swiggy.android.feature.logout.a.m0(parcel);
                float fX13 = 1.0f;
                float fX14 = 0.5f;
                LatLng latLng3 = null;
                String strW12 = null;
                String strW13 = null;
                IBinder iBinderZ4 = null;
                IBinder iBinderZ5 = null;
                String strW14 = null;
                float fX15 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float fX16 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                boolean zT15 = false;
                boolean zT16 = false;
                boolean zT17 = false;
                float fX17 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float fX18 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float fX19 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                int iA20 = 0;
                int iA21 = 0;
                float fX20 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                while (parcel.dataPosition() < iM19) {
                    int i22 = parcel.readInt();
                    switch ((char) i22) {
                        case 2:
                            latLng3 = (LatLng) in.swiggy.android.feature.logout.a.v(parcel, i22, LatLng.CREATOR);
                            break;
                        case 3:
                            strW12 = in.swiggy.android.feature.logout.a.w(i22, parcel);
                            break;
                        case 4:
                            strW13 = in.swiggy.android.feature.logout.a.w(i22, parcel);
                            break;
                        case 5:
                            iBinderZ4 = in.swiggy.android.feature.logout.a.Z(i22, parcel);
                            break;
                        case 6:
                            fX15 = in.swiggy.android.feature.logout.a.X(i22, parcel);
                            break;
                        case 7:
                            fX16 = in.swiggy.android.feature.logout.a.X(i22, parcel);
                            break;
                        case '\b':
                            zT15 = in.swiggy.android.feature.logout.a.T(i22, parcel);
                            break;
                        case '\t':
                            zT16 = in.swiggy.android.feature.logout.a.T(i22, parcel);
                            break;
                        case '\n':
                            zT17 = in.swiggy.android.feature.logout.a.T(i22, parcel);
                            break;
                        case 11:
                            fX17 = in.swiggy.android.feature.logout.a.X(i22, parcel);
                            break;
                        case '\f':
                            fX14 = in.swiggy.android.feature.logout.a.X(i22, parcel);
                            break;
                        case '\r':
                            fX18 = in.swiggy.android.feature.logout.a.X(i22, parcel);
                            break;
                        case 14:
                            fX13 = in.swiggy.android.feature.logout.a.X(i22, parcel);
                            break;
                        case 15:
                            fX19 = in.swiggy.android.feature.logout.a.X(i22, parcel);
                            break;
                        case 16:
                        default:
                            in.swiggy.android.feature.logout.a.i0(i22, parcel);
                            break;
                        case 17:
                            iA20 = in.swiggy.android.feature.logout.a.a0(i22, parcel);
                            break;
                        case 18:
                            iBinderZ5 = in.swiggy.android.feature.logout.a.Z(i22, parcel);
                            break;
                        case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            iA21 = in.swiggy.android.feature.logout.a.a0(i22, parcel);
                            break;
                        case 20:
                            strW14 = in.swiggy.android.feature.logout.a.w(i22, parcel);
                            break;
                        case 21:
                            fX20 = in.swiggy.android.feature.logout.a.X(i22, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM19, parcel);
                MarkerOptions markerOptions = new MarkerOptions();
                markerOptions.f21239e = 0.5f;
                markerOptions.f21240f = 1.0f;
                markerOptions.f21242h = true;
                markerOptions.f21243i = false;
                markerOptions.f21244j = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                markerOptions.f21245k = 0.5f;
                markerOptions.f21246l = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                markerOptions.f21247m = 1.0f;
                markerOptions.o = 0;
                markerOptions.f21236a = latLng3;
                markerOptions.b = strW12;
                markerOptions.f21237c = strW13;
                if (iBinderZ4 == null) {
                    view = null;
                    markerOptions.f21238d = null;
                } else {
                    view = null;
                    markerOptions.f21238d = new com.google.android.gms.maps.model.b(com.google.android.gms.dynamic.b.d(iBinderZ4));
                }
                markerOptions.f21239e = fX15;
                markerOptions.f21240f = fX16;
                markerOptions.f21241g = zT15;
                markerOptions.f21242h = zT16;
                markerOptions.f21243i = zT17;
                markerOptions.f21244j = fX17;
                markerOptions.f21245k = fX14;
                markerOptions.f21246l = fX18;
                markerOptions.f21247m = fX13;
                markerOptions.n = fX19;
                markerOptions.q = iA21;
                markerOptions.o = iA20;
                com.google.android.gms.dynamic.a aVarD = com.google.android.gms.dynamic.b.d(iBinderZ5);
                markerOptions.p = aVarD == null ? view : (View) com.google.android.gms.dynamic.b.k(aVarD);
                markerOptions.r = strW14;
                markerOptions.s = fX20;
                return markerOptions;
            case 20:
                int iM20 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW15 = null;
                String strW16 = null;
                LatLng latLng4 = null;
                while (parcel.dataPosition() < iM20) {
                    int i23 = parcel.readInt();
                    char c12 = (char) i23;
                    if (c12 == 2) {
                        latLng4 = (LatLng) in.swiggy.android.feature.logout.a.v(parcel, i23, LatLng.CREATOR);
                    } else if (c12 == 3) {
                        strW15 = in.swiggy.android.feature.logout.a.w(i23, parcel);
                    } else if (c12 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i23, parcel);
                    } else {
                        strW16 = in.swiggy.android.feature.logout.a.w(i23, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM20, parcel);
                return new PointOfInterest(latLng4, strW15, strW16);
            case 21:
                int iM21 = in.swiggy.android.feature.logout.a.m0(parcel);
                IBinder iBinderZ6 = null;
                while (parcel.dataPosition() < iM21) {
                    int i24 = parcel.readInt();
                    if (((char) i24) != 2) {
                        in.swiggy.android.feature.logout.a.i0(i24, parcel);
                    } else {
                        iBinderZ6 = in.swiggy.android.feature.logout.a.Z(i24, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM21, parcel);
                return new StampStyle(iBinderZ6);
            case 22:
                int iM22 = in.swiggy.android.feature.logout.a.m0(parcel);
                float fX21 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                String strW17 = null;
                while (parcel.dataPosition() < iM22) {
                    int i25 = parcel.readInt();
                    char c13 = (char) i25;
                    if (c13 == 2) {
                        strW17 = in.swiggy.android.feature.logout.a.w(i25, parcel);
                    } else if (c13 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i25, parcel);
                    } else {
                        fX21 = in.swiggy.android.feature.logout.a.X(i25, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM22, parcel);
                return new StreetViewPanoramaLink(strW17, fX21);
            case 23:
                int iM23 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA22 = 0;
                byte bU = -1;
                byte bU2 = -1;
                CameraPosition cameraPosition = null;
                byte bU3 = -1;
                byte bU4 = -1;
                byte bU5 = -1;
                byte bU6 = -1;
                byte bU7 = -1;
                int iA23 = 0;
                byte bU8 = -1;
                byte bU9 = -1;
                byte bU10 = -1;
                byte bU11 = -1;
                byte bU12 = -1;
                Float fY2 = null;
                Float fY3 = null;
                LatLngBounds latLngBounds2 = null;
                Integer numB0 = null;
                String strW18 = null;
                while (parcel.dataPosition() < iM23) {
                    int i26 = parcel.readInt();
                    switch ((char) i26) {
                        case 2:
                            bU = in.swiggy.android.feature.logout.a.U(i26, parcel);
                            break;
                        case 3:
                            bU2 = in.swiggy.android.feature.logout.a.U(i26, parcel);
                            break;
                        case 4:
                            iA23 = in.swiggy.android.feature.logout.a.a0(i26, parcel);
                            break;
                        case 5:
                            cameraPosition = (CameraPosition) in.swiggy.android.feature.logout.a.v(parcel, i26, CameraPosition.CREATOR);
                            break;
                        case 6:
                            bU3 = in.swiggy.android.feature.logout.a.U(i26, parcel);
                            break;
                        case 7:
                            bU4 = in.swiggy.android.feature.logout.a.U(i26, parcel);
                            break;
                        case '\b':
                            bU5 = in.swiggy.android.feature.logout.a.U(i26, parcel);
                            break;
                        case '\t':
                            bU6 = in.swiggy.android.feature.logout.a.U(i26, parcel);
                            break;
                        case '\n':
                            bU7 = in.swiggy.android.feature.logout.a.U(i26, parcel);
                            break;
                        case 11:
                            bU8 = in.swiggy.android.feature.logout.a.U(i26, parcel);
                            break;
                        case '\f':
                            bU9 = in.swiggy.android.feature.logout.a.U(i26, parcel);
                            break;
                        case '\r':
                        case 22:
                        default:
                            in.swiggy.android.feature.logout.a.i0(i26, parcel);
                            break;
                        case 14:
                            bU10 = in.swiggy.android.feature.logout.a.U(i26, parcel);
                            break;
                        case 15:
                            bU11 = in.swiggy.android.feature.logout.a.U(i26, parcel);
                            break;
                        case 16:
                            fY2 = in.swiggy.android.feature.logout.a.Y(i26, parcel);
                            break;
                        case 17:
                            fY3 = in.swiggy.android.feature.logout.a.Y(i26, parcel);
                            break;
                        case 18:
                            latLngBounds2 = (LatLngBounds) in.swiggy.android.feature.logout.a.v(parcel, i26, LatLngBounds.CREATOR);
                            break;
                        case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            bU12 = in.swiggy.android.feature.logout.a.U(i26, parcel);
                            break;
                        case 20:
                            numB0 = in.swiggy.android.feature.logout.a.b0(i26, parcel);
                            break;
                        case 21:
                            strW18 = in.swiggy.android.feature.logout.a.w(i26, parcel);
                            break;
                        case 23:
                            iA22 = in.swiggy.android.feature.logout.a.a0(i26, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM23, parcel);
                GoogleMapOptions googleMapOptions = new GoogleMapOptions();
                googleMapOptions.f21169c = -1;
                googleMapOptions.n = null;
                googleMapOptions.o = null;
                googleMapOptions.p = null;
                googleMapOptions.r = null;
                googleMapOptions.s = null;
                googleMapOptions.f21168a = p.X(bU);
                googleMapOptions.b = p.X(bU2);
                googleMapOptions.f21169c = iA23;
                googleMapOptions.f21170d = cameraPosition;
                googleMapOptions.f21171e = p.X(bU3);
                googleMapOptions.f21172f = p.X(bU4);
                googleMapOptions.f21173g = p.X(bU5);
                googleMapOptions.f21174h = p.X(bU6);
                googleMapOptions.f21175i = p.X(bU7);
                googleMapOptions.f21176j = p.X(bU8);
                googleMapOptions.f21177k = p.X(bU9);
                googleMapOptions.f21178l = p.X(bU10);
                googleMapOptions.f21179m = p.X(bU11);
                googleMapOptions.n = fY2;
                googleMapOptions.o = fY3;
                googleMapOptions.p = latLngBounds2;
                googleMapOptions.q = p.X(bU12);
                googleMapOptions.r = numB0;
                googleMapOptions.s = strW18;
                googleMapOptions.t = iA22;
                return googleMapOptions;
            case 24:
                int iM24 = in.swiggy.android.feature.logout.a.m0(parcel);
                long jC6 = 0;
                long jC7 = 0;
                long jC8 = 0;
                String strW19 = null;
                String strW20 = null;
                zzok zzokVar = null;
                boolean zT18 = false;
                String strW21 = null;
                zzbh zzbhVar = null;
                zzbh zzbhVar2 = null;
                zzbh zzbhVar3 = null;
                while (parcel.dataPosition() < iM24) {
                    int i27 = parcel.readInt();
                    switch ((char) i27) {
                        case 2:
                            strW19 = in.swiggy.android.feature.logout.a.w(i27, parcel);
                            break;
                        case 3:
                            strW20 = in.swiggy.android.feature.logout.a.w(i27, parcel);
                            break;
                        case 4:
                            zzokVar = (zzok) in.swiggy.android.feature.logout.a.v(parcel, i27, zzok.CREATOR);
                            break;
                        case 5:
                            jC6 = in.swiggy.android.feature.logout.a.c0(i27, parcel);
                            break;
                        case 6:
                            zT18 = in.swiggy.android.feature.logout.a.T(i27, parcel);
                            break;
                        case 7:
                            strW21 = in.swiggy.android.feature.logout.a.w(i27, parcel);
                            break;
                        case '\b':
                            zzbhVar = (zzbh) in.swiggy.android.feature.logout.a.v(parcel, i27, zzbh.CREATOR);
                            break;
                        case '\t':
                            jC7 = in.swiggy.android.feature.logout.a.c0(i27, parcel);
                            break;
                        case '\n':
                            zzbhVar2 = (zzbh) in.swiggy.android.feature.logout.a.v(parcel, i27, zzbh.CREATOR);
                            break;
                        case 11:
                            jC8 = in.swiggy.android.feature.logout.a.c0(i27, parcel);
                            break;
                        case '\f':
                            zzbhVar3 = (zzbh) in.swiggy.android.feature.logout.a.v(parcel, i27, zzbh.CREATOR);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i27, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM24, parcel);
                return new zzaf(strW19, strW20, zzokVar, jC6, zT18, strW21, zzbhVar, jC7, zzbhVar2, jC8, zzbhVar3);
            case 25:
                int iM25 = in.swiggy.android.feature.logout.a.m0(parcel);
                Bundle bundleR = null;
                while (parcel.dataPosition() < iM25) {
                    int i28 = parcel.readInt();
                    if (((char) i28) != 2) {
                        in.swiggy.android.feature.logout.a.i0(i28, parcel);
                    } else {
                        bundleR = in.swiggy.android.feature.logout.a.r(i28, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM25, parcel);
                return new zzbc(bundleR);
            case 26:
                int iM26 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA24 = 0;
                String strW22 = null;
                while (parcel.dataPosition() < iM26) {
                    int i29 = parcel.readInt();
                    char c14 = (char) i29;
                    if (c14 == 1) {
                        strW22 = in.swiggy.android.feature.logout.a.w(i29, parcel);
                    } else if (c14 == 2) {
                        jC0 = in.swiggy.android.feature.logout.a.c0(i29, parcel);
                    } else if (c14 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i29, parcel);
                    } else {
                        iA24 = in.swiggy.android.feature.logout.a.a0(i29, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM26, parcel);
                return new zznk(iA24, strW22, jC0);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                int iM27 = in.swiggy.android.feature.logout.a.m0(parcel);
                long jC9 = 0;
                int iA25 = 0;
                String strW23 = null;
                Long lD0 = null;
                Float fY4 = null;
                String strW24 = null;
                String strW25 = null;
                Double dW = null;
                while (parcel.dataPosition() < iM27) {
                    int i30 = parcel.readInt();
                    switch ((char) i30) {
                        case 1:
                            iA25 = in.swiggy.android.feature.logout.a.a0(i30, parcel);
                            break;
                        case 2:
                            strW23 = in.swiggy.android.feature.logout.a.w(i30, parcel);
                            break;
                        case 3:
                            jC9 = in.swiggy.android.feature.logout.a.c0(i30, parcel);
                            break;
                        case 4:
                            lD0 = in.swiggy.android.feature.logout.a.d0(i30, parcel);
                            break;
                        case 5:
                            fY4 = in.swiggy.android.feature.logout.a.Y(i30, parcel);
                            break;
                        case 6:
                            strW24 = in.swiggy.android.feature.logout.a.w(i30, parcel);
                            break;
                        case 7:
                            strW25 = in.swiggy.android.feature.logout.a.w(i30, parcel);
                            break;
                        case '\b':
                            dW = in.swiggy.android.feature.logout.a.W(i30, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i30, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM27, parcel);
                return new zzok(iA25, strW23, jC9, lD0, fY4, strW24, strW25, dW);
            case 28:
                int iM28 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW26 = null;
                ArrayList arrayListY = null;
                while (parcel.dataPosition() < iM28) {
                    int i31 = parcel.readInt();
                    char c15 = (char) i31;
                    if (c15 == 1) {
                        arrayListY = in.swiggy.android.feature.logout.a.y(i31, parcel);
                    } else if (c15 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i31, parcel);
                    } else {
                        strW26 = in.swiggy.android.feature.logout.a.w(i31, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM28, parcel);
                return new zag(strW26, arrayListY);
            default:
                int iM29 = in.swiggy.android.feature.logout.a.m0(parcel);
                zav zavVar = null;
                int iA26 = 0;
                ConnectionResult connectionResult = null;
                while (parcel.dataPosition() < iM29) {
                    int i32 = parcel.readInt();
                    char c16 = (char) i32;
                    if (c16 == 1) {
                        iA26 = in.swiggy.android.feature.logout.a.a0(i32, parcel);
                    } else if (c16 == 2) {
                        connectionResult = (ConnectionResult) in.swiggy.android.feature.logout.a.v(parcel, i32, ConnectionResult.CREATOR);
                    } else if (c16 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i32, parcel);
                    } else {
                        zavVar = (zav) in.swiggy.android.feature.logout.a.v(parcel, i32, zav.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM29, parcel);
                return new zak(iA26, connectionResult, zavVar);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        switch (this.f21077a) {
            case 0:
                return new CountrySpecification[i2];
            case 1:
                return new UserAddressRequest[i2];
            case 2:
                return new LocationSettingsStates[i2];
            case 3:
                return new SleepClassifyEvent[i2];
            case 4:
                return new SleepSegmentRequest[i2];
            case 5:
                return new zzb[i2];
            case 6:
                return new ActivityTransition[i2];
            case 7:
                return new ActivityTransitionRequest[i2];
            case 8:
                return new CurrentLocationRequest[i2];
            case 9:
                return new GeofencingRequest[i2];
            case 10:
                return new LocationAvailability[i2];
            case 11:
                return new CameraPosition[i2];
            case 12:
                return new StreetViewSource[i2];
            case 13:
                return new StyleSpan[i2];
            case 14:
                return new TileOverlayOptions[i2];
            case 15:
                return new Cap[i2];
            case 16:
                return new FeatureLayerOptions[i2];
            case 17:
                return new GroundOverlayOptions[i2];
            case 18:
                return new LatLng[i2];
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new MarkerOptions[i2];
            case 20:
                return new PointOfInterest[i2];
            case 21:
                return new StampStyle[i2];
            case 22:
                return new StreetViewPanoramaLink[i2];
            case 23:
                return new GoogleMapOptions[i2];
            case 24:
                return new zzaf[i2];
            case 25:
                return new zzbc[i2];
            case 26:
                return new zznk[i2];
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new zzok[i2];
            case 28:
                return new zag[i2];
            default:
                return new zak[i2];
        }
    }
}
