package in.swiggy.android.tejas.commons.feature.home.grid.model.remoterive;

import com.payu.threeDS2.constants.PayU3DS2Constants;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/grid/model/remoterive/RiveEventAction;", "", PayU3DS2Constants.KEY, "", "action", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getKey", "()Ljava/lang/String;", "getAction", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RiveEventAction {
    private final CTA action;
    private final AnalyticsData analytics;

    @NotNull
    private final String key;

    public /* synthetic */ RiveEventAction(String str, CTA cta, AnalyticsData analyticsData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : cta, (i2 & 4) != 0 ? null : analyticsData);
    }

    public static /* synthetic */ RiveEventAction copy$default(RiveEventAction riveEventAction, String str, CTA cta, AnalyticsData analyticsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = riveEventAction.key;
        }
        if ((i2 & 2) != 0) {
            cta = riveEventAction.action;
        }
        if ((i2 & 4) != 0) {
            analyticsData = riveEventAction.analytics;
        }
        return riveEventAction.copy(str, cta, analyticsData);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CTA getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final RiveEventAction copy(@NotNull String key, CTA action, AnalyticsData analytics) {
        key.getClass();
        return new RiveEventAction(key, action, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RiveEventAction)) {
            return false;
        }
        RiveEventAction riveEventAction = (RiveEventAction) other;
        return Intrinsics.e(this.key, riveEventAction.key) && Intrinsics.e(this.action, riveEventAction.action) && Intrinsics.e(this.analytics, riveEventAction.analytics);
    }

    public final CTA getAction() {
        return this.action;
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public int hashCode() {
        int iHashCode = this.key.hashCode() * 31;
        CTA cta = this.action;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode2 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.key;
        CTA cta = this.action;
        AnalyticsData analyticsData = this.analytics;
        StringBuilder sb = new StringBuilder("RiveEventAction(key=");
        sb.append(str);
        sb.append(", action=");
        sb.append(cta);
        sb.append(", analytics=");
        return x0.m(sb, analyticsData, ")");
    }

    public RiveEventAction(@NotNull String str, CTA cta, AnalyticsData analyticsData) {
        str.getClass();
        this.key = str;
        this.action = cta;
        this.analytics = analyticsData;
    }
}
