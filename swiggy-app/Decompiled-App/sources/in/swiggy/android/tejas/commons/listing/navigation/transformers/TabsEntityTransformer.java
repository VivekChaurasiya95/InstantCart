package in.swiggy.android.tejas.commons.listing.navigation.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Tab;
import com.swiggy.gandalf.widgets.v2.Tabs;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabsEntity;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B%\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0001¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/navigation/transformers/TabsEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Tabs;", "Lin/swiggy/android/tejas/commons/listing/navigation/model/TabsEntity;", "Lin/swiggy/android/tejas/commons/listing/navigation/transformers/TabEntityTransformer;", "tabEntityTransformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/listing/navigation/transformers/TabEntityTransformer;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Tabs;)Lin/swiggy/android/tejas/commons/listing/navigation/model/TabsEntity;", "Lin/swiggy/android/tejas/commons/listing/navigation/transformers/TabEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TabsEntityTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final TabEntityTransformer tabEntityTransformer;

    public TabsEntityTransformer(@NotNull TabEntityTransformer tabEntityTransformer, @NotNull c cVar) {
        tabEntityTransformer.getClass();
        cVar.getClass();
        this.tabEntityTransformer = tabEntityTransformer;
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public TabsEntity transform(@NotNull Tabs t) {
        t.getClass();
        List<Tab> tabs = t.getTabs();
        ArrayList arrayList = new ArrayList(b0.q(tabs, 10));
        Iterator<T> it = tabs.iterator();
        while (it.hasNext()) {
            arrayList.add(this.tabEntityTransformer.transform((Tab) it.next()).getData());
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        c cVar = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new TabsEntity(arrayList, (AnalyticsData) cVar.transform(analytics), t.getWidget_id());
    }
}
