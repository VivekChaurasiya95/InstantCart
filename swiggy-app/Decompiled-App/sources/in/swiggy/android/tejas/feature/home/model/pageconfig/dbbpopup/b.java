package in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final ActionScrollToWidgetType actionScrollToWidget;

    @NotNull
    private final String assetId;
    private final String backgroundImage;

    @NotNull
    private final String bannerId;

    @NotNull
    private final CTAInfo cta;

    @NotNull
    private final List<DynamicInfoV2> dynamicInfoV2List;

    @NotNull
    private final g greeting;
    private final f shimmer;
    private final Integer starLogoHeight;
    private final Integer startLogoWidth;
    private final TextInfoV2 textInfoV2;

    @NotNull
    private final List<g> textLines;

    @NotNull
    private final g topText;

    @NotNull
    private final BottomBarPopupCardType type;

    public b(String str, String str2, g gVar, g gVar2, CTAInfo cTAInfo, ArrayList arrayList, BottomBarPopupCardType bottomBarPopupCardType, ActionScrollToWidgetType actionScrollToWidgetType, String str3, TextInfoV2 textInfoV2, f fVar, Integer num, Integer num2, ArrayList arrayList2) {
        str.getClass();
        str2.getClass();
        this.bannerId = str;
        this.assetId = str2;
        this.topText = gVar;
        this.greeting = gVar2;
        this.cta = cTAInfo;
        this.textLines = arrayList;
        this.type = bottomBarPopupCardType;
        this.actionScrollToWidget = actionScrollToWidgetType;
        this.backgroundImage = str3;
        this.textInfoV2 = textInfoV2;
        this.shimmer = fVar;
        this.startLogoWidth = num;
        this.starLogoHeight = num2;
        this.dynamicInfoV2List = arrayList2;
    }

    public final ActionScrollToWidgetType a() {
        return this.actionScrollToWidget;
    }

    public final String b() {
        return this.assetId;
    }

    public final String c() {
        return this.backgroundImage;
    }

    public final CTAInfo d() {
        return this.cta;
    }

    public final List e() {
        return this.dynamicInfoV2List;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.bannerId, bVar.bannerId) && Intrinsics.e(this.assetId, bVar.assetId) && Intrinsics.e(this.topText, bVar.topText) && Intrinsics.e(this.greeting, bVar.greeting) && Intrinsics.e(this.cta, bVar.cta) && Intrinsics.e(this.textLines, bVar.textLines) && this.type == bVar.type && this.actionScrollToWidget == bVar.actionScrollToWidget && Intrinsics.e(this.backgroundImage, bVar.backgroundImage) && Intrinsics.e(this.textInfoV2, bVar.textInfoV2) && Intrinsics.e(this.shimmer, bVar.shimmer) && Intrinsics.e(this.startLogoWidth, bVar.startLogoWidth) && Intrinsics.e(this.starLogoHeight, bVar.starLogoHeight) && Intrinsics.e(this.dynamicInfoV2List, bVar.dynamicInfoV2List);
    }

    public final g f() {
        return this.greeting;
    }

    public final f g() {
        return this.shimmer;
    }

    public final Integer h() {
        return this.starLogoHeight;
    }

    public final int hashCode() {
        int iHashCode = (this.actionScrollToWidget.hashCode() + ((this.type.hashCode() + l.d((this.cta.hashCode() + ((this.greeting.hashCode() + ((this.topText.hashCode() + w.b(this.bannerId.hashCode() * 31, 31, this.assetId)) * 31)) * 31)) * 31, 31, this.textLines)) * 31)) * 31;
        String str = this.backgroundImage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TextInfoV2 textInfoV2 = this.textInfoV2;
        int iHashCode3 = (iHashCode2 + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        f fVar = this.shimmer;
        int iHashCode4 = (iHashCode3 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        Integer num = this.startLogoWidth;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.starLogoHeight;
        return this.dynamicInfoV2List.hashCode() + ((iHashCode5 + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final Integer i() {
        return this.startLogoWidth;
    }

    public final TextInfoV2 j() {
        return this.textInfoV2;
    }

    public final List k() {
        return this.textLines;
    }

    public final g l() {
        return this.topText;
    }

    public final BottomBarPopupCardType m() {
        return this.type;
    }

    public final String toString() {
        String str = this.bannerId;
        String str2 = this.assetId;
        g gVar = this.topText;
        g gVar2 = this.greeting;
        CTAInfo cTAInfo = this.cta;
        List<g> list = this.textLines;
        BottomBarPopupCardType bottomBarPopupCardType = this.type;
        ActionScrollToWidgetType actionScrollToWidgetType = this.actionScrollToWidget;
        String str3 = this.backgroundImage;
        TextInfoV2 textInfoV2 = this.textInfoV2;
        f fVar = this.shimmer;
        Integer num = this.startLogoWidth;
        Integer num2 = this.starLogoHeight;
        List<DynamicInfoV2> list2 = this.dynamicInfoV2List;
        StringBuilder sbW = w.w("BottomBarPopupCard(bannerId=", str, ", assetId=", str2, ", topText=");
        sbW.append(gVar);
        sbW.append(", greeting=");
        sbW.append(gVar2);
        sbW.append(", cta=");
        sbW.append(cTAInfo);
        sbW.append(", textLines=");
        sbW.append(list);
        sbW.append(", type=");
        sbW.append(bottomBarPopupCardType);
        sbW.append(", actionScrollToWidget=");
        sbW.append(actionScrollToWidgetType);
        sbW.append(", backgroundImage=");
        sbW.append(str3);
        sbW.append(", textInfoV2=");
        sbW.append(textInfoV2);
        sbW.append(", shimmer=");
        sbW.append(fVar);
        sbW.append(", startLogoWidth=");
        sbW.append(num);
        sbW.append(", starLogoHeight=");
        sbW.append(num2);
        sbW.append(", dynamicInfoV2List=");
        sbW.append(list2);
        sbW.append(")");
        return sbW.toString();
    }
}
