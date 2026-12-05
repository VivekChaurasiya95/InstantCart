package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class zzai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzai> CREATOR = new com.google.android.exoplayer2.offline.b(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20815a;

    public zzai(int i2) {
        this.f20815a = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20815a);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
