package androidx.databinding;

import android.accounts.Account;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import androidx.work.ExistingWorkPolicy;
import androidx.work.multiprocess.parcelable.ParcelableConstraints;
import androidx.work.multiprocess.parcelable.ParcelableData;
import androidx.work.multiprocess.parcelable.ParcelableWorkContinuationImpl;
import androidx.work.multiprocess.parcelable.ParcelableWorkRequest;
import androidx.work.multiprocess.parcelable.ParcelableWorkRequests;
import com.facebook.AccessToken;
import com.facebook.FacebookRequestError;
import com.google.android.gms.appset.zza;
import com.google.android.gms.appset.zzc;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.GetServiceRequest;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.zzj;
import com.google.android.gms.internal.location.zzd;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import java.util.ArrayList;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10131a;

    public /* synthetic */ o(int i2) {
        this.f10131a = i2;
    }

    public static void a(GetServiceRequest getServiceRequest, Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        int i3 = getServiceRequest.f20725a;
        com.facebook.internal.x.d1(parcel, 1, 4);
        parcel.writeInt(i3);
        int i4 = getServiceRequest.b;
        com.facebook.internal.x.d1(parcel, 2, 4);
        parcel.writeInt(i4);
        int i5 = getServiceRequest.f20726c;
        com.facebook.internal.x.d1(parcel, 3, 4);
        parcel.writeInt(i5);
        com.facebook.internal.x.Y0(parcel, 4, getServiceRequest.f20727d, false);
        com.facebook.internal.x.T0(parcel, 5, getServiceRequest.f20728e);
        com.facebook.internal.x.b1(parcel, 6, getServiceRequest.f20729f, i2);
        com.facebook.internal.x.O0(parcel, 7, getServiceRequest.f20730g, false);
        com.facebook.internal.x.X0(parcel, 8, getServiceRequest.f20731h, i2, false);
        com.facebook.internal.x.b1(parcel, 10, getServiceRequest.f20732i, i2);
        com.facebook.internal.x.b1(parcel, 11, getServiceRequest.f20733j, i2);
        boolean z = getServiceRequest.f20734k;
        com.facebook.internal.x.d1(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i6 = getServiceRequest.f20735l;
        com.facebook.internal.x.d1(parcel, 13, 4);
        parcel.writeInt(i6);
        boolean z2 = getServiceRequest.f20736m;
        com.facebook.internal.x.d1(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        com.facebook.internal.x.Y0(parcel, 15, getServiceRequest.n, false);
        com.facebook.internal.x.f1(iE1, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ArrayList arrayList = null;
        ArrayList arrayListA = null;
        Bundle bundleR = null;
        String strW = null;
        String strW2 = null;
        String strW3 = null;
        boolean zT = false;
        int iA0 = 0;
        int iA1 = 0;
        int iA2 = 0;
        int iA3 = 0;
        switch (this.f10131a) {
            case 0:
                return new ObservableBoolean(parcel.readInt() == 1);
            case 1:
                return new ObservableFloat(parcel.readFloat());
            case 2:
                return new ObservableInt(parcel.readInt());
            case 3:
                return new ParcelableConstraints(parcel);
            case 4:
                parcel.getClass();
                return new ParcelableData(parcel);
            case 5:
                ParcelableWorkContinuationImpl parcelableWorkContinuationImpl = new ParcelableWorkContinuationImpl();
                String string = parcel.readInt() == 1 ? parcel.readString() : null;
                ExistingWorkPolicy existingWorkPolicy = ParcelableWorkContinuationImpl.b[parcel.readInt()];
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                ClassLoader classLoader = ParcelableWorkContinuationImpl.class.getClassLoader();
                for (int i3 = 0; i3 < i2; i3++) {
                    arrayList2.add((androidx.work.impl.s) ((ParcelableWorkRequest) parcel.readParcelable(classLoader)).f12884a);
                }
                if (parcel.readInt() == 1) {
                    int i4 = parcel.readInt();
                    arrayList = new ArrayList(i4);
                    for (int i5 = 0; i5 < i4; i5++) {
                        arrayList.add(((ParcelableWorkContinuationImpl) parcel.readParcelable(classLoader)).f12880a);
                    }
                }
                parcelableWorkContinuationImpl.f12880a = new androidx.work.multiprocess.parcelable.a(string, existingWorkPolicy, arrayList2, arrayList);
                return parcelableWorkContinuationImpl;
            case 6:
                return new ParcelableWorkRequest(parcel);
            case 7:
                return new ParcelableWorkRequests(parcel);
            case 8:
                parcel.getClass();
                return new AccessToken(parcel);
            case 9:
                parcel.getClass();
                return new FacebookRequestError(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), null, null, false);
            case 10:
                int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW4 = null;
                while (parcel.dataPosition() < iM0) {
                    int i6 = parcel.readInt();
                    char c2 = (char) i6;
                    if (c2 == 1) {
                        strW3 = in.swiggy.android.feature.logout.a.w(i6, parcel);
                    } else if (c2 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i6, parcel);
                    } else {
                        strW4 = in.swiggy.android.feature.logout.a.w(i6, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM0, parcel);
                return new zza(strW3, strW4);
            case 11:
                int iM1 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM1) {
                    int i7 = parcel.readInt();
                    char c3 = (char) i7;
                    if (c3 == 1) {
                        strW2 = in.swiggy.android.feature.logout.a.w(i7, parcel);
                    } else if (c3 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i7, parcel);
                    } else {
                        iA3 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM1, parcel);
                return new zzc(strW2, iA3);
            case 12:
                int iM2 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM2) {
                    int i8 = parcel.readInt();
                    if (((char) i8) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i8, parcel);
                    } else {
                        iA2 = in.swiggy.android.feature.logout.a.a0(i8, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM2, parcel);
                return new GetPhoneNumberHintIntentRequest(iA2);
            case 13:
                int iM3 = in.swiggy.android.feature.logout.a.m0(parcel);
                PendingIntent pendingIntent = null;
                ConnectionResult connectionResult = null;
                while (parcel.dataPosition() < iM3) {
                    int i9 = parcel.readInt();
                    char c4 = (char) i9;
                    if (c4 == 1) {
                        iA1 = in.swiggy.android.feature.logout.a.a0(i9, parcel);
                    } else if (c4 == 2) {
                        strW = in.swiggy.android.feature.logout.a.w(i9, parcel);
                    } else if (c4 == 3) {
                        pendingIntent = (PendingIntent) in.swiggy.android.feature.logout.a.v(parcel, i9, PendingIntent.CREATOR);
                    } else if (c4 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i9, parcel);
                    } else {
                        connectionResult = (ConnectionResult) in.swiggy.android.feature.logout.a.v(parcel, i9, ConnectionResult.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM3, parcel);
                return new Status(iA1, strW, pendingIntent, connectionResult);
            case 14:
                int iM4 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA4 = 0;
                boolean zT2 = false;
                boolean zT3 = false;
                int iA5 = 0;
                int iA6 = 0;
                while (parcel.dataPosition() < iM4) {
                    int i10 = parcel.readInt();
                    char c5 = (char) i10;
                    if (c5 == 1) {
                        iA4 = in.swiggy.android.feature.logout.a.a0(i10, parcel);
                    } else if (c5 == 2) {
                        zT2 = in.swiggy.android.feature.logout.a.T(i10, parcel);
                    } else if (c5 == 3) {
                        zT3 = in.swiggy.android.feature.logout.a.T(i10, parcel);
                    } else if (c5 == 4) {
                        iA5 = in.swiggy.android.feature.logout.a.a0(i10, parcel);
                    } else if (c5 != 5) {
                        in.swiggy.android.feature.logout.a.i0(i10, parcel);
                    } else {
                        iA6 = in.swiggy.android.feature.logout.a.a0(i10, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM4, parcel);
                return new RootTelemetryConfiguration(iA4, zT2, zT3, iA5, iA6);
            case 15:
                int iM5 = in.swiggy.android.feature.logout.a.m0(parcel);
                Feature[] featureArr = null;
                ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
                while (parcel.dataPosition() < iM5) {
                    int i11 = parcel.readInt();
                    char c6 = (char) i11;
                    if (c6 == 1) {
                        bundleR = in.swiggy.android.feature.logout.a.r(i11, parcel);
                    } else if (c6 == 2) {
                        featureArr = (Feature[]) in.swiggy.android.feature.logout.a.z(parcel, i11, Feature.CREATOR);
                    } else if (c6 == 3) {
                        iA0 = in.swiggy.android.feature.logout.a.a0(i11, parcel);
                    } else if (c6 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i11, parcel);
                    } else {
                        connectionTelemetryConfiguration = (ConnectionTelemetryConfiguration) in.swiggy.android.feature.logout.a.v(parcel, i11, ConnectionTelemetryConfiguration.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM5, parcel);
                zzj zzjVar = new zzj();
                zzjVar.f20816a = bundleR;
                zzjVar.b = featureArr;
                zzjVar.f20817c = iA0;
                zzjVar.f20818d = connectionTelemetryConfiguration;
                return zzjVar;
            case 16:
                int iM6 = in.swiggy.android.feature.logout.a.m0(parcel);
                Bundle bundle = new Bundle();
                Scope[] scopeArr = GetServiceRequest.o;
                Feature[] featureArr2 = GetServiceRequest.p;
                Feature[] featureArr3 = featureArr2;
                String strW5 = null;
                IBinder iBinderZ = null;
                Account account = null;
                String strW6 = null;
                int iA7 = 0;
                int iA8 = 0;
                int iA9 = 0;
                boolean zT4 = false;
                int iA10 = 0;
                boolean zT5 = false;
                while (parcel.dataPosition() < iM6) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 1:
                            iA7 = in.swiggy.android.feature.logout.a.a0(i12, parcel);
                            break;
                        case 2:
                            iA8 = in.swiggy.android.feature.logout.a.a0(i12, parcel);
                            break;
                        case 3:
                            iA9 = in.swiggy.android.feature.logout.a.a0(i12, parcel);
                            break;
                        case 4:
                            strW5 = in.swiggy.android.feature.logout.a.w(i12, parcel);
                            break;
                        case 5:
                            iBinderZ = in.swiggy.android.feature.logout.a.Z(i12, parcel);
                            break;
                        case 6:
                            scopeArr = (Scope[]) in.swiggy.android.feature.logout.a.z(parcel, i12, Scope.CREATOR);
                            break;
                        case 7:
                            bundle = in.swiggy.android.feature.logout.a.r(i12, parcel);
                            break;
                        case '\b':
                            account = (Account) in.swiggy.android.feature.logout.a.v(parcel, i12, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            in.swiggy.android.feature.logout.a.i0(i12, parcel);
                            break;
                        case '\n':
                            featureArr2 = (Feature[]) in.swiggy.android.feature.logout.a.z(parcel, i12, Feature.CREATOR);
                            break;
                        case 11:
                            featureArr3 = (Feature[]) in.swiggy.android.feature.logout.a.z(parcel, i12, Feature.CREATOR);
                            break;
                        case '\f':
                            zT4 = in.swiggy.android.feature.logout.a.T(i12, parcel);
                            break;
                        case '\r':
                            iA10 = in.swiggy.android.feature.logout.a.a0(i12, parcel);
                            break;
                        case 14:
                            zT5 = in.swiggy.android.feature.logout.a.T(i12, parcel);
                            break;
                        case 15:
                            strW6 = in.swiggy.android.feature.logout.a.w(i12, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM6, parcel);
                return new GetServiceRequest(iA7, iA8, iA9, strW5, iBinderZ, scopeArr, bundle, account, featureArr2, featureArr3, zT4, iA10, zT5, strW6);
            case 17:
                int iM7 = in.swiggy.android.feature.logout.a.m0(parcel);
                PendingIntent pendingIntent2 = null;
                String strW7 = null;
                Integer numB0 = null;
                int iA11 = 0;
                int iA12 = 0;
                while (parcel.dataPosition() < iM7) {
                    int i13 = parcel.readInt();
                    char c7 = (char) i13;
                    if (c7 == 1) {
                        iA11 = in.swiggy.android.feature.logout.a.a0(i13, parcel);
                    } else if (c7 == 2) {
                        iA12 = in.swiggy.android.feature.logout.a.a0(i13, parcel);
                    } else if (c7 == 3) {
                        pendingIntent2 = (PendingIntent) in.swiggy.android.feature.logout.a.v(parcel, i13, PendingIntent.CREATOR);
                    } else if (c7 == 4) {
                        strW7 = in.swiggy.android.feature.logout.a.w(i13, parcel);
                    } else if (c7 != 5) {
                        in.swiggy.android.feature.logout.a.i0(i13, parcel);
                    } else {
                        numB0 = in.swiggy.android.feature.logout.a.b0(i13, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM7, parcel);
                return new ConnectionResult(iA11, iA12, pendingIntent2, strW7, numB0);
            case 18:
                int iM8 = in.swiggy.android.feature.logout.a.m0(parcel);
                long jC0 = -1;
                String strW8 = null;
                int iA13 = 0;
                boolean zT6 = false;
                while (parcel.dataPosition() < iM8) {
                    int i14 = parcel.readInt();
                    char c8 = (char) i14;
                    if (c8 == 1) {
                        strW8 = in.swiggy.android.feature.logout.a.w(i14, parcel);
                    } else if (c8 == 2) {
                        iA13 = in.swiggy.android.feature.logout.a.a0(i14, parcel);
                    } else if (c8 == 3) {
                        jC0 = in.swiggy.android.feature.logout.a.c0(i14, parcel);
                    } else if (c8 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i14, parcel);
                    } else {
                        zT6 = in.swiggy.android.feature.logout.a.T(i14, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM8, parcel);
                return new Feature(iA13, jC0, strW8, zT6);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                int iM9 = in.swiggy.android.feature.logout.a.m0(parcel);
                WorkSource workSource = new WorkSource();
                long jC1 = -1;
                int iA14 = 102;
                long jC2 = 3600000;
                String strW9 = null;
                zzd zzdVar = null;
                int iA15 = Integer.MAX_VALUE;
                boolean zT7 = false;
                int iA16 = 0;
                int iA17 = 0;
                boolean zT8 = false;
                long jC3 = 600000;
                long jC4 = 0;
                long jC5 = Long.MAX_VALUE;
                long jC6 = Long.MAX_VALUE;
                float fX = 0.0f;
                while (parcel.dataPosition() < iM9) {
                    int i15 = parcel.readInt();
                    switch ((char) i15) {
                        case 1:
                            iA14 = in.swiggy.android.feature.logout.a.a0(i15, parcel);
                            break;
                        case 2:
                            jC2 = in.swiggy.android.feature.logout.a.c0(i15, parcel);
                            break;
                        case 3:
                            jC3 = in.swiggy.android.feature.logout.a.c0(i15, parcel);
                            break;
                        case 4:
                        default:
                            in.swiggy.android.feature.logout.a.i0(i15, parcel);
                            break;
                        case 5:
                            jC5 = in.swiggy.android.feature.logout.a.c0(i15, parcel);
                            break;
                        case 6:
                            iA15 = in.swiggy.android.feature.logout.a.a0(i15, parcel);
                            break;
                        case 7:
                            fX = in.swiggy.android.feature.logout.a.X(i15, parcel);
                            break;
                        case '\b':
                            jC4 = in.swiggy.android.feature.logout.a.c0(i15, parcel);
                            break;
                        case '\t':
                            zT7 = in.swiggy.android.feature.logout.a.T(i15, parcel);
                            break;
                        case '\n':
                            jC6 = in.swiggy.android.feature.logout.a.c0(i15, parcel);
                            break;
                        case 11:
                            jC1 = in.swiggy.android.feature.logout.a.c0(i15, parcel);
                            break;
                        case '\f':
                            iA16 = in.swiggy.android.feature.logout.a.a0(i15, parcel);
                            break;
                        case '\r':
                            iA17 = in.swiggy.android.feature.logout.a.a0(i15, parcel);
                            break;
                        case 14:
                            strW9 = in.swiggy.android.feature.logout.a.w(i15, parcel);
                            break;
                        case 15:
                            zT8 = in.swiggy.android.feature.logout.a.T(i15, parcel);
                            break;
                        case 16:
                            workSource = (WorkSource) in.swiggy.android.feature.logout.a.v(parcel, i15, WorkSource.CREATOR);
                            break;
                        case 17:
                            zzdVar = (zzd) in.swiggy.android.feature.logout.a.v(parcel, i15, zzd.CREATOR);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM9, parcel);
                return new LocationRequest(iA14, jC2, jC3, jC4, jC5, jC6, iA15, fX, zT7, jC1, iA16, iA17, strW9, zT8, workSource, zzdVar);
            default:
                int iM10 = in.swiggy.android.feature.logout.a.m0(parcel);
                boolean zT9 = false;
                while (parcel.dataPosition() < iM10) {
                    int i16 = parcel.readInt();
                    char c9 = (char) i16;
                    if (c9 == 1) {
                        arrayListA = in.swiggy.android.feature.logout.a.A(parcel, i16, LocationRequest.CREATOR);
                    } else if (c9 == 2) {
                        zT = in.swiggy.android.feature.logout.a.T(i16, parcel);
                    } else if (c9 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i16, parcel);
                    } else {
                        zT9 = in.swiggy.android.feature.logout.a.T(i16, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM10, parcel);
                return new LocationSettingsRequest(arrayListA, zT, zT9);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f10131a) {
            case 0:
                return new ObservableBoolean[i2];
            case 1:
                return new ObservableFloat[i2];
            case 2:
                return new ObservableInt[i2];
            case 3:
                return new ParcelableConstraints[i2];
            case 4:
                return new ParcelableData[i2];
            case 5:
                return new ParcelableWorkContinuationImpl[i2];
            case 6:
                return new ParcelableWorkRequest[i2];
            case 7:
                return new ParcelableWorkRequests[i2];
            case 8:
                return new AccessToken[i2];
            case 9:
                return new FacebookRequestError[i2];
            case 10:
                return new zza[i2];
            case 11:
                return new zzc[i2];
            case 12:
                return new GetPhoneNumberHintIntentRequest[i2];
            case 13:
                return new Status[i2];
            case 14:
                return new RootTelemetryConfiguration[i2];
            case 15:
                return new zzj[i2];
            case 16:
                return new GetServiceRequest[i2];
            case 17:
                return new ConnectionResult[i2];
            case 18:
                return new Feature[i2];
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new LocationRequest[i2];
            default:
                return new LocationSettingsRequest[i2];
        }
    }
}
