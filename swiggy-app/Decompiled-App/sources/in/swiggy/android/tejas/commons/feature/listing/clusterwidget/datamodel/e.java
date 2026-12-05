package in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel;

import in.swiggy.android.tejas.commons.feature.home.grid.model.remoterive.RiveEventAction;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends b {
    private final AnalyticsData analyticsData;
    private final CTA ctaAction;

    @NotNull
    private final List<RiveEventAction> riveEventActions;

    @NotNull
    private final String riveUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, CTA cta, AnalyticsData analyticsData, List list) {
        super(0);
        list.getClass();
        this.riveUrl = str;
        this.ctaAction = cta;
        this.analyticsData = analyticsData;
        this.riveEventActions = list;
    }

    public final AnalyticsData b() {
        return this.analyticsData;
    }

    public final CTA c() {
        return this.ctaAction;
    }

    public final List d() {
        return this.riveEventActions;
    }

    public final String e() {
        return this.riveUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.riveUrl, eVar.riveUrl) && Intrinsics.e(this.ctaAction, eVar.ctaAction) && Intrinsics.e(this.analyticsData, eVar.analyticsData) && Intrinsics.e(this.riveEventActions, eVar.riveEventActions);
    }

    public final int hashCode() {
        int iHashCode = this.riveUrl.hashCode() * 31;
        CTA cta = this.ctaAction;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return this.riveEventActions.hashCode() + ((iHashCode2 + (analyticsData != null ? analyticsData.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Rive(riveUrl=" + this.riveUrl + ", ctaAction=" + this.ctaAction + ", analyticsData=" + this.analyticsData + ", riveEventActions=" + this.riveEventActions + ")";
    }
}
