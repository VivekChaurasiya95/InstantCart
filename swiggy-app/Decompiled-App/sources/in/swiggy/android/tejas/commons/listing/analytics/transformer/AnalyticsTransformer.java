package in.swiggy.android.tejas.commons.listing.analytics.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\rH\u0007¢\u0006\u0004\b\u000b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Analytics;)Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "", "value", "nullifyBlankField", "(Ljava/lang/String;)Ljava/lang/String;", "", "map", "(Ljava/util/Map;)Ljava/util/Map;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AnalyticsTransformer implements c {
    public final String nullifyBlankField(@NotNull String value) {
        value.getClass();
        if (StringsKt.T(value)) {
            return null;
        }
        return value;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public AnalyticsData transform(@NotNull Analytics t) {
        t.getClass();
        if (StringsKt.T(t.getScreen_name())) {
            return null;
        }
        return new AnalyticsData(t.getScreen_name(), nullifyBlankField(t.getObject_value()), nullifyBlankField(t.getContext()), nullifyBlankField(t.getImpression_object_name()), nullifyBlankField(t.getClick_object_name()), t.getPosition() > 0 ? Integer.valueOf(t.getPosition()) : null, nullifyBlankField(t.getAttribution_context()), nullifyBlankField(t.getExtra_fields()));
    }

    public final Map<String, String> nullifyBlankField(@NotNull Map<String, String> map) {
        map.getClass();
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }
}
