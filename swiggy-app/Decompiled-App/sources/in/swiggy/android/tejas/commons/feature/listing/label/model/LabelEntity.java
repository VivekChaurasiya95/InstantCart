package in.swiggy.android.tejas.commons.feature.listing.label.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B%\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/label/model/SearchLabel;", "Ljava/io/Serializable;", "data", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "widgetId", "", "<init>", "(Lin/swiggy/android/tejas/commons/feature/listing/label/model/SearchLabel;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/listing/label/model/SearchLabel;", "getWidgetId", "()Ljava/lang/String;", "setWidgetId", "(Ljava/lang/String;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class LabelEntity extends ListingCardEntity<SearchLabel> implements Serializable {

    @NotNull
    private final SearchLabel data;

    @NotNull
    private String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LabelEntity(@NotNull SearchLabel searchLabel, AnalyticsData analyticsData, @NotNull String str) {
        super(analyticsData, null, false, null, 14, null);
        searchLabel.getClass();
        str.getClass();
        this.data = searchLabel;
        this.widgetId = str;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public final void setWidgetId(@NotNull String str) {
        str.getClass();
        this.widgetId = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public SearchLabel getData() {
        return this.data;
    }

    public /* synthetic */ LabelEntity(SearchLabel searchLabel, AnalyticsData analyticsData, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(searchLabel, (i2 & 2) != 0 ? null : analyticsData, (i2 & 4) != 0 ? "null" : str);
    }
}
