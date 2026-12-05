package in.swiggy.dls.im.componentkit.items.tooltip;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.n0;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/tooltip/OrderInfoTooltipConfig;", "Lin/swiggy/dls/common_component_kit/model/tooltip/ToolTipConfig;", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OrderInfoTooltipConfig implements ToolTipConfig {

    @NotNull
    public static final Parcelable.Creator<OrderInfoTooltipConfig> CREATOR = new in.swiggy.android.trackkit.models.a(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f84086a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f84088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f84089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f84090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f84091g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Float f84092h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f84093i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Boolean f84094j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Integer f84095k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Float f84096l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Boolean f84097m;
    public final CornerRadius n;

    public OrderInfoTooltipConfig(float f2, float f3, String str, boolean z, RectF rectF, String str2, String str3, Float f4, Integer num, Boolean bool, Integer num2, Float f5, Boolean bool2, CornerRadius cornerRadius) {
        str.getClass();
        rectF.getClass();
        str2.getClass();
        str3.getClass();
        this.f84086a = f2;
        this.b = f3;
        this.f84087c = str;
        this.f84088d = z;
        this.f84089e = rectF;
        this.f84090f = str2;
        this.f84091g = str3;
        this.f84092h = f4;
        this.f84093i = num;
        this.f84094j = bool;
        this.f84095k = num2;
        this.f84096l = f5;
        this.f84097m = bool2;
        this.n = cornerRadius;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: C0, reason: from getter */
    public final boolean getF84088d() {
        return this.f84088d;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: E, reason: from getter */
    public final Boolean getF84094j() {
        return this.f84094j;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: F0, reason: from getter */
    public final Boolean getF84097m() {
        return this.f84097m;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: H, reason: from getter */
    public final CornerRadius getN() {
        return this.n;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: I, reason: from getter */
    public final Float getF84092h() {
        return this.f84092h;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: M, reason: from getter */
    public final Integer getF84093i() {
        return this.f84093i;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: X0, reason: from getter */
    public final Float getF84096l() {
        return this.f84096l;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderInfoTooltipConfig)) {
            return false;
        }
        OrderInfoTooltipConfig orderInfoTooltipConfig = (OrderInfoTooltipConfig) obj;
        return Float.compare(this.f84086a, orderInfoTooltipConfig.f84086a) == 0 && Float.compare(this.b, orderInfoTooltipConfig.b) == 0 && Intrinsics.e(this.f84087c, orderInfoTooltipConfig.f84087c) && this.f84088d == orderInfoTooltipConfig.f84088d && Intrinsics.e(this.f84089e, orderInfoTooltipConfig.f84089e) && Intrinsics.e(this.f84090f, orderInfoTooltipConfig.f84090f) && Intrinsics.e(this.f84091g, orderInfoTooltipConfig.f84091g) && Intrinsics.e(this.f84092h, orderInfoTooltipConfig.f84092h) && Intrinsics.e(this.f84093i, orderInfoTooltipConfig.f84093i) && Intrinsics.e(this.f84094j, orderInfoTooltipConfig.f84094j) && Intrinsics.e(this.f84095k, orderInfoTooltipConfig.f84095k) && Intrinsics.e(this.f84096l, orderInfoTooltipConfig.f84096l) && Intrinsics.e(this.f84097m, orderInfoTooltipConfig.f84097m) && Intrinsics.e(this.n, orderInfoTooltipConfig.n);
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getHeight, reason: from getter */
    public final float getB() {
        return this.b;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getOffset, reason: from getter */
    public final RectF getF84089e() {
        return this.f84089e;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getWidth, reason: from getter */
    public final float getF84086a() {
        return this.f84086a;
    }

    public final int hashCode() {
        int iB = w.b(w.b((this.f84089e.hashCode() + w.c(w.b(a1.c(this.b, Float.hashCode(this.f84086a) * 31, 31), 31, this.f84087c), 31, this.f84088d)) * 31, 31, this.f84090f), 31, this.f84091g);
        Float f2 = this.f84092h;
        int iHashCode = (iB + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.f84093i;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.f84094j;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.f84095k;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f3 = this.f84096l;
        int iHashCode5 = (iHashCode4 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Boolean bool2 = this.f84097m;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        CornerRadius cornerRadius = this.n;
        return iHashCode6 + (cornerRadius != null ? cornerRadius.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = w.t("OrderInfoTooltipConfig(width=", this.f84086a, ", height=", this.b, ", backgroundUrl=");
        androidx.compose.ui.unit.a.A(sbT, this.f84087c, ", roundedBadge=", this.f84088d, ", offset=");
        sbT.append(this.f84089e);
        sbT.append(", title=");
        sbT.append(this.f84090f);
        sbT.append(", description=");
        sbT.append(this.f84091g);
        sbT.append(", glowRadius=");
        sbT.append(this.f84092h);
        sbT.append(", glowColor=");
        sbT.append(this.f84093i);
        sbT.append(", glowEnabled=");
        sbT.append(this.f84094j);
        sbT.append(", borderColor=");
        sbT.append(this.f84095k);
        sbT.append(", borderWidth=");
        sbT.append(this.f84096l);
        sbT.append(", drawBorder=");
        sbT.append(this.f84097m);
        sbT.append(", highlightCornerRadius=");
        sbT.append(this.n);
        sbT.append(")");
        return sbT.toString();
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: u0, reason: from getter */
    public final Integer getF84095k() {
        return this.f84095k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeFloat(this.f84086a);
        parcel.writeFloat(this.b);
        parcel.writeString(this.f84087c);
        parcel.writeInt(this.f84088d ? 1 : 0);
        parcel.writeParcelable(this.f84089e, i2);
        parcel.writeString(this.f84090f);
        parcel.writeString(this.f84091g);
        Float f2 = this.f84092h;
        if (f2 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f2);
        }
        Integer num = this.f84093i;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        Boolean bool = this.f84094j;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        Integer num2 = this.f84095k;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num2);
        }
        Float f3 = this.f84096l;
        if (f3 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f3);
        }
        Boolean bool2 = this.f84097m;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool2);
        }
        parcel.writeParcelable(this.n, i2);
    }
}
