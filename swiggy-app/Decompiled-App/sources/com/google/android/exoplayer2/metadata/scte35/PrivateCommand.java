package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.x;
import com.google.android.gms.maps.model.j;

/* JADX INFO: loaded from: classes3.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new j(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18025a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f18026c;

    public PrivateCommand(Parcel parcel) {
        this.f18025a = parcel.readLong();
        this.b = parcel.readLong();
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i2 = x.f19759a;
        this.f18026c = bArrCreateByteArray;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f18025a);
        parcel.writeLong(this.b);
        parcel.writeByteArray(this.f18026c);
    }

    public PrivateCommand(long j2, long j3, byte[] bArr) {
        this.f18025a = j3;
        this.b = j2;
        this.f18026c = bArr;
    }
}
