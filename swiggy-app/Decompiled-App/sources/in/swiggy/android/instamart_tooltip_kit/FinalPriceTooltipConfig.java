package in.swiggy.android.instamart_tooltip_kit;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/instamart_tooltip_kit/FinalPriceTooltipConfig;", "Lin/swiggy/dls/common_component_kit/model/tooltip/ToolTipConfig;", "instamart-tooltip-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FinalPriceTooltipConfig implements ToolTipConfig {

    @NotNull
    public static final Parcelable.Creator<FinalPriceTooltipConfig> CREATOR = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f54268a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f54269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f54270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f54271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Float f54272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f54273g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f54274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f54275i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Float f54276j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f54277k;

    public FinalPriceTooltipConfig(float f2, float f3, String str, boolean z, RectF rectF, Float f4, Integer num, Boolean bool, Integer num2, Float f5, Boolean bool2) {
        str.getClass();
        rectF.getClass();
        this.f54268a = f2;
        this.b = f3;
        this.f54269c = str;
        this.f54270d = z;
        this.f54271e = rectF;
        this.f54272f = f4;
        this.f54273g = num;
        this.f54274h = bool;
        this.f54275i = num2;
        this.f54276j = f5;
        this.f54277k = bool2;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: C0, reason: from getter */
    public final boolean getF54270d() {
        return this.f54270d;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: E, reason: from getter */
    public final Boolean getF54274h() {
        return this.f54274h;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: F0, reason: from getter */
    public final Boolean getF54277k() {
        return this.f54277k;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: I, reason: from getter */
    public final Float getF54272f() {
        return this.f54272f;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: M, reason: from getter */
    public final Integer getF54273g() {
        return this.f54273g;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: X0, reason: from getter */
    public final Float getF54276j() {
        return this.f54276j;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FinalPriceTooltipConfig)) {
            return false;
        }
        FinalPriceTooltipConfig finalPriceTooltipConfig = (FinalPriceTooltipConfig) obj;
        return Float.compare(this.f54268a, finalPriceTooltipConfig.f54268a) == 0 && Float.compare(this.b, finalPriceTooltipConfig.b) == 0 && Intrinsics.e(this.f54269c, finalPriceTooltipConfig.f54269c) && this.f54270d == finalPriceTooltipConfig.f54270d && Intrinsics.e(this.f54271e, finalPriceTooltipConfig.f54271e) && Intrinsics.e(this.f54272f, finalPriceTooltipConfig.f54272f) && Intrinsics.e(this.f54273g, finalPriceTooltipConfig.f54273g) && Intrinsics.e(this.f54274h, finalPriceTooltipConfig.f54274h) && Intrinsics.e(this.f54275i, finalPriceTooltipConfig.f54275i) && Intrinsics.e(this.f54276j, finalPriceTooltipConfig.f54276j) && Intrinsics.e(this.f54277k, finalPriceTooltipConfig.f54277k);
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getHeight, reason: from getter */
    public final float getB() {
        return this.b;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getOffset, reason: from getter */
    public final RectF getF54271e() {
        return this.f54271e;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getWidth, reason: from getter */
    public final float getF54268a() {
        return this.f54268a;
    }

    public final int hashCode() {
        int iHashCode = (this.f54271e.hashCode() + defpackage.w.c(defpackage.w.b(androidx.appcompat.widget.a1.c(this.b, Float.hashCode(this.f54268a) * 31, 31), 31, this.f54269c), 31, this.f54270d)) * 31;
        Float f2 = this.f54272f;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.f54273g;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.f54274h;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.f54275i;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f3 = this.f54276j;
        int iHashCode6 = (iHashCode5 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Boolean bool2 = this.f54277k;
        return iHashCode6 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = defpackage.w.t("FinalPriceTooltipConfig(width=", this.f54268a, ", height=", this.b, ", backgroundUrl=");
        androidx.compose.ui.unit.a.A(sbT, this.f54269c, ", roundedBadge=", this.f54270d, ", offset=");
        sbT.append(this.f54271e);
        sbT.append(", glowRadius=");
        sbT.append(this.f54272f);
        sbT.append(", glowColor=");
        sbT.append(this.f54273g);
        sbT.append(", glowEnabled=");
        sbT.append(this.f54274h);
        sbT.append(", borderColor=");
        sbT.append(this.f54275i);
        sbT.append(", borderWidth=");
        sbT.append(this.f54276j);
        sbT.append(", drawBorder=");
        return com.appsflyer.internal.k.j(sbT, this.f54277k, ")");
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: u0, reason: from getter */
    public final Integer getF54275i() {
        return this.f54275i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeFloat(this.f54268a);
        parcel.writeFloat(this.b);
        parcel.writeString(this.f54269c);
        parcel.writeInt(this.f54270d ? 1 : 0);
        parcel.writeParcelable(this.f54271e, i2);
        Float f2 = this.f54272f;
        if (f2 == null) {
            parcel.writeInt(0);
        } else {
            in.swiggy.android.dagger.n0.y(parcel, 1, f2);
        }
        Integer num = this.f54273g;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        Boolean bool = this.f54274h;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            com.swiggy.assure.v1.x0.s(parcel, 1, bool);
        }
        Integer num2 = this.f54275i;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num2);
        }
        Float f3 = this.f54276j;
        if (f3 == null) {
            parcel.writeInt(0);
        } else {
            in.swiggy.android.dagger.n0.y(parcel, 1, f3);
        }
        Boolean bool2 = this.f54277k;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            com.swiggy.assure.v1.x0.s(parcel, 1, bool2);
        }
    }
}
