package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = new com.google.android.gms.common.moduleinstall.b(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20874a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FastJsonResponse$Field f20875c;

    public zam(FastJsonResponse$Field fastJsonResponse$Field, String str) {
        this.f20874a = 1;
        this.b = str;
        this.f20875c = fastJsonResponse$Field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20874a);
        x.Y0(parcel, 2, this.b, false);
        x.X0(parcel, 3, this.f20875c, i2, false);
        x.f1(iE1, parcel);
    }

    public zam(FastJsonResponse$Field fastJsonResponse$Field, String str, int i2) {
        this.f20874a = i2;
        this.b = str;
        this.f20875c = fastJsonResponse$Field;
    }
}
