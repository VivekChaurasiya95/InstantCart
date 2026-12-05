package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceMetaData extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<DeviceMetaData> CREATOR = new com.google.android.exoplayer2.scheduler.a(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20351a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f20352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f20353d;

    public DeviceMetaData(int i2, boolean z, long j2, boolean z2) {
        this.f20351a = i2;
        this.b = z;
        this.f20352c = j2;
        this.f20353d = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20351a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        x.d1(parcel, 3, 8);
        parcel.writeLong(this.f20352c);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20353d ? 1 : 0);
        x.f1(iE1, parcel);
    }
}
