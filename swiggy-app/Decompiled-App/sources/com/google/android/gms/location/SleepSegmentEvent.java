package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.w;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class SleepSegmentEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SleepSegmentEvent> CREATOR = new com.google.android.gms.identity.intents.model.b(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f21140a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21143e;

    public SleepSegmentEvent(int i2, int i3, long j2, long j3, int i4) {
        c0.b(j2 <= j3, "endTimeMillis must be greater than or equal to startTimeMillis");
        this.f21140a = j2;
        this.b = j3;
        this.f21141c = i2;
        this.f21142d = i3;
        this.f21143e = i4;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SleepSegmentEvent) {
            SleepSegmentEvent sleepSegmentEvent = (SleepSegmentEvent) obj;
            if (this.f21140a == sleepSegmentEvent.f21140a && this.b == sleepSegmentEvent.b && this.f21141c == sleepSegmentEvent.f21141c && this.f21142d == sleepSegmentEvent.f21142d && this.f21143e == sleepSegmentEvent.f21143e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f21140a), Long.valueOf(this.b), Integer.valueOf(this.f21141c)});
    }

    public final String toString() {
        StringBuilder sbS = w.s(this.f21140a, "startMillis=", ", endMillis=");
        sbS.append(this.b);
        sbS.append(", status=");
        sbS.append(this.f21141c);
        return sbS.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        c0.i(parcel);
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 8);
        parcel.writeLong(this.f21140a);
        x.d1(parcel, 2, 8);
        parcel.writeLong(this.b);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f21141c);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f21142d);
        x.d1(parcel, 5, 4);
        parcel.writeInt(this.f21143e);
        x.f1(iE1, parcel);
    }
}
