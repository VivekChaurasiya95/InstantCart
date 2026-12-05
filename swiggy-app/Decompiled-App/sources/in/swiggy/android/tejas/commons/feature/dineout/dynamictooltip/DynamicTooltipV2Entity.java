package in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013Jd\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0013J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u0017R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b-\u0010\u0013R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b.\u0010\u0013¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/DynamicTooltipV2Entity;", "", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "thumbnailImage", "Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/a;", "frequencyCapping", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analytics", "headerImage", "closeIcon", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/a;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "component2", "component3", "()Ljava/lang/String;", "component4", "()Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/a;", "component5", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component6", "component7", "copy", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/a;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/DynamicTooltipV2Entity;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getTitle", "getDescription", "Ljava/lang/String;", "getThumbnailImage", "Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/a;", "getFrequencyCapping", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getAnalytics", "getHeaderImage", "getCloseIcon", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DynamicTooltipV2Entity {
    private final AnalyticsData analytics;
    private final String closeIcon;
    private final TextInfoV2 description;
    private final a frequencyCapping;
    private final String headerImage;
    private final String thumbnailImage;
    private final TextInfoV2 title;

    public DynamicTooltipV2Entity(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, String str, a aVar, AnalyticsData analyticsData, String str2, String str3) {
        this.title = textInfoV2;
        this.description = textInfoV3;
        this.thumbnailImage = str;
        this.frequencyCapping = aVar;
        this.analytics = analyticsData;
        this.headerImage = str2;
        this.closeIcon = str3;
    }

    public static /* synthetic */ DynamicTooltipV2Entity copy$default(DynamicTooltipV2Entity dynamicTooltipV2Entity, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, String str, a aVar, AnalyticsData analyticsData, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = dynamicTooltipV2Entity.title;
        }
        if ((i2 & 2) != 0) {
            textInfoV3 = dynamicTooltipV2Entity.description;
        }
        if ((i2 & 4) != 0) {
            str = dynamicTooltipV2Entity.thumbnailImage;
        }
        if ((i2 & 8) != 0) {
            aVar = dynamicTooltipV2Entity.frequencyCapping;
        }
        if ((i2 & 16) != 0) {
            analyticsData = dynamicTooltipV2Entity.analytics;
        }
        if ((i2 & 32) != 0) {
            str2 = dynamicTooltipV2Entity.headerImage;
        }
        if ((i2 & 64) != 0) {
            str3 = dynamicTooltipV2Entity.closeIcon;
        }
        String str4 = str2;
        String str5 = str3;
        AnalyticsData analyticsData2 = analyticsData;
        String str6 = str;
        return dynamicTooltipV2Entity.copy(textInfoV2, textInfoV3, str6, aVar, analyticsData2, str4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getThumbnailImage() {
        return this.thumbnailImage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final a getFrequencyCapping() {
        return this.frequencyCapping;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHeaderImage() {
        return this.headerImage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCloseIcon() {
        return this.closeIcon;
    }

    @NotNull
    public final DynamicTooltipV2Entity copy(TextInfoV2 title, TextInfoV2 description, String thumbnailImage, a frequencyCapping, AnalyticsData analytics, String headerImage, String closeIcon) {
        return new DynamicTooltipV2Entity(title, description, thumbnailImage, frequencyCapping, analytics, headerImage, closeIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicTooltipV2Entity)) {
            return false;
        }
        DynamicTooltipV2Entity dynamicTooltipV2Entity = (DynamicTooltipV2Entity) other;
        return Intrinsics.e(this.title, dynamicTooltipV2Entity.title) && Intrinsics.e(this.description, dynamicTooltipV2Entity.description) && Intrinsics.e(this.thumbnailImage, dynamicTooltipV2Entity.thumbnailImage) && Intrinsics.e(this.frequencyCapping, dynamicTooltipV2Entity.frequencyCapping) && Intrinsics.e(this.analytics, dynamicTooltipV2Entity.analytics) && Intrinsics.e(this.headerImage, dynamicTooltipV2Entity.headerImage) && Intrinsics.e(this.closeIcon, dynamicTooltipV2Entity.closeIcon);
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final String getCloseIcon() {
        return this.closeIcon;
    }

    public final TextInfoV2 getDescription() {
        return this.description;
    }

    public final a getFrequencyCapping() {
        return this.frequencyCapping;
    }

    public final String getHeaderImage() {
        return this.headerImage;
    }

    public final String getThumbnailImage() {
        return this.thumbnailImage;
    }

    public final TextInfoV2 getTitle() {
        return this.title;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.title;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        TextInfoV2 textInfoV3 = this.description;
        int iHashCode2 = (iHashCode + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        String str = this.thumbnailImage;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        a aVar = this.frequencyCapping;
        int iHashCode4 = (iHashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode5 = (iHashCode4 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str2 = this.headerImage;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.closeIcon;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        TextInfoV2 textInfoV2 = this.title;
        TextInfoV2 textInfoV3 = this.description;
        String str = this.thumbnailImage;
        a aVar = this.frequencyCapping;
        AnalyticsData analyticsData = this.analytics;
        String str2 = this.headerImage;
        String str3 = this.closeIcon;
        StringBuilder sb = new StringBuilder("DynamicTooltipV2Entity(title=");
        sb.append(textInfoV2);
        sb.append(", description=");
        sb.append(textInfoV3);
        sb.append(", thumbnailImage=");
        sb.append(str);
        sb.append(", frequencyCapping=");
        sb.append(aVar);
        sb.append(", analytics=");
        sb.append(analyticsData);
        sb.append(", headerImage=");
        sb.append(str2);
        sb.append(", closeIcon=");
        return l.v(sb, str3, ")");
    }

    public /* synthetic */ DynamicTooltipV2Entity(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, String str, a aVar, AnalyticsData analyticsData, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(textInfoV2, textInfoV3, str, aVar, analyticsData, (i2 & 32) != 0 ? null : str2, (i2 & 64) != 0 ? null : str3);
    }
}
