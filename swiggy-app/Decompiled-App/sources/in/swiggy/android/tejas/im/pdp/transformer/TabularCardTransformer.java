package in.swiggy.android.tejas.im.pdp.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.im.v1.Content;
import com.swiggy.im.v1.LineItem;
import com.swiggy.im.v1.TabularCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.pdp.data.TabularCardEntity;
import in.swiggy.android.tejas.im.pdp.data.d;
import in.swiggy.android.tejas.im.pdp.data.e;
import in.swiggy.android.tejas.im.pdp.data.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/im/pdp/transformer/TabularCardTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/TabularCard;", "Lin/swiggy/android/tejas/im/pdp/data/TabularCardEntity;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/im/v1/TabularCard;)Lin/swiggy/android/tejas/im/pdp/data/TabularCardEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TabularCardTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    public TabularCardTransformer(@NotNull c cVar) {
        cVar.getClass();
        this.analyticsTransformer = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public TabularCardEntity transform(@NotNull TabularCard t) {
        t.getClass();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (t.equals(new TabularCard(null, null, false, null, null, 31, null)) || t.getContent().isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        for (Map.Entry<String, Content> entry : t.getContent().entrySet()) {
            String key = entry.getKey();
            List<LineItem> line_items = entry.getValue().getLine_items();
            ArrayList arrayList = new ArrayList(b0.q(line_items, 10));
            for (LineItem lineItem : line_items) {
                arrayList.add(new d(lineItem.getTitle(), lineItem.getDescription()));
            }
            map.put(key, new f(arrayList));
        }
        c cVar = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
        return new TabularCardEntity(objArr2 == true ? 1 : 0, new e(t.getTitle(), Boolean.valueOf(t.getExpand()), analyticsData, map), 1, objArr == true ? 1 : 0);
    }
}
