package in.swiggy.android.tejas.im.prebook.transformer;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.im.v1.Item;
import com.swiggy.im.v1.PreBookDetailsCard;
import in.swiggy.android.tejas.commons.gradient.b;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.prebook.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BY\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001aR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001aR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001a¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/im/prebook/transformer/PrebookedListItemTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/PreBookDetailsCard;", "Lin/swiggy/android/tejas/im/prebook/b;", "Lcom/swiggy/im/v1/Item;", "Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;", "productTransformer", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Lin/swiggy/android/tejas/commons/gradient/b;", "gradientTransformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "itemStyleTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "Lcom/swiggy/im/v1/PreBookDetailsCard$Background;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lin/swiggy/android/tejas/im/prebook/a;", "transformBackground", "(Lcom/swiggy/im/v1/PreBookDetailsCard$Background;)Lin/swiggy/android/tejas/im/prebook/a;", "t", "transform", "(Lcom/swiggy/im/v1/PreBookDetailsCard;)Lin/swiggy/android/tejas/im/prebook/b;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PrebookedListItemTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c gradientTransformer;

    @NotNull
    private final c itemStyleTransformer;

    @NotNull
    private final c productTransformer;

    public PrebookedListItemTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        this.productTransformer = cVar;
        this.gradientTransformer = cVar2;
        this.analyticsTransformer = cVar3;
        this.itemStyleTransformer = cVar4;
    }

    private final a transformBackground(PreBookDetailsCard.Background background) {
        if (background != null) {
            if (!background.equals(new PreBookDetailsCard.Background(null, null, null, 7, null))) {
                c cVar = this.gradientTransformer;
                LinearGradient gradient = background.getGradient();
                if (gradient == null) {
                    gradient = new LinearGradient(null, null, null, null, 15, null);
                }
                b bVar = (b) cVar.transform(gradient);
                if (bVar != null && (background.getImage_id().length() != 0 || !bVar.a().isEmpty())) {
                    String image_id = background.getImage_id();
                    return new a(bVar, image_id.length() != 0 ? image_id : null);
                }
            }
        }
        return null;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public in.swiggy.android.tejas.im.prebook.b transform(@NotNull PreBookDetailsCard t) {
        t.getClass();
        if (t.equals(new PreBookDetailsCard(null, null, null, null, null, 31, null))) {
            return null;
        }
        List<Item> items = t.getItems();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) this.productTransformer.transform((Item) it.next());
            if (iMProductWithAnalytics != null) {
                arrayList.add(iMProductWithAnalytics);
            }
        }
        Analytics analytics = t.getAnalytics();
        AnalyticsData analyticsData = analytics != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics) : null;
        ImageInfoLayoutCard.ItemStyle item_style = t.getItem_style();
        return new in.swiggy.android.tejas.im.prebook.b(arrayList, transformBackground(t.getBackground()), item_style != null ? (ItemStyle) this.itemStyleTransformer.transform(item_style) : null, analyticsData);
    }
}
