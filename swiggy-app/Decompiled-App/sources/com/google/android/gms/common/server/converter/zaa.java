package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.moduleinstall.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = new a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20853a;
    public final StringToIntConverter b;

    public zaa(StringToIntConverter stringToIntConverter) {
        this.f20853a = 1;
        this.b = stringToIntConverter;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20853a);
        x.X0(parcel, 2, this.b, i2, false);
        x.f1(iE1, parcel);
    }

    public zaa(int i2, StringToIntConverter stringToIntConverter) {
        this.f20853a = i2;
        this.b = stringToIntConverter;
    }
}
