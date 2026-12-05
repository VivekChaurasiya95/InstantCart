package com.google.android.gms.internal.mlkit_vision_text_common;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class zzvc implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        String strW = null;
        Rect rect = null;
        ArrayList arrayListA = null;
        String strW2 = null;
        ArrayList arrayListA2 = null;
        float fX = 0.0f;
        float fX2 = 0.0f;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    strW = a.w(i2, parcel);
                    break;
                case 2:
                    rect = (Rect) a.v(parcel, i2, Rect.CREATOR);
                    break;
                case 3:
                    arrayListA = a.A(parcel, i2, Point.CREATOR);
                    break;
                case 4:
                    strW2 = a.w(i2, parcel);
                    break;
                case 5:
                    fX = a.X(i2, parcel);
                    break;
                case 6:
                    fX2 = a.X(i2, parcel);
                    break;
                case 7:
                    arrayListA2 = a.A(parcel, i2, zzvj.CREATOR);
                    break;
                default:
                    a.i0(i2, parcel);
                    break;
            }
        }
        a.B(iM0, parcel);
        return new zzvb(strW, rect, arrayListA, strW2, fX, fX2, arrayListA2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzvb[i2];
    }
}
