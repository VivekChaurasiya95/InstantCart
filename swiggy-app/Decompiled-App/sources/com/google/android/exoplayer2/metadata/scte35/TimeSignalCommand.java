package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.j;

/* JADX INFO: loaded from: classes3.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new j(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18040a;
    public final long b;

    public TimeSignalCommand(long j2, long j3) {
        this.f18040a = j2;
        this.b = j3;
    }

    public static long a(long j2, com.bumptech.glide.util.a aVar) {
        long jQ = aVar.q();
        if ((128 & jQ) != 0) {
            return 8589934591L & ((((jQ & 1) << 32) | aVar.r()) + j2);
        }
        return -9223372036854775807L;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f18040a);
        parcel.writeLong(this.b);
    }
}
