package in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour;

import androidx.appcompat.widget.a1;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private final MediaCreativeType anchorAssetMediaType;
    private final String anchorIconId;
    private final Long animationDuration;
    private final String bottomStripAssetId;
    private final TextInfoV2 bottomStripTextStyle;
    private final String closeIconAssetId;
    private final String collapseText;
    private final List<String> consecutiveSixHitExpandText;
    private final List<DynamicInfoV2> dynamicInfoV2List;
    private final List<String> matchHourExpandText;
    private final List<String> sixExpandText;
    private final String slideOutStripAssetId;
    private final TextInfoV2 slideOutTextStyle;
    private final String timerTextColor;
    private final String timerTextShadowColor;
    private final List<String> timeupExpandText;

    public e(String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, Long l2, String str2, String str3, String str4, String str5, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, MediaCreativeType mediaCreativeType, String str6, String str7, ArrayList arrayList5) {
        this.collapseText = str;
        this.sixExpandText = arrayList;
        this.consecutiveSixHitExpandText = arrayList2;
        this.matchHourExpandText = arrayList3;
        this.timeupExpandText = arrayList4;
        this.animationDuration = l2;
        this.anchorIconId = str2;
        this.bottomStripAssetId = str3;
        this.slideOutStripAssetId = str4;
        this.closeIconAssetId = str5;
        this.slideOutTextStyle = textInfoV2;
        this.bottomStripTextStyle = textInfoV3;
        this.anchorAssetMediaType = mediaCreativeType;
        this.timerTextColor = str6;
        this.timerTextShadowColor = str7;
        this.dynamicInfoV2List = arrayList5;
    }

    public final MediaCreativeType a() {
        return this.anchorAssetMediaType;
    }

    public final String b() {
        return this.anchorIconId;
    }

    public final Long c() {
        return this.animationDuration;
    }

    public final String d() {
        return this.closeIconAssetId;
    }

    public final List e() {
        return this.consecutiveSixHitExpandText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.collapseText, eVar.collapseText) && Intrinsics.e(this.sixExpandText, eVar.sixExpandText) && Intrinsics.e(this.consecutiveSixHitExpandText, eVar.consecutiveSixHitExpandText) && Intrinsics.e(this.matchHourExpandText, eVar.matchHourExpandText) && Intrinsics.e(this.timeupExpandText, eVar.timeupExpandText) && Intrinsics.e(this.animationDuration, eVar.animationDuration) && Intrinsics.e(this.anchorIconId, eVar.anchorIconId) && Intrinsics.e(this.bottomStripAssetId, eVar.bottomStripAssetId) && Intrinsics.e(this.slideOutStripAssetId, eVar.slideOutStripAssetId) && Intrinsics.e(this.closeIconAssetId, eVar.closeIconAssetId) && Intrinsics.e(this.slideOutTextStyle, eVar.slideOutTextStyle) && Intrinsics.e(this.bottomStripTextStyle, eVar.bottomStripTextStyle) && this.anchorAssetMediaType == eVar.anchorAssetMediaType && Intrinsics.e(this.timerTextColor, eVar.timerTextColor) && Intrinsics.e(this.timerTextShadowColor, eVar.timerTextShadowColor) && Intrinsics.e(this.dynamicInfoV2List, eVar.dynamicInfoV2List);
    }

    public final List f() {
        return this.dynamicInfoV2List;
    }

    public final List g() {
        return this.matchHourExpandText;
    }

    public final List h() {
        return this.sixExpandText;
    }

    public final int hashCode() {
        String str = this.collapseText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.sixExpandText;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.consecutiveSixHitExpandText;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.matchHourExpandText;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.timeupExpandText;
        int iHashCode5 = (iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Long l2 = this.animationDuration;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.anchorIconId;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bottomStripAssetId;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.slideOutStripAssetId;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.closeIconAssetId;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        TextInfoV2 textInfoV2 = this.slideOutTextStyle;
        int iHashCode11 = (iHashCode10 + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        TextInfoV2 textInfoV3 = this.bottomStripTextStyle;
        int iHashCode12 = (iHashCode11 + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        MediaCreativeType mediaCreativeType = this.anchorAssetMediaType;
        int iHashCode13 = (iHashCode12 + (mediaCreativeType == null ? 0 : mediaCreativeType.hashCode())) * 31;
        String str6 = this.timerTextColor;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.timerTextShadowColor;
        int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<DynamicInfoV2> list5 = this.dynamicInfoV2List;
        return iHashCode15 + (list5 != null ? list5.hashCode() : 0);
    }

    public final String i() {
        return this.slideOutStripAssetId;
    }

    public final TextInfoV2 j() {
        return this.slideOutTextStyle;
    }

    public final String k() {
        return this.timerTextColor;
    }

    public final String l() {
        return this.timerTextShadowColor;
    }

    public final List m() {
        return this.timeupExpandText;
    }

    public final String toString() {
        String str = this.collapseText;
        List<String> list = this.sixExpandText;
        List<String> list2 = this.consecutiveSixHitExpandText;
        List<String> list3 = this.matchHourExpandText;
        List<String> list4 = this.timeupExpandText;
        Long l2 = this.animationDuration;
        String str2 = this.anchorIconId;
        String str3 = this.bottomStripAssetId;
        String str4 = this.slideOutStripAssetId;
        String str5 = this.closeIconAssetId;
        TextInfoV2 textInfoV2 = this.slideOutTextStyle;
        TextInfoV2 textInfoV3 = this.bottomStripTextStyle;
        MediaCreativeType mediaCreativeType = this.anchorAssetMediaType;
        String str6 = this.timerTextColor;
        String str7 = this.timerTextShadowColor;
        List<DynamicInfoV2> list5 = this.dynamicInfoV2List;
        StringBuilder sbQ = a1.q("IPLPopupConfig(collapseText=", str, ", sixExpandText=", list, ", consecutiveSixHitExpandText=");
        com.google.android.gms.internal.ads.a.y(sbQ, list2, ", matchHourExpandText=", list3, ", timeupExpandText=");
        sbQ.append(list4);
        sbQ.append(", animationDuration=");
        sbQ.append(l2);
        sbQ.append(", anchorIconId=");
        androidx.compose.ui.unit.a.z(sbQ, str2, ", bottomStripAssetId=", str3, ", slideOutStripAssetId=");
        androidx.compose.ui.unit.a.z(sbQ, str4, ", closeIconAssetId=", str5, ", slideOutTextStyle=");
        sbQ.append(textInfoV2);
        sbQ.append(", bottomStripTextStyle=");
        sbQ.append(textInfoV3);
        sbQ.append(", anchorAssetMediaType=");
        sbQ.append(mediaCreativeType);
        sbQ.append(", timerTextColor=");
        sbQ.append(str6);
        sbQ.append(", timerTextShadowColor=");
        return h.q(sbQ, str7, ", dynamicInfoV2List=", list5, ")");
    }
}
