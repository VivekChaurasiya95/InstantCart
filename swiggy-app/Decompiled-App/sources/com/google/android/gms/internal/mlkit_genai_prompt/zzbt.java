package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbt implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        byte[] bArrS = null;
        int[] iArrU = null;
        byte[] bArrS2 = null;
        byte[] bArrS3 = null;
        long jC0 = 0;
        long jC1 = 0;
        long jC2 = 0;
        long jC3 = 0;
        long jC4 = 0;
        long jC5 = 0;
        long jC6 = 0;
        long jC7 = 0;
        long jC8 = 0;
        long jC9 = 0;
        long jC10 = 0;
        long jC11 = 0;
        long jC12 = 0;
        int iA0 = -1;
        int iA1 = -1;
        int iA2 = -1;
        String strW = "unknown";
        int iA3 = 0;
        int iA4 = 0;
        int iA5 = 0;
        int iA6 = 0;
        int iA7 = 0;
        int iA8 = 0;
        int iA9 = 0;
        int iA10 = 0;
        int iA11 = 0;
        int iA12 = 0;
        int iA13 = 0;
        boolean zT = false;
        int iA14 = 0;
        int iA15 = 0;
        int iA16 = 0;
        int iA17 = 0;
        int iA18 = 0;
        int iA19 = 0;
        int iA20 = 0;
        int iA21 = 0;
        int iA22 = 0;
        int iA23 = 0;
        int iA24 = 0;
        float fX = 0.0f;
        double dV = 0.0d;
        double dV2 = 0.0d;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    iA3 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 2:
                    iA4 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 3:
                    iA5 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 4:
                    iA6 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 5:
                    jC0 = in.swiggy.android.feature.logout.a.c0(i2, parcel);
                    break;
                case 6:
                    iA7 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 7:
                    iA8 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '\b':
                    iA9 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '\t':
                    jC1 = in.swiggy.android.feature.logout.a.c0(i2, parcel);
                    break;
                case '\n':
                    jC2 = in.swiggy.android.feature.logout.a.c0(i2, parcel);
                    break;
                case 11:
                    jC3 = in.swiggy.android.feature.logout.a.c0(i2, parcel);
                    break;
                case '\f':
                    jC4 = in.swiggy.android.feature.logout.a.c0(i2, parcel);
                    break;
                case '\r':
                    jC5 = in.swiggy.android.feature.logout.a.c0(i2, parcel);
                    break;
                case 14:
                    jC6 = in.swiggy.android.feature.logout.a.c0(i2, parcel);
                    break;
                case 15:
                    iA10 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 16:
                    iA11 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 17:
                    iA12 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 18:
                    iA13 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    zT = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    break;
                case 20:
                    iA14 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 21:
                    jC7 = in.swiggy.android.feature.logout.a.c0(i2, parcel);
                    break;
                case 22:
                    dV = in.swiggy.android.feature.logout.a.V(i2, parcel);
                    break;
                case 23:
                    dV2 = in.swiggy.android.feature.logout.a.V(i2, parcel);
                    break;
                case 24:
                    iA15 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 25:
                    fX = in.swiggy.android.feature.logout.a.X(i2, parcel);
                    break;
                case 26:
                    bArrS = in.swiggy.android.feature.logout.a.s(i2, parcel);
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    iA16 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 28:
                    iA17 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 29:
                    jC8 = in.swiggy.android.feature.logout.a.c0(i2, parcel);
                    break;
                case 30:
                    jC9 = in.swiggy.android.feature.logout.a.c0(i2, parcel);
                    break;
                case 31:
                    iA0 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case ' ':
                    iA18 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '!':
                    iA19 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '\"':
                    iA20 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    iA21 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '$':
                    iA22 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '%':
                    iA1 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '&':
                    iA23 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '\'':
                    jC10 = in.swiggy.android.feature.logout.a.c0(i2, parcel);
                    break;
                case '(':
                    jC11 = in.swiggy.android.feature.logout.a.c0(i2, parcel);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    iArrU = in.swiggy.android.feature.logout.a.u(i2, parcel);
                    break;
                case '*':
                    iA24 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '+':
                    strW = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case ',':
                    bArrS2 = in.swiggy.android.feature.logout.a.s(i2, parcel);
                    break;
                case '-':
                    iA2 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '.':
                    jC12 = in.swiggy.android.feature.logout.a.c0(i2, parcel);
                    break;
                case '/':
                    bArrS3 = in.swiggy.android.feature.logout.a.s(i2, parcel);
                    break;
                default:
                    in.swiggy.android.feature.logout.a.i0(i2, parcel);
                    break;
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new zzbs(iA3, iA4, iA5, iA6, jC0, iA7, iA8, iA9, jC1, jC2, jC3, jC4, jC5, jC6, iA10, iA11, iA12, iA13, zT, iA14, jC7, dV, dV2, iA15, fX, bArrS, iA16, iA17, jC8, jC9, iA0, iA18, iA19, iA20, iA21, iA22, iA1, iA23, jC10, jC11, iArrU, iA24, strW, bArrS2, iA2, jC12, bArrS3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzbs[i2];
    }
}
