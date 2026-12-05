package in.swiggy.android.trackkit.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsflyer.internal.k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/trackkit/models/TrackOrderStatusPnData;", "Landroid/os/Parcelable;", "track-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TrackOrderStatusPnData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TrackOrderStatusPnData> CREATOR = new in.swiggy.android.track.v4.deeplink.model.a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f67912a;
    public final String b;

    public TrackOrderStatusPnData(boolean z, String str) {
        this.f67912a = z;
        this.b = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackOrderStatusPnData)) {
            return false;
        }
        TrackOrderStatusPnData trackOrderStatusPnData = (TrackOrderStatusPnData) obj;
        return this.f67912a == trackOrderStatusPnData.f67912a && Intrinsics.e(this.b, trackOrderStatusPnData.b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f67912a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return k.h("TrackOrderStatusPnData(trackOrderStatusPN=", ", trackOrderPnTitle=", this.b, this.f67912a, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.f67912a ? 1 : 0);
        parcel.writeString(this.b);
    }
}
