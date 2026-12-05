package in.swiggy.android.tejas.commons.listing.grid.model;

import in.swiggy.android.tejas.commons.feature.home.model.DynamicData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridBannerItem;", "", "id", "", "imageId", "action", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "entityType", "frequencyCappingEnabled", "", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "altText", "altCTAText", "dynamicInfo", "", "Lin/swiggy/android/tejas/commons/feature/home/model/DynamicData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/lang/String;ZLin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getImageId", "getAction", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getEntityType", "getFrequencyCappingEnabled", "()Z", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getAltText", "getAltCTAText", "getDynamicInfo", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GridBannerItem {

    @NotNull
    private final CTA action;
    private final String altCTAText;
    private final String altText;
    private final AnalyticsData analytics;
    private final List<DynamicData> dynamicInfo;
    private final String entityType;
    private final boolean frequencyCappingEnabled;

    @NotNull
    private final String id;

    @NotNull
    private final String imageId;

    public GridBannerItem(@NotNull String str, @NotNull String str2, @NotNull CTA cta, String str3, boolean z, AnalyticsData analyticsData, String str4, String str5, List<DynamicData> list) {
        str.getClass();
        str2.getClass();
        cta.getClass();
        this.id = str;
        this.imageId = str2;
        this.action = cta;
        this.entityType = str3;
        this.frequencyCappingEnabled = z;
        this.analytics = analyticsData;
        this.altText = str4;
        this.altCTAText = str5;
        this.dynamicInfo = list;
    }

    @NotNull
    public final CTA getAction() {
        return this.action;
    }

    public final String getAltCTAText() {
        return this.altCTAText;
    }

    public final String getAltText() {
        return this.altText;
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final List<DynamicData> getDynamicInfo() {
        return this.dynamicInfo;
    }

    public final String getEntityType() {
        return this.entityType;
    }

    public final boolean getFrequencyCappingEnabled() {
        return this.frequencyCappingEnabled;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImageId() {
        return this.imageId;
    }

    public /* synthetic */ GridBannerItem(String str, String str2, CTA cta, String str3, boolean z, AnalyticsData analyticsData, String str4, String str5, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, cta, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? false : z, analyticsData, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : list);
    }
}
