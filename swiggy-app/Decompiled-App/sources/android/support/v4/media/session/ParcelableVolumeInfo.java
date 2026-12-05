package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f93a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f94c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f95d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f96e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f93a);
        parcel.writeInt(this.f94c);
        parcel.writeInt(this.f95d);
        parcel.writeInt(this.f96e);
        parcel.writeInt(this.b);
    }
}
