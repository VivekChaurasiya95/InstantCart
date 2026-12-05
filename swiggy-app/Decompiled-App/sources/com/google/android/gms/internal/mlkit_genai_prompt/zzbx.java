package com.google.android.gms.internal.mlkit_genai_prompt;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbx implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        String strW = null;
        Bitmap bitmap = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        zzbu zzbuVar = null;
        int iA0 = 0;
        int iA1 = 0;
        boolean zT = false;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    iA0 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 2:
                    strW = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case 3:
                    bitmap = (Bitmap) in.swiggy.android.feature.logout.a.v(parcel, i2, Bitmap.CREATOR);
                    break;
                case 4:
                    iA1 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 5:
                    parcelFileDescriptor = (ParcelFileDescriptor) in.swiggy.android.feature.logout.a.v(parcel, i2, ParcelFileDescriptor.CREATOR);
                    break;
                case 6:
                    zT = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    break;
                case 7:
                    zzbuVar = (zzbu) in.swiggy.android.feature.logout.a.v(parcel, i2, zzbu.CREATOR);
                    break;
                default:
                    in.swiggy.android.feature.logout.a.i0(i2, parcel);
                    break;
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new zzbw(iA0, strW, bitmap, iA1, parcelFileDescriptor, zT, zzbuVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzbw[i2];
    }
}
