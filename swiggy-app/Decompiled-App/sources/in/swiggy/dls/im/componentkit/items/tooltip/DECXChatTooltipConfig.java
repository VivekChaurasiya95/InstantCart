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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/tooltip/DECXChatTooltipConfig;", "Lin/swiggy/dls/common_component_kit/model/tooltip/ToolTipConfig;", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DECXChatTooltipConfig implements ToolTipConfig {

    @NotNull
    public static final Parcelable.Creator<DECXChatTooltipConfig> CREATOR = new in.swiggy.android.track.v4.deeplink.model.a(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f84051a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f84053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f84054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f84055f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f84056g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Float f84057h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f84058i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Boolean f84059j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Integer f84060k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Float f84061l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Boolean f84062m;

    public DECXChatTooltipConfig(float f2, float f3, String str, boolean z, RectF rectF, String str2, String str3, Float f4, Integer num, Boolean bool, Integer num2, Float f5, Boolean bool2) {
        str.getClass();
        rectF.getClass();
        str2.getClass();
        str3.getClass();
        this.f84051a = f2;
        this.b = f3;
        this.f84052c = str;
        this.f84053d = z;
        this.f84054e = rectF;
        this.f84055f = str2;
        this.f84056g = str3;
        this.f84057h = f4;
        this.f84058i = num;
        this.f84059j = bool;
        this.f84060k = num2;
        this.f84061l = f5;
        this.f84062m = bool2;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: C0, reason: from getter */
    public final boolean getF84076d() {
        return this.f84053d;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: E, reason: from getter */
    public final Boolean getF84082j() {
        return this.f84059j;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: F0, reason: from getter */
    public final Boolean getF84085m() {
        return this.f84062m;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: I, reason: from getter */
    public final Float getF84080h() {
        return this.f84057h;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: M, reason: from getter */
    public final Integer getF84081i() {
        return this.f84058i;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: X0, reason: from getter */
    public final Float getF84084l() {
        return this.f84061l;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DECXChatTooltipConfig)) {
            return false;
        }
        DECXChatTooltipConfig dECXChatTooltipConfig = (DECXChatTooltipConfig) obj;
        return Float.compare(this.f84051a, dECXChatTooltipConfig.f84051a) == 0 && Float.compare(this.b, dECXChatTooltipConfig.b) == 0 && Intrinsics.e(this.f84052c, dECXChatTooltipConfig.f84052c) && this.f84053d == dECXChatTooltipConfig.f84053d && Intrinsics.e(this.f84054e, dECXChatTooltipConfig.f84054e) && Intrinsics.e(this.f84055f, dECXChatTooltipConfig.f84055f) && Intrinsics.e(this.f84056g, dECXChatTooltipConfig.f84056g) && Intrinsics.e(this.f84057h, dECXChatTooltipConfig.f84057h) && Intrinsics.e(this.f84058i, dECXChatTooltipConfig.f84058i) && Intrinsics.e(this.f84059j, dECXChatTooltipConfig.f84059j) && Intrinsics.e(this.f84060k, dECXChatTooltipConfig.f84060k) && Intrinsics.e(this.f84061l, dECXChatTooltipConfig.f84061l) && Intrinsics.e(this.f84062m, dECXChatTooltipConfig.f84062m);
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getHeight, reason: from getter */
    public final float getB() {
        return this.b;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getOffset, reason: from getter */
    public final RectF getF84077e() {
        return this.f84054e;
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: getWidth, reason: from getter */
    public final float getF84074a() {
        return this.f84051a;
    }

    public final int hashCode() {
        int iB = w.b(w.b((this.f84054e.hashCode() + w.c(w.b(a1.c(this.b, Float.hashCode(this.f84051a) * 31, 31), 31, this.f84052c), 31, this.f84053d)) * 31, 31, this.f84055f), 31, this.f84056g);
        Float f2 = this.f84057h;
        int iHashCode = (iB + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.f84058i;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.f84059j;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.f84060k;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f3 = this.f84061l;
        int iHashCode5 = (iHashCode4 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Boolean bool2 = this.f84062m;
        return iHashCode5 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = w.t("DECXChatTooltipConfig(width=", this.f84051a, ", height=", this.b, ", backgroundUrl=");
        androidx.compose.ui.unit.a.A(sbT, this.f84052c, ", roundedBadge=", this.f84053d, ", offset=");
        sbT.append(this.f84054e);
        sbT.append(", title=");
        sbT.append(this.f84055f);
        sbT.append(", description=");
        sbT.append(this.f84056g);
        sbT.append(", glowRadius=");
        sbT.append(this.f84057h);
        sbT.append(", glowColor=");
        sbT.append(this.f84058i);
        sbT.append(", glowEnabled=");
        sbT.append(this.f84059j);
        sbT.append(", borderColor=");
        sbT.append(this.f84060k);
        sbT.append(", borderWidth=");
        sbT.append(this.f84061l);
        sbT.append(", drawBorder=");
        return k.j(sbT, this.f84062m, ")");
    }

    @Override // in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig
    /* JADX INFO: renamed from: u0, reason: from getter */
    public final Integer getF84083k() {
        return this.f84060k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeFloat(this.f84051a);
        parcel.writeFloat(this.b);
        parcel.writeString(this.f84052c);
        parcel.writeInt(this.f84053d ? 1 : 0);
        parcel.writeParcelable(this.f84054e, i2);
        parcel.writeString(this.f84055f);
        parcel.writeString(this.f84056g);
        Float f2 = this.f84057h;
        if (f2 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f2);
        }
        Integer num = this.f84058i;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        Boolean bool = this.f84059j;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        Integer num2 = this.f84060k;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num2);
        }
        Float f3 = this.f84061l;
        if (f3 == null) {
            parcel.writeInt(0);
        } else {
            n0.y(parcel, 1, f3);
        }
        Boolean bool2 = this.f84062m;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool2);
        }
    }

    public /* synthetic */ DECXChatTooltipConfig(float f2, float f3, String str, RectF rectF, String str2, String str3) {
        this(f2, f3, str, true, rectF, str2, str3, null, null, null, null, null, null);
    }
}
