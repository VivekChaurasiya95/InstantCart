package in.swiggy.android.tejas.feature.listing.timernudge.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ReminderWidget;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    public static final String EXPIRY_CASH_ENGAGEMENT_DO_TYPE = "ENGAGEMENT_ENTITY_TYPE_DO_OFFER";

    @NotNull
    public static final String EXPIRY_CASH_ENGAGEMENT_TYPE = "ENGAGEMENT_ENTITY_TYPE_IM_EXPIRY_CASHBACK";

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c reminderBannerTransformer;

    public b(c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar2.getClass();
        this.reminderBannerTransformer = cVar;
        this.analyticsTransformer = cVar2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Analytics analytics;
        ReminderWidget reminderWidget = (ReminderWidget) obj;
        reminderWidget.getClass();
        in.swiggy.android.tejas.feature.listing.timernudge.model.a aVar = (in.swiggy.android.tejas.feature.listing.timernudge.model.a) this.reminderBannerTransformer.transform(reminderWidget);
        Object objTransform = null;
        if (aVar == null) {
            return null;
        }
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE = aVar.e();
        if (Intrinsics.e(bVarE != null ? bVarE.getEngagementEntityType() : null, EXPIRY_CASH_ENGAGEMENT_TYPE)) {
            analytics = reminderWidget.getAnalytics();
            if (analytics != null) {
                objTransform = this.analyticsTransformer.transform(analytics);
            }
        } else {
            in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE2 = aVar.e();
            if (Intrinsics.e(bVarE2 != null ? bVarE2.getEngagementEntityType() : null, EXPIRY_CASH_ENGAGEMENT_DO_TYPE)) {
                analytics = reminderWidget.getAnalytics();
                if (analytics != null) {
                    objTransform = this.analyticsTransformer.transform(analytics);
                }
            }
        }
        return new in.swiggy.android.tejas.feature.listing.timernudge.model.b(aVar, reminderWidget.getWidget_id(), (AnalyticsData) objTransform);
    }
}
