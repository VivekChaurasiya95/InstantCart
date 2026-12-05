package in.swiggy.dls.im.componentkit.items.tooltip;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.appsflyer.internal.k;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.n0;
import in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/tooltip/MaxsaverrTooltipConfig;", "Lin/swiggy/dls/common_component_kit/model/tooltip/ToolTipConfig;", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MaxsaverrTooltipConfig implements ToolTipConfig {

    @NotNull
    public static final Parcelable.Creator<MaxsaverrTooltipConfig> CREATOR = new in.swiggy.android.track.v4.deeplink.model.a(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f84074a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f84076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f84077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f84078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f84079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Float f84080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f84081i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Boolean f84082j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Integer f84083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Float f84084l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Boolean f84085m;

    public MaxsaverrTooltipConfig(float f2, float f3, String str, boolean z, RectF rectF, String str2, boolean z2, Float f4, Integer num, Boolean bool, Integer num2, Float f5, Boolean bool2) {
        str.getClass();
        rectF.getClass();
        str2.getClass();
        this.f84074a = f2;
        this.b = f3;
        this.f84075c = str;
        this.f84076d = z;
        this.f84077e = rectF;
        this.f84078f = str2;
        this.f84079g = z2;
        this.f84080h = f4;
        this.f84081i = num;
        this.f84082j = bool;
        this.f84083k = num2;
        this.f84084l = f5;
        this.f84085m = bool2;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: C0, reason: from getter */
    public final boolean getF84076d() {
        return this.f84076d;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: E, reason: from getter */
    public final Boolean getF84082j() {
        return this.f84082j;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: F0, reason: from getter */
    public final Boolean getF84085m() {
        return this.f84085m;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: I, reason: from getter */
    public final Float getF84080h() {
        return this.f84080h;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: M, reason: from getter */
    public final Integer getF84081i() {
        return this.f84081i;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: X0, reason: from getter */
    public final Float getF84084l() {
        return this.f84084l;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaxsaverrTooltipConfig)) {
            return false;
        }
        MaxsaverrTooltipConfig maxsaverrTooltipConfig = (MaxsaverrTooltipConfig) obj;
        return Float.compare(this.f84074a, maxsaverrTooltipConfig.f84074a) == 0 && Float.compare(this.b, maxsaverrTooltipConfig.b) == 0 && Intrinsics.e(this.f84075c, maxsaverrTooltipConfig.f84075c) && this.f84076d == maxsaverrTooltipConfig.f84076d && Intrinsics.e(this.f84077e, maxsaverrTooltipConfig.f84077e) && Intrinsics.e(this.f84078f, maxsaverrTooltipConfig.f84078f) && this.f84079g == maxsaverrTooltipConfig.f84079g && Intrinsics.e(this.f84080h, maxsaverrTooltipConfig.f84080h) && Intrinsics.e(this.f84081i, maxsaverrTooltipConfig.f84081i) && Intrinsics.e(this.f84082j, maxsaverrTooltipConfig.f84082j) && Intrinsics.e(this.f84083k, maxsaverrTooltipConfig.f84083k) && Intrinsics.e(this.f84084l, maxsaverrTooltipConfig.f84084l) && Intrinsics.e(this.f84085m, maxsaverrTooltipConfig.f84085m);
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getHeight, reason: from getter */
    public final float getB() {
        return this.b;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getOffset, reason: from getter */
    public final RectF getF84077e() {
        return this.f84077e;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getWidth, reason: from getter */
    public final float getF84074a() {
        return this.f84074a;
    }

    public final int hashCode() {
        int iC = w.c(w.b((this.f84077e.hashCode() + w.c(w.b(a1.c(this.b, Float.hashCode(this.f84074a) * 31, 31), 31, this.f84075c), 31, this.f84076d)) * 31, 31, this.f84078f), 31, this.f84079g);
        Float f2 = this.f84080h;
        int iHashCode = (iC + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.f84081i;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.f84082j;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.f84083k;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f3 = this.f84084l;
        int iHashCode5 = (iHashCode4 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Boolean bool2 = this.f84085m;
        return iHashCode5 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = w.t("MaxsaverrTooltipConfig(width=", this.f84074a, ", height=", this.b, ", backgroundUrl=");
        androidx.compose.ui.unit.a.A(sbT, this.f84075c, ", roundedBadge=", this.f84076d, ", offset=");
        sbT.append(this.f84077e);
        sbT.append(", price=");
        sbT.append(this.f84078f);
        sbT.append(", isUnlocked=");
        sbT.append(this.f84079g);
        sbT.append(", glowRadius=");
        sbT.append(this.f84080h);
        sbT.append(", glowColor=");
        sbT.append(this.f84081i);
        sbT.append(", glowEnabled=");
        sbT.append(this.f84082j);
        sbT.append(", borderColor=");
        sbT.append(this.f84083k);
        sbT.append(", borderWidth=");
        sbT.append(this.f84084l);
        sbT.append(", drawBorder=");
        return k.j(sbT, this.f84085m, ")");
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: u0, reason: from getter */
    public final Integer getF84083k() {
        return this.f84083k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeFloat(this.f84074a);
        parcel.writeFloat(this.b);
        parcel.writeString(this.f84075c);
        parcel.writeInt(this.f84076d ? 1 : 0);
        parcel.writeParcelable(this.f84077e, i2);
        parcel.writeString(this.f84078f);
        parcel.writeInt(this.f84079g ? 1 : 0);
        Float f2 = this.f84080h;
        if (f2 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f2);
        }
        Integer num = this.f84081i;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        Boolean bool = this.f84082j;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        Integer num2 = this.f84083k;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num2);
        }
        Float f3 = this.f84084l;
        if (f3 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f3);
        }
        Boolean bool2 = this.f84085m;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool2);
        }
    }
}
