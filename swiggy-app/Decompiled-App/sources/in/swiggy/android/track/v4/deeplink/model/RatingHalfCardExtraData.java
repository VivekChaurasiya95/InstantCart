package in.swiggy.android.track.v4.deeplink.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/track/v4/deeplink/model/RatingHalfCardExtraData;", "Landroid/os/Parcelable;", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RatingHalfCardExtraData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RatingHalfCardExtraData> CREATOR = new a(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66823a;

    public RatingHalfCardExtraData(String str) {
        str.getClass();
        this.f66823a = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RatingHalfCardExtraData) && Intrinsics.e(this.f66823a, ((RatingHalfCardExtraData) obj).f66823a);
    }

    public final int hashCode() {
        return this.f66823a.hashCode();
    }

    public final String toString() {
        return w.D("RatingHalfCardExtraData(requestId=", this.f66823a, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f66823a);
    }
}
