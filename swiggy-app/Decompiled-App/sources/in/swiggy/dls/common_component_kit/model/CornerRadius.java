package in.swiggy.dls.common_component_kit.model;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.dagger.n0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/common_component_kit/model/CornerRadius;", "Landroid/os/Parcelable;", "common_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CornerRadius implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CornerRadius> CREATOR = new in.swiggy.android.track.v4.deeplink.model.a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f79598a;
    public final Float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f79599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f79600d;

    public CornerRadius(Float f2, Float f3, Float f4, Float f5) {
        this.f79598a = f2;
        this.b = f3;
        this.f79599c = f4;
        this.f79600d = f5;
    }

    public final boolean a() {
        Float f2 = this.f79598a;
        if ((f2 != null ? f2.floatValue() : 0.0f) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return true;
        }
        Float f3 = this.b;
        if ((f3 != null ? f3.floatValue() : 0.0f) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return true;
        }
        Float f4 = this.f79599c;
        if ((f4 != null ? f4.floatValue() : 0.0f) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return true;
        }
        Float f5 = this.f79600d;
        return (f5 != null ? f5.floatValue() : 0.0f) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CornerRadius)) {
            return false;
        }
        CornerRadius cornerRadius = (CornerRadius) obj;
        return Intrinsics.e(this.f79598a, cornerRadius.f79598a) && Intrinsics.e(this.b, cornerRadius.b) && Intrinsics.e(this.f79599c, cornerRadius.f79599c) && Intrinsics.e(this.f79600d, cornerRadius.f79600d);
    }

    public final int hashCode() {
        Float f2 = this.f79598a;
        int iHashCode = (f2 == null ? 0 : f2.hashCode()) * 31;
        Float f3 = this.b;
        int iHashCode2 = (iHashCode + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.f79599c;
        int iHashCode3 = (iHashCode2 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.f79600d;
        return iHashCode3 + (f5 != null ? f5.hashCode() : 0);
    }

    public final String toString() {
        return "CornerRadius(topLeft=" + this.f79598a + ", topRight=" + this.b + ", bottomLeft=" + this.f79599c + ", bottomRight=" + this.f79600d + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Float f2 = this.f79598a;
        if (f2 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f2);
        }
        Float f3 = this.b;
        if (f3 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f3);
        }
        Float f4 = this.f79599c;
        if (f4 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f4);
        }
        Float f5 = this.f79600d;
        if (f5 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f5);
        }
    }
}
