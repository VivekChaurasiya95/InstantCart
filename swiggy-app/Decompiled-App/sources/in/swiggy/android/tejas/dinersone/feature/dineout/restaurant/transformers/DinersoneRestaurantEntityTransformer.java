package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.dinersone.v1.DinersoneRestaurant;
import com.swiggy.presentation.dinersone.v1.DinersoneRestaurantInfo;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BE\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/DinersoneRestaurantEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurant;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurantEntity;", "Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurantInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurant;", "restaurantTransformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurant;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurantEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DinersoneRestaurantEntityTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c restaurantTransformer;

    public DinersoneRestaurantEntityTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3) {
        j4.u(cVar, cVar2, cVar3);
        this.restaurantTransformer = cVar;
        this.analyticsTransformer = cVar2;
        this.ctaTransformer = cVar3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public DinersoneRestaurantEntity transform(@NotNull DinersoneRestaurant t) {
        t.getClass();
        if (Intrinsics.e(t, new DinersoneRestaurant(null, null, null, null, null, null, null, null, 255, null))) {
            return null;
        }
        c cVar = this.restaurantTransformer;
        DinersoneRestaurantInfo info = t.getInfo();
        if (info == null) {
            info = new DinersoneRestaurantInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, null, null, -1, 4095, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurant dinersoneRestaurant = (in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurant) cVar.transform(info);
        if (dinersoneRestaurant == null) {
            return null;
        }
        c cVar2 = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar2.transform(analytics);
        c cVar3 = this.ctaTransformer;
        Cta cta = t.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar3.transform(cta);
        c cVar4 = this.ctaTransformer;
        Cta secondary_cta = t.getSecondary_cta();
        if (secondary_cta == null) {
            secondary_cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new DinersoneRestaurantEntity(DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2, dinersoneRestaurant, cta2 == null ? new CTA(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null) : cta2, (CTA) cVar4.transform(secondary_cta), analyticsData);
    }
}
