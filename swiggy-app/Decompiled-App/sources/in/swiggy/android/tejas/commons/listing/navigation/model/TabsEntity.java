package in.swiggy.android.tejas.commons.listing.navigation.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001B-\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/navigation/model/TabsEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "", "Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;", "data", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "widgetId", "", "<init>", "(Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;)V", "getData", "()Ljava/util/List;", "getWidgetId", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TabsEntity extends ListingCardEntity<List<? extends Tab>> {
    private final List<Tab> data;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabsEntity(List<Tab> list, AnalyticsData analyticsData, @NotNull String str) {
        super(analyticsData, null, false, null, 14, null);
        str.getClass();
        this.data = list;
        this.widgetId = str;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public List<? extends Tab> getData() {
        return this.data;
    }

    public /* synthetic */ TabsEntity(List list, AnalyticsData analyticsData, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? null : analyticsData, (i2 & 4) != 0 ? "null" : str);
    }
}
