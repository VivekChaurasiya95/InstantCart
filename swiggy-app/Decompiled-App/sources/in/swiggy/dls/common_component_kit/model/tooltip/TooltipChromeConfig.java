package in.swiggy.dls.common_component_kit.model.tooltip;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.dagger.n0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/common_component_kit/model/tooltip/TooltipChromeConfig;", "Landroid/os/Parcelable;", "common_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TooltipChromeConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TooltipChromeConfig> CREATOR = new in.swiggy.android.trackkit.models.a(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f79700a;
    public final TooltipPointerConfig b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f79701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f79702d;

    public TooltipChromeConfig(Float f2, TooltipPointerConfig tooltipPointerConfig, Float f3, Float f4) {
        this.f79700a = f2;
        this.b = tooltipPointerConfig;
        this.f79701c = f3;
        this.f79702d = f4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TooltipChromeConfig)) {
            return false;
        }
        TooltipChromeConfig tooltipChromeConfig = (TooltipChromeConfig) obj;
        return Intrinsics.e(this.f79700a, tooltipChromeConfig.f79700a) && Intrinsics.e(this.b, tooltipChromeConfig.b) && Intrinsics.e(this.f79701c, tooltipChromeConfig.f79701c) && Intrinsics.e(this.f79702d, tooltipChromeConfig.f79702d);
    }

    public final int hashCode() {
        Float f2 = this.f79700a;
        int iHashCode = (f2 == null ? 0 : f2.hashCode()) * 31;
        TooltipPointerConfig tooltipPointerConfig = this.b;
        int iHashCode2 = (iHashCode + (tooltipPointerConfig == null ? 0 : tooltipPointerConfig.hashCode())) * 31;
        Float f3 = this.f79701c;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.f79702d;
        return iHashCode3 + (f4 != null ? f4.hashCode() : 0);
    }

    public final String toString() {
        return "TooltipChromeConfig(bodyHeight=" + this.f79700a + ", pointer=" + this.b + ", horizontalScreenMargin=" + this.f79701c + ", pointerEdgeInset=" + this.f79702d + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Float f2 = this.f79700a;
        if (f2 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f2);
        }
        TooltipPointerConfig tooltipPointerConfig = this.b;
        if (tooltipPointerConfig == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            tooltipPointerConfig.writeToParcel(parcel, i2);
        }
        Float f3 = this.f79701c;
        if (f3 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f3);
        }
        Float f4 = this.f79702d;
        if (f4 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f4);
        }
    }
}
