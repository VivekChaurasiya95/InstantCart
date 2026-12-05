package in.swiggy.dls.im.componentkit.items.tooltip;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/tooltip/ValueSaverTooltipConfig;", "Lin/swiggy/dls/common_component_kit/model/tooltip/ToolTipConfig;", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ValueSaverTooltipConfig implements ToolTipConfig {

    @NotNull
    public static final Parcelable.Creator<ValueSaverTooltipConfig> CREATOR = new in.swiggy.android.trackkit.models.a(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f84122a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f84124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f84125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f84126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f84127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextColor f84128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Float f84129i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f84130j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f84131k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f84132l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Float f84133m;
    public final Boolean n;

    public ValueSaverTooltipConfig(float f2, float f3, String str, boolean z, RectF rectF, String str2, String str3, TextColor textColor, Float f4, Integer num, Boolean bool, Integer num2, Float f5, Boolean bool2) {
        str.getClass();
        rectF.getClass();
        str2.getClass();
        str3.getClass();
        textColor.getClass();
        this.f84122a = f2;
        this.b = f3;
        this.f84123c = str;
        this.f84124d = z;
        this.f84125e = rectF;
        this.f84126f = str2;
        this.f84127g = str3;
        this.f84128h = textColor;
        this.f84129i = f4;
        this.f84130j = num;
        this.f84131k = bool;
        this.f84132l = num2;
        this.f84133m = f5;
        this.n = bool2;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: C0, reason: from getter */
    public final boolean getF84124d() {
        return this.f84124d;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: E, reason: from getter */
    public final Boolean getF84131k() {
        return this.f84131k;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: F0, reason: from getter */
    public final Boolean getN() {
        return this.n;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: I, reason: from getter */
    public final Float getF84129i() {
        return this.f84129i;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: M, reason: from getter */
    public final Integer getF84130j() {
        return this.f84130j;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: X0, reason: from getter */
    public final Float getF84133m() {
        return this.f84133m;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ValueSaverTooltipConfig)) {
            return false;
        }
        ValueSaverTooltipConfig valueSaverTooltipConfig = (ValueSaverTooltipConfig) obj;
        return Float.compare(this.f84122a, valueSaverTooltipConfig.f84122a) == 0 && Float.compare(this.b, valueSaverTooltipConfig.b) == 0 && Intrinsics.e(this.f84123c, valueSaverTooltipConfig.f84123c) && this.f84124d == valueSaverTooltipConfig.f84124d && Intrinsics.e(this.f84125e, valueSaverTooltipConfig.f84125e) && Intrinsics.e(this.f84126f, valueSaverTooltipConfig.f84126f) && Intrinsics.e(this.f84127g, valueSaverTooltipConfig.f84127g) && this.f84128h == valueSaverTooltipConfig.f84128h && Intrinsics.e(this.f84129i, valueSaverTooltipConfig.f84129i) && Intrinsics.e(this.f84130j, valueSaverTooltipConfig.f84130j) && Intrinsics.e(this.f84131k, valueSaverTooltipConfig.f84131k) && Intrinsics.e(this.f84132l, valueSaverTooltipConfig.f84132l) && Intrinsics.e(this.f84133m, valueSaverTooltipConfig.f84133m) && Intrinsics.e(this.n, valueSaverTooltipConfig.n);
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getHeight, reason: from getter */
    public final float getB() {
        return this.b;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getOffset, reason: from getter */
    public final RectF getF84125e() {
        return this.f84125e;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getWidth, reason: from getter */
    public final float getF84122a() {
        return this.f84122a;
    }

    public final int hashCode() {
        int iC = x0.c(this.f84128h, w.b(w.b((this.f84125e.hashCode() + w.c(w.b(a1.c(this.b, Float.hashCode(this.f84122a) * 31, 31), 31, this.f84123c), 31, this.f84124d)) * 31, 31, this.f84126f), 31, this.f84127g), 31);
        Float f2 = this.f84129i;
        int iHashCode = (iC + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.f84130j;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.f84131k;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.f84132l;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f3 = this.f84133m;
        int iHashCode5 = (iHashCode4 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Boolean bool2 = this.n;
        return iHashCode5 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = w.t("ValueSaverTooltipConfig(width=", this.f84122a, ", height=", this.b, ", backgroundUrl=");
        androidx.compose.ui.unit.a.A(sbT, this.f84123c, ", roundedBadge=", this.f84124d, ", offset=");
        sbT.append(this.f84125e);
        sbT.append(", mov=");
        sbT.append(this.f84126f);
        sbT.append(", logoUrl=");
        o6.y(sbT, this.f84127g, ", ctaTextColor=", this.f84128h, ", glowRadius=");
        sbT.append(this.f84129i);
        sbT.append(", glowColor=");
        sbT.append(this.f84130j);
        sbT.append(", glowEnabled=");
        sbT.append(this.f84131k);
        sbT.append(", borderColor=");
        sbT.append(this.f84132l);
        sbT.append(", borderWidth=");
        sbT.append(this.f84133m);
        sbT.append(", drawBorder=");
        sbT.append(this.n);
        sbT.append(")");
        return sbT.toString();
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: u0, reason: from getter */
    public final Integer getF84132l() {
        return this.f84132l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeFloat(this.f84122a);
        parcel.writeFloat(this.b);
        parcel.writeString(this.f84123c);
        parcel.writeInt(this.f84124d ? 1 : 0);
        parcel.writeParcelable(this.f84125e, i2);
        parcel.writeString(this.f84126f);
        parcel.writeString(this.f84127g);
        parcel.writeString(this.f84128h.name());
        Float f2 = this.f84129i;
        if (f2 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f2);
        }
        Integer num = this.f84130j;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        Boolean bool = this.f84131k;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        Integer num2 = this.f84132l;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num2);
        }
        Float f3 = this.f84133m;
        if (f3 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f3);
        }
        Boolean bool2 = this.n;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool2);
        }
    }
}
