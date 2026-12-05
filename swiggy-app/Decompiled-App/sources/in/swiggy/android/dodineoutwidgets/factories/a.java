package in.swiggy.android.dodineoutwidgets.factories;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BalanceSummaryWidgetEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import in.swiggy.android.tejas.commons.widgets.model.NudgeListingCardEntity;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.dls.common_component_kit.model.NudgeVariant;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.listingkit.widgets.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46553a;
    public dagger.b b;

    public /* synthetic */ a(int i2) {
        this.f46553a = i2;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final in.swiggy.android.listingkit.widgets.d a(int i2, String str, ListingCardEntity listingCardEntity, HashMap map, Function0 function0, HashMap map2, BusinessLine businessLine) {
        String screenName;
        int i3 = this.f46553a;
        str.getClass();
        switch (i3) {
            case 0:
                if (!(listingCardEntity instanceof BalanceSummaryWidgetEntity)) {
                    return null;
                }
                BalanceSummaryWidgetEntity balanceSummaryWidgetEntity = (BalanceSummaryWidgetEntity) listingCardEntity;
                AnalyticsData analyticsData = balanceSummaryWidgetEntity.getAnalyticsData();
                if (businessLine == null) {
                    businessLine = BusinessLine.Dineout;
                }
                in.swiggy.android.dodineoutwidgets.viewmodels.a aVar = new in.swiggy.android.dodineoutwidgets.viewmodels.a(balanceSummaryWidgetEntity, analyticsData, businessLine);
                dagger.b bVar = this.b;
                if (bVar != null) {
                    bVar.injectMembers(aVar);
                    return aVar;
                }
                Intrinsics.l("balanceSummaryWidgetViewModelMembersInjector");
                throw null;
            default:
                if (!(listingCardEntity instanceof NudgeListingCardEntity)) {
                    return null;
                }
                WidgetVariant widgetVariant = map2 != null ? (WidgetVariant) map2.get(q.a(NudgeListingCardEntity.class)) : null;
                NudgeVariant nudgeVariant = (widgetVariant == null ? -1 : in.swiggy.android.feature.listing.factories.d.f49505a[widgetVariant.ordinal()]) == 1 ? NudgeVariant.NUDGE_CALLOUT_VARIANT_V2 : NudgeVariant.NUDGE_CALLOUT_VARIANT_V1;
                NudgeListingCardEntity nudgeListingCardEntity = (NudgeListingCardEntity) listingCardEntity;
                NudgeData data = nudgeListingCardEntity.getData();
                AnalyticsData analyticsData2 = nudgeListingCardEntity.getAnalyticsData();
                if (analyticsData2 != null && (screenName = analyticsData2.getScreenName()) != null) {
                    str = screenName;
                }
                if (businessLine == null) {
                    businessLine = BusinessLine.Dineout;
                }
                in.swiggy.android.dodineoutwidgets.viewmodels.f fVar = new in.swiggy.android.dodineoutwidgets.viewmodels.f(data, str, businessLine, nudgeVariant);
                dagger.b bVar2 = this.b;
                if (bVar2 != null) {
                    bVar2.injectMembers(fVar);
                    return fVar;
                }
                Intrinsics.l("nudgeCallOutViewModelMembersInjector");
                throw null;
        }
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final int b() {
        switch (this.f46553a) {
            case 0:
                return in.swiggy.android.dodineoutwidgets.e.dineout_balance_summary_widget;
            default:
                return in.swiggy.android.dodineoutwidgets.e.nudge_call_out_widget;
        }
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final Class c() {
        switch (this.f46553a) {
            case 0:
                return in.swiggy.android.dodineoutwidgets.viewmodels.a.class;
            default:
                return in.swiggy.android.dodineoutwidgets.viewmodels.f.class;
        }
    }
}
