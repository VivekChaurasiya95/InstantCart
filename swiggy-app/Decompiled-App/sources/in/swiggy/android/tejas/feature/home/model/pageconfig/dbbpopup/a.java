package in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomePopup;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends HomePopup {
    private final Float aspectRatio;
    private final int autoCloseTimeInSeconds;
    private final AutoscrollConfig autoscrollConfig;

    @NotNull
    private final String backgroundColor;
    private final BannerType bannerType;
    private String bottomBarPopupScreenName;

    @NotNull
    private BusinessLine businessLine;

    @NotNull
    private final BottomToolTipCardType cardSize;
    private final d crossAssetInfo;

    @NotNull
    private final PopUpWidgetCrossButtonPosition crossButtonPosition;

    @NotNull
    private final e frequency;

    @NotNull
    private final c highlightedBusinessLineInfo;

    @NotNull
    private final String id;
    private final boolean ignoreBlCheck;
    private final boolean ignoreFreqCapping;
    private final boolean isSticky;

    @NotNull
    private final List<b> items;
    private Long serverTimeStamp;

    public a(String str, PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition, AutoscrollConfig autoscrollConfig, ArrayList arrayList, e eVar, String str2, int i2, c cVar, BannerType bannerType, BottomToolTipCardType bottomToolTipCardType, boolean z, boolean z2, d dVar, Float f2, boolean z3) {
        str.getClass();
        str2.getClass();
        this.id = str;
        this.crossButtonPosition = popUpWidgetCrossButtonPosition;
        this.autoscrollConfig = autoscrollConfig;
        this.items = arrayList;
        this.frequency = eVar;
        this.backgroundColor = str2;
        this.autoCloseTimeInSeconds = i2;
        this.highlightedBusinessLineInfo = cVar;
        this.bannerType = bannerType;
        this.cardSize = bottomToolTipCardType;
        this.ignoreBlCheck = z;
        this.ignoreFreqCapping = z2;
        this.crossAssetInfo = dVar;
        this.aspectRatio = f2;
        this.isSticky = z3;
        this.businessLine = BusinessLine.Invalid;
    }

    public final Float b() {
        return this.aspectRatio;
    }

    public final int c() {
        return this.autoCloseTimeInSeconds;
    }

    public final AutoscrollConfig d() {
        return this.autoscrollConfig;
    }

    public final String e() {
        return this.backgroundColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.id, aVar.id) && this.crossButtonPosition == aVar.crossButtonPosition && Intrinsics.e(this.autoscrollConfig, aVar.autoscrollConfig) && Intrinsics.e(this.items, aVar.items) && Intrinsics.e(this.frequency, aVar.frequency) && Intrinsics.e(this.backgroundColor, aVar.backgroundColor) && this.autoCloseTimeInSeconds == aVar.autoCloseTimeInSeconds && Intrinsics.e(this.highlightedBusinessLineInfo, aVar.highlightedBusinessLineInfo) && this.bannerType == aVar.bannerType && this.cardSize == aVar.cardSize && this.ignoreBlCheck == aVar.ignoreBlCheck && this.ignoreFreqCapping == aVar.ignoreFreqCapping && Intrinsics.e(this.crossAssetInfo, aVar.crossAssetInfo) && Intrinsics.e(this.aspectRatio, aVar.aspectRatio) && this.isSticky == aVar.isSticky;
    }

    public final BannerType f() {
        return this.bannerType;
    }

    public final String g() {
        return this.bottomBarPopupScreenName;
    }

    public final String getId() {
        return this.id;
    }

    public final BusinessLine h() {
        return this.businessLine;
    }

    public final int hashCode() {
        int iHashCode = (this.crossButtonPosition.hashCode() + (this.id.hashCode() * 31)) * 31;
        AutoscrollConfig autoscrollConfig = this.autoscrollConfig;
        int iHashCode2 = (this.highlightedBusinessLineInfo.hashCode() + l.b(this.autoCloseTimeInSeconds, w.b((this.frequency.hashCode() + l.d((iHashCode + (autoscrollConfig == null ? 0 : autoscrollConfig.hashCode())) * 31, 31, this.items)) * 31, 31, this.backgroundColor), 31)) * 31;
        BannerType bannerType = this.bannerType;
        int iC = w.c(w.c((this.cardSize.hashCode() + ((iHashCode2 + (bannerType == null ? 0 : bannerType.hashCode())) * 31)) * 31, 31, this.ignoreBlCheck), 31, this.ignoreFreqCapping);
        d dVar = this.crossAssetInfo;
        int iHashCode3 = (iC + (dVar == null ? 0 : dVar.hashCode())) * 31;
        Float f2 = this.aspectRatio;
        return Boolean.hashCode(this.isSticky) + ((iHashCode3 + (f2 != null ? f2.hashCode() : 0)) * 31);
    }

    public final BottomToolTipCardType i() {
        return this.cardSize;
    }

    public final d j() {
        return this.crossAssetInfo;
    }

    public final PopUpWidgetCrossButtonPosition k() {
        return this.crossButtonPosition;
    }

    public final e l() {
        return this.frequency;
    }

    public final c m() {
        return this.highlightedBusinessLineInfo;
    }

    public final boolean n() {
        return this.ignoreBlCheck;
    }

    public final boolean o() {
        return this.ignoreFreqCapping;
    }

    public final List p() {
        return this.items;
    }

    public final Long q() {
        return this.serverTimeStamp;
    }

    public final boolean r() {
        return this.isSticky;
    }

    public final void s(String str) {
        this.bottomBarPopupScreenName = str;
    }

    public final void t(BusinessLine businessLine) {
        businessLine.getClass();
        this.businessLine = businessLine;
    }

    public final String toString() {
        String str = this.id;
        PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition = this.crossButtonPosition;
        AutoscrollConfig autoscrollConfig = this.autoscrollConfig;
        List<b> list = this.items;
        e eVar = this.frequency;
        String str2 = this.backgroundColor;
        int i2 = this.autoCloseTimeInSeconds;
        c cVar = this.highlightedBusinessLineInfo;
        BannerType bannerType = this.bannerType;
        BottomToolTipCardType bottomToolTipCardType = this.cardSize;
        boolean z = this.ignoreBlCheck;
        boolean z2 = this.ignoreFreqCapping;
        d dVar = this.crossAssetInfo;
        Float f2 = this.aspectRatio;
        boolean z3 = this.isSticky;
        StringBuilder sb = new StringBuilder("BottomBarPopup(id=");
        sb.append(str);
        sb.append(", crossButtonPosition=");
        sb.append(popUpWidgetCrossButtonPosition);
        sb.append(", autoscrollConfig=");
        sb.append(autoscrollConfig);
        sb.append(", items=");
        sb.append(list);
        sb.append(", frequency=");
        sb.append(eVar);
        sb.append(", backgroundColor=");
        sb.append(str2);
        sb.append(", autoCloseTimeInSeconds=");
        sb.append(i2);
        sb.append(", highlightedBusinessLineInfo=");
        sb.append(cVar);
        sb.append(", bannerType=");
        sb.append(bannerType);
        sb.append(", cardSize=");
        sb.append(bottomToolTipCardType);
        sb.append(", ignoreBlCheck=");
        com.airbnb.lottie.compose.a.A(sb, z, ", ignoreFreqCapping=", z2, ", crossAssetInfo=");
        sb.append(dVar);
        sb.append(", aspectRatio=");
        sb.append(f2);
        sb.append(", isSticky=");
        return w.q(sb, z3, ")");
    }

    public final void u(Long l2) {
        this.serverTimeStamp = l2;
    }
}
