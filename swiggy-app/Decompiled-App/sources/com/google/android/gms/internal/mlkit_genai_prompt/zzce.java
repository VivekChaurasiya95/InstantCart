package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class zzce implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        int iA0 = 0;
        int iA1 = 0;
        int iA2 = 0;
        boolean zT = false;
        int iA3 = 0;
        int iA4 = 0;
        int iA5 = 0;
        int iA6 = 0;
        int iA7 = 0;
        int iA8 = 0;
        ArrayList arrayListA = null;
        ArrayList arrayListY = null;
        IBinder iBinderZ = null;
        IBinder iBinderZ2 = null;
        String strW = null;
        Bundle bundleR = null;
        zzco zzcoVar = null;
        zzby zzbyVar = null;
        float fX = 0.0f;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    arrayListA = in.swiggy.android.feature.logout.a.A(parcel, i2, zzbw.CREATOR);
                    break;
                case 2:
                    fX = in.swiggy.android.feature.logout.a.X(i2, parcel);
                    break;
                case 3:
                    iA0 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 4:
                    arrayListY = in.swiggy.android.feature.logout.a.y(i2, parcel);
                    break;
                case 5:
                    iA1 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 6:
                    iA2 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 7:
                    iBinderZ = in.swiggy.android.feature.logout.a.Z(i2, parcel);
                    break;
                case '\b':
                    zT = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    break;
                case '\t':
                    iA3 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '\n':
                    iBinderZ2 = in.swiggy.android.feature.logout.a.Z(i2, parcel);
                    break;
                case 11:
                    iA4 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '\f':
                    iA5 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '\r':
                    strW = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case 14:
                    bundleR = in.swiggy.android.feature.logout.a.r(i2, parcel);
                    break;
                case 15:
                    iA6 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 16:
                    zzcoVar = (zzco) in.swiggy.android.feature.logout.a.v(parcel, i2, zzco.CREATOR);
                    break;
                case 17:
                    iA7 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 18:
                    zzbyVar = (zzby) in.swiggy.android.feature.logout.a.v(parcel, i2, zzby.CREATOR);
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    iA8 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                default:
                    in.swiggy.android.feature.logout.a.i0(i2, parcel);
                    break;
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new zzcd(arrayListA, fX, iA0, arrayListY, iA1, iA2, iBinderZ, zT, iA3, iBinderZ2, iA4, iA5, strW, bundleR, iA6, zzcoVar, iA7, zzbyVar, iA8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzcd[i2];
    }
}
