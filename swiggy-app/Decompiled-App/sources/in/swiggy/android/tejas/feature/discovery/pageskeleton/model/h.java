package in.swiggy.android.tejas.feature.discovery.pageskeleton.model;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.swiggy.gandalf.widgets.v2.BottomBar;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0016\u0010\u000bR\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\t\u001a\u0004\b\u001d\u0010\u000bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001f\u0010\u000bR\u001c\u0010 \u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\t\u001a\u0004\b!\u0010\u000bR\u001c\u0010\"\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b#\u0010\u000bR\u001c\u0010$\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b%\u0010\u000bR\u001c\u0010'\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010,\u001a\u00020+8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u00100\u001a\u00020+8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010/R\u001a\u00103\u001a\u0002028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001a\u00107\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010\t\u001a\u0004\b8\u0010\u000bR\u001a\u00109\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010\t\u001a\u0004\b:\u0010\u000bR\u001c\u0010<\u001a\u0004\u0018\u00010;8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001c\u0010@\u001a\u0004\u0018\u00010;8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b@\u0010=\u001a\u0004\bA\u0010?R\u001a\u0010B\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\bB\u0010\t\u001a\u0004\bC\u0010\u000bR\u001a\u0010E\u001a\u00020D8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010I\u001a\u00020D8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bI\u0010F\u001a\u0004\bJ\u0010HR\u001a\u0010K\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\bK\u0010\t\u001a\u0004\bL\u0010\u000bR\u001a\u0010N\u001a\u00020M8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010R\u001a\u00020M8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bR\u0010O\u001a\u0004\bS\u0010QR\u001c\u0010T\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\bT\u0010\t\u001a\u0004\bU\u0010\u000bR\u001c\u0010W\u001a\u0004\u0018\u00010V8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z¨\u0006["}, d2 = {"Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/h;", "", "Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/g;", "cta", "Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/g;", "f", "()Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/g;", "", "selectedTextColor", "Ljava/lang/String;", "r", "()Ljava/lang/String;", "subtitle", "t", EntityTileTextContainer.TITLE, "u", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type;", "type", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type;", "v", "()Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type;", "unselectedTextColor", "A", "", "options", "Ljava/util/List;", "k", "()Ljava/util/List;", "selectedImageId", "n", "unSelectedImageId", "w", "unselectedBackgroundColor", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "selectedBackgroundColor", "m", "selectedImageTint", "o", "Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "accessibilityData", "Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "a", "()Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "", "defaultL1Tab", "Z", "h", "()Z", "preSelectedTab", "l", "Lin/swiggy/android/tejas/commons/feature/home/transformers/discovery/configs/CreativeType;", "assetType", "Lin/swiggy/android/tejas/commons/feature/home/transformers/discovery/configs/CreativeType;", "c", "()Lin/swiggy/android/tejas/commons/feature/home/transformers/discovery/configs/CreativeType;", "selectedPlaceholderImageId", "q", "unselectedPlaceholderImageId", "z", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/LottieStyle;", "selectedLotteStyle", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/LottieStyle;", "p", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/LottieStyle;", "unselectedLotteStyle", "y", "id", "i", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "selectedTextStyle", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "s", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "unselectedTextStyle", "B", "blIdentifier", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarItemThemeConfig;", "darkThemeConfigs", "Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarItemThemeConfig;", "g", "()Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarItemThemeConfig;", "lightThemeConfigs", "j", "brandOfTheDayAssetId", "e", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "b", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h {

    @SerializedName("accessibility")
    private final AccessibilityData accessibilityData;

    @SerializedName("analyticsData")
    private final AnalyticsData analyticsData;

    @SerializedName("assetType")
    @NotNull
    private final CreativeType assetType;

    @SerializedName("bl_identifier")
    @NotNull
    private final String blIdentifier;

    @SerializedName("transition_asset_id")
    private final String brandOfTheDayAssetId;

    @SerializedName("cta")
    @NotNull
    private final g cta;

    @SerializedName("darkTheme")
    @NotNull
    private final BottomBarItemThemeConfig darkThemeConfigs;

    @SerializedName("defaultL1Tab")
    private final boolean defaultL1Tab;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("light_theme")
    @NotNull
    private final BottomBarItemThemeConfig lightThemeConfigs;

    @SerializedName("options")
    private final List<h> options;

    @SerializedName("preSelectedTab")
    private final boolean preSelectedTab;

    @SerializedName("selectedBackgroundColor")
    private final String selectedBackgroundColor;

    @SerializedName("selectedImageId")
    private final String selectedImageId;

    @SerializedName("selectedImageTint")
    private final String selectedImageTint;

    @SerializedName("selectedLotteStyle")
    private final LottieStyle selectedLotteStyle;

    @SerializedName("selectedPlaceholderImageId")
    @NotNull
    private final String selectedPlaceholderImageId;

    @SerializedName("selectedTextColor")
    private final String selectedTextColor;

    @SerializedName("selectedTextStyle")
    @NotNull
    private final LabelFont selectedTextStyle;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("type")
    @NotNull
    private final BottomBar.Options.Type type;

    @SerializedName("unSelectedImageId")
    private final String unSelectedImageId;

    @SerializedName("unselectedBackgroundColor")
    private final String unselectedBackgroundColor;

    @SerializedName("unselectedLotteStyle")
    private final LottieStyle unselectedLotteStyle;

    @SerializedName("unselectedPlaceholderImageId")
    @NotNull
    private final String unselectedPlaceholderImageId;

    @SerializedName("unselectedTextColor")
    private final String unselectedTextColor;

    @SerializedName("unselectedTextStyle")
    @NotNull
    private final LabelFont unselectedTextStyle;

    /* JADX INFO: renamed from: A, reason: from getter */
    public final String getUnselectedTextColor() {
        return this.unselectedTextColor;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final LabelFont getUnselectedTextStyle() {
        return this.unselectedTextStyle;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AccessibilityData getAccessibilityData() {
        return this.accessibilityData;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final CreativeType getAssetType() {
        return this.assetType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getBlIdentifier() {
        return this.blIdentifier;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getBrandOfTheDayAssetId() {
        return this.brandOfTheDayAssetId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.cta, hVar.cta) && Intrinsics.e(this.selectedTextColor, hVar.selectedTextColor) && Intrinsics.e(this.subtitle, hVar.subtitle) && Intrinsics.e(this.title, hVar.title) && Intrinsics.e(this.type, hVar.type) && Intrinsics.e(this.unselectedTextColor, hVar.unselectedTextColor) && Intrinsics.e(this.options, hVar.options) && Intrinsics.e(this.selectedImageId, hVar.selectedImageId) && Intrinsics.e(this.unSelectedImageId, hVar.unSelectedImageId) && Intrinsics.e(this.unselectedBackgroundColor, hVar.unselectedBackgroundColor) && Intrinsics.e(this.selectedBackgroundColor, hVar.selectedBackgroundColor) && Intrinsics.e(this.selectedImageTint, hVar.selectedImageTint) && Intrinsics.e(this.accessibilityData, hVar.accessibilityData) && this.defaultL1Tab == hVar.defaultL1Tab && this.preSelectedTab == hVar.preSelectedTab && this.assetType == hVar.assetType && Intrinsics.e(this.selectedPlaceholderImageId, hVar.selectedPlaceholderImageId) && Intrinsics.e(this.unselectedPlaceholderImageId, hVar.unselectedPlaceholderImageId) && Intrinsics.e(this.selectedLotteStyle, hVar.selectedLotteStyle) && Intrinsics.e(this.unselectedLotteStyle, hVar.unselectedLotteStyle) && Intrinsics.e(this.id, hVar.id) && this.selectedTextStyle == hVar.selectedTextStyle && this.unselectedTextStyle == hVar.unselectedTextStyle && Intrinsics.e(this.blIdentifier, hVar.blIdentifier) && Intrinsics.e(this.darkThemeConfigs, hVar.darkThemeConfigs) && Intrinsics.e(this.lightThemeConfigs, hVar.lightThemeConfigs) && Intrinsics.e(this.brandOfTheDayAssetId, hVar.brandOfTheDayAssetId) && Intrinsics.e(this.analyticsData, hVar.analyticsData);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final g getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final BottomBarItemThemeConfig getDarkThemeConfigs() {
        return this.darkThemeConfigs;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getDefaultL1Tab() {
        return this.defaultL1Tab;
    }

    public final int hashCode() {
        int iHashCode = this.cta.hashCode() * 31;
        String str = this.selectedTextColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode4 = (this.type.hashCode() + ((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        String str4 = this.unselectedTextColor;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<h> list = this.options;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.selectedImageId;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.unSelectedImageId;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.unselectedBackgroundColor;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.selectedBackgroundColor;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.selectedImageTint;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        AccessibilityData accessibilityData = this.accessibilityData;
        int iB = w.b(w.b((this.assetType.hashCode() + w.c(w.c((iHashCode11 + (accessibilityData == null ? 0 : accessibilityData.hashCode())) * 31, 31, this.defaultL1Tab), 31, this.preSelectedTab)) * 31, 31, this.selectedPlaceholderImageId), 31, this.unselectedPlaceholderImageId);
        LottieStyle lottieStyle = this.selectedLotteStyle;
        int iHashCode12 = (iB + (lottieStyle == null ? 0 : lottieStyle.hashCode())) * 31;
        LottieStyle lottieStyle2 = this.unselectedLotteStyle;
        int iHashCode13 = (this.lightThemeConfigs.hashCode() + ((this.darkThemeConfigs.hashCode() + w.b((this.unselectedTextStyle.hashCode() + ((this.selectedTextStyle.hashCode() + w.b((iHashCode12 + (lottieStyle2 == null ? 0 : lottieStyle2.hashCode())) * 31, 31, this.id)) * 31)) * 31, 31, this.blIdentifier)) * 31)) * 31;
        String str10 = this.brandOfTheDayAssetId;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode14 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final BottomBarItemThemeConfig getLightThemeConfigs() {
        return this.lightThemeConfigs;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final List getOptions() {
        return this.options;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getPreSelectedTab() {
        return this.preSelectedTab;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getSelectedBackgroundColor() {
        return this.selectedBackgroundColor;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getSelectedImageId() {
        return this.selectedImageId;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getSelectedImageTint() {
        return this.selectedImageTint;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final LottieStyle getSelectedLotteStyle() {
        return this.selectedLotteStyle;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getSelectedPlaceholderImageId() {
        return this.selectedPlaceholderImageId;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getSelectedTextColor() {
        return this.selectedTextColor;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final LabelFont getSelectedTextStyle() {
        return this.selectedTextStyle;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String toString() {
        g gVar = this.cta;
        String str = this.selectedTextColor;
        String str2 = this.subtitle;
        String str3 = this.title;
        BottomBar.Options.Type type = this.type;
        String str4 = this.unselectedTextColor;
        List<h> list = this.options;
        String str5 = this.selectedImageId;
        String str6 = this.unSelectedImageId;
        String str7 = this.unselectedBackgroundColor;
        String str8 = this.selectedBackgroundColor;
        String str9 = this.selectedImageTint;
        AccessibilityData accessibilityData = this.accessibilityData;
        boolean z = this.defaultL1Tab;
        boolean z2 = this.preSelectedTab;
        CreativeType creativeType = this.assetType;
        String str10 = this.selectedPlaceholderImageId;
        String str11 = this.unselectedPlaceholderImageId;
        LottieStyle lottieStyle = this.selectedLotteStyle;
        LottieStyle lottieStyle2 = this.unselectedLotteStyle;
        String str12 = this.id;
        LabelFont labelFont = this.selectedTextStyle;
        LabelFont labelFont2 = this.unselectedTextStyle;
        String str13 = this.blIdentifier;
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.darkThemeConfigs;
        BottomBarItemThemeConfig bottomBarItemThemeConfig2 = this.lightThemeConfigs;
        String str14 = this.brandOfTheDayAssetId;
        AnalyticsData analyticsData = this.analyticsData;
        StringBuilder sb = new StringBuilder("Option(cta=");
        sb.append(gVar);
        sb.append(", selectedTextColor=");
        sb.append(str);
        sb.append(", subtitle=");
        androidx.compose.ui.unit.a.z(sb, str2, ", title=", str3, ", type=");
        sb.append(type);
        sb.append(", unselectedTextColor=");
        sb.append(str4);
        sb.append(", options=");
        androidx.activity.a.B(sb, list, ", selectedImageId=", str5, ", unSelectedImageId=");
        androidx.compose.ui.unit.a.z(sb, str6, ", unselectedBackgroundColor=", str7, ", selectedBackgroundColor=");
        androidx.compose.ui.unit.a.z(sb, str8, ", selectedImageTint=", str9, ", accessibilityData=");
        sb.append(accessibilityData);
        sb.append(", defaultL1Tab=");
        sb.append(z);
        sb.append(", preSelectedTab=");
        sb.append(z2);
        sb.append(", assetType=");
        sb.append(creativeType);
        sb.append(", selectedPlaceholderImageId=");
        androidx.compose.ui.unit.a.z(sb, str10, ", unselectedPlaceholderImageId=", str11, ", selectedLotteStyle=");
        sb.append(lottieStyle);
        sb.append(", unselectedLotteStyle=");
        sb.append(lottieStyle2);
        sb.append(", id=");
        sb.append(str12);
        sb.append(", selectedTextStyle=");
        sb.append(labelFont);
        sb.append(", unselectedTextStyle=");
        sb.append(labelFont2);
        sb.append(", blIdentifier=");
        sb.append(str13);
        sb.append(", darkThemeConfigs=");
        sb.append(bottomBarItemThemeConfig);
        sb.append(", lightThemeConfigs=");
        sb.append(bottomBarItemThemeConfig2);
        sb.append(", brandOfTheDayAssetId=");
        sb.append(str14);
        sb.append(", analyticsData=");
        sb.append(analyticsData);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final BottomBar.Options.Type getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getUnSelectedImageId() {
        return this.unSelectedImageId;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final String getUnselectedBackgroundColor() {
        return this.unselectedBackgroundColor;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final LottieStyle getUnselectedLotteStyle() {
        return this.unselectedLotteStyle;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getUnselectedPlaceholderImageId() {
        return this.unselectedPlaceholderImageId;
    }
}
