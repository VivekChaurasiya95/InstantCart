package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b3\b\u0086\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\nHÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u000eHÆ\u0003J\t\u0010?\u001a\u00020\u000eHÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0012HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u00101J\u000b\u0010E\u001a\u0004\u0018\u00010\u0019HÆ\u0003JÀ\u0001\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÆ\u0001¢\u0006\u0002\u0010GJ\u0013\u0010H\u001a\u00020\u00172\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010J\u001a\u00020\u000eHÖ\u0001J\t\u0010K\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b3\u00104¨\u0006L"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TextBanner;", "", EntityTileTextContainer.TITLE, "", "subtitle", "titleColor", "subtitleColor", "cta", "subtitleBackgroundColor", "backgroundGradient", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BackgroundGradient;", "borderColor", "iconUrl", "iconWidth", "", "iconHeight", "widgetId", "accessibilityData", "Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "titleFont", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "subtitleFont", "hideChevron", "", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BackgroundGradient;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/model/LabelFont;Ljava/lang/Boolean;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getTitleColor", "getSubtitleColor", "getCta", "getSubtitleBackgroundColor", "getBackgroundGradient", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BackgroundGradient;", "getBorderColor", "getIconUrl", "getIconWidth", "()I", "getIconHeight", "getWidgetId", "getAccessibilityData", "()Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "getTitleFont", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "getSubtitleFont", "getHideChevron", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BackgroundGradient;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/model/LabelFont;Ljava/lang/Boolean;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TextBanner;", "equals", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TextBanner {

    @NotNull
    private final AccessibilityData accessibilityData;
    private final AnalyticsData analyticsData;

    @NotNull
    private final BackgroundGradient backgroundGradient;

    @NotNull
    private final String borderColor;

    @NotNull
    private final String cta;
    private final Boolean hideChevron;
    private final int iconHeight;

    @NotNull
    private final String iconUrl;
    private final int iconWidth;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String subtitleBackgroundColor;

    @NotNull
    private final String subtitleColor;
    private final LabelFont subtitleFont;

    @NotNull
    private final String title;

    @NotNull
    private final String titleColor;
    private final LabelFont titleFont;

    @NotNull
    private final String widgetId;

    public /* synthetic */ TextBanner(String str, String str2, String str3, String str4, String str5, String str6, BackgroundGradient backgroundGradient, String str7, String str8, int i2, int i3, String str9, AccessibilityData accessibilityData, LabelFont labelFont, LabelFont labelFont2, Boolean bool, AnalyticsData analyticsData, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, backgroundGradient, str7, str8, i2, i3, str9, accessibilityData, (i4 & 8192) != 0 ? null : labelFont, (i4 & 16384) != 0 ? null : labelFont2, (32768 & i4) != 0 ? Boolean.FALSE : bool, (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : analyticsData);
    }

    public static /* synthetic */ TextBanner copy$default(TextBanner textBanner, String str, String str2, String str3, String str4, String str5, String str6, BackgroundGradient backgroundGradient, String str7, String str8, int i2, int i3, String str9, AccessibilityData accessibilityData, LabelFont labelFont, LabelFont labelFont2, Boolean bool, AnalyticsData analyticsData, int i4, Object obj) {
        AnalyticsData analyticsData2;
        Boolean bool2;
        String str10 = (i4 & 1) != 0 ? textBanner.title : str;
        String str11 = (i4 & 2) != 0 ? textBanner.subtitle : str2;
        String str12 = (i4 & 4) != 0 ? textBanner.titleColor : str3;
        String str13 = (i4 & 8) != 0 ? textBanner.subtitleColor : str4;
        String str14 = (i4 & 16) != 0 ? textBanner.cta : str5;
        String str15 = (i4 & 32) != 0 ? textBanner.subtitleBackgroundColor : str6;
        BackgroundGradient backgroundGradient2 = (i4 & 64) != 0 ? textBanner.backgroundGradient : backgroundGradient;
        String str16 = (i4 & 128) != 0 ? textBanner.borderColor : str7;
        String str17 = (i4 & 256) != 0 ? textBanner.iconUrl : str8;
        int i5 = (i4 & 512) != 0 ? textBanner.iconWidth : i2;
        int i6 = (i4 & 1024) != 0 ? textBanner.iconHeight : i3;
        String str18 = (i4 & Barcode.FORMAT_PDF417) != 0 ? textBanner.widgetId : str9;
        AccessibilityData accessibilityData2 = (i4 & 4096) != 0 ? textBanner.accessibilityData : accessibilityData;
        LabelFont labelFont3 = (i4 & 8192) != 0 ? textBanner.titleFont : labelFont;
        String str19 = str10;
        LabelFont labelFont4 = (i4 & 16384) != 0 ? textBanner.subtitleFont : labelFont2;
        Boolean bool3 = (i4 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? textBanner.hideChevron : bool;
        if ((i4 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
            bool2 = bool3;
            analyticsData2 = textBanner.analyticsData;
        } else {
            analyticsData2 = analyticsData;
            bool2 = bool3;
        }
        return textBanner.copy(str19, str11, str12, str13, str14, str15, backgroundGradient2, str16, str17, i5, i6, str18, accessibilityData2, labelFont3, labelFont4, bool2, analyticsData2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getIconWidth() {
        return this.iconWidth;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getIconHeight() {
        return this.iconHeight;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final AccessibilityData getAccessibilityData() {
        return this.accessibilityData;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final LabelFont getTitleFont() {
        return this.titleFont;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final LabelFont getSubtitleFont() {
        return this.subtitleFont;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getHideChevron() {
        return this.hideChevron;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitleColor() {
        return this.titleColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtitleColor() {
        return this.subtitleColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCta() {
        return this.cta;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubtitleBackgroundColor() {
        return this.subtitleBackgroundColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final BackgroundGradient getBackgroundGradient() {
        return this.backgroundGradient;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBorderColor() {
        return this.borderColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    public final TextBanner copy(@NotNull String title, @NotNull String subtitle, @NotNull String titleColor, @NotNull String subtitleColor, @NotNull String cta, @NotNull String subtitleBackgroundColor, @NotNull BackgroundGradient backgroundGradient, @NotNull String borderColor, @NotNull String iconUrl, int iconWidth, int iconHeight, @NotNull String widgetId, @NotNull AccessibilityData accessibilityData, LabelFont titleFont, LabelFont subtitleFont, Boolean hideChevron, AnalyticsData analyticsData) {
        a.w(title, subtitle, titleColor, subtitleColor, cta);
        subtitleBackgroundColor.getClass();
        backgroundGradient.getClass();
        borderColor.getClass();
        iconUrl.getClass();
        widgetId.getClass();
        accessibilityData.getClass();
        return new TextBanner(title, subtitle, titleColor, subtitleColor, cta, subtitleBackgroundColor, backgroundGradient, borderColor, iconUrl, iconWidth, iconHeight, widgetId, accessibilityData, titleFont, subtitleFont, hideChevron, analyticsData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextBanner)) {
            return false;
        }
        TextBanner textBanner = (TextBanner) other;
        return Intrinsics.e(this.title, textBanner.title) && Intrinsics.e(this.subtitle, textBanner.subtitle) && Intrinsics.e(this.titleColor, textBanner.titleColor) && Intrinsics.e(this.subtitleColor, textBanner.subtitleColor) && Intrinsics.e(this.cta, textBanner.cta) && Intrinsics.e(this.subtitleBackgroundColor, textBanner.subtitleBackgroundColor) && Intrinsics.e(this.backgroundGradient, textBanner.backgroundGradient) && Intrinsics.e(this.borderColor, textBanner.borderColor) && Intrinsics.e(this.iconUrl, textBanner.iconUrl) && this.iconWidth == textBanner.iconWidth && this.iconHeight == textBanner.iconHeight && Intrinsics.e(this.widgetId, textBanner.widgetId) && Intrinsics.e(this.accessibilityData, textBanner.accessibilityData) && this.titleFont == textBanner.titleFont && this.subtitleFont == textBanner.subtitleFont && Intrinsics.e(this.hideChevron, textBanner.hideChevron) && Intrinsics.e(this.analyticsData, textBanner.analyticsData);
    }

    @NotNull
    public final AccessibilityData getAccessibilityData() {
        return this.accessibilityData;
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    public final BackgroundGradient getBackgroundGradient() {
        return this.backgroundGradient;
    }

    @NotNull
    public final String getBorderColor() {
        return this.borderColor;
    }

    @NotNull
    public final String getCta() {
        return this.cta;
    }

    public final Boolean getHideChevron() {
        return this.hideChevron;
    }

    public final int getIconHeight() {
        return this.iconHeight;
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final int getIconWidth() {
        return this.iconWidth;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getSubtitleBackgroundColor() {
        return this.subtitleBackgroundColor;
    }

    @NotNull
    public final String getSubtitleColor() {
        return this.subtitleColor;
    }

    public final LabelFont getSubtitleFont() {
        return this.subtitleFont;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitleColor() {
        return this.titleColor;
    }

    public final LabelFont getTitleFont() {
        return this.titleFont;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        int iHashCode = (this.accessibilityData.hashCode() + w.b(l.b(this.iconHeight, l.b(this.iconWidth, w.b(w.b((this.backgroundGradient.hashCode() + w.b(w.b(w.b(w.b(w.b(this.title.hashCode() * 31, 31, this.subtitle), 31, this.titleColor), 31, this.subtitleColor), 31, this.cta), 31, this.subtitleBackgroundColor)) * 31, 31, this.borderColor), 31, this.iconUrl), 31), 31), 31, this.widgetId)) * 31;
        LabelFont labelFont = this.titleFont;
        int iHashCode2 = (iHashCode + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        LabelFont labelFont2 = this.subtitleFont;
        int iHashCode3 = (iHashCode2 + (labelFont2 == null ? 0 : labelFont2.hashCode())) * 31;
        Boolean bool = this.hideChevron;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode4 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.titleColor;
        String str4 = this.subtitleColor;
        String str5 = this.cta;
        String str6 = this.subtitleBackgroundColor;
        BackgroundGradient backgroundGradient = this.backgroundGradient;
        String str7 = this.borderColor;
        String str8 = this.iconUrl;
        int i2 = this.iconWidth;
        int i3 = this.iconHeight;
        String str9 = this.widgetId;
        AccessibilityData accessibilityData = this.accessibilityData;
        LabelFont labelFont = this.titleFont;
        LabelFont labelFont2 = this.subtitleFont;
        Boolean bool = this.hideChevron;
        AnalyticsData analyticsData = this.analyticsData;
        StringBuilder sbW = w.w("TextBanner(title=", str, ", subtitle=", str2, ", titleColor=");
        a.z(sbW, str3, ", subtitleColor=", str4, ", cta=");
        a.z(sbW, str5, ", subtitleBackgroundColor=", str6, ", backgroundGradient=");
        sbW.append(backgroundGradient);
        sbW.append(", borderColor=");
        sbW.append(str7);
        sbW.append(", iconUrl=");
        a.y(sbW, str8, ", iconWidth=", i2, ", iconHeight=");
        a.x(sbW, i3, ", widgetId=", str9, ", accessibilityData=");
        sbW.append(accessibilityData);
        sbW.append(", titleFont=");
        sbW.append(labelFont);
        sbW.append(", subtitleFont=");
        sbW.append(labelFont2);
        sbW.append(", hideChevron=");
        sbW.append(bool);
        sbW.append(", analyticsData=");
        return x0.m(sbW, analyticsData, ")");
    }

    public TextBanner(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull BackgroundGradient backgroundGradient, @NotNull String str7, @NotNull String str8, int i2, int i3, @NotNull String str9, @NotNull AccessibilityData accessibilityData, LabelFont labelFont, LabelFont labelFont2, Boolean bool, AnalyticsData analyticsData) {
        a.w(str, str2, str3, str4, str5);
        str6.getClass();
        backgroundGradient.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        accessibilityData.getClass();
        this.title = str;
        this.subtitle = str2;
        this.titleColor = str3;
        this.subtitleColor = str4;
        this.cta = str5;
        this.subtitleBackgroundColor = str6;
        this.backgroundGradient = backgroundGradient;
        this.borderColor = str7;
        this.iconUrl = str8;
        this.iconWidth = i2;
        this.iconHeight = i3;
        this.widgetId = str9;
        this.accessibilityData = accessibilityData;
        this.titleFont = labelFont;
        this.subtitleFont = labelFont2;
        this.hideChevron = bool;
        this.analyticsData = analyticsData;
    }
}
