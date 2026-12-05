package android.support.v4.media;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.r;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new r(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f89a;
    public final float b;

    public RatingCompat(float f2, int i2) {
        this.f89a = i2;
        this.b = f2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f89a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.f89a);
        sb.append(" rating=");
        float f2 = this.b;
        sb.append(f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? "unrated" : String.valueOf(f2));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f89a);
        parcel.writeFloat(this.b);
    }
}
