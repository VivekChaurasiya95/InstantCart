package in.swiggy.android.tejas.commons.listing.navigation.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/navigation/model/TabEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;", "data", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "widgetId", "", "<init>", "(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;)V", "getData", "()Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;", "getWidgetId", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TabEntity extends ListingCardEntity<Tab> {

    @NotNull
    private final Tab data;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabEntity(@NotNull Tab tab, AnalyticsData analyticsData, @NotNull String str) {
        super(analyticsData, null, false, null, 14, null);
        tab.getClass();
        str.getClass();
        this.data = tab;
        this.widgetId = str;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public Tab getData() {
        return this.data;
    }

    public /* synthetic */ TabEntity(Tab tab, AnalyticsData analyticsData, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(tab, analyticsData, (i2 & 4) != 0 ? "null" : str);
    }
}
