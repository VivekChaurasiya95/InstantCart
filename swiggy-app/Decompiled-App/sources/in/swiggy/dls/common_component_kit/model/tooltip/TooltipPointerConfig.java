package in.swiggy.dls.common_component_kit.model.tooltip;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/common_component_kit/model/tooltip/TooltipPointerConfig;", "Landroid/os/Parcelable;", "common_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TooltipPointerConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TooltipPointerConfig> CREATOR = new in.swiggy.android.track.v4.deeplink.model.a(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f79703a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f79704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TooltipPointerShape f79705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f79706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f79707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f79708g;

    public TooltipPointerConfig(float f2, float f3, float f4, TooltipPointerShape tooltipPointerShape, Integer num, Integer num2, Integer num3) {
        tooltipPointerShape.getClass();
        this.f79703a = f2;
        this.b = f3;
        this.f79704c = f4;
        this.f79705d = tooltipPointerShape;
        this.f79706e = num;
        this.f79707f = num2;
        this.f79708g = num3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TooltipPointerConfig)) {
            return false;
        }
        TooltipPointerConfig tooltipPointerConfig = (TooltipPointerConfig) obj;
        return Float.compare(this.f79703a, tooltipPointerConfig.f79703a) == 0 && Float.compare(this.b, tooltipPointerConfig.b) == 0 && Float.compare(this.f79704c, tooltipPointerConfig.f79704c) == 0 && this.f79705d == tooltipPointerConfig.f79705d && Intrinsics.e(this.f79706e, tooltipPointerConfig.f79706e) && Intrinsics.e(this.f79707f, tooltipPointerConfig.f79707f) && Intrinsics.e(this.f79708g, tooltipPointerConfig.f79708g);
    }

    public final int hashCode() {
        int iHashCode = (this.f79705d.hashCode() + a1.c(this.f79704c, a1.c(this.b, Float.hashCode(this.f79703a) * 31, 31), 31)) * 31;
        Integer num = this.f79706e;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f79707f;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f79708g;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = w.t("TooltipPointerConfig(width=", this.f79703a, ", height=", this.b, ", bodyCornerRadius=");
        sbT.append(this.f79704c);
        sbT.append(", shape=");
        sbT.append(this.f79705d);
        sbT.append(", startColor=");
        a1.A(sbT, this.f79706e, ", centerColor=", this.f79707f, ", endColor=");
        return a1.l(sbT, this.f79708g, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeFloat(this.f79703a);
        parcel.writeFloat(this.b);
        parcel.writeFloat(this.f79704c);
        parcel.writeString(this.f79705d.name());
        Integer num = this.f79706e;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        Integer num2 = this.f79707f;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num2);
        }
        Integer num3 = this.f79708g;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num3);
        }
    }
}
