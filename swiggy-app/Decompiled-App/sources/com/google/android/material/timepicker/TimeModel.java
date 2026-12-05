package com.google.android.material.timepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22557a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22559d;

    public TimeModel(Parcel parcel) {
        int i2 = parcel.readInt();
        int i3 = parcel.readInt();
        int i4 = parcel.readInt();
        int i5 = parcel.readInt();
        this.b = i2;
        this.f22558c = i3;
        this.f22559d = i4;
        this.f22557a = i5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.b == timeModel.b && this.f22558c == timeModel.f22558c && this.f22557a == timeModel.f22557a && this.f22559d == timeModel.f22559d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f22557a), Integer.valueOf(this.b), Integer.valueOf(this.f22558c), Integer.valueOf(this.f22559d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.b);
        parcel.writeInt(this.f22558c);
        parcel.writeInt(this.f22559d);
        parcel.writeInt(this.f22557a);
    }
}
