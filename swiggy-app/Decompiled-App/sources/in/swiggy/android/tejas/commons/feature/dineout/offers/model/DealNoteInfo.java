package in.swiggy.android.tejas.commons.feature.dineout.offers.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DealNoteInfo;", "", "tnc", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;", "defaultCollapsed", "", "widgetTheme", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;ZLin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getTnc", "()Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;", "getDefaultCollapsed", "()Z", "getWidgetTheme", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DealNoteInfo {
    private final AnalyticsData analytics;
    private final boolean defaultCollapsed;
    private final TextInfo tnc;
    private final WidgetTheme widgetTheme;

    public DealNoteInfo(TextInfo textInfo, boolean z, WidgetTheme widgetTheme, AnalyticsData analyticsData) {
        this.tnc = textInfo;
        this.defaultCollapsed = z;
        this.widgetTheme = widgetTheme;
        this.analytics = analyticsData;
    }

    public static /* synthetic */ DealNoteInfo copy$default(DealNoteInfo dealNoteInfo, TextInfo textInfo, boolean z, WidgetTheme widgetTheme, AnalyticsData analyticsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfo = dealNoteInfo.tnc;
        }
        if ((i2 & 2) != 0) {
            z = dealNoteInfo.defaultCollapsed;
        }
        if ((i2 & 4) != 0) {
            widgetTheme = dealNoteInfo.widgetTheme;
        }
        if ((i2 & 8) != 0) {
            analyticsData = dealNoteInfo.analytics;
        }
        return dealNoteInfo.copy(textInfo, z, widgetTheme, analyticsData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfo getTnc() {
        return this.tnc;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getDefaultCollapsed() {
        return this.defaultCollapsed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WidgetTheme getWidgetTheme() {
        return this.widgetTheme;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final DealNoteInfo copy(TextInfo tnc, boolean defaultCollapsed, WidgetTheme widgetTheme, AnalyticsData analytics) {
        return new DealNoteInfo(tnc, defaultCollapsed, widgetTheme, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealNoteInfo)) {
            return false;
        }
        DealNoteInfo dealNoteInfo = (DealNoteInfo) other;
        return Intrinsics.e(this.tnc, dealNoteInfo.tnc) && this.defaultCollapsed == dealNoteInfo.defaultCollapsed && Intrinsics.e(this.widgetTheme, dealNoteInfo.widgetTheme) && Intrinsics.e(this.analytics, dealNoteInfo.analytics);
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final boolean getDefaultCollapsed() {
        return this.defaultCollapsed;
    }

    public final TextInfo getTnc() {
        return this.tnc;
    }

    public final WidgetTheme getWidgetTheme() {
        return this.widgetTheme;
    }

    public int hashCode() {
        TextInfo textInfo = this.tnc;
        int iC = w.c((textInfo == null ? 0 : textInfo.hashCode()) * 31, 31, this.defaultCollapsed);
        WidgetTheme widgetTheme = this.widgetTheme;
        int iHashCode = (iC + (widgetTheme == null ? 0 : widgetTheme.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DealNoteInfo(tnc=" + this.tnc + ", defaultCollapsed=" + this.defaultCollapsed + ", widgetTheme=" + this.widgetTheme + ", analytics=" + this.analytics + ")";
    }
}
