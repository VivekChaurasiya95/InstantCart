package in.swiggy.dls.im.componentkit.items.tooltip;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.n0;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig;
import in.swiggy.dls.common_component_kit.model.tooltip.TooltipChromeConfig;
import in.swiggy.dls.common_component_kit.model.tooltip.TooltipPointerConfig;
import in.swiggy.dls.common_component_kit.model.tooltip.TooltipPointerShape;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/tooltip/SwitchTooltipConfig;", "Lin/swiggy/dls/common_component_kit/model/tooltip/ToolTipConfig;", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SwitchTooltipConfig implements ToolTipConfig {

    @NotNull
    public static final Parcelable.Creator<SwitchTooltipConfig> CREATOR = new in.swiggy.android.track.v4.deeplink.model.a(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f84110a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f84111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f84112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f84113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f84114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f84115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f84116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f84117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f84118j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f84119k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f84120l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f84121m;
    public final String n;
    public final boolean o;
    public final RectF p;
    public final Float q;
    public final Integer r;
    public final Boolean s;
    public final Integer t;
    public final Float u;
    public final Boolean v;
    public final CornerRadius w;

    public SwitchTooltipConfig(float f2, float f3, float f4, float f5, float f6, float f7, int i2, int i3, int i4, float f8, float f9, String str, String str2, String str3, boolean z, RectF rectF, Float f10, Integer num, Boolean bool, Integer num2, Float f11, Boolean bool2, CornerRadius cornerRadius) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        rectF.getClass();
        this.f84110a = f2;
        this.b = f3;
        this.f84111c = f4;
        this.f84112d = f5;
        this.f84113e = f6;
        this.f84114f = f7;
        this.f84115g = i2;
        this.f84116h = i3;
        this.f84117i = i4;
        this.f84118j = f8;
        this.f84119k = f9;
        this.f84120l = str;
        this.f84121m = str2;
        this.n = str3;
        this.o = z;
        this.p = rectF;
        this.q = f10;
        this.r = num;
        this.s = bool;
        this.t = num2;
        this.u = f11;
        this.v = bool2;
        this.w = cornerRadius;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: C0, reason: from getter */
    public final boolean getO() {
        return this.o;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: E, reason: from getter */
    public final Boolean getS() {
        return this.s;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: F0, reason: from getter */
    public final Boolean getV() {
        return this.v;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: H, reason: from getter */
    public final CornerRadius getW() {
        return this.w;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: I, reason: from getter */
    public final Float getQ() {
        return this.q;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: M, reason: from getter */
    public final Integer getR() {
        return this.r;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: X0, reason: from getter */
    public final Float getU() {
        return this.u;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    public final TooltipChromeConfig d() {
        return new TooltipChromeConfig(Float.valueOf(this.f84111c), new TooltipPointerConfig(this.f84112d, this.f84113e, this.f84114f, TooltipPointerShape.CURVED_WINGS, Integer.valueOf(this.f84115g), Integer.valueOf(this.f84116h), Integer.valueOf(this.f84117i)), Float.valueOf(this.f84118j), Float.valueOf(this.f84119k));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SwitchTooltipConfig)) {
            return false;
        }
        SwitchTooltipConfig switchTooltipConfig = (SwitchTooltipConfig) obj;
        return Float.compare(this.f84110a, switchTooltipConfig.f84110a) == 0 && Float.compare(this.b, switchTooltipConfig.b) == 0 && Float.compare(this.f84111c, switchTooltipConfig.f84111c) == 0 && Float.compare(this.f84112d, switchTooltipConfig.f84112d) == 0 && Float.compare(this.f84113e, switchTooltipConfig.f84113e) == 0 && Float.compare(this.f84114f, switchTooltipConfig.f84114f) == 0 && this.f84115g == switchTooltipConfig.f84115g && this.f84116h == switchTooltipConfig.f84116h && this.f84117i == switchTooltipConfig.f84117i && Float.compare(this.f84118j, switchTooltipConfig.f84118j) == 0 && Float.compare(this.f84119k, switchTooltipConfig.f84119k) == 0 && Intrinsics.e(this.f84120l, switchTooltipConfig.f84120l) && Intrinsics.e(this.f84121m, switchTooltipConfig.f84121m) && Intrinsics.e(this.n, switchTooltipConfig.n) && this.o == switchTooltipConfig.o && Intrinsics.e(this.p, switchTooltipConfig.p) && Intrinsics.e(this.q, switchTooltipConfig.q) && Intrinsics.e(this.r, switchTooltipConfig.r) && Intrinsics.e(this.s, switchTooltipConfig.s) && Intrinsics.e(this.t, switchTooltipConfig.t) && Intrinsics.e(this.u, switchTooltipConfig.u) && Intrinsics.e(this.v, switchTooltipConfig.v) && Intrinsics.e(this.w, switchTooltipConfig.w);
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getHeight, reason: from getter */
    public final float getB() {
        return this.b;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getOffset, reason: from getter */
    public final RectF getP() {
        return this.p;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getWidth, reason: from getter */
    public final float getF84110a() {
        return this.f84110a;
    }

    public final int hashCode() {
        int iHashCode = (this.p.hashCode() + w.c(w.b(w.b(w.b(a1.c(this.f84119k, a1.c(this.f84118j, l.b(this.f84117i, l.b(this.f84116h, l.b(this.f84115g, a1.c(this.f84114f, a1.c(this.f84113e, a1.c(this.f84112d, a1.c(this.f84111c, a1.c(this.b, Float.hashCode(this.f84110a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.f84120l), 31, this.f84121m), 31, this.n), 31, this.o)) * 31;
        Float f2 = this.q;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.r;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.s;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.t;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f3 = this.u;
        int iHashCode6 = (iHashCode5 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Boolean bool2 = this.v;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        CornerRadius cornerRadius = this.w;
        return iHashCode7 + (cornerRadius != null ? cornerRadius.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = w.t("SwitchTooltipConfig(width=", this.f84110a, ", height=", this.b, ", bodyHeight=");
        com.google.android.gms.internal.ads.a.x(sbT, this.f84111c, ", arrowWidth=", this.f84112d, ", arrowHeight=");
        com.google.android.gms.internal.ads.a.x(sbT, this.f84113e, ", bodyCornerRadius=", this.f84114f, ", leftArrowColor=");
        l.B(this.f84115g, this.f84116h, ", middleArrowColor=", ", rightArrowColor=", sbT);
        sbT.append(this.f84117i);
        sbT.append(", horizontalScreenMargin=");
        sbT.append(this.f84118j);
        sbT.append(", edgeArrowInset=");
        sbT.append(this.f84119k);
        sbT.append(", logoUrl=");
        sbT.append(this.f84120l);
        sbT.append(", description=");
        androidx.compose.ui.unit.a.z(sbT, this.f84121m, ", backgroundUrl=", this.n, ", roundedBadge=");
        sbT.append(this.o);
        sbT.append(", offset=");
        sbT.append(this.p);
        sbT.append(", glowRadius=");
        sbT.append(this.q);
        sbT.append(", glowColor=");
        sbT.append(this.r);
        sbT.append(", glowEnabled=");
        sbT.append(this.s);
        sbT.append(", borderColor=");
        sbT.append(this.t);
        sbT.append(", borderWidth=");
        sbT.append(this.u);
        sbT.append(", drawBorder=");
        sbT.append(this.v);
        sbT.append(", highlightCornerRadius=");
        sbT.append(this.w);
        sbT.append(")");
        return sbT.toString();
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: u0, reason: from getter */
    public final Integer getT() {
        return this.t;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeFloat(this.f84110a);
        parcel.writeFloat(this.b);
        parcel.writeFloat(this.f84111c);
        parcel.writeFloat(this.f84112d);
        parcel.writeFloat(this.f84113e);
        parcel.writeFloat(this.f84114f);
        parcel.writeInt(this.f84115g);
        parcel.writeInt(this.f84116h);
        parcel.writeInt(this.f84117i);
        parcel.writeFloat(this.f84118j);
        parcel.writeFloat(this.f84119k);
        parcel.writeString(this.f84120l);
        parcel.writeString(this.f84121m);
        parcel.writeString(this.n);
        parcel.writeInt(this.o ? 1 : 0);
        parcel.writeParcelable(this.p, i2);
        Float f2 = this.q;
        if (f2 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f2);
        }
        Integer num = this.r;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        Boolean bool = this.s;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        Integer num2 = this.t;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num2);
        }
        Float f3 = this.u;
        if (f3 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f3);
        }
        Boolean bool2 = this.v;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool2);
        }
        parcel.writeParcelable(this.w, i2);
    }
}
