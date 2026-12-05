package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurantEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurant;", "widgetType", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurantType;", "data", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "secondaryCta", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurantType;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurant;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getWidgetType", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurantType;", "getData", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurant;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getSecondaryCta", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DinersoneRestaurantEntity extends ListingCardEntity<DinersoneRestaurant> {

    @NotNull
    private final CTA cta;

    @NotNull
    private final DinersoneRestaurant data;
    private final CTA secondaryCta;

    @NotNull
    private final DinersoneRestaurantType widgetType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DinersoneRestaurantEntity(@NotNull DinersoneRestaurantType dinersoneRestaurantType, @NotNull DinersoneRestaurant dinersoneRestaurant, @NotNull CTA cta, CTA cta2, AnalyticsData analyticsData) {
        super(analyticsData, null, false, null, 14, null);
        dinersoneRestaurantType.getClass();
        dinersoneRestaurant.getClass();
        cta.getClass();
        this.widgetType = dinersoneRestaurantType;
        this.data = dinersoneRestaurant;
        this.cta = cta;
        this.secondaryCta = cta2;
    }

    @NotNull
    public final CTA getCta() {
        return this.cta;
    }

    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @NotNull
    public final DinersoneRestaurantType getWidgetType() {
        return this.widgetType;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public DinersoneRestaurant getData() {
        return this.data;
    }

    public /* synthetic */ DinersoneRestaurantEntity(DinersoneRestaurantType dinersoneRestaurantType, DinersoneRestaurant dinersoneRestaurant, CTA cta, CTA cta2, AnalyticsData analyticsData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(dinersoneRestaurantType, dinersoneRestaurant, cta, cta2, (i2 & 16) != 0 ? null : analyticsData);
    }
}
