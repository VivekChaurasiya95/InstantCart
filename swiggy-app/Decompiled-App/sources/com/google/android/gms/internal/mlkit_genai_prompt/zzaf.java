package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaf implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        int iA0 = 0;
        int iA1 = 0;
        int iA2 = 0;
        int iA3 = 0;
        int iA4 = 0;
        int iA5 = 0;
        int iA6 = 0;
        int iA7 = 0;
        ArrayList arrayListA = null;
        IBinder iBinderZ = null;
        IBinder iBinderZ2 = null;
        ArrayList arrayListA2 = null;
        String strW = null;
        String strW2 = null;
        String strW3 = null;
        String strW4 = null;
        float fX = 0.0f;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    arrayListA = in.swiggy.android.feature.logout.a.A(parcel, i2, zzz.CREATOR);
                    break;
                case 2:
                    fX = in.swiggy.android.feature.logout.a.X(i2, parcel);
                    break;
                case 3:
                    iA0 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 4:
                    iA1 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 5:
                    iBinderZ = in.swiggy.android.feature.logout.a.Z(i2, parcel);
                    break;
                case 6:
                    iA2 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 7:
                    iBinderZ2 = in.swiggy.android.feature.logout.a.Z(i2, parcel);
                    break;
                case '\b':
                    arrayListA2 = in.swiggy.android.feature.logout.a.A(parcel, i2, ParcelFileDescriptor.CREATOR);
                    break;
                case '\t':
                    iA3 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case '\n':
                    iA4 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 11:
                    strW = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case '\f':
                    strW2 = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case '\r':
                    strW3 = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case 14:
                    strW4 = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case 15:
                    iA5 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 16:
                    iA6 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 17:
                    iA7 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                default:
                    in.swiggy.android.feature.logout.a.i0(i2, parcel);
                    break;
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new zzae(arrayListA, fX, iA0, iA1, iBinderZ, iA2, iBinderZ2, arrayListA2, iA3, iA4, strW, strW2, strW3, strW4, iA5, iA6, iA7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzae[i2];
    }
}
