package com.google.android.gms.common.moduleinstall;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.server.converter.zac;
import com.google.android.gms.common.server.response.SafeParcelResponse;
import com.google.android.gms.common.server.response.zal;
import com.google.android.gms.common.server.response.zan;
import com.google.android.gms.common.stats.WakeLockEvent;
import com.google.android.gms.common.zzr;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsClientOutputs;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsCredPropsOutputs;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria;
import com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialRequestOptions;
import com.google.android.gms.fido.fido2.api.common.FidoAppIdExtension;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialParameters;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity;
import com.google.android.gms.fido.fido2.api.common.TokenBinding;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethodExtension;
import com.google.android.gms.fido.fido2.api.common.UvmEntries;
import com.google.android.gms.fido.fido2.api.common.UvmEntry;
import com.google.android.gms.fido.fido2.api.common.zzad;
import com.google.android.gms.fido.fido2.api.common.zzag;
import com.google.android.gms.fido.fido2.api.common.zzf;
import com.google.android.gms.fido.fido2.api.common.zzh;
import com.google.android.gms.fido.fido2.api.common.zzq;
import com.google.android.gms.fido.fido2.api.common.zzs;
import com.google.android.gms.fido.fido2.api.common.zzz;
import com.google.android.gms.fido.u2f.api.common.ChannelIdValue;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.fido.u2f.api.common.RegisterResponseData;
import com.google.android.gms.fido.u2f.api.common.RegisteredKey;
import com.google.android.gms.fido.u2f.api.common.SignRequestParams;
import com.google.mlkit.genai.common.GenAiException;
import java.util.ArrayList;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20834a;

    public /* synthetic */ a(int i2) {
        this.f20834a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean zT = false;
        int iA0 = 0;
        int iA1 = 0;
        int iA2 = 0;
        boolean zT2 = false;
        boolean zT3 = false;
        boolean zT4 = false;
        boolean zT5 = false;
        boolean zT6 = false;
        int iA3 = 0;
        int iA4 = 0;
        int iA5 = 0;
        int iA6 = 0;
        int iA7 = 0;
        StringToIntConverter stringToIntConverter = null;
        byte[] bArrS = null;
        String strW = null;
        String strW2 = null;
        String strW3 = null;
        String strW4 = null;
        ArrayList arrayListA = null;
        PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = null;
        byte[] bArrS2 = null;
        byte[] bArrS3 = null;
        UvmEntries uvmEntries = null;
        ArrayList arrayListA2 = null;
        byte[] bArrS4 = null;
        String strW5 = null;
        String strW6 = null;
        ArrayList arrayListA3 = null;
        String strW7 = null;
        switch (this.f20834a) {
            case 0:
                int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA8 = 0;
                while (parcel.dataPosition() < iM0) {
                    int i2 = parcel.readInt();
                    char c2 = (char) i2;
                    if (c2 == 1) {
                        zT = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    } else if (c2 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i2, parcel);
                    } else {
                        iA8 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM0, parcel);
                return new ModuleAvailabilityResponse(zT, iA8);
            case 1:
                int iM1 = in.swiggy.android.feature.logout.a.m0(parcel);
                boolean zT7 = false;
                while (parcel.dataPosition() < iM1) {
                    int i3 = parcel.readInt();
                    char c3 = (char) i3;
                    if (c3 == 1) {
                        iA7 = in.swiggy.android.feature.logout.a.a0(i3, parcel);
                    } else if (c3 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i3, parcel);
                    } else {
                        zT7 = in.swiggy.android.feature.logout.a.T(i3, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM1, parcel);
                return new ModuleInstallResponse(iA7, zT7);
            case 2:
                int iM2 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM2) {
                    int i4 = parcel.readInt();
                    char c4 = (char) i4;
                    if (c4 == 1) {
                        iA6 = in.swiggy.android.feature.logout.a.a0(i4, parcel);
                    } else if (c4 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i4, parcel);
                    } else {
                        stringToIntConverter = (StringToIntConverter) in.swiggy.android.feature.logout.a.v(parcel, i4, StringToIntConverter.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM2, parcel);
                return new zaa(iA6, stringToIntConverter);
            case 3:
                int iM3 = in.swiggy.android.feature.logout.a.m0(parcel);
                int iA9 = 0;
                while (parcel.dataPosition() < iM3) {
                    int i5 = parcel.readInt();
                    char c5 = (char) i5;
                    if (c5 == 1) {
                        iA5 = in.swiggy.android.feature.logout.a.a0(i5, parcel);
                    } else if (c5 == 2) {
                        strW7 = in.swiggy.android.feature.logout.a.w(i5, parcel);
                    } else if (c5 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i5, parcel);
                    } else {
                        iA9 = in.swiggy.android.feature.logout.a.a0(i5, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM3, parcel);
                return new zac(iA5, strW7, iA9);
            case 4:
                int iM4 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW8 = null;
                while (parcel.dataPosition() < iM4) {
                    int i6 = parcel.readInt();
                    char c6 = (char) i6;
                    if (c6 == 1) {
                        iA4 = in.swiggy.android.feature.logout.a.a0(i6, parcel);
                    } else if (c6 == 2) {
                        arrayListA3 = in.swiggy.android.feature.logout.a.A(parcel, i6, zal.CREATOR);
                    } else if (c6 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i6, parcel);
                    } else {
                        strW8 = in.swiggy.android.feature.logout.a.w(i6, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM4, parcel);
                return new zan(iA4, strW8, arrayListA3);
            case 5:
                int iM5 = in.swiggy.android.feature.logout.a.m0(parcel);
                Parcel parcel2 = null;
                zan zanVar = null;
                while (parcel.dataPosition() < iM5) {
                    int i7 = parcel.readInt();
                    char c7 = (char) i7;
                    if (c7 == 1) {
                        iA3 = in.swiggy.android.feature.logout.a.a0(i7, parcel);
                    } else if (c7 == 2) {
                        int iE0 = in.swiggy.android.feature.logout.a.e0(i7, parcel);
                        int iDataPosition = parcel.dataPosition();
                        if (iE0 == 0) {
                            parcel2 = null;
                        } else {
                            Parcel parcelObtain = Parcel.obtain();
                            parcelObtain.appendFrom(parcel, iDataPosition, iE0);
                            parcel.setDataPosition(iDataPosition + iE0);
                            parcel2 = parcelObtain;
                        }
                    } else if (c7 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i7, parcel);
                    } else {
                        zanVar = (zan) in.swiggy.android.feature.logout.a.v(parcel, i7, zan.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM5, parcel);
                return new SafeParcelResponse(iA3, parcel2, zanVar);
            case 6:
                int iM6 = in.swiggy.android.feature.logout.a.m0(parcel);
                long jC0 = 0;
                long jC1 = 0;
                long jC2 = 0;
                float fX = 0.0f;
                int iA10 = 0;
                int iA11 = 0;
                int iA12 = 0;
                int iA13 = 0;
                boolean zT8 = false;
                String strW9 = null;
                ArrayList arrayListY = null;
                String strW10 = null;
                String strW11 = null;
                String strW12 = null;
                String strW13 = null;
                while (parcel.dataPosition() < iM6) {
                    int i8 = parcel.readInt();
                    switch ((char) i8) {
                        case 1:
                            iA10 = in.swiggy.android.feature.logout.a.a0(i8, parcel);
                            break;
                        case 2:
                            jC0 = in.swiggy.android.feature.logout.a.c0(i8, parcel);
                            break;
                        case 3:
                        case 7:
                        case '\t':
                        default:
                            in.swiggy.android.feature.logout.a.i0(i8, parcel);
                            break;
                        case 4:
                            strW9 = in.swiggy.android.feature.logout.a.w(i8, parcel);
                            break;
                        case 5:
                            iA12 = in.swiggy.android.feature.logout.a.a0(i8, parcel);
                            break;
                        case 6:
                            arrayListY = in.swiggy.android.feature.logout.a.y(i8, parcel);
                            break;
                        case '\b':
                            jC1 = in.swiggy.android.feature.logout.a.c0(i8, parcel);
                            break;
                        case '\n':
                            strW11 = in.swiggy.android.feature.logout.a.w(i8, parcel);
                            break;
                        case 11:
                            iA11 = in.swiggy.android.feature.logout.a.a0(i8, parcel);
                            break;
                        case '\f':
                            strW10 = in.swiggy.android.feature.logout.a.w(i8, parcel);
                            break;
                        case '\r':
                            strW12 = in.swiggy.android.feature.logout.a.w(i8, parcel);
                            break;
                        case 14:
                            iA13 = in.swiggy.android.feature.logout.a.a0(i8, parcel);
                            break;
                        case 15:
                            fX = in.swiggy.android.feature.logout.a.X(i8, parcel);
                            break;
                        case 16:
                            jC2 = in.swiggy.android.feature.logout.a.c0(i8, parcel);
                            break;
                        case 17:
                            strW13 = in.swiggy.android.feature.logout.a.w(i8, parcel);
                            break;
                        case 18:
                            zT8 = in.swiggy.android.feature.logout.a.T(i8, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM6, parcel);
                return new WakeLockEvent(iA10, jC0, iA11, strW9, iA12, arrayListY, strW10, jC1, iA13, strW11, strW12, fX, jC2, strW13, zT8);
            case 7:
                int iM7 = in.swiggy.android.feature.logout.a.m0(parcel);
                boolean zT9 = false;
                int iA14 = 0;
                int iA15 = 0;
                String strW14 = null;
                long jC3 = -1;
                while (parcel.dataPosition() < iM7) {
                    int i9 = parcel.readInt();
                    char c8 = (char) i9;
                    if (c8 == 1) {
                        zT9 = in.swiggy.android.feature.logout.a.T(i9, parcel);
                    } else if (c8 == 2) {
                        strW14 = in.swiggy.android.feature.logout.a.w(i9, parcel);
                    } else if (c8 == 3) {
                        iA14 = in.swiggy.android.feature.logout.a.a0(i9, parcel);
                    } else if (c8 == 4) {
                        iA15 = in.swiggy.android.feature.logout.a.a0(i9, parcel);
                    } else if (c8 != 5) {
                        in.swiggy.android.feature.logout.a.i0(i9, parcel);
                    } else {
                        jC3 = in.swiggy.android.feature.logout.a.c0(i9, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM7, parcel);
                return new zzr(zT9, strW14, iA14, iA15, jC3);
            case 8:
                int iM8 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM8) {
                    int i10 = parcel.readInt();
                    if (((char) i10) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i10, parcel);
                    } else {
                        zT6 = in.swiggy.android.feature.logout.a.T(i10, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM8, parcel);
                return new zzz(zT6);
            case 9:
                int iM9 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM9) {
                    int i11 = parcel.readInt();
                    if (((char) i11) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i11, parcel);
                    } else {
                        zT5 = in.swiggy.android.feature.logout.a.T(i11, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM9, parcel);
                return new zzad(zT5);
            case 10:
                int iM10 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM10) {
                    int i12 = parcel.readInt();
                    if (((char) i12) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i12, parcel);
                    } else {
                        strW6 = in.swiggy.android.feature.logout.a.w(i12, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM10, parcel);
                return new zzag(strW6);
            case 11:
                int iM11 = in.swiggy.android.feature.logout.a.m0(parcel);
                PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = null;
                PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = null;
                byte[] bArrS5 = null;
                ArrayList arrayListA4 = null;
                Double dW = null;
                ArrayList arrayListA5 = null;
                AuthenticatorSelectionCriteria authenticatorSelectionCriteria = null;
                Integer numB0 = null;
                TokenBinding tokenBinding = null;
                String strW15 = null;
                AuthenticationExtensions authenticationExtensions = null;
                while (parcel.dataPosition() < iM11) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 2:
                            publicKeyCredentialRpEntity = (PublicKeyCredentialRpEntity) in.swiggy.android.feature.logout.a.v(parcel, i13, PublicKeyCredentialRpEntity.CREATOR);
                            break;
                        case 3:
                            publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) in.swiggy.android.feature.logout.a.v(parcel, i13, PublicKeyCredentialUserEntity.CREATOR);
                            break;
                        case 4:
                            bArrS5 = in.swiggy.android.feature.logout.a.s(i13, parcel);
                            break;
                        case 5:
                            arrayListA4 = in.swiggy.android.feature.logout.a.A(parcel, i13, PublicKeyCredentialParameters.CREATOR);
                            break;
                        case 6:
                            dW = in.swiggy.android.feature.logout.a.W(i13, parcel);
                            break;
                        case 7:
                            arrayListA5 = in.swiggy.android.feature.logout.a.A(parcel, i13, PublicKeyCredentialDescriptor.CREATOR);
                            break;
                        case '\b':
                            authenticatorSelectionCriteria = (AuthenticatorSelectionCriteria) in.swiggy.android.feature.logout.a.v(parcel, i13, AuthenticatorSelectionCriteria.CREATOR);
                            break;
                        case '\t':
                            numB0 = in.swiggy.android.feature.logout.a.b0(i13, parcel);
                            break;
                        case '\n':
                            tokenBinding = (TokenBinding) in.swiggy.android.feature.logout.a.v(parcel, i13, TokenBinding.CREATOR);
                            break;
                        case 11:
                            strW15 = in.swiggy.android.feature.logout.a.w(i13, parcel);
                            break;
                        case '\f':
                            authenticationExtensions = (AuthenticationExtensions) in.swiggy.android.feature.logout.a.v(parcel, i13, AuthenticationExtensions.CREATOR);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i13, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM11, parcel);
                return new PublicKeyCredentialCreationOptions(publicKeyCredentialRpEntity, publicKeyCredentialUserEntity, bArrS5, arrayListA4, dW, arrayListA5, authenticatorSelectionCriteria, numB0, tokenBinding, strW15, authenticationExtensions);
            case 12:
                int iM12 = in.swiggy.android.feature.logout.a.m0(parcel);
                byte[] bArrS6 = null;
                ArrayList arrayListA6 = null;
                while (parcel.dataPosition() < iM12) {
                    int i14 = parcel.readInt();
                    char c9 = (char) i14;
                    if (c9 == 2) {
                        strW5 = in.swiggy.android.feature.logout.a.w(i14, parcel);
                    } else if (c9 == 3) {
                        bArrS6 = in.swiggy.android.feature.logout.a.s(i14, parcel);
                    } else if (c9 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i14, parcel);
                    } else {
                        arrayListA6 = in.swiggy.android.feature.logout.a.A(parcel, i14, Transport.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM12, parcel);
                return new PublicKeyCredentialDescriptor(strW5, bArrS6, arrayListA6);
            case 13:
                int iM13 = in.swiggy.android.feature.logout.a.m0(parcel);
                byte[] bArrS7 = null;
                Double dW2 = null;
                String strW16 = null;
                ArrayList arrayListA7 = null;
                Integer numB1 = null;
                TokenBinding tokenBinding2 = null;
                String strW17 = null;
                AuthenticationExtensions authenticationExtensions2 = null;
                Long lD0 = null;
                while (parcel.dataPosition() < iM13) {
                    int i15 = parcel.readInt();
                    switch ((char) i15) {
                        case 2:
                            bArrS7 = in.swiggy.android.feature.logout.a.s(i15, parcel);
                            break;
                        case 3:
                            dW2 = in.swiggy.android.feature.logout.a.W(i15, parcel);
                            break;
                        case 4:
                            strW16 = in.swiggy.android.feature.logout.a.w(i15, parcel);
                            break;
                        case 5:
                            arrayListA7 = in.swiggy.android.feature.logout.a.A(parcel, i15, PublicKeyCredentialDescriptor.CREATOR);
                            break;
                        case 6:
                            numB1 = in.swiggy.android.feature.logout.a.b0(i15, parcel);
                            break;
                        case 7:
                            tokenBinding2 = (TokenBinding) in.swiggy.android.feature.logout.a.v(parcel, i15, TokenBinding.CREATOR);
                            break;
                        case '\b':
                            strW17 = in.swiggy.android.feature.logout.a.w(i15, parcel);
                            break;
                        case '\t':
                            authenticationExtensions2 = (AuthenticationExtensions) in.swiggy.android.feature.logout.a.v(parcel, i15, AuthenticationExtensions.CREATOR);
                            break;
                        case '\n':
                            lD0 = in.swiggy.android.feature.logout.a.d0(i15, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i15, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM13, parcel);
                return new PublicKeyCredentialRequestOptions(bArrS7, dW2, strW16, arrayListA7, numB1, tokenBinding2, strW17, authenticationExtensions2, lD0);
            case 14:
                int iM14 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW18 = null;
                String strW19 = null;
                String strW20 = null;
                while (parcel.dataPosition() < iM14) {
                    int i16 = parcel.readInt();
                    char c10 = (char) i16;
                    if (c10 == 2) {
                        bArrS4 = in.swiggy.android.feature.logout.a.s(i16, parcel);
                    } else if (c10 == 3) {
                        strW18 = in.swiggy.android.feature.logout.a.w(i16, parcel);
                    } else if (c10 == 4) {
                        strW19 = in.swiggy.android.feature.logout.a.w(i16, parcel);
                    } else if (c10 != 5) {
                        in.swiggy.android.feature.logout.a.i0(i16, parcel);
                    } else {
                        strW20 = in.swiggy.android.feature.logout.a.w(i16, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM14, parcel);
                return new PublicKeyCredentialUserEntity(strW18, strW19, strW20, bArrS4);
            case 15:
                int iM15 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM15) {
                    int i17 = parcel.readInt();
                    if (((char) i17) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i17, parcel);
                    } else {
                        zT4 = in.swiggy.android.feature.logout.a.T(i17, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM15, parcel);
                return new UserVerificationMethodExtension(zT4);
            case 16:
                int iM16 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM16) {
                    int i18 = parcel.readInt();
                    if (((char) i18) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i18, parcel);
                    } else {
                        arrayListA2 = in.swiggy.android.feature.logout.a.A(parcel, i18, UvmEntry.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM16, parcel);
                return new UvmEntries(arrayListA2);
            case 17:
                int iM17 = in.swiggy.android.feature.logout.a.m0(parcel);
                zzf zzfVar = null;
                AuthenticationExtensionsCredPropsOutputs authenticationExtensionsCredPropsOutputs = null;
                zzh zzhVar = null;
                while (parcel.dataPosition() < iM17) {
                    int i19 = parcel.readInt();
                    char c11 = (char) i19;
                    if (c11 == 1) {
                        uvmEntries = (UvmEntries) in.swiggy.android.feature.logout.a.v(parcel, i19, UvmEntries.CREATOR);
                    } else if (c11 == 2) {
                        zzfVar = (zzf) in.swiggy.android.feature.logout.a.v(parcel, i19, zzf.CREATOR);
                    } else if (c11 == 3) {
                        authenticationExtensionsCredPropsOutputs = (AuthenticationExtensionsCredPropsOutputs) in.swiggy.android.feature.logout.a.v(parcel, i19, AuthenticationExtensionsCredPropsOutputs.CREATOR);
                    } else if (c11 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i19, parcel);
                    } else {
                        zzhVar = (zzh) in.swiggy.android.feature.logout.a.v(parcel, i19, zzh.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM17, parcel);
                return new AuthenticationExtensionsClientOutputs(uvmEntries, zzfVar, authenticationExtensionsCredPropsOutputs, zzhVar);
            case 18:
                int iM18 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM18) {
                    int i20 = parcel.readInt();
                    if (((char) i20) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i20, parcel);
                    } else {
                        zT3 = in.swiggy.android.feature.logout.a.T(i20, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM18, parcel);
                return new AuthenticationExtensionsCredPropsOutputs(zT3);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                int iM19 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM19) {
                    int i21 = parcel.readInt();
                    char c12 = (char) i21;
                    if (c12 == 1) {
                        zT2 = in.swiggy.android.feature.logout.a.T(i21, parcel);
                    } else if (c12 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i21, parcel);
                    } else {
                        bArrS3 = in.swiggy.android.feature.logout.a.s(i21, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM19, parcel);
                return new zzh(zT2, bArrS3);
            case 20:
                int iM20 = in.swiggy.android.feature.logout.a.m0(parcel);
                byte[] bArrS8 = null;
                byte[] bArrS9 = null;
                String[] strArrX = null;
                while (parcel.dataPosition() < iM20) {
                    int i22 = parcel.readInt();
                    char c13 = (char) i22;
                    if (c13 == 2) {
                        bArrS2 = in.swiggy.android.feature.logout.a.s(i22, parcel);
                    } else if (c13 == 3) {
                        bArrS8 = in.swiggy.android.feature.logout.a.s(i22, parcel);
                    } else if (c13 == 4) {
                        bArrS9 = in.swiggy.android.feature.logout.a.s(i22, parcel);
                    } else if (c13 != 5) {
                        in.swiggy.android.feature.logout.a.i0(i22, parcel);
                    } else {
                        strArrX = in.swiggy.android.feature.logout.a.x(i22, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM20, parcel);
                return new AuthenticatorAttestationResponse(bArrS2, bArrS8, bArrS9, strArrX);
            case 21:
                int iM21 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW21 = null;
                Boolean boolValueOf = null;
                String strW22 = null;
                String strW23 = null;
                while (parcel.dataPosition() < iM21) {
                    int i23 = parcel.readInt();
                    char c14 = (char) i23;
                    if (c14 == 2) {
                        strW21 = in.swiggy.android.feature.logout.a.w(i23, parcel);
                    } else if (c14 == 3) {
                        int iE1 = in.swiggy.android.feature.logout.a.e0(i23, parcel);
                        if (iE1 == 0) {
                            boolValueOf = null;
                        } else {
                            in.swiggy.android.feature.logout.a.o0(parcel, iE1, 4);
                            boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                        }
                    } else if (c14 == 4) {
                        strW22 = in.swiggy.android.feature.logout.a.w(i23, parcel);
                    } else if (c14 != 5) {
                        in.swiggy.android.feature.logout.a.i0(i23, parcel);
                    } else {
                        strW23 = in.swiggy.android.feature.logout.a.w(i23, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM21, parcel);
                return new AuthenticatorSelectionCriteria(strW21, strW22, strW23, boolValueOf);
            case 22:
                int iM22 = in.swiggy.android.feature.logout.a.m0(parcel);
                Uri uri = null;
                byte[] bArrS10 = null;
                while (parcel.dataPosition() < iM22) {
                    int i24 = parcel.readInt();
                    char c15 = (char) i24;
                    if (c15 == 2) {
                        publicKeyCredentialRequestOptions = (PublicKeyCredentialRequestOptions) in.swiggy.android.feature.logout.a.v(parcel, i24, PublicKeyCredentialRequestOptions.CREATOR);
                    } else if (c15 == 3) {
                        uri = (Uri) in.swiggy.android.feature.logout.a.v(parcel, i24, Uri.CREATOR);
                    } else if (c15 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i24, parcel);
                    } else {
                        bArrS10 = in.swiggy.android.feature.logout.a.s(i24, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM22, parcel);
                return new BrowserPublicKeyCredentialRequestOptions(publicKeyCredentialRequestOptions, uri, bArrS10);
            case 23:
                int iM23 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM23) {
                    int i25 = parcel.readInt();
                    if (((char) i25) != 1) {
                        in.swiggy.android.feature.logout.a.i0(i25, parcel);
                    } else {
                        arrayListA = in.swiggy.android.feature.logout.a.A(parcel, i25, zzq.CREATOR);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM23, parcel);
                return new zzs(arrayListA);
            case 24:
                int iM24 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM24) {
                    int i26 = parcel.readInt();
                    if (((char) i26) != 2) {
                        in.swiggy.android.feature.logout.a.i0(i26, parcel);
                    } else {
                        strW4 = in.swiggy.android.feature.logout.a.w(i26, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM24, parcel);
                return new FidoAppIdExtension(strW4);
            case 25:
                int iM25 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW24 = null;
                while (parcel.dataPosition() < iM25) {
                    int i27 = parcel.readInt();
                    char c16 = (char) i27;
                    if (c16 == 2) {
                        iA2 = in.swiggy.android.feature.logout.a.a0(i27, parcel);
                    } else if (c16 == 3) {
                        strW3 = in.swiggy.android.feature.logout.a.w(i27, parcel);
                    } else if (c16 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i27, parcel);
                    } else {
                        strW24 = in.swiggy.android.feature.logout.a.w(i27, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM25, parcel);
                return new ChannelIdValue(iA2, strW3, strW24);
            case 26:
                int iM26 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM26) {
                    int i28 = parcel.readInt();
                    char c17 = (char) i28;
                    if (c17 == 2) {
                        iA1 = in.swiggy.android.feature.logout.a.a0(i28, parcel);
                    } else if (c17 != 3) {
                        in.swiggy.android.feature.logout.a.i0(i28, parcel);
                    } else {
                        strW2 = in.swiggy.android.feature.logout.a.w(i28, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM26, parcel);
                return new ErrorResponseData(iA1, strW2);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                int iM27 = in.swiggy.android.feature.logout.a.m0(parcel);
                byte[] bArrS11 = null;
                String strW25 = null;
                while (parcel.dataPosition() < iM27) {
                    int i29 = parcel.readInt();
                    char c18 = (char) i29;
                    if (c18 == 1) {
                        iA0 = in.swiggy.android.feature.logout.a.a0(i29, parcel);
                    } else if (c18 == 2) {
                        strW = in.swiggy.android.feature.logout.a.w(i29, parcel);
                    } else if (c18 == 3) {
                        bArrS11 = in.swiggy.android.feature.logout.a.s(i29, parcel);
                    } else if (c18 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i29, parcel);
                    } else {
                        strW25 = in.swiggy.android.feature.logout.a.w(i29, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM27, parcel);
                return new RegisterRequest(iA0, strW, strW25, bArrS11);
            case 28:
                int iM28 = in.swiggy.android.feature.logout.a.m0(parcel);
                String strW26 = null;
                String strW27 = null;
                while (parcel.dataPosition() < iM28) {
                    int i30 = parcel.readInt();
                    char c19 = (char) i30;
                    if (c19 == 2) {
                        bArrS = in.swiggy.android.feature.logout.a.s(i30, parcel);
                    } else if (c19 == 3) {
                        strW26 = in.swiggy.android.feature.logout.a.w(i30, parcel);
                    } else if (c19 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i30, parcel);
                    } else {
                        strW27 = in.swiggy.android.feature.logout.a.w(i30, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM28, parcel);
                return new RegisterResponseData(strW26, strW27, bArrS);
            default:
                int iM29 = in.swiggy.android.feature.logout.a.m0(parcel);
                Integer numB2 = null;
                Double dW3 = null;
                Uri uri2 = null;
                byte[] bArrS12 = null;
                ArrayList arrayListA8 = null;
                ChannelIdValue channelIdValue = null;
                String strW28 = null;
                while (parcel.dataPosition() < iM29) {
                    int i31 = parcel.readInt();
                    switch ((char) i31) {
                        case 2:
                            numB2 = in.swiggy.android.feature.logout.a.b0(i31, parcel);
                            break;
                        case 3:
                            dW3 = in.swiggy.android.feature.logout.a.W(i31, parcel);
                            break;
                        case 4:
                            uri2 = (Uri) in.swiggy.android.feature.logout.a.v(parcel, i31, Uri.CREATOR);
                            break;
                        case 5:
                            bArrS12 = in.swiggy.android.feature.logout.a.s(i31, parcel);
                            break;
                        case 6:
                            arrayListA8 = in.swiggy.android.feature.logout.a.A(parcel, i31, RegisteredKey.CREATOR);
                            break;
                        case 7:
                            channelIdValue = (ChannelIdValue) in.swiggy.android.feature.logout.a.v(parcel, i31, ChannelIdValue.CREATOR);
                            break;
                        case '\b':
                            strW28 = in.swiggy.android.feature.logout.a.w(i31, parcel);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i31, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM29, parcel);
                return new SignRequestParams(numB2, dW3, uri2, bArrS12, arrayListA8, channelIdValue, strW28);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        switch (this.f20834a) {
            case 0:
                return new ModuleAvailabilityResponse[i2];
            case 1:
                return new ModuleInstallResponse[i2];
            case 2:
                return new zaa[i2];
            case 3:
                return new zac[i2];
            case 4:
                return new zan[i2];
            case 5:
                return new SafeParcelResponse[i2];
            case 6:
                return new WakeLockEvent[i2];
            case 7:
                return new zzr[i2];
            case 8:
                return new zzz[i2];
            case 9:
                return new zzad[i2];
            case 10:
                return new zzag[i2];
            case 11:
                return new PublicKeyCredentialCreationOptions[i2];
            case 12:
                return new PublicKeyCredentialDescriptor[i2];
            case 13:
                return new PublicKeyCredentialRequestOptions[i2];
            case 14:
                return new PublicKeyCredentialUserEntity[i2];
            case 15:
                return new UserVerificationMethodExtension[i2];
            case 16:
                return new UvmEntries[i2];
            case 17:
                return new AuthenticationExtensionsClientOutputs[i2];
            case 18:
                return new AuthenticationExtensionsCredPropsOutputs[i2];
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new zzh[i2];
            case 20:
                return new AuthenticatorAttestationResponse[i2];
            case 21:
                return new AuthenticatorSelectionCriteria[i2];
            case 22:
                return new BrowserPublicKeyCredentialRequestOptions[i2];
            case 23:
                return new zzs[i2];
            case 24:
                return new FidoAppIdExtension[i2];
            case 25:
                return new ChannelIdValue[i2];
            case 26:
                return new ErrorResponseData[i2];
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new RegisterRequest[i2];
            case 28:
                return new RegisterResponseData[i2];
            default:
                return new SignRequestParams[i2];
        }
    }
}
