package in.swiggy.dls.common_component_kit.model.tooltip;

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
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/common_component_kit/model/tooltip/DineCashTooltipConfig;", "Lin/swiggy/dls/common_component_kit/model/tooltip/ToolTipConfig;", "common_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DineCashTooltipConfig implements ToolTipConfig {

    @NotNull
    public static final Parcelable.Creator<DineCashTooltipConfig> CREATOR = new in.swiggy.android.track.v4.deeplink.model.a(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f79688a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f79689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f79690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f79691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Float f79692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f79693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f79694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f79695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Float f79696j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f79697k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CornerRadius f79698l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final DoTextInfoV2 f79699m;
    public final DoTextInfoV2 n;
    public final String o;

    public DineCashTooltipConfig(float f2, float f3, String str, boolean z, RectF rectF, Float f4, Integer num, Boolean bool, Integer num2, Float f5, Boolean bool2, CornerRadius cornerRadius, DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, String str2) {
        str.getClass();
        rectF.getClass();
        doTextInfoV2.getClass();
        doTextInfoV3.getClass();
        this.f79688a = f2;
        this.b = f3;
        this.f79689c = str;
        this.f79690d = z;
        this.f79691e = rectF;
        this.f79692f = f4;
        this.f79693g = num;
        this.f79694h = bool;
        this.f79695i = num2;
        this.f79696j = f5;
        this.f79697k = bool2;
        this.f79698l = cornerRadius;
        this.f79699m = doTextInfoV2;
        this.n = doTextInfoV3;
        this.o = str2;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: C0, reason: from getter */
    public final boolean getF84076d() {
        return this.f79690d;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: E, reason: from getter */
    public final Boolean getF84082j() {
        return this.f79694h;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: F0, reason: from getter */
    public final Boolean getF84085m() {
        return this.f79697k;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: H, reason: from getter */
    public final CornerRadius getN() {
        return this.f79698l;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: I, reason: from getter */
    public final Float getF84080h() {
        return this.f79692f;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: M, reason: from getter */
    public final Integer getF84081i() {
        return this.f79693g;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: X0, reason: from getter */
    public final Float getF84084l() {
        return this.f79696j;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DineCashTooltipConfig)) {
            return false;
        }
        DineCashTooltipConfig dineCashTooltipConfig = (DineCashTooltipConfig) obj;
        return Float.compare(this.f79688a, dineCashTooltipConfig.f79688a) == 0 && Float.compare(this.b, dineCashTooltipConfig.b) == 0 && Intrinsics.e(this.f79689c, dineCashTooltipConfig.f79689c) && this.f79690d == dineCashTooltipConfig.f79690d && Intrinsics.e(this.f79691e, dineCashTooltipConfig.f79691e) && Intrinsics.e(this.f79692f, dineCashTooltipConfig.f79692f) && Intrinsics.e(this.f79693g, dineCashTooltipConfig.f79693g) && Intrinsics.e(this.f79694h, dineCashTooltipConfig.f79694h) && Intrinsics.e(this.f79695i, dineCashTooltipConfig.f79695i) && Intrinsics.e(this.f79696j, dineCashTooltipConfig.f79696j) && Intrinsics.e(this.f79697k, dineCashTooltipConfig.f79697k) && Intrinsics.e(this.f79698l, dineCashTooltipConfig.f79698l) && Intrinsics.e(this.f79699m, dineCashTooltipConfig.f79699m) && Intrinsics.e(this.n, dineCashTooltipConfig.n) && Intrinsics.e(this.o, dineCashTooltipConfig.o);
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getHeight, reason: from getter */
    public final float getB() {
        return this.b;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getOffset, reason: from getter */
    public final RectF getF84077e() {
        return this.f79691e;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getWidth, reason: from getter */
    public final float getF84074a() {
        return this.f79688a;
    }

    public final int hashCode() {
        int iHashCode = (this.f79691e.hashCode() + w.c(w.b(a1.c(this.b, Float.hashCode(this.f79688a) * 31, 31), 31, this.f79689c), 31, this.f79690d)) * 31;
        Float f2 = this.f79692f;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.f79693g;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.f79694h;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.f79695i;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f3 = this.f79696j;
        int iHashCode6 = (iHashCode5 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Boolean bool2 = this.f79697k;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        CornerRadius cornerRadius = this.f79698l;
        int iA = n0.a(this.n, n0.a(this.f79699m, (iHashCode7 + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31, 31), 31);
        String str = this.o;
        return iA + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = w.t("DineCashTooltipConfig(width=", this.f79688a, ", height=", this.b, ", backgroundUrl=");
        androidx.compose.ui.unit.a.A(sbT, this.f79689c, ", roundedBadge=", this.f79690d, ", offset=");
        sbT.append(this.f79691e);
        sbT.append(", glowRadius=");
        sbT.append(this.f79692f);
        sbT.append(", glowColor=");
        sbT.append(this.f79693g);
        sbT.append(", glowEnabled=");
        sbT.append(this.f79694h);
        sbT.append(", borderColor=");
        sbT.append(this.f79695i);
        sbT.append(", borderWidth=");
        sbT.append(this.f79696j);
        sbT.append(", drawBorder=");
        sbT.append(this.f79697k);
        sbT.append(", highlightCornerRadius=");
        sbT.append(this.f79698l);
        sbT.append(", title=");
        sbT.append(this.f79699m);
        sbT.append(", description=");
        sbT.append(this.n);
        sbT.append(", thumbnailImage=");
        return l.v(sbT, this.o, ")");
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: u0, reason: from getter */
    public final Integer getF84083k() {
        return this.f79695i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeFloat(this.f79688a);
        parcel.writeFloat(this.b);
        parcel.writeString(this.f79689c);
        parcel.writeInt(this.f79690d ? 1 : 0);
        parcel.writeParcelable(this.f79691e, i2);
        Float f2 = this.f79692f;
        if (f2 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f2);
        }
        Integer num = this.f79693g;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        Boolean bool = this.f79694h;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        Integer num2 = this.f79695i;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num2);
        }
        Float f3 = this.f79696j;
        if (f3 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f3);
        }
        Boolean bool2 = this.f79697k;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool2);
        }
        CornerRadius cornerRadius = this.f79698l;
        if (cornerRadius == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            cornerRadius.writeToParcel(parcel, i2);
        }
        this.f79699m.writeToParcel(parcel, i2);
        this.n.writeToParcel(parcel, i2);
        parcel.writeString(this.o);
    }

    public /* synthetic */ DineCashTooltipConfig(float f2, float f3, boolean z, CornerRadius cornerRadius, DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, String str) {
        this(f2, f3, "", z, new RectF(), null, null, null, null, null, null, cornerRadius, doTextInfoV2, doTextInfoV3, str);
    }
}
