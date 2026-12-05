package in.swiggy.android.tejas.feature.home.model.pageconfig;

import androidx.appcompat.widget.a1;
import com.swiggy.gandalf.widgets.v2.Analytics;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.grid.model.PopupInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends HomeConfig {
    private final AccessibilityData accessibility;
    private final String accountIcon;
    private final Analytics analytics;
    private final boolean autoApply;
    private final String backgroundImage;
    private final String backgroundLottie;
    private final String entityId;
    private final String entityType;
    private final String footerImage;
    private final FrequencyCapping frequencyCapping;
    private final float offset;
    private final PopupInfo popupInfo;
    private final BottomBarItemThemeConfig themeConfig;
    private final String themeId;
    private final WidgetTheme widgetTheme;

    /* JADX WARN: Multi-variable type inference failed */
    public l(String str, Analytics analytics, String str2, String str3, String str4, WidgetTheme widgetTheme, PopupInfo popupInfo, String str5, String str6, String str7, FrequencyCapping frequencyCapping, float f2, BottomBarItemThemeConfig bottomBarItemThemeConfig) {
        super((String) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        this.accessibility = null;
        this.accountIcon = str;
        this.analytics = analytics;
        this.autoApply = true;
        this.backgroundImage = str2;
        this.footerImage = str3;
        this.themeId = str4;
        this.widgetTheme = widgetTheme;
        this.popupInfo = popupInfo;
        this.backgroundLottie = str5;
        this.entityId = str6;
        this.entityType = str7;
        this.frequencyCapping = frequencyCapping;
        this.offset = f2;
        this.themeConfig = bottomBarItemThemeConfig;
    }

    public final String b() {
        return this.accountIcon;
    }

    public final boolean c() {
        return this.autoApply;
    }

    public final String d() {
        return this.backgroundImage;
    }

    public final String e() {
        return this.backgroundLottie;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.accessibility, lVar.accessibility) && Intrinsics.e(this.accountIcon, lVar.accountIcon) && Intrinsics.e(this.analytics, lVar.analytics) && this.autoApply == lVar.autoApply && Intrinsics.e(this.backgroundImage, lVar.backgroundImage) && Intrinsics.e(this.footerImage, lVar.footerImage) && Intrinsics.e(this.themeId, lVar.themeId) && Intrinsics.e(this.widgetTheme, lVar.widgetTheme) && Intrinsics.e(this.popupInfo, lVar.popupInfo) && Intrinsics.e(this.backgroundLottie, lVar.backgroundLottie) && Intrinsics.e(this.entityId, lVar.entityId) && Intrinsics.e(this.entityType, lVar.entityType) && Intrinsics.e(this.frequencyCapping, lVar.frequencyCapping) && Float.compare(this.offset, lVar.offset) == 0 && Intrinsics.e(this.themeConfig, lVar.themeConfig);
    }

    public final String f() {
        return this.entityId;
    }

    public final String g() {
        return this.footerImage;
    }

    public final String getEntityType() {
        return this.entityType;
    }

    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    public final float h() {
        return this.offset;
    }

    public final int hashCode() {
        AccessibilityData accessibilityData = this.accessibility;
        int iHashCode = (accessibilityData == null ? 0 : accessibilityData.hashCode()) * 31;
        String str = this.accountIcon;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Analytics analytics = this.analytics;
        int iC = w.c((iHashCode2 + (analytics == null ? 0 : analytics.hashCode())) * 31, 31, this.autoApply);
        String str2 = this.backgroundImage;
        int iHashCode3 = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.footerImage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.themeId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        WidgetTheme widgetTheme = this.widgetTheme;
        int iHashCode6 = (iHashCode5 + (widgetTheme == null ? 0 : widgetTheme.hashCode())) * 31;
        PopupInfo popupInfo = this.popupInfo;
        int iHashCode7 = (iHashCode6 + (popupInfo == null ? 0 : popupInfo.hashCode())) * 31;
        String str5 = this.backgroundLottie;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.entityId;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.entityType;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        int iC2 = a1.c(this.offset, (iHashCode10 + (frequencyCapping == null ? 0 : frequencyCapping.hashCode())) * 31, 31);
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.themeConfig;
        return iC2 + (bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.hashCode() : 0);
    }

    public final PopupInfo i() {
        return this.popupInfo;
    }

    public final BottomBarItemThemeConfig j() {
        return this.themeConfig;
    }

    public final String k() {
        return this.themeId;
    }

    public final WidgetTheme l() {
        return this.widgetTheme;
    }

    public final String toString() {
        AccessibilityData accessibilityData = this.accessibility;
        String str = this.accountIcon;
        Analytics analytics = this.analytics;
        boolean z = this.autoApply;
        String str2 = this.backgroundImage;
        String str3 = this.footerImage;
        String str4 = this.themeId;
        WidgetTheme widgetTheme = this.widgetTheme;
        PopupInfo popupInfo = this.popupInfo;
        String str5 = this.backgroundLottie;
        String str6 = this.entityId;
        String str7 = this.entityType;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        float f2 = this.offset;
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.themeConfig;
        StringBuilder sb = new StringBuilder("ThemeDrop(accessibility=");
        sb.append(accessibilityData);
        sb.append(", accountIcon=");
        sb.append(str);
        sb.append(", analytics=");
        sb.append(analytics);
        sb.append(", autoApply=");
        sb.append(z);
        sb.append(", backgroundImage=");
        androidx.compose.ui.unit.a.z(sb, str2, ", footerImage=", str3, ", themeId=");
        sb.append(str4);
        sb.append(", widgetTheme=");
        sb.append(widgetTheme);
        sb.append(", popupInfo=");
        sb.append(popupInfo);
        sb.append(", backgroundLottie=");
        sb.append(str5);
        sb.append(", entityId=");
        androidx.compose.ui.unit.a.z(sb, str6, ", entityType=", str7, ", frequencyCapping=");
        sb.append(frequencyCapping);
        sb.append(", offset=");
        sb.append(f2);
        sb.append(", themeConfig=");
        sb.append(bottomBarItemThemeConfig);
        sb.append(")");
        return sb.toString();
    }
}
