package in.swiggy.dls.im.componentkit.items.tooltip;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.google.mlkit.vision.barcode.common.Barcode;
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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/tooltip/ImageTooltipConfig;", "Lin/swiggy/dls/common_component_kit/model/tooltip/ToolTipConfig;", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ImageTooltipConfig implements ToolTipConfig {

    @NotNull
    public static final Parcelable.Creator<ImageTooltipConfig> CREATOR = new in.swiggy.android.trackkit.models.a(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f84063a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f84065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CornerRadius f84066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f84067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Float f84068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f84069h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f84070i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f84071j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Float f84072k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Boolean f84073l;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ImageTooltipConfig(float f2, float f3, String str, boolean z, CornerRadius cornerRadius, RectF rectF, Integer num, Integer num2, int i2) {
        Float fValueOf = Float.valueOf(5.0f);
        Boolean bool = Boolean.TRUE;
        this(f2, f3, str, z, (i2 & 16) != 0 ? null : cornerRadius, (i2 & 32) != 0 ? new RectF() : rectF, (i2 & 64) != 0 ? null : fValueOf, (i2 & 128) != 0 ? null : num, (i2 & 256) != 0 ? null : bool, (i2 & 512) != 0 ? null : num2, (i2 & 1024) != 0 ? null : Float.valueOf(1.0f), (i2 & Barcode.FORMAT_PDF417) != 0 ? null : bool);
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: C0, reason: from getter */
    public final boolean getF84065d() {
        return this.f84065d;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: E, reason: from getter */
    public final Boolean getF84070i() {
        return this.f84070i;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: F0, reason: from getter */
    public final Boolean getF84073l() {
        return this.f84073l;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: H, reason: from getter */
    public final CornerRadius getF84066e() {
        return this.f84066e;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: I, reason: from getter */
    public final Float getF84068g() {
        return this.f84068g;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: M, reason: from getter */
    public final Integer getF84069h() {
        return this.f84069h;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: X0, reason: from getter */
    public final Float getF84072k() {
        return this.f84072k;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageTooltipConfig)) {
            return false;
        }
        ImageTooltipConfig imageTooltipConfig = (ImageTooltipConfig) obj;
        return Float.compare(this.f84063a, imageTooltipConfig.f84063a) == 0 && Float.compare(this.b, imageTooltipConfig.b) == 0 && Intrinsics.e(this.f84064c, imageTooltipConfig.f84064c) && this.f84065d == imageTooltipConfig.f84065d && Intrinsics.e(this.f84066e, imageTooltipConfig.f84066e) && Intrinsics.e(this.f84067f, imageTooltipConfig.f84067f) && Intrinsics.e(this.f84068g, imageTooltipConfig.f84068g) && Intrinsics.e(this.f84069h, imageTooltipConfig.f84069h) && Intrinsics.e(this.f84070i, imageTooltipConfig.f84070i) && Intrinsics.e(this.f84071j, imageTooltipConfig.f84071j) && Intrinsics.e(this.f84072k, imageTooltipConfig.f84072k) && Intrinsics.e(this.f84073l, imageTooltipConfig.f84073l);
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getHeight, reason: from getter */
    public final float getB() {
        return this.b;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getOffset, reason: from getter */
    public final RectF getF84067f() {
        return this.f84067f;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getWidth, reason: from getter */
    public final float getF84063a() {
        return this.f84063a;
    }

    public final int hashCode() {
        int iC = w.c(w.b(a1.c(this.b, Float.hashCode(this.f84063a) * 31, 31), 31, this.f84064c), 31, this.f84065d);
        CornerRadius cornerRadius = this.f84066e;
        int iHashCode = (this.f84067f.hashCode() + ((iC + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31)) * 31;
        Float f2 = this.f84068g;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.f84069h;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.f84070i;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.f84071j;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f3 = this.f84072k;
        int iHashCode6 = (iHashCode5 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Boolean bool2 = this.f84073l;
        return iHashCode6 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = w.t("ImageTooltipConfig(width=", this.f84063a, ", height=", this.b, ", backgroundUrl=");
        androidx.compose.ui.unit.a.A(sbT, this.f84064c, ", roundedBadge=", this.f84065d, ", highlightCornerRadius=");
        sbT.append(this.f84066e);
        sbT.append(", offset=");
        sbT.append(this.f84067f);
        sbT.append(", glowRadius=");
        sbT.append(this.f84068g);
        sbT.append(", glowColor=");
        sbT.append(this.f84069h);
        sbT.append(", glowEnabled=");
        sbT.append(this.f84070i);
        sbT.append(", borderColor=");
        sbT.append(this.f84071j);
        sbT.append(", borderWidth=");
        sbT.append(this.f84072k);
        sbT.append(", drawBorder=");
        sbT.append(this.f84073l);
        sbT.append(")");
        return sbT.toString();
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: u0, reason: from getter */
    public final Integer getF84071j() {
        return this.f84071j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeFloat(this.f84063a);
        parcel.writeFloat(this.b);
        parcel.writeString(this.f84064c);
        parcel.writeInt(this.f84065d ? 1 : 0);
        parcel.writeParcelable(this.f84066e, i2);
        parcel.writeParcelable(this.f84067f, i2);
        Float f2 = this.f84068g;
        if (f2 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f2);
        }
        Integer num = this.f84069h;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        Boolean bool = this.f84070i;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        Integer num2 = this.f84071j;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num2);
        }
        Float f3 = this.f84072k;
        if (f3 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f3);
        }
        Boolean bool2 = this.f84073l;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool2);
        }
    }

    public ImageTooltipConfig(float f2, float f3, String str, boolean z, CornerRadius cornerRadius, RectF rectF, Float f4, Integer num, Boolean bool, Integer num2, Float f5, Boolean bool2) {
        str.getClass();
        rectF.getClass();
        this.f84063a = f2;
        this.b = f3;
        this.f84064c = str;
        this.f84065d = z;
        this.f84066e = cornerRadius;
        this.f84067f = rectF;
        this.f84068g = f4;
        this.f84069h = num;
        this.f84070i = bool;
        this.f84071j = num2;
        this.f84072k = f5;
        this.f84073l = bool2;
    }
}
