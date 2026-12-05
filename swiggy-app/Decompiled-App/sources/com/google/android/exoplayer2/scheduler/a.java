package com.google.android.exoplayer2.scheduler;

import android.accounts.Account;
import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.camera.camera2.internal.l;
import com.google.android.flexbox.FlexboxLayout$LayoutParams;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzee;
import com.google.android.gms.ads.internal.client.zzfr;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzv;
import com.google.android.gms.ads.internal.offline.buffering.zza;
import com.google.android.gms.auth.AccountChangeEvent;
import com.google.android.gms.auth.AccountChangeEventsResponse;
import com.google.android.gms.auth.api.accounttransfer.DeviceMetaData;
import com.google.android.gms.auth.api.accounttransfer.zzo;
import com.google.android.gms.auth.api.accounttransfer.zzs;
import com.google.android.gms.auth.api.accounttransfer.zzu;
import com.google.android.gms.auth.api.accounttransfer.zzw;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenResult;
import com.google.android.gms.auth.api.identity.SavePasswordResult;
import com.google.android.gms.auth.api.identity.SignInPassword;
import com.google.android.gms.auth.api.proxy.ProxyResponse;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.common.images.WebImage;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.common.internal.zax;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.HashSet;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18145a;

    public /* synthetic */ a(int i2) {
        this.f18145a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean zT = false;
        boolean zT2 = false;
        int iA0 = 0;
        int iA1 = 0;
        int iA2 = 0;
        int iA3 = 0;
        int iA4 = 0;
        int iA5 = 0;
        boolean zT3 = false;
        int iA6 = 0;
        int iA7 = 0;
        IBinder iBinderZ = null;
        ArrayList arrayListA = null;
        Scope[] scopeArr = null;
        Account account = null;
        ArrayList arrayListA2 = null;
        Uri uri = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        ArrayList arrayListA3 = null;
        ArrayList arrayListA4 = null;
        String strW = null;
        String strW2 = null;
        PendingIntent pendingIntent = null;
        PendingIntent pendingIntent2 = null;
        String strW3 = null;
        switch (this.f18145a) {
            case 0:
                return new Requirements(parcel.readInt());
            case 1:
                FlexboxLayout$LayoutParams flexboxLayout$LayoutParams = new FlexboxLayout$LayoutParams(0, 0);
                flexboxLayout$LayoutParams.f19953a = 1;
                flexboxLayout$LayoutParams.b = b.DEFAULT_ASPECT_RATIO;
                flexboxLayout$LayoutParams.f19954c = 1.0f;
                flexboxLayout$LayoutParams.f19955d = -1;
                flexboxLayout$LayoutParams.f19956e = -1.0f;
                flexboxLayout$LayoutParams.f19957f = -1;
                flexboxLayout$LayoutParams.f19958g = -1;
                flexboxLayout$LayoutParams.f19959h = 16777215;
                flexboxLayout$LayoutParams.f19960i = 16777215;
                flexboxLayout$LayoutParams.f19953a = parcel.readInt();
                flexboxLayout$LayoutParams.b = parcel.readFloat();
                flexboxLayout$LayoutParams.f19954c = parcel.readFloat();
                flexboxLayout$LayoutParams.f19955d = parcel.readInt();
                flexboxLayout$LayoutParams.f19956e = parcel.readFloat();
                flexboxLayout$LayoutParams.f19957f = parcel.readInt();
                flexboxLayout$LayoutParams.f19958g = parcel.readInt();
                flexboxLayout$LayoutParams.f19959h = parcel.readInt();
                flexboxLayout$LayoutParams.f19960i = parcel.readInt();
                flexboxLayout$LayoutParams.f19961j = parcel.readByte() != 0;
                ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).bottomMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).leftMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).rightMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).topMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).height = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).width = parcel.readInt();
                return flexboxLayout$LayoutParams;
            case 2:
                int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
                IBinder iBinderZ2 = null;
                while (parcel.dataPosition() < iM0) {
                    int i2 = parcel.readInt();
                    char c2 = (char) i2;
                    if (c2 == 1) {
                        zT = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    } else if (c2 == 2) {
                        iBinderZ = in.swiggy.android.feature.logout.a.Z(i2, parcel);
                    } else if (c2 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i2, parcel);
                    } else {
                        iBinderZ2 = in.swiggy.android.feature.logout.a.Z(i2, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM0, parcel);
                return new PublisherAdViewOptions(zT, iBinderZ, iBinderZ2);
            case 3:
                int iM1 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM1) {
                    int i3 = parcel.readInt();
                    if (((char) i3) != 2) {
                        in.swiggy.android.feature.logout.a.i0(i3, parcel);
                    } else {
                        iA7 = in.swiggy.android.feature.logout.a.a0(i3, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM1, parcel);
                return new zzee(iA7);
            case 4:
                int iM2 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA8 = 0;
                String strW4 = null;
                String strW5 = null;
                zze zzeVar = null;
                IBinder iBinderZ3 = null;
                while (parcel.dataPosition() < iM2) {
                    int i4 = parcel.readInt();
                    char c3 = (char) i4;
                    if (c3 == 1) {
                        iA8 = in.swiggy.android.feature.logout.a.a0(i4, parcel);
                    } else if (c3 == 2) {
                        strW4 = in.swiggy.android.feature.logout.a.w(i4, parcel);
                    } else if (c3 == 3) {
                        strW5 = in.swiggy.android.feature.logout.a.w(i4, parcel);
                    } else if (c3 == 4) {
                        zzeVar = (zze) in.swiggy.android.feature.logout.a.v(parcel, i4, zze.CREATOR);
                    } else if (c3 != 5) {
                        in.swiggy.android.feature.logout.a.i0(i4, parcel);
                    } else {
                        iBinderZ3 = in.swiggy.android.feature.logout.a.Z(i4, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM2, parcel);
                return new zze(iA8, strW4, strW5, zzeVar, iBinderZ3);
            case 5:
                int iM3 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA9 = 0;
                while (parcel.dataPosition() < iM3) {
                    int i5 = parcel.readInt();
                    char c4 = (char) i5;
                    if (c4 == 1) {
                        iA6 = in.swiggy.android.feature.logout.a.a0(i5, parcel);
                    } else if (c4 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i5, parcel);
                    } else {
                        iA9 = in.swiggy.android.feature.logout.a.a0(i5, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM3, parcel);
                return new zzfr(iA6, iA9);
            case 6:
                int iM4 = in.swiggy.android.feature.logout.a.m0(parcel);
                boolean zT4 = false;
                boolean zT5 = false;
                while (parcel.dataPosition() < iM4) {
                    int i6 = parcel.readInt();
                    char c5 = (char) i6;
                    if (c5 == 2) {
                        zT3 = in.swiggy.android.feature.logout.a.T(i6, parcel);
                    } else if (c5 == 3) {
                        zT4 = in.swiggy.android.feature.logout.a.T(i6, parcel);
                    } else if (c5 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i6, parcel);
                    } else {
                        zT5 = in.swiggy.android.feature.logout.a.T(i6, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM4, parcel);
                return new zzfw(zT3, zT4, zT5);
            case 7:
                int iM5 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA10 = 0;
                int iA11 = 0;
                boolean zT6 = false;
                int iA12 = 0;
                int iA13 = 0;
                boolean zT7 = false;
                boolean zT8 = false;
                boolean zT9 = false;
                boolean zT10 = false;
                boolean zT11 = false;
                boolean zT12 = false;
                boolean zT13 = false;
                boolean zT14 = false;
                String strW6 = null;
                zzr[] zzrVarArr = null;
                while (parcel.dataPosition() < iM5) {
                    int i7 = parcel.readInt();
                    switch ((char) i7) {
                        case 2:
                            strW6 = in.swiggy.android.feature.logout.a.w(i7, parcel);
                            break;
                        case 3:
                            iA10 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                            break;
                        case 4:
                            iA11 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                            break;
                        case 5:
                            zT6 = in.swiggy.android.feature.logout.a.T(i7, parcel);
                            break;
                        case 6:
                            iA12 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                            break;
                        case 7:
                            iA13 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                            break;
                        case '\b':
                            zzrVarArr = (zzr[]) in.swiggy.android.feature.logout.a.z(parcel, i7, zzr.CREATOR);
                            break;
                        case '\t':
                            zT7 = in.swiggy.android.feature.logout.a.T(i7, parcel);
                            break;
                        case '\n':
                            zT8 = in.swiggy.android.feature.logout.a.T(i7, parcel);
                            break;
                        case 11:
                            zT9 = in.swiggy.android.feature.logout.a.T(i7, parcel);
                            break;
                        case '\f':
                            zT10 = in.swiggy.android.feature.logout.a.T(i7, parcel);
                            break;
                        case '\r':
                            zT11 = in.swiggy.android.feature.logout.a.T(i7, parcel);
                            break;
                        case 14:
                            zT12 = in.swiggy.android.feature.logout.a.T(i7, parcel);
                            break;
                        case 15:
                            zT13 = in.swiggy.android.feature.logout.a.T(i7, parcel);
                            break;
                        case 16:
                            zT14 = in.swiggy.android.feature.logout.a.T(i7, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i7, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM5, parcel);
                return new zzr(strW6, iA10, iA11, zT6, iA12, iA13, zzrVarArr, zT7, zT8, zT9, zT10, zT11, zT12, zT13, zT14);
            case 8:
                int iM6 = in.swiggy.android.feature.logout.a.m0(parcel);
                long jC0 = 0;
                String strW7 = null;
                zze zzeVar2 = null;
                Bundle bundleR = null;
                String strW8 = null;
                String strW9 = null;
                String strW10 = null;
                String strW11 = null;
                while (parcel.dataPosition() < iM6) {
                    int i8 = parcel.readInt();
                    switch ((char) i8) {
                        case 1:
                            strW7 = in.swiggy.android.feature.logout.a.w(i8, parcel);
                            break;
                        case 2:
                            jC0 = in.swiggy.android.feature.logout.a.c0(i8, parcel);
                            break;
                        case 3:
                            zzeVar2 = (zze) in.swiggy.android.feature.logout.a.v(parcel, i8, zze.CREATOR);
                            break;
                        case 4:
                            bundleR = in.swiggy.android.feature.logout.a.r(i8, parcel);
                            break;
                        case 5:
                            strW8 = in.swiggy.android.feature.logout.a.w(i8, parcel);
                            break;
                        case 6:
                            strW9 = in.swiggy.android.feature.logout.a.w(i8, parcel);
                            break;
                        case 7:
                            strW10 = in.swiggy.android.feature.logout.a.w(i8, parcel);
                            break;
                        case '\b':
                            strW11 = in.swiggy.android.feature.logout.a.w(i8, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i8, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM6, parcel);
                return new zzv(strW7, jC0, zzeVar2, bundleR, strW8, strW9, strW10, strW11);
            case 9:
                int iM7 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW12 = null;
                String strW13 = null;
                while (parcel.dataPosition() < iM7) {
                    int i9 = parcel.readInt();
                    char c6 = (char) i9;
                    if (c6 == 1) {
                        strW3 = in.swiggy.android.feature.logout.a.w(i9, parcel);
                    } else if (c6 == 2) {
                        strW12 = in.swiggy.android.feature.logout.a.w(i9, parcel);
                    } else if (c6 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i9, parcel);
                    } else {
                        strW13 = in.swiggy.android.feature.logout.a.w(i9, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM7, parcel);
                return new zza(strW3, strW12, strW13);
            case 10:
                int iM8 = in.swiggy.android.feature.logout.a.m0(parcel);
                HashSet hashSet = new HashSet();
                int iA14 = 0;
                int iA15 = 0;
                ArrayList arrayListA5 = null;
                zzs zzsVar = null;
                while (parcel.dataPosition() < iM8) {
                    int i10 = parcel.readInt();
                    char c7 = (char) i10;
                    if (c7 == 1) {
                        iA14 = in.swiggy.android.feature.logout.a.a0(i10, parcel);
                        hashSet.add(1);
                    } else if (c7 == 2) {
                        arrayListA5 = in.swiggy.android.feature.logout.a.A(parcel, i10, zzu.CREATOR);
                        hashSet.add(2);
                    } else if (c7 == 3) {
                        iA15 = in.swiggy.android.feature.logout.a.a0(i10, parcel);
                        hashSet.add(3);
                    } else if (c7 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i10, parcel);
                    } else {
                        zzsVar = (zzs) in.swiggy.android.feature.logout.a.v(parcel, i10, zzs.CREATOR);
                        hashSet.add(4);
                    }
                }
                if (parcel.dataPosition() == iM8) {
                    return new zzo(hashSet, iA14, arrayListA5, iA15, zzsVar);
                }
                throw new SafeParcelReader$ParseException(l.i(iM8, "Overread allowed size end="), parcel);
            case 11:
                int iM9 = in.swiggy.android.feature.logout.a.m0(parcel);
                HashSet hashSet2 = new HashSet();
                int iA16 = 0;
                zzw zzwVar = null;
                String strW14 = null;
                String strW15 = null;
                String strW16 = null;
                while (parcel.dataPosition() < iM9) {
                    int i11 = parcel.readInt();
                    char c8 = (char) i11;
                    if (c8 == 1) {
                        iA16 = in.swiggy.android.feature.logout.a.a0(i11, parcel);
                        hashSet2.add(1);
                    } else if (c8 == 2) {
                        zzwVar = (zzw) in.swiggy.android.feature.logout.a.v(parcel, i11, zzw.CREATOR);
                        hashSet2.add(2);
                    } else if (c8 == 3) {
                        strW14 = in.swiggy.android.feature.logout.a.w(i11, parcel);
                        hashSet2.add(3);
                    } else if (c8 == 4) {
                        strW15 = in.swiggy.android.feature.logout.a.w(i11, parcel);
                        hashSet2.add(4);
                    } else if (c8 != 5) {
                        in.swiggy.android.feature.logout.a.i0(i11, parcel);
                    } else {
                        strW16 = in.swiggy.android.feature.logout.a.w(i11, parcel);
                        hashSet2.add(5);
                    }
                }
                if (parcel.dataPosition() == iM9) {
                    return new zzu(hashSet2, iA16, zzwVar, strW14, strW15, strW16);
                }
                throw new SafeParcelReader$ParseException(l.i(iM9, "Overread allowed size end="), parcel);
            case 12:
                int iM10 = in.swiggy.android.feature.logout.a.m0(parcel);
                long jC1 = 0;
                int iA17 = 0;
                boolean zT15 = false;
                boolean zT16 = false;
                while (parcel.dataPosition() < iM10) {
                    int i12 = parcel.readInt();
                    char c9 = (char) i12;
                    if (c9 == 1) {
                        iA17 = in.swiggy.android.feature.logout.a.a0(i12, parcel);
                    } else if (c9 == 2) {
                        zT15 = in.swiggy.android.feature.logout.a.T(i12, parcel);
                    } else if (c9 == 3) {
                        jC1 = in.swiggy.android.feature.logout.a.c0(i12, parcel);
                    } else if (c9 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i12, parcel);
                    } else {
                        zT16 = in.swiggy.android.feature.logout.a.T(i12, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM10, parcel);
                return new DeviceMetaData(iA17, zT15, jC1, zT16);
            case 13:
                int iM11 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW17 = null;
                String strW18 = null;
                String strW19 = null;
                ArrayList arrayListY = null;
                GoogleSignInAccount googleSignInAccount = null;
                PendingIntent pendingIntent3 = null;
                while (parcel.dataPosition() < iM11) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 1:
                            strW17 = in.swiggy.android.feature.logout.a.w(i13, parcel);
                            break;
                        case 2:
                            strW18 = in.swiggy.android.feature.logout.a.w(i13, parcel);
                            break;
                        case 3:
                            strW19 = in.swiggy.android.feature.logout.a.w(i13, parcel);
                            break;
                        case 4:
                            arrayListY = in.swiggy.android.feature.logout.a.y(i13, parcel);
                            break;
                        case 5:
                            googleSignInAccount = (GoogleSignInAccount) in.swiggy.android.feature.logout.a.v(parcel, i13, GoogleSignInAccount.CREATOR);
                            break;
                        case 6:
                            pendingIntent3 = (PendingIntent) in.swiggy.android.feature.logout.a.v(parcel, i13, PendingIntent.CREATOR);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i13, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM11, parcel);
                return new AuthorizationResult(strW17, strW18, strW19, arrayListY, googleSignInAccount, pendingIntent3);
            case 14:
                int iM12 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA18 = 0;
                boolean zT17 = false;
                String strW20 = null;
                String strW21 = null;
                String strW22 = null;
                String strW23 = null;
                while (parcel.dataPosition() < iM12) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 1:
                            strW20 = in.swiggy.android.feature.logout.a.w(i14, parcel);
                            break;
                        case 2:
                            strW21 = in.swiggy.android.feature.logout.a.w(i14, parcel);
                            break;
                        case 3:
                            strW22 = in.swiggy.android.feature.logout.a.w(i14, parcel);
                            break;
                        case 4:
                            strW23 = in.swiggy.android.feature.logout.a.w(i14, parcel);
                            break;
                        case 5:
                            zT17 = in.swiggy.android.feature.logout.a.T(i14, parcel);
                            break;
                        case 6:
                            iA18 = in.swiggy.android.feature.logout.a.a0(i14, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i14, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM12, parcel);
                return new GetSignInIntentRequest(strW20, strW21, iA18, strW22, strW23, zT17);
            case 15:
                int iM13 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM13) {
                    int i15 = parcel.readInt();
                    if (((char) i15) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i15, parcel);
                    } else {
                        pendingIntent2 = (PendingIntent) in.swiggy.android.feature.logout.a.v(parcel, i15, PendingIntent.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM13, parcel);
                return new SaveAccountLinkingTokenResult(pendingIntent2);
            case 16:
                int iM14 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM14) {
                    int i16 = parcel.readInt();
                    if (((char) i16) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i16, parcel);
                    } else {
                        pendingIntent = (PendingIntent) in.swiggy.android.feature.logout.a.v(parcel, i16, PendingIntent.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM14, parcel);
                return new SavePasswordResult(pendingIntent);
            case 17:
                int iM15 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW24 = null;
                while (parcel.dataPosition() < iM15) {
                    int i17 = parcel.readInt();
                    char c10 = (char) i17;
                    if (c10 == 1) {
                        strW2 = in.swiggy.android.feature.logout.a.w(i17, parcel);
                    } else if (c10 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i17, parcel);
                    } else {
                        strW24 = in.swiggy.android.feature.logout.a.w(i17, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM15, parcel);
                return new SignInPassword(strW2, strW24);
            case 18:
                int iM16 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA19 = 0;
                int iA20 = 0;
                int iA21 = 0;
                PendingIntent pendingIntent4 = null;
                Bundle bundleR2 = null;
                byte[] bArrS = null;
                while (parcel.dataPosition() < iM16) {
                    int i18 = parcel.readInt();
                    char c11 = (char) i18;
                    if (c11 == 1) {
                        iA20 = in.swiggy.android.feature.logout.a.a0(i18, parcel);
                    } else if (c11 == 2) {
                        pendingIntent4 = (PendingIntent) in.swiggy.android.feature.logout.a.v(parcel, i18, PendingIntent.CREATOR);
                    } else if (c11 == 3) {
                        iA21 = in.swiggy.android.feature.logout.a.a0(i18, parcel);
                    } else if (c11 == 4) {
                        bundleR2 = in.swiggy.android.feature.logout.a.r(i18, parcel);
                    } else if (c11 == 5) {
                        bArrS = in.swiggy.android.feature.logout.a.s(i18, parcel);
                    } else if (c11 != 1000) {
                        in.swiggy.android.feature.logout.a.i0(i18, parcel);
                    } else {
                        iA19 = in.swiggy.android.feature.logout.a.a0(i18, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM16, parcel);
                return new ProxyResponse(iA19, iA20, pendingIntent4, iA21, bundleR2, bArrS);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                int iM17 = in.swiggy.android.feature.logout.a.m0(parcel);
                GoogleSignInOptions googleSignInOptions = null;
                while (parcel.dataPosition() < iM17) {
                    int i19 = parcel.readInt();
                    char c12 = (char) i19;
                    if (c12 == 2) {
                        strW = in.swiggy.android.feature.logout.a.w(i19, parcel);
                    } else if (c12 != 5) {
                        in.swiggy.android.feature.logout.a.i0(i19, parcel);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) in.swiggy.android.feature.logout.a.v(parcel, i19, GoogleSignInOptions.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM17, parcel);
                return new SignInConfiguration(strW, googleSignInOptions);
            case 20:
                int iM18 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA22 = 0;
                boolean zT18 = false;
                boolean zT19 = false;
                boolean zT20 = false;
                ArrayList arrayListA6 = null;
                Account account2 = null;
                String strW25 = null;
                String strW26 = null;
                String strW27 = null;
                while (parcel.dataPosition() < iM18) {
                    int i20 = parcel.readInt();
                    switch ((char) i20) {
                        case 1:
                            iA22 = in.swiggy.android.feature.logout.a.a0(i20, parcel);
                            break;
                        case 2:
                            arrayListA6 = in.swiggy.android.feature.logout.a.A(parcel, i20, Scope.CREATOR);
                            break;
                        case 3:
                            account2 = (Account) in.swiggy.android.feature.logout.a.v(parcel, i20, Account.CREATOR);
                            break;
                        case 4:
                            zT18 = in.swiggy.android.feature.logout.a.T(i20, parcel);
                            break;
                        case 5:
                            zT19 = in.swiggy.android.feature.logout.a.T(i20, parcel);
                            break;
                        case 6:
                            zT20 = in.swiggy.android.feature.logout.a.T(i20, parcel);
                            break;
                        case 7:
                            strW25 = in.swiggy.android.feature.logout.a.w(i20, parcel);
                            break;
                        case '\b':
                            strW26 = in.swiggy.android.feature.logout.a.w(i20, parcel);
                            break;
                        case '\t':
                            arrayListA4 = in.swiggy.android.feature.logout.a.A(parcel, i20, GoogleSignInOptionsExtensionParcelable.CREATOR);
                            break;
                        case '\n':
                            strW27 = in.swiggy.android.feature.logout.a.w(i20, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i20, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM18, parcel);
                return new GoogleSignInOptions(iA22, arrayListA6, account2, zT18, zT19, zT20, strW25, strW26, GoogleSignInOptions.x1(arrayListA4), strW27);
            case 21:
                int iM19 = in.swiggy.android.feature.logout.a.m0(parcel);
                long jC2 = 0;
                int iA23 = 0;
                int iA24 = 0;
                int iA25 = 0;
                String strW28 = null;
                String strW29 = null;
                while (parcel.dataPosition() < iM19) {
                    int i21 = parcel.readInt();
                    switch ((char) i21) {
                        case 1:
                            iA23 = in.swiggy.android.feature.logout.a.a0(i21, parcel);
                            break;
                        case 2:
                            jC2 = in.swiggy.android.feature.logout.a.c0(i21, parcel);
                            break;
                        case 3:
                            strW28 = in.swiggy.android.feature.logout.a.w(i21, parcel);
                            break;
                        case 4:
                            iA24 = in.swiggy.android.feature.logout.a.a0(i21, parcel);
                            break;
                        case 5:
                            iA25 = in.swiggy.android.feature.logout.a.a0(i21, parcel);
                            break;
                        case 6:
                            strW29 = in.swiggy.android.feature.logout.a.w(i21, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i21, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM19, parcel);
                return new AccountChangeEvent(iA23, iA24, iA25, jC2, strW28, strW29);
            case 22:
                int iM20 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM20) {
                    int i22 = parcel.readInt();
                    char c13 = (char) i22;
                    if (c13 == 1) {
                        iA5 = in.swiggy.android.feature.logout.a.a0(i22, parcel);
                    } else if (c13 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i22, parcel);
                    } else {
                        arrayListA3 = in.swiggy.android.feature.logout.a.A(parcel, i22, AccountChangeEvent.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM20, parcel);
                return new AccountChangeEventsResponse(iA5, arrayListA3);
            case 23:
                int iM21 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA26 = 0;
                while (parcel.dataPosition() < iM21) {
                    int i23 = parcel.readInt();
                    char c14 = (char) i23;
                    if (c14 == 1) {
                        iA4 = in.swiggy.android.feature.logout.a.a0(i23, parcel);
                    } else if (c14 == 2) {
                        parcelFileDescriptor = (ParcelFileDescriptor) in.swiggy.android.feature.logout.a.v(parcel, i23, ParcelFileDescriptor.CREATOR);
                    } else if (c14 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i23, parcel);
                    } else {
                        iA26 = in.swiggy.android.feature.logout.a.a0(i23, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM21, parcel);
                return new BitmapTeleporter(iA4, parcelFileDescriptor, iA26);
            case 24:
                int iM22 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA27 = 0;
                int iA28 = 0;
                while (parcel.dataPosition() < iM22) {
                    int i24 = parcel.readInt();
                    char c15 = (char) i24;
                    if (c15 == 1) {
                        iA3 = in.swiggy.android.feature.logout.a.a0(i24, parcel);
                    } else if (c15 == 2) {
                        uri = (Uri) in.swiggy.android.feature.logout.a.v(parcel, i24, Uri.CREATOR);
                    } else if (c15 == 3) {
                        iA27 = in.swiggy.android.feature.logout.a.a0(i24, parcel);
                    } else if (c15 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i24, parcel);
                    } else {
                        iA28 = in.swiggy.android.feature.logout.a.a0(i24, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM22, parcel);
                return new WebImage(iA3, uri, iA27, iA28);
            case 25:
                int iM23 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM23) {
                    int i25 = parcel.readInt();
                    char c16 = (char) i25;
                    if (c16 == 1) {
                        iA2 = in.swiggy.android.feature.logout.a.a0(i25, parcel);
                    } else if (c16 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i25, parcel);
                    } else {
                        arrayListA2 = in.swiggy.android.feature.logout.a.A(parcel, i25, MethodInvocation.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM23, parcel);
                return new TelemetryData(iA2, arrayListA2);
            case 26:
                int iM24 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA29 = 0;
                GoogleSignInAccount googleSignInAccount2 = null;
                while (parcel.dataPosition() < iM24) {
                    int i26 = parcel.readInt();
                    char c17 = (char) i26;
                    if (c17 == 1) {
                        iA1 = in.swiggy.android.feature.logout.a.a0(i26, parcel);
                    } else if (c17 == 2) {
                        account = (Account) in.swiggy.android.feature.logout.a.v(parcel, i26, Account.CREATOR);
                    } else if (c17 == 3) {
                        iA29 = in.swiggy.android.feature.logout.a.a0(i26, parcel);
                    } else if (c17 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i26, parcel);
                    } else {
                        googleSignInAccount2 = (GoogleSignInAccount) in.swiggy.android.feature.logout.a.v(parcel, i26, GoogleSignInAccount.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM24, parcel);
                return new zat(iA1, account, iA29, googleSignInAccount2);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                int iM25 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA30 = 0;
                int iA31 = 0;
                while (parcel.dataPosition() < iM25) {
                    int i27 = parcel.readInt();
                    char c18 = (char) i27;
                    if (c18 == 1) {
                        iA0 = in.swiggy.android.feature.logout.a.a0(i27, parcel);
                    } else if (c18 == 2) {
                        iA30 = in.swiggy.android.feature.logout.a.a0(i27, parcel);
                    } else if (c18 == 3) {
                        iA31 = in.swiggy.android.feature.logout.a.a0(i27, parcel);
                    } else if (c18 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i27, parcel);
                    } else {
                        scopeArr = (Scope[]) in.swiggy.android.feature.logout.a.z(parcel, i27, Scope.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM25, parcel);
                return new zax(iA0, iA30, iA31, scopeArr);
            case 28:
                return new BinderWrapper(parcel);
            default:
                int iM26 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW30 = null;
                String strW31 = null;
                while (parcel.dataPosition() < iM26) {
                    int i28 = parcel.readInt();
                    char c19 = (char) i28;
                    if (c19 == 1) {
                        arrayListA = in.swiggy.android.feature.logout.a.A(parcel, i28, Feature.CREATOR);
                    } else if (c19 == 2) {
                        zT2 = in.swiggy.android.feature.logout.a.T(i28, parcel);
                    } else if (c19 == 3) {
                        strW30 = in.swiggy.android.feature.logout.a.w(i28, parcel);
                    } else if (c19 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i28, parcel);
                    } else {
                        strW31 = in.swiggy.android.feature.logout.a.w(i28, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM26, parcel);
                return new ApiFeatureRequest(arrayListA, zT2, strW30, strW31);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f18145a) {
            case 0:
                return new Requirements[i2];
            case 1:
                return new FlexboxLayout$LayoutParams[i2];
            case 2:
                return new PublisherAdViewOptions[i2];
            case 3:
                return new zzee[i2];
            case 4:
                return new zze[i2];
            case 5:
                return new zzfr[i2];
            case 6:
                return new zzfw[i2];
            case 7:
                return new zzr[i2];
            case 8:
                return new zzv[i2];
            case 9:
                return new zza[i2];
            case 10:
                return new zzo[i2];
            case 11:
                return new zzu[i2];
            case 12:
                return new DeviceMetaData[i2];
            case 13:
                return new AuthorizationResult[i2];
            case 14:
                return new GetSignInIntentRequest[i2];
            case 15:
                return new SaveAccountLinkingTokenResult[i2];
            case 16:
                return new SavePasswordResult[i2];
            case 17:
                return new SignInPassword[i2];
            case 18:
                return new ProxyResponse[i2];
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new SignInConfiguration[i2];
            case 20:
                return new GoogleSignInOptions[i2];
            case 21:
                return new AccountChangeEvent[i2];
            case 22:
                return new AccountChangeEventsResponse[i2];
            case 23:
                return new BitmapTeleporter[i2];
            case 24:
                return new WebImage[i2];
            case 25:
                return new TelemetryData[i2];
            case 26:
                return new zat[i2];
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new zax[i2];
            case 28:
                return new BinderWrapper[i2];
            default:
                return new ApiFeatureRequest[i2];
        }
    }
}
