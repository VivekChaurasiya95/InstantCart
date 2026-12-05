package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.compose.ui.unit.a;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.events.grid.model.TextLimiterInternal;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.AdditionalInfoData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B·\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012(\b\u0002\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u001dJ\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010<\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J)\u0010=\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u000fHÆ\u0003J\t\u0010>\u001a\u00020\u0011HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\t\u0010D\u001a\u00020\u0011HÆ\u0003JÑ\u0001\u0010E\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2(\b\u0002\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0011HÆ\u0001J\u0013\u0010F\u001a\u00020\u00112\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R1\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u000f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u001b\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b6\u0010+¨\u0006K"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TextInfoWidgetData;", "", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "iconUrl", "", "imageUrl", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "textContainers", "", "Lin/swiggy/android/tejas/commons/events/grid/model/TextLimiterInternal;", "metaInfoMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "hideSeparator", "", "widgetTheme", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "analyticsInfo", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "additionalInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/AdditionalInfoData;", "descriptionWithLimiter", "padding", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;", "hasPadding", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/util/List;Ljava/util/HashMap;ZLin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/AdditionalInfoData;Lin/swiggy/android/tejas/commons/events/grid/model/TextLimiterInternal;Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;Z)V", "getTitle", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getDescription", "getIconUrl", "()Ljava/lang/String;", "getImageUrl", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getTextContainers", "()Ljava/util/List;", "getMetaInfoMap", "()Ljava/util/HashMap;", "getHideSeparator", "()Z", "getWidgetTheme", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "getAnalyticsInfo", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getAdditionalInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/AdditionalInfoData;", "getDescriptionWithLimiter", "()Lin/swiggy/android/tejas/commons/events/grid/model/TextLimiterInternal;", "getPadding", "()Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;", "getHasPadding", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TextInfoWidgetData {
    private final AdditionalInfoData additionalInfo;
    private final AnalyticsData analyticsInfo;
    private final CTA cta;
    private final TextInfoV2 description;
    private final TextLimiterInternal descriptionWithLimiter;
    private final boolean hasPadding;
    private final boolean hideSeparator;
    private final String iconUrl;
    private final String imageUrl;
    private final HashMap<String, String> metaInfoMap;
    private final PaddingInfo padding;
    private final List<TextLimiterInternal> textContainers;
    private final TextInfoV2 title;
    private final WidgetTheme widgetTheme;

    public /* synthetic */ TextInfoWidgetData(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, String str, String str2, CTA cta, List list, HashMap map, boolean z, WidgetTheme widgetTheme, AnalyticsData analyticsData, AdditionalInfoData additionalInfoData, TextLimiterInternal textLimiterInternal, PaddingInfo paddingInfo, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(textInfoV2, textInfoV3, str, str2, cta, list, (i2 & 64) != 0 ? null : map, z, widgetTheme, analyticsData, (i2 & 1024) != 0 ? null : additionalInfoData, textLimiterInternal, paddingInfo, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final AnalyticsData getAnalyticsInfo() {
        return this.analyticsInfo;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final AdditionalInfoData getAdditionalInfo() {
        return this.additionalInfo;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final TextLimiterInternal getDescriptionWithLimiter() {
        return this.descriptionWithLimiter;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final PaddingInfo getPadding() {
        return this.padding;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getHasPadding() {
        return this.hasPadding;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    public final List<TextLimiterInternal> component6() {
        return this.textContainers;
    }

    public final HashMap<String, String> component7() {
        return this.metaInfoMap;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHideSeparator() {
        return this.hideSeparator;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final WidgetTheme getWidgetTheme() {
        return this.widgetTheme;
    }

    @NotNull
    public final TextInfoWidgetData copy(TextInfoV2 title, TextInfoV2 description, String iconUrl, String imageUrl, CTA cta, List<TextLimiterInternal> textContainers, HashMap<String, String> metaInfoMap, boolean hideSeparator, WidgetTheme widgetTheme, AnalyticsData analyticsInfo, AdditionalInfoData additionalInfo, TextLimiterInternal descriptionWithLimiter, PaddingInfo padding, boolean hasPadding) {
        return new TextInfoWidgetData(title, description, iconUrl, imageUrl, cta, textContainers, metaInfoMap, hideSeparator, widgetTheme, analyticsInfo, additionalInfo, descriptionWithLimiter, padding, hasPadding);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextInfoWidgetData)) {
            return false;
        }
        TextInfoWidgetData textInfoWidgetData = (TextInfoWidgetData) other;
        return Intrinsics.e(this.title, textInfoWidgetData.title) && Intrinsics.e(this.description, textInfoWidgetData.description) && Intrinsics.e(this.iconUrl, textInfoWidgetData.iconUrl) && Intrinsics.e(this.imageUrl, textInfoWidgetData.imageUrl) && Intrinsics.e(this.cta, textInfoWidgetData.cta) && Intrinsics.e(this.textContainers, textInfoWidgetData.textContainers) && Intrinsics.e(this.metaInfoMap, textInfoWidgetData.metaInfoMap) && this.hideSeparator == textInfoWidgetData.hideSeparator && Intrinsics.e(this.widgetTheme, textInfoWidgetData.widgetTheme) && Intrinsics.e(this.analyticsInfo, textInfoWidgetData.analyticsInfo) && Intrinsics.e(this.additionalInfo, textInfoWidgetData.additionalInfo) && Intrinsics.e(this.descriptionWithLimiter, textInfoWidgetData.descriptionWithLimiter) && Intrinsics.e(this.padding, textInfoWidgetData.padding) && this.hasPadding == textInfoWidgetData.hasPadding;
    }

    public final AdditionalInfoData getAdditionalInfo() {
        return this.additionalInfo;
    }

    public final AnalyticsData getAnalyticsInfo() {
        return this.analyticsInfo;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final TextInfoV2 getDescription() {
        return this.description;
    }

    public final TextLimiterInternal getDescriptionWithLimiter() {
        return this.descriptionWithLimiter;
    }

    public final boolean getHasPadding() {
        return this.hasPadding;
    }

    public final boolean getHideSeparator() {
        return this.hideSeparator;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final HashMap<String, String> getMetaInfoMap() {
        return this.metaInfoMap;
    }

    public final PaddingInfo getPadding() {
        return this.padding;
    }

    public final List<TextLimiterInternal> getTextContainers() {
        return this.textContainers;
    }

    public final TextInfoV2 getTitle() {
        return this.title;
    }

    public final WidgetTheme getWidgetTheme() {
        return this.widgetTheme;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.title;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        TextInfoV2 textInfoV3 = this.description;
        int iHashCode2 = (iHashCode + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        String str = this.iconUrl;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imageUrl;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode5 = (iHashCode4 + (cta == null ? 0 : cta.hashCode())) * 31;
        List<TextLimiterInternal> list = this.textContainers;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        HashMap<String, String> map = this.metaInfoMap;
        int iC = w.c((iHashCode6 + (map == null ? 0 : map.hashCode())) * 31, 31, this.hideSeparator);
        WidgetTheme widgetTheme = this.widgetTheme;
        int iHashCode7 = (iC + (widgetTheme == null ? 0 : widgetTheme.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsInfo;
        int iHashCode8 = (iHashCode7 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        AdditionalInfoData additionalInfoData = this.additionalInfo;
        int iHashCode9 = (iHashCode8 + (additionalInfoData == null ? 0 : additionalInfoData.hashCode())) * 31;
        TextLimiterInternal textLimiterInternal = this.descriptionWithLimiter;
        int iHashCode10 = (iHashCode9 + (textLimiterInternal == null ? 0 : textLimiterInternal.hashCode())) * 31;
        PaddingInfo paddingInfo = this.padding;
        return Boolean.hashCode(this.hasPadding) + ((iHashCode10 + (paddingInfo != null ? paddingInfo.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        TextInfoV2 textInfoV2 = this.title;
        TextInfoV2 textInfoV3 = this.description;
        String str = this.iconUrl;
        String str2 = this.imageUrl;
        CTA cta = this.cta;
        List<TextLimiterInternal> list = this.textContainers;
        HashMap<String, String> map = this.metaInfoMap;
        boolean z = this.hideSeparator;
        WidgetTheme widgetTheme = this.widgetTheme;
        AnalyticsData analyticsData = this.analyticsInfo;
        AdditionalInfoData additionalInfoData = this.additionalInfo;
        TextLimiterInternal textLimiterInternal = this.descriptionWithLimiter;
        PaddingInfo paddingInfo = this.padding;
        boolean z2 = this.hasPadding;
        StringBuilder sb = new StringBuilder("TextInfoWidgetData(title=");
        sb.append(textInfoV2);
        sb.append(", description=");
        sb.append(textInfoV3);
        sb.append(", iconUrl=");
        a.z(sb, str, ", imageUrl=", str2, ", cta=");
        sb.append(cta);
        sb.append(", textContainers=");
        sb.append(list);
        sb.append(", metaInfoMap=");
        sb.append(map);
        sb.append(", hideSeparator=");
        sb.append(z);
        sb.append(", widgetTheme=");
        sb.append(widgetTheme);
        sb.append(", analyticsInfo=");
        sb.append(analyticsData);
        sb.append(", additionalInfo=");
        sb.append(additionalInfoData);
        sb.append(", descriptionWithLimiter=");
        sb.append(textLimiterInternal);
        sb.append(", padding=");
        sb.append(paddingInfo);
        sb.append(", hasPadding=");
        sb.append(z2);
        sb.append(")");
        return sb.toString();
    }

    public TextInfoWidgetData(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, String str, String str2, CTA cta, List<TextLimiterInternal> list, HashMap<String, String> map, boolean z, WidgetTheme widgetTheme, AnalyticsData analyticsData, AdditionalInfoData additionalInfoData, TextLimiterInternal textLimiterInternal, PaddingInfo paddingInfo, boolean z2) {
        this.title = textInfoV2;
        this.description = textInfoV3;
        this.iconUrl = str;
        this.imageUrl = str2;
        this.cta = cta;
        this.textContainers = list;
        this.metaInfoMap = map;
        this.hideSeparator = z;
        this.widgetTheme = widgetTheme;
        this.analyticsInfo = analyticsData;
        this.additionalInfo = additionalInfoData;
        this.descriptionWithLimiter = textLimiterInternal;
        this.padding = paddingInfo;
        this.hasPadding = z2;
    }
}
