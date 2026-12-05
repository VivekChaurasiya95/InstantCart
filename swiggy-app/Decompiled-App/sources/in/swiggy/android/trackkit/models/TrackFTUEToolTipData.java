package in.swiggy.android.trackkit.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/trackkit/models/TrackFTUEToolTipData;", "Landroid/os/Parcelable;", "track-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class TrackFTUEToolTipData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TrackFTUEToolTipData> CREATOR = new a(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f67910a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FTUEType f67911c;

    public TrackFTUEToolTipData(String str, int i2, FTUEType fTUEType) {
        fTUEType.getClass();
        this.f67910a = str;
        this.b = i2;
        this.f67911c = fTUEType;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackFTUEToolTipData)) {
            return false;
        }
        TrackFTUEToolTipData trackFTUEToolTipData = (TrackFTUEToolTipData) obj;
        return Intrinsics.e(this.f67910a, trackFTUEToolTipData.f67910a) && this.b == trackFTUEToolTipData.b && this.f67911c == trackFTUEToolTipData.f67911c;
    }

    public final int hashCode() {
        String str = this.f67910a;
        return this.f67911c.hashCode() + l.b(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "TrackFTUEToolTipData(title=", this.f67910a, ", duration=", ", type=");
        sbR.append(this.f67911c);
        sbR.append(")");
        return sbR.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f67910a);
        parcel.writeInt(this.b);
        parcel.writeString(this.f67911c.name());
    }
}
