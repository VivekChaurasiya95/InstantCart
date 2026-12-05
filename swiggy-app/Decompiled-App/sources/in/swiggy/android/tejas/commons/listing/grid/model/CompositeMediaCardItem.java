package in.swiggy.android.tejas.commons.listing.grid.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jc\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/CompositeMediaCardItem;", "", "id", "", "campaignName", "mediasType", "Lin/swiggy/android/tejas/commons/listing/grid/model/CompositeCreativeType;", "action", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "defaultState", "Lin/swiggy/android/tejas/commons/listing/grid/model/CompositeMediaState;", "toggledState", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "metaInfo", "Lin/swiggy/android/tejas/commons/listing/grid/model/CompositeMetaInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/CompositeCreativeType;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/grid/model/CompositeMediaState;Lin/swiggy/android/tejas/commons/listing/grid/model/CompositeMediaState;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/listing/grid/model/CompositeMetaInfo;)V", "getId", "()Ljava/lang/String;", "getCampaignName", "getMediasType", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CompositeCreativeType;", "getAction", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getDefaultState", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CompositeMediaState;", "getToggledState", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getMetaInfo", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CompositeMetaInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CompositeMediaCardItem {
    private final CTA action;
    private final AnalyticsData analytics;

    @NotNull
    private final String campaignName;
    private final CompositeMediaState defaultState;

    @NotNull
    private final String id;

    @NotNull
    private final CompositeCreativeType mediasType;
    private final CompositeMetaInfo metaInfo;
    private final CompositeMediaState toggledState;

    public /* synthetic */ CompositeMediaCardItem(String str, String str2, CompositeCreativeType compositeCreativeType, CTA cta, CompositeMediaState compositeMediaState, CompositeMediaState compositeMediaState2, AnalyticsData analyticsData, CompositeMetaInfo compositeMetaInfo, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, compositeCreativeType, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? null : compositeMediaState, (i2 & 32) != 0 ? null : compositeMediaState2, (i2 & 64) != 0 ? null : analyticsData, (i2 & 128) != 0 ? null : compositeMetaInfo);
    }

    public static /* synthetic */ CompositeMediaCardItem copy$default(CompositeMediaCardItem compositeMediaCardItem, String str, String str2, CompositeCreativeType compositeCreativeType, CTA cta, CompositeMediaState compositeMediaState, CompositeMediaState compositeMediaState2, AnalyticsData analyticsData, CompositeMetaInfo compositeMetaInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = compositeMediaCardItem.id;
        }
        if ((i2 & 2) != 0) {
            str2 = compositeMediaCardItem.campaignName;
        }
        if ((i2 & 4) != 0) {
            compositeCreativeType = compositeMediaCardItem.mediasType;
        }
        if ((i2 & 8) != 0) {
            cta = compositeMediaCardItem.action;
        }
        if ((i2 & 16) != 0) {
            compositeMediaState = compositeMediaCardItem.defaultState;
        }
        if ((i2 & 32) != 0) {
            compositeMediaState2 = compositeMediaCardItem.toggledState;
        }
        if ((i2 & 64) != 0) {
            analyticsData = compositeMediaCardItem.analytics;
        }
        if ((i2 & 128) != 0) {
            compositeMetaInfo = compositeMediaCardItem.metaInfo;
        }
        AnalyticsData analyticsData2 = analyticsData;
        CompositeMetaInfo compositeMetaInfo2 = compositeMetaInfo;
        CompositeMediaState compositeMediaState3 = compositeMediaState;
        CompositeMediaState compositeMediaState4 = compositeMediaState2;
        return compositeMediaCardItem.copy(str, str2, compositeCreativeType, cta, compositeMediaState3, compositeMediaState4, analyticsData2, compositeMetaInfo2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCampaignName() {
        return this.campaignName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CompositeCreativeType getMediasType() {
        return this.mediasType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CTA getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CompositeMediaState getDefaultState() {
        return this.defaultState;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CompositeMediaState getToggledState() {
        return this.toggledState;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CompositeMetaInfo getMetaInfo() {
        return this.metaInfo;
    }

    @NotNull
    public final CompositeMediaCardItem copy(@NotNull String id, @NotNull String campaignName, @NotNull CompositeCreativeType mediasType, CTA action, CompositeMediaState defaultState, CompositeMediaState toggledState, AnalyticsData analytics, CompositeMetaInfo metaInfo) {
        id.getClass();
        campaignName.getClass();
        mediasType.getClass();
        return new CompositeMediaCardItem(id, campaignName, mediasType, action, defaultState, toggledState, analytics, metaInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompositeMediaCardItem)) {
            return false;
        }
        CompositeMediaCardItem compositeMediaCardItem = (CompositeMediaCardItem) other;
        return Intrinsics.e(this.id, compositeMediaCardItem.id) && Intrinsics.e(this.campaignName, compositeMediaCardItem.campaignName) && this.mediasType == compositeMediaCardItem.mediasType && Intrinsics.e(this.action, compositeMediaCardItem.action) && Intrinsics.e(this.defaultState, compositeMediaCardItem.defaultState) && Intrinsics.e(this.toggledState, compositeMediaCardItem.toggledState) && Intrinsics.e(this.analytics, compositeMediaCardItem.analytics) && Intrinsics.e(this.metaInfo, compositeMediaCardItem.metaInfo);
    }

    public final CTA getAction() {
        return this.action;
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getCampaignName() {
        return this.campaignName;
    }

    public final CompositeMediaState getDefaultState() {
        return this.defaultState;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final CompositeCreativeType getMediasType() {
        return this.mediasType;
    }

    public final CompositeMetaInfo getMetaInfo() {
        return this.metaInfo;
    }

    public final CompositeMediaState getToggledState() {
        return this.toggledState;
    }

    public int hashCode() {
        int iHashCode = (this.mediasType.hashCode() + w.b(this.id.hashCode() * 31, 31, this.campaignName)) * 31;
        CTA cta = this.action;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        CompositeMediaState compositeMediaState = this.defaultState;
        int iHashCode3 = (iHashCode2 + (compositeMediaState == null ? 0 : compositeMediaState.hashCode())) * 31;
        CompositeMediaState compositeMediaState2 = this.toggledState;
        int iHashCode4 = (iHashCode3 + (compositeMediaState2 == null ? 0 : compositeMediaState2.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode5 = (iHashCode4 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        CompositeMetaInfo compositeMetaInfo = this.metaInfo;
        return iHashCode5 + (compositeMetaInfo != null ? compositeMetaInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.campaignName;
        CompositeCreativeType compositeCreativeType = this.mediasType;
        CTA cta = this.action;
        CompositeMediaState compositeMediaState = this.defaultState;
        CompositeMediaState compositeMediaState2 = this.toggledState;
        AnalyticsData analyticsData = this.analytics;
        CompositeMetaInfo compositeMetaInfo = this.metaInfo;
        StringBuilder sbW = w.w("CompositeMediaCardItem(id=", str, ", campaignName=", str2, ", mediasType=");
        sbW.append(compositeCreativeType);
        sbW.append(", action=");
        sbW.append(cta);
        sbW.append(", defaultState=");
        sbW.append(compositeMediaState);
        sbW.append(", toggledState=");
        sbW.append(compositeMediaState2);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(", metaInfo=");
        sbW.append(compositeMetaInfo);
        sbW.append(")");
        return sbW.toString();
    }

    public CompositeMediaCardItem(@NotNull String str, @NotNull String str2, @NotNull CompositeCreativeType compositeCreativeType, CTA cta, CompositeMediaState compositeMediaState, CompositeMediaState compositeMediaState2, AnalyticsData analyticsData, CompositeMetaInfo compositeMetaInfo) {
        str.getClass();
        str2.getClass();
        compositeCreativeType.getClass();
        this.id = str;
        this.campaignName = str2;
        this.mediasType = compositeCreativeType;
        this.action = cta;
        this.defaultState = compositeMediaState;
        this.toggledState = compositeMediaState2;
        this.analytics = analyticsData;
        this.metaInfo = compositeMetaInfo;
    }
}
