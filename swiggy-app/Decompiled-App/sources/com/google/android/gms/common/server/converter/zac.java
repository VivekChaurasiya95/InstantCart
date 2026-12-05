package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.moduleinstall.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zac> CREATOR = new a(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20854a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20855c;

    public zac(String str, int i2) {
        this.f20854a = 1;
        this.b = str;
        this.f20855c = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20854a);
        x.Y0(parcel, 2, this.b, false);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20855c);
        x.f1(iE1, parcel);
    }

    public zac(int i2, String str, int i3) {
        this.f20854a = i2;
        this.b = str;
        this.f20855c = i3;
    }
}
