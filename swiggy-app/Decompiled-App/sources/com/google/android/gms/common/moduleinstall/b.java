package com.google.android.gms.common.moduleinstall;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.FavaDiagnosticsEntity;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import com.google.android.gms.common.server.converter.zac;
import com.google.android.gms.common.server.response.FastJsonResponse$Field;
import com.google.android.gms.common.server.response.zal;
import com.google.android.gms.common.server.response.zam;
import com.google.android.gms.common.zzp;
import com.google.android.gms.common.zzt;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsClientOutputs;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse;
import com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.FidoAppIdExtension;
import com.google.android.gms.fido.fido2.api.common.FidoCredentialDetails;
import com.google.android.gms.fido.fido2.api.common.GoogleThirdPartyPaymentExtension;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialParameters;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity;
import com.google.android.gms.fido.fido2.api.common.TokenBinding;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethodExtension;
import com.google.android.gms.fido.fido2.api.common.UvmEntry;
import com.google.android.gms.fido.fido2.api.common.zzab;
import com.google.android.gms.fido.fido2.api.common.zzad;
import com.google.android.gms.fido.fido2.api.common.zzag;
import com.google.android.gms.fido.fido2.api.common.zzai;
import com.google.android.gms.fido.fido2.api.common.zzax;
import com.google.android.gms.fido.fido2.api.common.zzay;
import com.google.android.gms.fido.fido2.api.common.zzf;
import com.google.android.gms.fido.fido2.api.common.zzq;
import com.google.android.gms.fido.fido2.api.common.zzs;
import com.google.android.gms.fido.fido2.api.common.zzu;
import com.google.android.gms.fido.fido2.api.common.zzz;
import com.google.android.gms.fido.u2f.api.common.ChannelIdValue;
import com.google.android.gms.fido.u2f.api.common.ErrorCode;
import com.google.android.gms.fido.u2f.api.common.KeyHandle;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.fido.u2f.api.common.RegisterRequestParams;
import com.google.android.gms.fido.u2f.api.common.RegisteredKey;
import com.google.android.gms.fido.u2f.api.common.SignResponseData;
import com.google.mlkit.genai.common.GenAiException;
import java.util.ArrayList;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20835a;

    public /* synthetic */ b(int i2) {
        this.f20835a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        long jC0 = 0;
        int iA0 = 0;
        int iA1 = 0;
        boolean zT = false;
        int iA2 = 0;
        int iA3 = 0;
        boolean zT2 = false;
        boolean zT3 = false;
        int iA4 = 0;
        int iA5 = 0;
        int iA6 = 0;
        PendingIntent pendingIntent = null;
        byte[] bArrS = null;
        KeyHandle keyHandle = null;
        byte[] bArrS2 = null;
        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = null;
        String strW = null;
        byte[] bArrS3 = null;
        String strW2 = null;
        String strW3 = null;
        String strW4 = null;
        byte[][] bArrT = null;
        String strW5 = null;
        String strW6 = null;
        String strW7 = null;
        String strW8 = null;
        ArrayList arrayListA = null;
        switch (this.f20835a) {
            case 0:
                int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM0) {
                    int i2 = parcel.readInt();
                    if (((char) i2) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i2, parcel);
                    } else {
                        pendingIntent = (PendingIntent) in.swiggy.android.feature.logout.a.v(parcel, i2, PendingIntent.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM0, parcel);
                return new ModuleInstallIntentResponse(pendingIntent);
            case 1:
                int iM1 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA7 = 0;
                int iA8 = 0;
                int iA9 = 0;
                Long lD0 = null;
                Long lD1 = null;
                while (parcel.dataPosition() < iM1) {
                    int i3 = parcel.readInt();
                    char c2 = (char) i3;
                    if (c2 == 1) {
                        iA7 = in.swiggy.android.feature.logout.a.a0(i3, parcel);
                    } else if (c2 == 2) {
                        iA8 = in.swiggy.android.feature.logout.a.a0(i3, parcel);
                    } else if (c2 == 3) {
                        lD0 = in.swiggy.android.feature.logout.a.d0(i3, parcel);
                    } else if (c2 == 4) {
                        lD1 = in.swiggy.android.feature.logout.a.d0(i3, parcel);
                    } else if (c2 != 5) {
                        in.swiggy.android.feature.logout.a.i0(i3, parcel);
                    } else {
                        iA9 = in.swiggy.android.feature.logout.a.a0(i3, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM1, parcel);
                return new ModuleInstallStatusUpdate(iA7, iA8, lD0, lD1, iA9);
            case 2:
                int iM2 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM2) {
                    int i4 = parcel.readInt();
                    char c3 = (char) i4;
                    if (c3 == 1) {
                        iA0 = in.swiggy.android.feature.logout.a.a0(i4, parcel);
                    } else if (c3 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i4, parcel);
                    } else {
                        arrayListA = in.swiggy.android.feature.logout.a.A(parcel, i4, zac.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM2, parcel);
                return new StringToIntConverter(iA0, arrayListA);
            case 3:
                int iM3 = in.swiggy.android.feature.logout.a.m0(parcel);
                FastJsonResponse$Field fastJsonResponse$Field = null;
                while (parcel.dataPosition() < iM3) {
                    int i5 = parcel.readInt();
                    char c4 = (char) i5;
                    if (c4 == 1) {
                        iA6 = in.swiggy.android.feature.logout.a.a0(i5, parcel);
                    } else if (c4 == 2) {
                        strW8 = in.swiggy.android.feature.logout.a.w(i5, parcel);
                    } else if (c4 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i5, parcel);
                    } else {
                        fastJsonResponse$Field = (FastJsonResponse$Field) in.swiggy.android.feature.logout.a.v(parcel, i5, FastJsonResponse$Field.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM3, parcel);
                return new zam(fastJsonResponse$Field, strW8, iA6);
            case 4:
                int iM4 = in.swiggy.android.feature.logout.a.m0(parcel);
                ArrayList arrayListA2 = null;
                while (parcel.dataPosition() < iM4) {
                    int i6 = parcel.readInt();
                    char c5 = (char) i6;
                    if (c5 == 1) {
                        iA5 = in.swiggy.android.feature.logout.a.a0(i6, parcel);
                    } else if (c5 == 2) {
                        strW7 = in.swiggy.android.feature.logout.a.w(i6, parcel);
                    } else if (c5 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i6, parcel);
                    } else {
                        arrayListA2 = in.swiggy.android.feature.logout.a.A(parcel, i6, zam.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM4, parcel);
                return new zal(iA5, strW7, arrayListA2);
            case 5:
                int iM5 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA10 = 0;
                while (parcel.dataPosition() < iM5) {
                    int i7 = parcel.readInt();
                    char c6 = (char) i7;
                    if (c6 == 1) {
                        iA4 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                    } else if (c6 == 2) {
                        strW6 = in.swiggy.android.feature.logout.a.w(i7, parcel);
                    } else if (c6 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i7, parcel);
                    } else {
                        iA10 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM5, parcel);
                return new FavaDiagnosticsEntity(iA4, strW6, iA10);
            case 6:
                int iM6 = in.swiggy.android.feature.logout.a.m0(parcel);
                boolean zT4 = false;
                boolean zT5 = false;
                boolean zT6 = false;
                boolean zT7 = false;
                boolean zT8 = false;
                String strW9 = null;
                IBinder iBinderZ = null;
                while (parcel.dataPosition() < iM6) {
                    int i8 = parcel.readInt();
                    switch ((char) i8) {
                        case 1:
                            strW9 = in.swiggy.android.feature.logout.a.w(i8, parcel);
                            break;
                        case 2:
                            zT4 = in.swiggy.android.feature.logout.a.T(i8, parcel);
                            break;
                        case 3:
                            zT5 = in.swiggy.android.feature.logout.a.T(i8, parcel);
                            break;
                        case 4:
                            iBinderZ = in.swiggy.android.feature.logout.a.Z(i8, parcel);
                            break;
                        case 5:
                            zT6 = in.swiggy.android.feature.logout.a.T(i8, parcel);
                            break;
                        case 6:
                            zT7 = in.swiggy.android.feature.logout.a.T(i8, parcel);
                            break;
                        case 7:
                        default:
                            in.swiggy.android.feature.logout.a.i0(i8, parcel);
                            break;
                        case '\b':
                            zT8 = in.swiggy.android.feature.logout.a.T(i8, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM6, parcel);
                return new zzp(strW9, zT4, zT5, iBinderZ, zT6, zT7, zT8);
            case 7:
                int iM7 = in.swiggy.android.feature.logout.a.m0(parcel);
                boolean zT9 = false;
                IBinder iBinderZ2 = null;
                while (parcel.dataPosition() < iM7) {
                    int i9 = parcel.readInt();
                    char c7 = (char) i9;
                    if (c7 == 1) {
                        strW5 = in.swiggy.android.feature.logout.a.w(i9, parcel);
                    } else if (c7 == 2) {
                        iBinderZ2 = in.swiggy.android.feature.logout.a.Z(i9, parcel);
                    } else if (c7 == 3) {
                        zT3 = in.swiggy.android.feature.logout.a.T(i9, parcel);
                    } else if (c7 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i9, parcel);
                    } else {
                        zT9 = in.swiggy.android.feature.logout.a.T(i9, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM7, parcel);
                return new zzt(strW5, iBinderZ2, zT3, zT9);
            case 8:
                int iM8 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM8) {
                    int i10 = parcel.readInt();
                    if (((char) i10) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i10, parcel);
                    } else {
                        jC0 = in.swiggy.android.feature.logout.a.c0(i10, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM8, parcel);
                return new zzab(jC0);
            case 9:
                int iM9 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM9) {
                    int i11 = parcel.readInt();
                    if (((char) i11) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i11, parcel);
                    } else {
                        zT2 = in.swiggy.android.feature.logout.a.T(i11, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM9, parcel);
                return new GoogleThirdPartyPaymentExtension(zT2);
            case 10:
                int iM10 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM10) {
                    int i12 = parcel.readInt();
                    if (((char) i12) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i12, parcel);
                    } else {
                        bArrT = in.swiggy.android.feature.logout.a.t(i12, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM10, parcel);
                return new zzai(bArrT);
            case 11:
                int iM11 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW10 = null;
                String strW11 = null;
                byte[] bArrS4 = null;
                AuthenticatorAttestationResponse authenticatorAttestationResponse = null;
                AuthenticatorAssertionResponse authenticatorAssertionResponse = null;
                AuthenticatorErrorResponse authenticatorErrorResponse = null;
                AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs = null;
                String strW12 = null;
                while (parcel.dataPosition() < iM11) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 1:
                            strW10 = in.swiggy.android.feature.logout.a.w(i13, parcel);
                            break;
                        case 2:
                            strW11 = in.swiggy.android.feature.logout.a.w(i13, parcel);
                            break;
                        case 3:
                            bArrS4 = in.swiggy.android.feature.logout.a.s(i13, parcel);
                            break;
                        case 4:
                            authenticatorAttestationResponse = (AuthenticatorAttestationResponse) in.swiggy.android.feature.logout.a.v(parcel, i13, AuthenticatorAttestationResponse.CREATOR);
                            break;
                        case 5:
                            authenticatorAssertionResponse = (AuthenticatorAssertionResponse) in.swiggy.android.feature.logout.a.v(parcel, i13, AuthenticatorAssertionResponse.CREATOR);
                            break;
                        case 6:
                            authenticatorErrorResponse = (AuthenticatorErrorResponse) in.swiggy.android.feature.logout.a.v(parcel, i13, AuthenticatorErrorResponse.CREATOR);
                            break;
                        case 7:
                            authenticationExtensionsClientOutputs = (AuthenticationExtensionsClientOutputs) in.swiggy.android.feature.logout.a.v(parcel, i13, AuthenticationExtensionsClientOutputs.CREATOR);
                            break;
                        case '\b':
                            strW12 = in.swiggy.android.feature.logout.a.w(i13, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i13, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM11, parcel);
                return new PublicKeyCredential(strW10, strW11, bArrS4, authenticatorAttestationResponse, authenticatorAssertionResponse, authenticatorErrorResponse, authenticationExtensionsClientOutputs, strW12);
            case 12:
                int iM12 = in.swiggy.android.feature.logout.a.m0(parcel);
                Integer numB0 = null;
                while (parcel.dataPosition() < iM12) {
                    int i14 = parcel.readInt();
                    char c8 = (char) i14;
                    if (c8 == 2) {
                        strW4 = in.swiggy.android.feature.logout.a.w(i14, parcel);
                    } else if (c8 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i14, parcel);
                    } else {
                        numB0 = in.swiggy.android.feature.logout.a.b0(i14, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM12, parcel);
                return new PublicKeyCredentialParameters(strW4, numB0.intValue());
            case 13:
                int iM13 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW13 = null;
                String strW14 = null;
                while (parcel.dataPosition() < iM13) {
                    int i15 = parcel.readInt();
                    char c9 = (char) i15;
                    if (c9 == 2) {
                        strW3 = in.swiggy.android.feature.logout.a.w(i15, parcel);
                    } else if (c9 == 3) {
                        strW13 = in.swiggy.android.feature.logout.a.w(i15, parcel);
                    } else if (c9 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i15, parcel);
                    } else {
                        strW14 = in.swiggy.android.feature.logout.a.w(i15, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM13, parcel);
                return new PublicKeyCredentialRpEntity(strW3, strW13, strW14);
            case 14:
                int iM14 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW15 = null;
                while (parcel.dataPosition() < iM14) {
                    int i16 = parcel.readInt();
                    char c10 = (char) i16;
                    if (c10 == 2) {
                        strW2 = in.swiggy.android.feature.logout.a.w(i16, parcel);
                    } else if (c10 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i16, parcel);
                    } else {
                        strW15 = in.swiggy.android.feature.logout.a.w(i16, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM14, parcel);
                return new TokenBinding(strW2, strW15);
            case 15:
                try {
                    return zzay.zza(parcel.readString());
                } catch (zzax e2) {
                    kotlinx.io.a.n(e2);
                    return null;
                }
            case 16:
                int iM15 = in.swiggy.android.feature.logout.a.m0(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < iM15) {
                    int i17 = parcel.readInt();
                    char c11 = (char) i17;
                    if (c11 == 1) {
                        iA3 = in.swiggy.android.feature.logout.a.a0(i17, parcel);
                    } else if (c11 == 2) {
                        in.swiggy.android.feature.logout.a.n0(parcel, i17, 4);
                        s = (short) parcel.readInt();
                    } else if (c11 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i17, parcel);
                    } else {
                        in.swiggy.android.feature.logout.a.n0(parcel, i17, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM15, parcel);
                return new UvmEntry(iA3, s, s2);
            case 17:
                int iM16 = in.swiggy.android.feature.logout.a.m0(parcel);
                FidoAppIdExtension fidoAppIdExtension = null;
                zzs zzsVar = null;
                UserVerificationMethodExtension userVerificationMethodExtension = null;
                zzz zzzVar = null;
                zzab zzabVar = null;
                zzad zzadVar = null;
                zzu zzuVar = null;
                zzag zzagVar = null;
                GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension = null;
                zzai zzaiVar = null;
                while (parcel.dataPosition() < iM16) {
                    int i18 = parcel.readInt();
                    switch ((char) i18) {
                        case 2:
                            fidoAppIdExtension = (FidoAppIdExtension) in.swiggy.android.feature.logout.a.v(parcel, i18, FidoAppIdExtension.CREATOR);
                            break;
                        case 3:
                            zzsVar = (zzs) in.swiggy.android.feature.logout.a.v(parcel, i18, zzs.CREATOR);
                            break;
                        case 4:
                            userVerificationMethodExtension = (UserVerificationMethodExtension) in.swiggy.android.feature.logout.a.v(parcel, i18, UserVerificationMethodExtension.CREATOR);
                            break;
                        case 5:
                            zzzVar = (zzz) in.swiggy.android.feature.logout.a.v(parcel, i18, zzz.CREATOR);
                            break;
                        case 6:
                            zzabVar = (zzab) in.swiggy.android.feature.logout.a.v(parcel, i18, zzab.CREATOR);
                            break;
                        case 7:
                            zzadVar = (zzad) in.swiggy.android.feature.logout.a.v(parcel, i18, zzad.CREATOR);
                            break;
                        case '\b':
                            zzuVar = (zzu) in.swiggy.android.feature.logout.a.v(parcel, i18, zzu.CREATOR);
                            break;
                        case '\t':
                            zzagVar = (zzag) in.swiggy.android.feature.logout.a.v(parcel, i18, zzag.CREATOR);
                            break;
                        case '\n':
                            googleThirdPartyPaymentExtension = (GoogleThirdPartyPaymentExtension) in.swiggy.android.feature.logout.a.v(parcel, i18, GoogleThirdPartyPaymentExtension.CREATOR);
                            break;
                        case 11:
                            zzaiVar = (zzai) in.swiggy.android.feature.logout.a.v(parcel, i18, zzai.CREATOR);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i18, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM16, parcel);
                return new AuthenticationExtensions(fidoAppIdExtension, zzsVar, userVerificationMethodExtension, zzzVar, zzabVar, zzadVar, zzuVar, zzagVar, googleThirdPartyPaymentExtension, zzaiVar);
            case 18:
                int iM17 = in.swiggy.android.feature.logout.a.m0(parcel);
                byte[] bArrS5 = null;
                while (parcel.dataPosition() < iM17) {
                    int i19 = parcel.readInt();
                    char c12 = (char) i19;
                    if (c12 == 1) {
                        bArrS3 = in.swiggy.android.feature.logout.a.s(i19, parcel);
                    } else if (c12 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i19, parcel);
                    } else {
                        bArrS5 = in.swiggy.android.feature.logout.a.s(i19, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM17, parcel);
                return new zzf(bArrS3, bArrS5);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                int iM18 = in.swiggy.android.feature.logout.a.m0(parcel);
                byte[] bArrS6 = null;
                byte[] bArrS7 = null;
                byte[] bArrS8 = null;
                byte[] bArrS9 = null;
                byte[] bArrS10 = null;
                while (parcel.dataPosition() < iM18) {
                    int i20 = parcel.readInt();
                    char c13 = (char) i20;
                    if (c13 == 2) {
                        bArrS6 = in.swiggy.android.feature.logout.a.s(i20, parcel);
                    } else if (c13 == 3) {
                        bArrS7 = in.swiggy.android.feature.logout.a.s(i20, parcel);
                    } else if (c13 == 4) {
                        bArrS8 = in.swiggy.android.feature.logout.a.s(i20, parcel);
                    } else if (c13 == 5) {
                        bArrS9 = in.swiggy.android.feature.logout.a.s(i20, parcel);
                    } else if (c13 != 6) {
                        in.swiggy.android.feature.logout.a.i0(i20, parcel);
                    } else {
                        bArrS10 = in.swiggy.android.feature.logout.a.s(i20, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM18, parcel);
                return new AuthenticatorAssertionResponse(bArrS6, bArrS7, bArrS8, bArrS9, bArrS10);
            case 20:
                int iM19 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA11 = 0;
                while (parcel.dataPosition() < iM19) {
                    int i21 = parcel.readInt();
                    char c14 = (char) i21;
                    if (c14 == 2) {
                        iA2 = in.swiggy.android.feature.logout.a.a0(i21, parcel);
                    } else if (c14 == 3) {
                        strW = in.swiggy.android.feature.logout.a.w(i21, parcel);
                    } else if (c14 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i21, parcel);
                    } else {
                        iA11 = in.swiggy.android.feature.logout.a.a0(i21, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM19, parcel);
                return new AuthenticatorErrorResponse(iA2, strW, iA11);
            case 21:
                int iM20 = in.swiggy.android.feature.logout.a.m0(parcel);
                Uri uri = null;
                byte[] bArrS11 = null;
                while (parcel.dataPosition() < iM20) {
                    int i22 = parcel.readInt();
                    char c15 = (char) i22;
                    if (c15 == 2) {
                        publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) in.swiggy.android.feature.logout.a.v(parcel, i22, PublicKeyCredentialCreationOptions.CREATOR);
                    } else if (c15 == 3) {
                        uri = (Uri) in.swiggy.android.feature.logout.a.v(parcel, i22, Uri.CREATOR);
                    } else if (c15 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i22, parcel);
                    } else {
                        bArrS11 = in.swiggy.android.feature.logout.a.s(i22, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM20, parcel);
                return new BrowserPublicKeyCredentialCreationOptions(publicKeyCredentialCreationOptions, uri, bArrS11);
            case 22:
                int iM21 = in.swiggy.android.feature.logout.a.m0(parcel);
                long jC1 = 0;
                byte[] bArrS12 = null;
                byte[] bArrS13 = null;
                byte[] bArrS14 = null;
                while (parcel.dataPosition() < iM21) {
                    int i23 = parcel.readInt();
                    char c16 = (char) i23;
                    if (c16 == 1) {
                        jC1 = in.swiggy.android.feature.logout.a.c0(i23, parcel);
                    } else if (c16 == 2) {
                        bArrS12 = in.swiggy.android.feature.logout.a.s(i23, parcel);
                    } else if (c16 == 3) {
                        bArrS13 = in.swiggy.android.feature.logout.a.s(i23, parcel);
                    } else if (c16 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i23, parcel);
                    } else {
                        bArrS14 = in.swiggy.android.feature.logout.a.s(i23, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM21, parcel);
                return new zzq(jC1, bArrS12, bArrS13, bArrS14);
            case 23:
                int iM22 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM22) {
                    int i24 = parcel.readInt();
                    if (((char) i24) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i24, parcel);
                    } else {
                        zT = in.swiggy.android.feature.logout.a.T(i24, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM22, parcel);
                return new zzu(zT);
            case 24:
                int iM23 = in.swiggy.android.feature.logout.a.m0(parcel);
                boolean zT10 = false;
                boolean zT11 = false;
                String strW16 = null;
                String strW17 = null;
                byte[] bArrS15 = null;
                byte[] bArrS16 = null;
                while (parcel.dataPosition() < iM23) {
                    int i25 = parcel.readInt();
                    switch ((char) i25) {
                        case 1:
                            strW16 = in.swiggy.android.feature.logout.a.w(i25, parcel);
                            break;
                        case 2:
                            strW17 = in.swiggy.android.feature.logout.a.w(i25, parcel);
                            break;
                        case 3:
                            bArrS15 = in.swiggy.android.feature.logout.a.s(i25, parcel);
                            break;
                        case 4:
                            bArrS16 = in.swiggy.android.feature.logout.a.s(i25, parcel);
                            break;
                        case 5:
                            zT10 = in.swiggy.android.feature.logout.a.T(i25, parcel);
                            break;
                        case 6:
                            zT11 = in.swiggy.android.feature.logout.a.T(i25, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i25, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM23, parcel);
                return new FidoCredentialDetails(strW16, strW17, bArrS15, bArrS16, zT10, zT11);
            case 25:
                return ErrorCode.toErrorCode(parcel.readInt());
            case 26:
                int iM24 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW18 = null;
                ArrayList arrayListA3 = null;
                while (parcel.dataPosition() < iM24) {
                    int i26 = parcel.readInt();
                    char c17 = (char) i26;
                    if (c17 == 1) {
                        iA1 = in.swiggy.android.feature.logout.a.a0(i26, parcel);
                    } else if (c17 == 2) {
                        bArrS2 = in.swiggy.android.feature.logout.a.s(i26, parcel);
                    } else if (c17 == 3) {
                        strW18 = in.swiggy.android.feature.logout.a.w(i26, parcel);
                    } else if (c17 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i26, parcel);
                    } else {
                        arrayListA3 = in.swiggy.android.feature.logout.a.A(parcel, i26, Transport.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM24, parcel);
                return new KeyHandle(iA1, strW18, arrayListA3, bArrS2);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                int iM25 = in.swiggy.android.feature.logout.a.m0(parcel);
                Integer numB1 = null;
                Double dW = null;
                Uri uri2 = null;
                ArrayList arrayListA4 = null;
                ArrayList arrayListA5 = null;
                ChannelIdValue channelIdValue = null;
                String strW19 = null;
                while (parcel.dataPosition() < iM25) {
                    int i27 = parcel.readInt();
                    switch ((char) i27) {
                        case 2:
                            numB1 = in.swiggy.android.feature.logout.a.b0(i27, parcel);
                            break;
                        case 3:
                            dW = in.swiggy.android.feature.logout.a.W(i27, parcel);
                            break;
                        case 4:
                            uri2 = (Uri) in.swiggy.android.feature.logout.a.v(parcel, i27, Uri.CREATOR);
                            break;
                        case 5:
                            arrayListA4 = in.swiggy.android.feature.logout.a.A(parcel, i27, RegisterRequest.CREATOR);
                            break;
                        case 6:
                            arrayListA5 = in.swiggy.android.feature.logout.a.A(parcel, i27, RegisteredKey.CREATOR);
                            break;
                        case 7:
                            channelIdValue = (ChannelIdValue) in.swiggy.android.feature.logout.a.v(parcel, i27, ChannelIdValue.CREATOR);
                            break;
                        case '\b':
                            strW19 = in.swiggy.android.feature.logout.a.w(i27, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i27, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM25, parcel);
                return new RegisterRequestParams(numB1, dW, uri2, arrayListA4, arrayListA5, channelIdValue, strW19);
            case 28:
                int iM26 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW20 = null;
                String strW21 = null;
                while (parcel.dataPosition() < iM26) {
                    int i28 = parcel.readInt();
                    char c18 = (char) i28;
                    if (c18 == 2) {
                        keyHandle = (KeyHandle) in.swiggy.android.feature.logout.a.v(parcel, i28, KeyHandle.CREATOR);
                    } else if (c18 == 3) {
                        strW20 = in.swiggy.android.feature.logout.a.w(i28, parcel);
                    } else if (c18 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i28, parcel);
                    } else {
                        strW21 = in.swiggy.android.feature.logout.a.w(i28, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM26, parcel);
                return new RegisteredKey(keyHandle, strW20, strW21);
            default:
                int iM27 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW22 = null;
                byte[] bArrS17 = null;
                byte[] bArrS18 = null;
                while (parcel.dataPosition() < iM27) {
                    int i29 = parcel.readInt();
                    char c19 = (char) i29;
                    if (c19 == 2) {
                        bArrS = in.swiggy.android.feature.logout.a.s(i29, parcel);
                    } else if (c19 == 3) {
                        strW22 = in.swiggy.android.feature.logout.a.w(i29, parcel);
                    } else if (c19 == 4) {
                        bArrS17 = in.swiggy.android.feature.logout.a.s(i29, parcel);
                    } else if (c19 != 5) {
                        in.swiggy.android.feature.logout.a.i0(i29, parcel);
                    } else {
                        bArrS18 = in.swiggy.android.feature.logout.a.s(i29, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM27, parcel);
                return new SignResponseData(bArrS, strW22, bArrS17, bArrS18);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        switch (this.f20835a) {
            case 0:
                return new ModuleInstallIntentResponse[i2];
            case 1:
                return new ModuleInstallStatusUpdate[i2];
            case 2:
                return new StringToIntConverter[i2];
            case 3:
                return new zam[i2];
            case 4:
                return new zal[i2];
            case 5:
                return new FavaDiagnosticsEntity[i2];
            case 6:
                return new zzp[i2];
            case 7:
                return new zzt[i2];
            case 8:
                return new zzab[i2];
            case 9:
                return new GoogleThirdPartyPaymentExtension[i2];
            case 10:
                return new zzai[i2];
            case 11:
                return new PublicKeyCredential[i2];
            case 12:
                return new PublicKeyCredentialParameters[i2];
            case 13:
                return new PublicKeyCredentialRpEntity[i2];
            case 14:
                return new TokenBinding[i2];
            case 15:
                return new zzay[i2];
            case 16:
                return new UvmEntry[i2];
            case 17:
                return new AuthenticationExtensions[i2];
            case 18:
                return new zzf[i2];
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new AuthenticatorAssertionResponse[i2];
            case 20:
                return new AuthenticatorErrorResponse[i2];
            case 21:
                return new BrowserPublicKeyCredentialCreationOptions[i2];
            case 22:
                return new zzq[i2];
            case 23:
                return new zzu[i2];
            case 24:
                return new FidoCredentialDetails[i2];
            case 25:
                return new ErrorCode[i2];
            case 26:
                return new KeyHandle[i2];
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new RegisterRequestParams[i2];
            case 28:
                return new RegisteredKey[i2];
            default:
                return new SignResponseData[i2];
        }
    }
}
