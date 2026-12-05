package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.scanwidget;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/ScanWidgetEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/ScanWidgetData;", "data", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/ScanWidgetData;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/ScanWidgetData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScanWidgetEntity extends ListingCardEntity<ScanWidgetData> {

    @NotNull
    private final ScanWidgetData data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanWidgetEntity(@NotNull ScanWidgetData scanWidgetData, AnalyticsData analyticsData) {
        super(analyticsData, null, false, null, 14, null);
        scanWidgetData.getClass();
        this.data = scanWidgetData;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public ScanWidgetData getData() {
        return this.data;
    }

    public /* synthetic */ ScanWidgetEntity(ScanWidgetData scanWidgetData, AnalyticsData analyticsData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(scanWidgetData, (i2 & 2) != 0 ? null : analyticsData);
    }
}
