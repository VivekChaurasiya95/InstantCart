package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zznk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zznk> CREATOR = new com.google.android.gms.identity.intents.model.a(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21750a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21751c;

    public zznk(int i2, String str, long j2) {
        this.f21750a = str;
        this.b = j2;
        this.f21751c = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.Y0(parcel, 1, this.f21750a, false);
        com.facebook.internal.x.d1(parcel, 2, 8);
        parcel.writeLong(this.b);
        com.facebook.internal.x.d1(parcel, 3, 4);
        parcel.writeInt(this.f21751c);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
