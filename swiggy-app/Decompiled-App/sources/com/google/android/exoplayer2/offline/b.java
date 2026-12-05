package com.google.android.exoplayer2.offline;

import android.accounts.Account;
import android.app.PendingIntent;
import android.database.CursorWindow;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.internal.client.zzc;
import com.google.android.gms.ads.internal.client.zzex;
import com.google.android.gms.ads.internal.client.zzfp;
import com.google.android.gms.ads.internal.client.zzft;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzt;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.auth.api.accounttransfer.DeviceMetaData;
import com.google.android.gms.auth.api.accounttransfer.zzs;
import com.google.android.gms.auth.api.accounttransfer.zzw;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.auth.api.identity.SignInPassword;
import com.google.android.gms.auth.api.proxy.ProxyRequest;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.common.internal.zzai;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import com.google.mlkit.genai.common.GenAiException;
import java.util.ArrayList;
import java.util.HashSet;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18099a;

    public /* synthetic */ b(int i2) {
        this.f18099a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean zT = false;
        int iA0 = 0;
        int iA1 = 0;
        int iA2 = 0;
        int iA3 = 0;
        int iA4 = 0;
        int iA5 = 0;
        int iA6 = 0;
        int iA7 = 0;
        String strW = null;
        String strW2 = null;
        String strW3 = null;
        GoogleSignInAccount googleSignInAccount = null;
        Bundle bundleR = null;
        SignInPassword signInPassword = null;
        PendingIntent pendingIntent = null;
        String strW4 = null;
        String strW5 = null;
        String strW6 = null;
        switch (this.f18099a) {
            case 0:
                return new StreamKey(parcel);
            case 1:
                return new HlsTrackMetadataEntry(parcel);
            case 2:
                int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM0) {
                    int i2 = parcel.readInt();
                    if (((char) i2) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i2, parcel);
                    } else {
                        zT = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM0, parcel);
                return new AdManagerAdViewOptions(zT);
            case 3:
                int iM1 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW7 = null;
                while (parcel.dataPosition() < iM1) {
                    int i3 = parcel.readInt();
                    char c2 = (char) i3;
                    if (c2 == 1) {
                        strW = in.swiggy.android.feature.logout.a.w(i3, parcel);
                    } else if (c2 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i3, parcel);
                    } else {
                        strW7 = in.swiggy.android.feature.logout.a.w(i3, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM1, parcel);
                return new zzc(strW, strW7);
            case 4:
                int iM2 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA8 = 0;
                while (parcel.dataPosition() < iM2) {
                    int i4 = parcel.readInt();
                    char c3 = (char) i4;
                    if (c3 == 1) {
                        iA7 = in.swiggy.android.feature.logout.a.a0(i4, parcel);
                    } else if (c3 == 2) {
                        iA8 = in.swiggy.android.feature.logout.a.a0(i4, parcel);
                    } else if (c3 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i4, parcel);
                    } else {
                        strW6 = in.swiggy.android.feature.logout.a.w(i4, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM2, parcel);
                return new zzex(iA7, iA8, strW6);
            case 5:
                int iM3 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA9 = 0;
                zzm zzmVar = null;
                while (parcel.dataPosition() < iM3) {
                    int i5 = parcel.readInt();
                    char c4 = (char) i5;
                    if (c4 == 1) {
                        strW5 = in.swiggy.android.feature.logout.a.w(i5, parcel);
                    } else if (c4 == 2) {
                        iA6 = in.swiggy.android.feature.logout.a.a0(i5, parcel);
                    } else if (c4 == 3) {
                        zzmVar = (zzm) in.swiggy.android.feature.logout.a.v(parcel, i5, zzm.CREATOR);
                    } else if (c4 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i5, parcel);
                    } else {
                        iA9 = in.swiggy.android.feature.logout.a.a0(i5, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM3, parcel);
                return new zzfp(strW5, iA6, zzmVar, iA9);
            case 6:
                int iM4 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM4) {
                    int i6 = parcel.readInt();
                    if (((char) i6) != 15) {
                        in.swiggy.android.feature.logout.a.i0(i6, parcel);
                    } else {
                        strW4 = in.swiggy.android.feature.logout.a.w(i6, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM4, parcel);
                return new zzft(strW4);
            case 7:
                int iM5 = in.swiggy.android.feature.logout.a.m0(parcel);
                long jC0 = 0;
                long jC1 = 0;
                int iA10 = 0;
                int iA11 = 0;
                boolean zT2 = false;
                int iA12 = 0;
                boolean zT3 = false;
                boolean zT4 = false;
                int iA13 = 0;
                int iA14 = 0;
                int iA15 = 0;
                Bundle bundleR2 = null;
                ArrayList arrayListY = null;
                String strW8 = null;
                zzft zzftVar = null;
                Location location = null;
                String strW9 = null;
                Bundle bundleR3 = null;
                Bundle bundleR4 = null;
                ArrayList arrayListY2 = null;
                String strW10 = null;
                String strW11 = null;
                zzc zzcVar = null;
                String strW12 = null;
                ArrayList arrayListY3 = null;
                String strW13 = null;
                while (parcel.dataPosition() < iM5) {
                    int i7 = parcel.readInt();
                    switch ((char) i7) {
                        case 1:
                            iA10 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                            break;
                        case 2:
                            jC0 = in.swiggy.android.feature.logout.a.c0(i7, parcel);
                            break;
                        case 3:
                            bundleR2 = in.swiggy.android.feature.logout.a.r(i7, parcel);
                            break;
                        case 4:
                            iA11 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                            break;
                        case 5:
                            arrayListY = in.swiggy.android.feature.logout.a.y(i7, parcel);
                            break;
                        case 6:
                            zT2 = in.swiggy.android.feature.logout.a.T(i7, parcel);
                            break;
                        case 7:
                            iA12 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                            break;
                        case '\b':
                            zT3 = in.swiggy.android.feature.logout.a.T(i7, parcel);
                            break;
                        case '\t':
                            strW8 = in.swiggy.android.feature.logout.a.w(i7, parcel);
                            break;
                        case '\n':
                            zzftVar = (zzft) in.swiggy.android.feature.logout.a.v(parcel, i7, zzft.CREATOR);
                            break;
                        case 11:
                            location = (Location) in.swiggy.android.feature.logout.a.v(parcel, i7, Location.CREATOR);
                            break;
                        case '\f':
                            strW9 = in.swiggy.android.feature.logout.a.w(i7, parcel);
                            break;
                        case '\r':
                            bundleR3 = in.swiggy.android.feature.logout.a.r(i7, parcel);
                            break;
                        case 14:
                            bundleR4 = in.swiggy.android.feature.logout.a.r(i7, parcel);
                            break;
                        case 15:
                            arrayListY2 = in.swiggy.android.feature.logout.a.y(i7, parcel);
                            break;
                        case 16:
                            strW10 = in.swiggy.android.feature.logout.a.w(i7, parcel);
                            break;
                        case 17:
                            strW11 = in.swiggy.android.feature.logout.a.w(i7, parcel);
                            break;
                        case 18:
                            zT4 = in.swiggy.android.feature.logout.a.T(i7, parcel);
                            break;
                        case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            zzcVar = (zzc) in.swiggy.android.feature.logout.a.v(parcel, i7, zzc.CREATOR);
                            break;
                        case 20:
                            iA13 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                            break;
                        case 21:
                            strW12 = in.swiggy.android.feature.logout.a.w(i7, parcel);
                            break;
                        case 22:
                            arrayListY3 = in.swiggy.android.feature.logout.a.y(i7, parcel);
                            break;
                        case 23:
                            iA14 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                            break;
                        case 24:
                            strW13 = in.swiggy.android.feature.logout.a.w(i7, parcel);
                            break;
                        case 25:
                            iA15 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                            break;
                        case 26:
                            jC1 = in.swiggy.android.feature.logout.a.c0(i7, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i7, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM5, parcel);
                return new zzm(iA10, jC0, bundleR2, iA11, arrayListY, zT2, iA12, zT3, strW8, zzftVar, location, strW9, bundleR3, bundleR4, arrayListY2, strW10, strW11, zT4, zzcVar, iA13, strW12, arrayListY3, iA14, strW13, iA15, jC1);
            case 8:
                int iM6 = in.swiggy.android.feature.logout.a.m0(parcel);
                long jC2 = 0;
                int iA16 = 0;
                int iA17 = 0;
                String strW14 = null;
                while (parcel.dataPosition() < iM6) {
                    int i8 = parcel.readInt();
                    char c5 = (char) i8;
                    if (c5 == 1) {
                        iA16 = in.swiggy.android.feature.logout.a.a0(i8, parcel);
                    } else if (c5 == 2) {
                        iA17 = in.swiggy.android.feature.logout.a.a0(i8, parcel);
                    } else if (c5 == 3) {
                        strW14 = in.swiggy.android.feature.logout.a.w(i8, parcel);
                    } else if (c5 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i8, parcel);
                    } else {
                        jC2 = in.swiggy.android.feature.logout.a.c0(i8, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM6, parcel);
                return new zzt(jC2, strW14, iA16, iA17);
            case 9:
                int iM7 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM7) {
                    int i9 = parcel.readInt();
                    if (((char) i9) != 2) {
                        in.swiggy.android.feature.logout.a.i0(i9, parcel);
                    } else {
                        iA5 = in.swiggy.android.feature.logout.a.a0(i9, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM7, parcel);
                return new zzx(iA5);
            case 10:
                int iM8 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA18 = 0;
                int iA19 = 0;
                boolean zT5 = false;
                boolean zT6 = false;
                String strW15 = null;
                while (parcel.dataPosition() < iM8) {
                    int i10 = parcel.readInt();
                    char c6 = (char) i10;
                    if (c6 == 2) {
                        strW15 = in.swiggy.android.feature.logout.a.w(i10, parcel);
                    } else if (c6 == 3) {
                        iA18 = in.swiggy.android.feature.logout.a.a0(i10, parcel);
                    } else if (c6 == 4) {
                        iA19 = in.swiggy.android.feature.logout.a.a0(i10, parcel);
                    } else if (c6 == 5) {
                        zT5 = in.swiggy.android.feature.logout.a.T(i10, parcel);
                    } else if (c6 != 6) {
                        in.swiggy.android.feature.logout.a.i0(i10, parcel);
                    } else {
                        zT6 = in.swiggy.android.feature.logout.a.T(i10, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM8, parcel);
                return new VersionInfoParcel(strW15, iA18, iA19, zT5, zT6);
            case 11:
                int iM9 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA20 = 0;
                ArrayList arrayListY4 = null;
                ArrayList arrayListY5 = null;
                ArrayList arrayListY6 = null;
                ArrayList arrayListY7 = null;
                ArrayList arrayListY8 = null;
                while (parcel.dataPosition() < iM9) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            iA20 = in.swiggy.android.feature.logout.a.a0(i11, parcel);
                            break;
                        case 2:
                            arrayListY4 = in.swiggy.android.feature.logout.a.y(i11, parcel);
                            break;
                        case 3:
                            arrayListY5 = in.swiggy.android.feature.logout.a.y(i11, parcel);
                            break;
                        case 4:
                            arrayListY6 = in.swiggy.android.feature.logout.a.y(i11, parcel);
                            break;
                        case 5:
                            arrayListY7 = in.swiggy.android.feature.logout.a.y(i11, parcel);
                            break;
                        case 6:
                            arrayListY8 = in.swiggy.android.feature.logout.a.y(i11, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i11, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM9, parcel);
                return new zzs(iA20, arrayListY4, arrayListY5, arrayListY6, arrayListY7, arrayListY8);
            case 12:
                int iM10 = in.swiggy.android.feature.logout.a.m0(parcel);
                HashSet hashSet = new HashSet();
                int iA21 = 0;
                int iA22 = 0;
                String strW16 = null;
                byte[] bArrS = null;
                PendingIntent pendingIntent2 = null;
                DeviceMetaData deviceMetaData = null;
                while (parcel.dataPosition() < iM10) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 1:
                            iA21 = in.swiggy.android.feature.logout.a.a0(i12, parcel);
                            hashSet.add(1);
                            break;
                        case 2:
                            strW16 = in.swiggy.android.feature.logout.a.w(i12, parcel);
                            hashSet.add(2);
                            break;
                        case 3:
                            iA22 = in.swiggy.android.feature.logout.a.a0(i12, parcel);
                            hashSet.add(3);
                            break;
                        case 4:
                            bArrS = in.swiggy.android.feature.logout.a.s(i12, parcel);
                            hashSet.add(4);
                            break;
                        case 5:
                            pendingIntent2 = (PendingIntent) in.swiggy.android.feature.logout.a.v(parcel, i12, PendingIntent.CREATOR);
                            hashSet.add(5);
                            break;
                        case 6:
                            deviceMetaData = (DeviceMetaData) in.swiggy.android.feature.logout.a.v(parcel, i12, DeviceMetaData.CREATOR);
                            hashSet.add(6);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i12, parcel);
                            break;
                    }
                }
                if (parcel.dataPosition() == iM10) {
                    return new zzw(hashSet, iA21, strW16, iA22, bArrS, pendingIntent2, deviceMetaData);
                }
                throw new SafeParcelReader$ParseException(l.i(iM10, "Overread allowed size end="), parcel);
            case 13:
                int iM11 = in.swiggy.android.feature.logout.a.m0(parcel);
                boolean zT7 = false;
                boolean zT8 = false;
                boolean zT9 = false;
                ArrayList arrayListA = null;
                String strW17 = null;
                Account account = null;
                String strW18 = null;
                String strW19 = null;
                Bundle bundleR5 = null;
                while (parcel.dataPosition() < iM11) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 1:
                            arrayListA = in.swiggy.android.feature.logout.a.A(parcel, i13, Scope.CREATOR);
                            break;
                        case 2:
                            strW17 = in.swiggy.android.feature.logout.a.w(i13, parcel);
                            break;
                        case 3:
                            zT7 = in.swiggy.android.feature.logout.a.T(i13, parcel);
                            break;
                        case 4:
                            zT8 = in.swiggy.android.feature.logout.a.T(i13, parcel);
                            break;
                        case 5:
                            account = (Account) in.swiggy.android.feature.logout.a.v(parcel, i13, Account.CREATOR);
                            break;
                        case 6:
                            strW18 = in.swiggy.android.feature.logout.a.w(i13, parcel);
                            break;
                        case 7:
                            strW19 = in.swiggy.android.feature.logout.a.w(i13, parcel);
                            break;
                        case '\b':
                            zT9 = in.swiggy.android.feature.logout.a.T(i13, parcel);
                            break;
                        case '\t':
                            bundleR5 = in.swiggy.android.feature.logout.a.r(i13, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i13, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM11, parcel);
                return new AuthorizationRequest(arrayListA, strW17, zT7, zT8, account, strW18, strW19, zT9, bundleR5);
            case 14:
                int iM12 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM12) {
                    int i14 = parcel.readInt();
                    if (((char) i14) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i14, parcel);
                    } else {
                        pendingIntent = (PendingIntent) in.swiggy.android.feature.logout.a.v(parcel, i14, PendingIntent.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM12, parcel);
                return new BeginSignInResult(pendingIntent);
            case 15:
                int iM13 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA23 = 0;
                PendingIntent pendingIntent3 = null;
                String strW20 = null;
                String strW21 = null;
                ArrayList arrayListY9 = null;
                String strW22 = null;
                while (parcel.dataPosition() < iM13) {
                    int i15 = parcel.readInt();
                    switch ((char) i15) {
                        case 1:
                            pendingIntent3 = (PendingIntent) in.swiggy.android.feature.logout.a.v(parcel, i15, PendingIntent.CREATOR);
                            break;
                        case 2:
                            strW20 = in.swiggy.android.feature.logout.a.w(i15, parcel);
                            break;
                        case 3:
                            strW21 = in.swiggy.android.feature.logout.a.w(i15, parcel);
                            break;
                        case 4:
                            arrayListY9 = in.swiggy.android.feature.logout.a.y(i15, parcel);
                            break;
                        case 5:
                            strW22 = in.swiggy.android.feature.logout.a.w(i15, parcel);
                            break;
                        case 6:
                            iA23 = in.swiggy.android.feature.logout.a.a0(i15, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i15, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM13, parcel);
                return new SaveAccountLinkingTokenRequest(pendingIntent3, strW20, strW21, arrayListY9, strW22, iA23);
            case 16:
                int iM14 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW23 = null;
                while (parcel.dataPosition() < iM14) {
                    int i16 = parcel.readInt();
                    char c7 = (char) i16;
                    if (c7 == 1) {
                        signInPassword = (SignInPassword) in.swiggy.android.feature.logout.a.v(parcel, i16, SignInPassword.CREATOR);
                    } else if (c7 == 2) {
                        strW23 = in.swiggy.android.feature.logout.a.w(i16, parcel);
                    } else if (c7 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i16, parcel);
                    } else {
                        iA4 = in.swiggy.android.feature.logout.a.a0(i16, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM14, parcel);
                return new SavePasswordRequest(signInPassword, strW23, iA4);
            case 17:
                int iM15 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW24 = null;
                String strW25 = null;
                String strW26 = null;
                String strW27 = null;
                Uri uri = null;
                String strW28 = null;
                String strW29 = null;
                String strW30 = null;
                PublicKeyCredential publicKeyCredential = null;
                while (parcel.dataPosition() < iM15) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 1:
                            strW24 = in.swiggy.android.feature.logout.a.w(i17, parcel);
                            break;
                        case 2:
                            strW25 = in.swiggy.android.feature.logout.a.w(i17, parcel);
                            break;
                        case 3:
                            strW26 = in.swiggy.android.feature.logout.a.w(i17, parcel);
                            break;
                        case 4:
                            strW27 = in.swiggy.android.feature.logout.a.w(i17, parcel);
                            break;
                        case 5:
                            uri = (Uri) in.swiggy.android.feature.logout.a.v(parcel, i17, Uri.CREATOR);
                            break;
                        case 6:
                            strW28 = in.swiggy.android.feature.logout.a.w(i17, parcel);
                            break;
                        case 7:
                            strW29 = in.swiggy.android.feature.logout.a.w(i17, parcel);
                            break;
                        case '\b':
                            strW30 = in.swiggy.android.feature.logout.a.w(i17, parcel);
                            break;
                        case '\t':
                            publicKeyCredential = (PublicKeyCredential) in.swiggy.android.feature.logout.a.v(parcel, i17, PublicKeyCredential.CREATOR);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i17, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM15, parcel);
                return new SignInCredential(strW24, strW25, strW26, strW27, uri, strW28, strW29, strW30, publicKeyCredential);
            case 18:
                int iM16 = in.swiggy.android.feature.logout.a.m0(parcel);
                long jC3 = 0;
                int iA24 = 0;
                int iA25 = 0;
                String strW31 = null;
                byte[] bArrS2 = null;
                Bundle bundleR6 = null;
                while (parcel.dataPosition() < iM16) {
                    int i18 = parcel.readInt();
                    char c8 = (char) i18;
                    if (c8 == 1) {
                        strW31 = in.swiggy.android.feature.logout.a.w(i18, parcel);
                    } else if (c8 == 2) {
                        iA25 = in.swiggy.android.feature.logout.a.a0(i18, parcel);
                    } else if (c8 == 3) {
                        jC3 = in.swiggy.android.feature.logout.a.c0(i18, parcel);
                    } else if (c8 == 4) {
                        bArrS2 = in.swiggy.android.feature.logout.a.s(i18, parcel);
                    } else if (c8 == 5) {
                        bundleR6 = in.swiggy.android.feature.logout.a.r(i18, parcel);
                    } else if (c8 != 1000) {
                        in.swiggy.android.feature.logout.a.i0(i18, parcel);
                    } else {
                        iA24 = in.swiggy.android.feature.logout.a.a0(i18, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM16, parcel);
                return new ProxyRequest(iA24, strW31, iA25, jC3, bArrS2, bundleR6);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                int iM17 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA26 = 0;
                while (parcel.dataPosition() < iM17) {
                    int i19 = parcel.readInt();
                    char c9 = (char) i19;
                    if (c9 == 1) {
                        iA3 = in.swiggy.android.feature.logout.a.a0(i19, parcel);
                    } else if (c9 == 2) {
                        iA26 = in.swiggy.android.feature.logout.a.a0(i19, parcel);
                    } else if (c9 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i19, parcel);
                    } else {
                        bundleR = in.swiggy.android.feature.logout.a.r(i19, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM17, parcel);
                return new GoogleSignInOptionsExtensionParcelable(iA3, iA26, bundleR);
            case 20:
                int iM18 = in.swiggy.android.feature.logout.a.m0(parcel);
                long jC4 = 0;
                String strW32 = null;
                String strW33 = null;
                String strW34 = null;
                String strW35 = null;
                Uri uri2 = null;
                String strW36 = null;
                String strW37 = null;
                ArrayList arrayListA2 = null;
                String strW38 = null;
                String strW39 = null;
                while (parcel.dataPosition() < iM18) {
                    int i20 = parcel.readInt();
                    switch ((char) i20) {
                        case 2:
                            strW32 = in.swiggy.android.feature.logout.a.w(i20, parcel);
                            break;
                        case 3:
                            strW33 = in.swiggy.android.feature.logout.a.w(i20, parcel);
                            break;
                        case 4:
                            strW34 = in.swiggy.android.feature.logout.a.w(i20, parcel);
                            break;
                        case 5:
                            strW35 = in.swiggy.android.feature.logout.a.w(i20, parcel);
                            break;
                        case 6:
                            uri2 = (Uri) in.swiggy.android.feature.logout.a.v(parcel, i20, Uri.CREATOR);
                            break;
                        case 7:
                            strW36 = in.swiggy.android.feature.logout.a.w(i20, parcel);
                            break;
                        case '\b':
                            jC4 = in.swiggy.android.feature.logout.a.c0(i20, parcel);
                            break;
                        case '\t':
                            strW37 = in.swiggy.android.feature.logout.a.w(i20, parcel);
                            break;
                        case '\n':
                            arrayListA2 = in.swiggy.android.feature.logout.a.A(parcel, i20, Scope.CREATOR);
                            break;
                        case 11:
                            strW38 = in.swiggy.android.feature.logout.a.w(i20, parcel);
                            break;
                        case '\f':
                            strW39 = in.swiggy.android.feature.logout.a.w(i20, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i20, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM18, parcel);
                return new GoogleSignInAccount(strW32, strW33, strW34, strW35, uri2, strW36, jC4, strW37, arrayListA2, strW38, strW39);
            case 21:
                int iM19 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW40 = "";
                String strW41 = "";
                while (parcel.dataPosition() < iM19) {
                    int i21 = parcel.readInt();
                    char c10 = (char) i21;
                    if (c10 == 4) {
                        strW40 = in.swiggy.android.feature.logout.a.w(i21, parcel);
                    } else if (c10 == 7) {
                        googleSignInAccount = (GoogleSignInAccount) in.swiggy.android.feature.logout.a.v(parcel, i21, GoogleSignInAccount.CREATOR);
                    } else if (c10 != '\b') {
                        in.swiggy.android.feature.logout.a.i0(i21, parcel);
                    } else {
                        strW41 = in.swiggy.android.feature.logout.a.w(i21, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM19, parcel);
                return new SignInAccount(strW40, googleSignInAccount, strW41);
            case 22:
                int iM20 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA27 = 0;
                Account account2 = null;
                while (parcel.dataPosition() < iM20) {
                    int i22 = parcel.readInt();
                    char c11 = (char) i22;
                    if (c11 == 1) {
                        iA2 = in.swiggy.android.feature.logout.a.a0(i22, parcel);
                    } else if (c11 == 2) {
                        iA27 = in.swiggy.android.feature.logout.a.a0(i22, parcel);
                    } else if (c11 == 3) {
                        strW3 = in.swiggy.android.feature.logout.a.w(i22, parcel);
                    } else if (c11 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i22, parcel);
                    } else {
                        account2 = (Account) in.swiggy.android.feature.logout.a.v(parcel, i22, Account.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM20, parcel);
                return new AccountChangeEventsRequest(iA2, iA27, strW3, account2);
            case 23:
                int iM21 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA28 = 0;
                boolean zT10 = false;
                boolean zT11 = false;
                String strW42 = null;
                Long lD0 = null;
                ArrayList arrayListY10 = null;
                String strW43 = null;
                while (parcel.dataPosition() < iM21) {
                    int i23 = parcel.readInt();
                    switch ((char) i23) {
                        case 1:
                            iA28 = in.swiggy.android.feature.logout.a.a0(i23, parcel);
                            break;
                        case 2:
                            strW42 = in.swiggy.android.feature.logout.a.w(i23, parcel);
                            break;
                        case 3:
                            lD0 = in.swiggy.android.feature.logout.a.d0(i23, parcel);
                            break;
                        case 4:
                            zT10 = in.swiggy.android.feature.logout.a.T(i23, parcel);
                            break;
                        case 5:
                            zT11 = in.swiggy.android.feature.logout.a.T(i23, parcel);
                            break;
                        case 6:
                            arrayListY10 = in.swiggy.android.feature.logout.a.y(i23, parcel);
                            break;
                        case 7:
                            strW43 = in.swiggy.android.feature.logout.a.w(i23, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i23, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM21, parcel);
                return new TokenData(iA28, strW42, lD0, zT10, zT11, arrayListY10, strW43);
            case 24:
                int iM22 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA29 = 0;
                int iA30 = 0;
                String[] strArrX = null;
                CursorWindow[] cursorWindowArr = null;
                Bundle bundleR7 = null;
                while (parcel.dataPosition() < iM22) {
                    int i24 = parcel.readInt();
                    char c12 = (char) i24;
                    if (c12 == 1) {
                        strArrX = in.swiggy.android.feature.logout.a.x(i24, parcel);
                    } else if (c12 == 2) {
                        cursorWindowArr = (CursorWindow[]) in.swiggy.android.feature.logout.a.z(parcel, i24, CursorWindow.CREATOR);
                    } else if (c12 == 3) {
                        iA30 = in.swiggy.android.feature.logout.a.a0(i24, parcel);
                    } else if (c12 == 4) {
                        bundleR7 = in.swiggy.android.feature.logout.a.r(i24, parcel);
                    } else if (c12 != 1000) {
                        in.swiggy.android.feature.logout.a.i0(i24, parcel);
                    } else {
                        iA29 = in.swiggy.android.feature.logout.a.a0(i24, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM22, parcel);
                DataHolder dataHolder = new DataHolder(iA29, strArrX, cursorWindowArr, iA30, bundleR7);
                dataHolder.f20699c = new Bundle();
                int i25 = 0;
                while (true) {
                    String[] strArr = dataHolder.b;
                    if (i25 >= strArr.length) {
                        CursorWindow[] cursorWindowArr2 = dataHolder.f20700d;
                        dataHolder.f20703g = new int[cursorWindowArr2.length];
                        int numRows = 0;
                        for (int i26 = 0; i26 < cursorWindowArr2.length; i26++) {
                            dataHolder.f20703g[i26] = numRows;
                            numRows += cursorWindowArr2[i26].getNumRows() - (numRows - cursorWindowArr2[i26].getStartPosition());
                        }
                        return dataHolder;
                    }
                    dataHolder.f20699c.putInt(strArr[i25], i25);
                    i25++;
                }
                break;
            case 25:
                int iM23 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM23) {
                    int i27 = parcel.readInt();
                    char c13 = (char) i27;
                    if (c13 == 1) {
                        iA1 = in.swiggy.android.feature.logout.a.a0(i27, parcel);
                    } else if (c13 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i27, parcel);
                    } else {
                        strW2 = in.swiggy.android.feature.logout.a.w(i27, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM23, parcel);
                return new ClientIdentity(iA1, strW2);
            case 26:
                int iM24 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA31 = -1;
                long jC5 = 0;
                long jC6 = 0;
                int iA32 = 0;
                int iA33 = 0;
                int iA34 = 0;
                int iA35 = 0;
                String strW44 = null;
                String strW45 = null;
                while (parcel.dataPosition() < iM24) {
                    int i28 = parcel.readInt();
                    switch ((char) i28) {
                        case 1:
                            iA32 = in.swiggy.android.feature.logout.a.a0(i28, parcel);
                            break;
                        case 2:
                            iA33 = in.swiggy.android.feature.logout.a.a0(i28, parcel);
                            break;
                        case 3:
                            iA34 = in.swiggy.android.feature.logout.a.a0(i28, parcel);
                            break;
                        case 4:
                            jC5 = in.swiggy.android.feature.logout.a.c0(i28, parcel);
                            break;
                        case 5:
                            jC6 = in.swiggy.android.feature.logout.a.c0(i28, parcel);
                            break;
                        case 6:
                            strW44 = in.swiggy.android.feature.logout.a.w(i28, parcel);
                            break;
                        case 7:
                            strW45 = in.swiggy.android.feature.logout.a.w(i28, parcel);
                            break;
                        case '\b':
                            iA35 = in.swiggy.android.feature.logout.a.a0(i28, parcel);
                            break;
                        case '\t':
                            iA31 = in.swiggy.android.feature.logout.a.a0(i28, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i28, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM24, parcel);
                return new MethodInvocation(iA32, iA33, iA34, jC5, jC6, strW44, strW45, iA35, iA31);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                int iM25 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA36 = 0;
                boolean zT12 = false;
                boolean zT13 = false;
                IBinder iBinderZ = null;
                ConnectionResult connectionResult = null;
                while (parcel.dataPosition() < iM25) {
                    int i29 = parcel.readInt();
                    char c14 = (char) i29;
                    if (c14 == 1) {
                        iA36 = in.swiggy.android.feature.logout.a.a0(i29, parcel);
                    } else if (c14 == 2) {
                        iBinderZ = in.swiggy.android.feature.logout.a.Z(i29, parcel);
                    } else if (c14 == 3) {
                        connectionResult = (ConnectionResult) in.swiggy.android.feature.logout.a.v(parcel, i29, ConnectionResult.CREATOR);
                    } else if (c14 == 4) {
                        zT12 = in.swiggy.android.feature.logout.a.T(i29, parcel);
                    } else if (c14 != 5) {
                        in.swiggy.android.feature.logout.a.i0(i29, parcel);
                    } else {
                        zT13 = in.swiggy.android.feature.logout.a.T(i29, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM25, parcel);
                return new zav(iA36, iBinderZ, connectionResult, zT12, zT13);
            case 28:
                int iM26 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM26) {
                    int i30 = parcel.readInt();
                    if (((char) i30) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i30, parcel);
                    } else {
                        iA0 = in.swiggy.android.feature.logout.a.a0(i30, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM26, parcel);
                return new zzai(iA0);
            default:
                int iM27 = in.swiggy.android.feature.logout.a.m0(parcel);
                boolean zT14 = false;
                boolean zT15 = false;
                int iA37 = 0;
                RootTelemetryConfiguration rootTelemetryConfiguration = null;
                int[] iArrU = null;
                int[] iArrU2 = null;
                while (parcel.dataPosition() < iM27) {
                    int i31 = parcel.readInt();
                    switch ((char) i31) {
                        case 1:
                            rootTelemetryConfiguration = (RootTelemetryConfiguration) in.swiggy.android.feature.logout.a.v(parcel, i31, RootTelemetryConfiguration.CREATOR);
                            break;
                        case 2:
                            zT14 = in.swiggy.android.feature.logout.a.T(i31, parcel);
                            break;
                        case 3:
                            zT15 = in.swiggy.android.feature.logout.a.T(i31, parcel);
                            break;
                        case 4:
                            iArrU = in.swiggy.android.feature.logout.a.u(i31, parcel);
                            break;
                        case 5:
                            iA37 = in.swiggy.android.feature.logout.a.a0(i31, parcel);
                            break;
                        case 6:
                            iArrU2 = in.swiggy.android.feature.logout.a.u(i31, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i31, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM27, parcel);
                return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, zT14, zT15, iArrU, iA37, iArrU2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f18099a) {
            case 0:
                return new StreamKey[i2];
            case 1:
                return new HlsTrackMetadataEntry[i2];
            case 2:
                return new AdManagerAdViewOptions[i2];
            case 3:
                return new zzc[i2];
            case 4:
                return new zzex[i2];
            case 5:
                return new zzfp[i2];
            case 6:
                return new zzft[i2];
            case 7:
                return new zzm[i2];
            case 8:
                return new zzt[i2];
            case 9:
                return new zzx[i2];
            case 10:
                return new VersionInfoParcel[i2];
            case 11:
                return new zzs[i2];
            case 12:
                return new zzw[i2];
            case 13:
                return new AuthorizationRequest[i2];
            case 14:
                return new BeginSignInResult[i2];
            case 15:
                return new SaveAccountLinkingTokenRequest[i2];
            case 16:
                return new SavePasswordRequest[i2];
            case 17:
                return new SignInCredential[i2];
            case 18:
                return new ProxyRequest[i2];
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new GoogleSignInOptionsExtensionParcelable[i2];
            case 20:
                return new GoogleSignInAccount[i2];
            case 21:
                return new SignInAccount[i2];
            case 22:
                return new AccountChangeEventsRequest[i2];
            case 23:
                return new TokenData[i2];
            case 24:
                return new DataHolder[i2];
            case 25:
                return new ClientIdentity[i2];
            case 26:
                return new MethodInvocation[i2];
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new zav[i2];
            case 28:
                return new zzai[i2];
            default:
                return new ConnectionTelemetryConfiguration[i2];
        }
    }
}
