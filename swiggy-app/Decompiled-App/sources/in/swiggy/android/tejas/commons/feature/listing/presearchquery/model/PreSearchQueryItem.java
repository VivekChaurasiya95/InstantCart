package in.swiggy.android.tejas.commons.feature.listing.presearchquery.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jh\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\rHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006,"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/presearchquery/model/PreSearchQueryItem;", "", "query", "", "type", "isPromoted", "", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "iconId", "maxCharLimit", "", "imageId", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getQuery", "()Ljava/lang/String;", "getType", "()Z", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getIconId", "getMaxCharLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getImageId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/feature/listing/presearchquery/model/PreSearchQueryItem;", "equals", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PreSearchQueryItem {
    private final AnalyticsData analytics;
    private final CTA cta;
    private final String iconId;
    private final String imageId;
    private final boolean isPromoted;
    private final Integer maxCharLimit;

    @NotNull
    private final String query;

    @NotNull
    private final String type;

    public PreSearchQueryItem(@NotNull String str, @NotNull String str2, boolean z, CTA cta, AnalyticsData analyticsData, String str3, Integer num, String str4) {
        str.getClass();
        str2.getClass();
        this.query = str;
        this.type = str2;
        this.isPromoted = z;
        this.cta = cta;
        this.analytics = analyticsData;
        this.iconId = str3;
        this.maxCharLimit = num;
        this.imageId = str4;
    }

    public static /* synthetic */ PreSearchQueryItem copy$default(PreSearchQueryItem preSearchQueryItem, String str, String str2, boolean z, CTA cta, AnalyticsData analyticsData, String str3, Integer num, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = preSearchQueryItem.query;
        }
        if ((i2 & 2) != 0) {
            str2 = preSearchQueryItem.type;
        }
        if ((i2 & 4) != 0) {
            z = preSearchQueryItem.isPromoted;
        }
        if ((i2 & 8) != 0) {
            cta = preSearchQueryItem.cta;
        }
        if ((i2 & 16) != 0) {
            analyticsData = preSearchQueryItem.analytics;
        }
        if ((i2 & 32) != 0) {
            str3 = preSearchQueryItem.iconId;
        }
        if ((i2 & 64) != 0) {
            num = preSearchQueryItem.maxCharLimit;
        }
        if ((i2 & 128) != 0) {
            str4 = preSearchQueryItem.imageId;
        }
        Integer num2 = num;
        String str5 = str4;
        AnalyticsData analyticsData2 = analyticsData;
        String str6 = str3;
        return preSearchQueryItem.copy(str, str2, z, cta, analyticsData2, str6, num2, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsPromoted() {
        return this.isPromoted;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIconId() {
        return this.iconId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getMaxCharLimit() {
        return this.maxCharLimit;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    @NotNull
    public final PreSearchQueryItem copy(@NotNull String query, @NotNull String type, boolean isPromoted, CTA cta, AnalyticsData analytics, String iconId, Integer maxCharLimit, String imageId) {
        query.getClass();
        type.getClass();
        return new PreSearchQueryItem(query, type, isPromoted, cta, analytics, iconId, maxCharLimit, imageId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreSearchQueryItem)) {
            return false;
        }
        PreSearchQueryItem preSearchQueryItem = (PreSearchQueryItem) other;
        return Intrinsics.e(this.query, preSearchQueryItem.query) && Intrinsics.e(this.type, preSearchQueryItem.type) && this.isPromoted == preSearchQueryItem.isPromoted && Intrinsics.e(this.cta, preSearchQueryItem.cta) && Intrinsics.e(this.analytics, preSearchQueryItem.analytics) && Intrinsics.e(this.iconId, preSearchQueryItem.iconId) && Intrinsics.e(this.maxCharLimit, preSearchQueryItem.maxCharLimit) && Intrinsics.e(this.imageId, preSearchQueryItem.imageId);
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final String getIconId() {
        return this.iconId;
    }

    public final String getImageId() {
        return this.imageId;
    }

    public final Integer getMaxCharLimit() {
        return this.maxCharLimit;
    }

    @NotNull
    public final String getQuery() {
        return this.query;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iC = w.c(w.b(this.query.hashCode() * 31, 31, this.type), 31, this.isPromoted);
        CTA cta = this.cta;
        int iHashCode = (iC + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str = this.iconId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.maxCharLimit;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.imageId;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isPromoted() {
        return this.isPromoted;
    }

    @NotNull
    public String toString() {
        String str = this.query;
        String str2 = this.type;
        boolean z = this.isPromoted;
        CTA cta = this.cta;
        AnalyticsData analyticsData = this.analytics;
        String str3 = this.iconId;
        Integer num = this.maxCharLimit;
        String str4 = this.imageId;
        StringBuilder sbW = w.w("PreSearchQueryItem(query=", str, ", type=", str2, ", isPromoted=");
        sbW.append(z);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(", iconId=");
        sbW.append(str3);
        sbW.append(", maxCharLimit=");
        sbW.append(num);
        sbW.append(", imageId=");
        sbW.append(str4);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ PreSearchQueryItem(String str, String str2, boolean z, CTA cta, AnalyticsData analyticsData, String str3, Integer num, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, cta, (i2 & 16) != 0 ? null : analyticsData, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : num, (i2 & 128) != 0 ? null : str4);
    }
}
