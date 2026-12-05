package in.swiggy.android.tejas.feature.home.model.pageconfig.productexpiryalert;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final b engagement = null;
    private final in.swiggy.android.tejas.oldapi.models.track.pageconfig.b dismissButton = null;
    private final CTAInfo action = null;
    private final TextInfo textInfo = null;
    private final String timerTextColor = null;
    private final String productImageId = null;
    private final String backgroundImageId = null;
    private final Long expiresIn = null;
    private final String widgetId = null;
    private final FrequencyCappingInfo frequencyCappingInfo = null;

    public final CTAInfo a() {
        return this.action;
    }

    public final String b() {
        return this.backgroundImageId;
    }

    public final in.swiggy.android.tejas.oldapi.models.track.pageconfig.b c() {
        return this.dismissButton;
    }

    public final b d() {
        return this.engagement;
    }

    public final Long e() {
        return this.expiresIn;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.engagement, aVar.engagement) && Intrinsics.e(this.dismissButton, aVar.dismissButton) && Intrinsics.e(this.action, aVar.action) && Intrinsics.e(this.textInfo, aVar.textInfo) && Intrinsics.e(this.timerTextColor, aVar.timerTextColor) && Intrinsics.e(this.productImageId, aVar.productImageId) && Intrinsics.e(this.backgroundImageId, aVar.backgroundImageId) && Intrinsics.e(this.expiresIn, aVar.expiresIn) && Intrinsics.e(this.widgetId, aVar.widgetId) && Intrinsics.e(this.frequencyCappingInfo, aVar.frequencyCappingInfo);
    }

    public final FrequencyCappingInfo f() {
        return this.frequencyCappingInfo;
    }

    public final String g() {
        return this.productImageId;
    }

    public final TextInfo h() {
        return this.textInfo;
    }

    public final int hashCode() {
        b bVar = this.engagement;
        int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        in.swiggy.android.tejas.oldapi.models.track.pageconfig.b bVar2 = this.dismissButton;
        int iHashCode2 = (iHashCode + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        CTAInfo cTAInfo = this.action;
        int iHashCode3 = (iHashCode2 + (cTAInfo == null ? 0 : cTAInfo.hashCode())) * 31;
        TextInfo textInfo = this.textInfo;
        int iHashCode4 = (iHashCode3 + (textInfo == null ? 0 : textInfo.hashCode())) * 31;
        String str = this.timerTextColor;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.productImageId;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundImageId;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l2 = this.expiresIn;
        int iHashCode8 = (iHashCode7 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.widgetId;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        FrequencyCappingInfo frequencyCappingInfo = this.frequencyCappingInfo;
        return iHashCode9 + (frequencyCappingInfo != null ? frequencyCappingInfo.hashCode() : 0);
    }

    public final String i() {
        return this.timerTextColor;
    }

    public final String j() {
        return this.widgetId;
    }

    public final String toString() {
        b bVar = this.engagement;
        in.swiggy.android.tejas.oldapi.models.track.pageconfig.b bVar2 = this.dismissButton;
        CTAInfo cTAInfo = this.action;
        TextInfo textInfo = this.textInfo;
        String str = this.timerTextColor;
        String str2 = this.productImageId;
        String str3 = this.backgroundImageId;
        Long l2 = this.expiresIn;
        String str4 = this.widgetId;
        FrequencyCappingInfo frequencyCappingInfo = this.frequencyCappingInfo;
        StringBuilder sb = new StringBuilder("TrackProductExpiryAlert(engagement=");
        sb.append(bVar);
        sb.append(", dismissButton=");
        sb.append(bVar2);
        sb.append(", action=");
        sb.append(cTAInfo);
        sb.append(", textInfo=");
        sb.append(textInfo);
        sb.append(", timerTextColor=");
        androidx.compose.ui.unit.a.z(sb, str, ", productImageId=", str2, ", backgroundImageId=");
        sb.append(str3);
        sb.append(", expiresIn=");
        sb.append(l2);
        sb.append(", widgetId=");
        sb.append(str4);
        sb.append(", frequencyCappingInfo=");
        sb.append(frequencyCappingInfo);
        sb.append(")");
        return sb.toString();
    }
}
