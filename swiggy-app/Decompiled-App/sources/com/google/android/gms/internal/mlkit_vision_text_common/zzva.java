package com.google.android.gms.internal.mlkit_vision_text_common;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.feature.logout.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class zzva implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = a.m0(parcel);
        String strW = null;
        Rect rect = null;
        ArrayList arrayListA = null;
        String strW2 = null;
        ArrayList arrayListA2 = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            char c2 = (char) i2;
            if (c2 == 1) {
                strW = a.w(i2, parcel);
            } else if (c2 == 2) {
                rect = (Rect) a.v(parcel, i2, Rect.CREATOR);
            } else if (c2 == 3) {
                arrayListA = a.A(parcel, i2, Point.CREATOR);
            } else if (c2 == 4) {
                strW2 = a.w(i2, parcel);
            } else if (c2 != 5) {
                a.i0(i2, parcel);
            } else {
                arrayListA2 = a.A(parcel, i2, zzvd.CREATOR);
            }
        }
        a.B(iM0, parcel);
        return new zzuz(strW, rect, arrayListA, strW2, arrayListA2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzuz[i2];
    }
}
