package in.swiggy.android.tejas.im.itemscard.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
import com.swiggy.gandalf.widgets.v2.MediaConfig;
import com.swiggy.im.v1.ItemCollectionWithBannerCard;
import com.swiggy.im.v1.StackedItemCollectionWithBannerCard;
import com.swiggy.im.v1.TabStyle;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import in.swiggy.android.tejas.im.itemscard.data.a;
import in.swiggy.android.tejas.im.itemscard.data.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BE\b\u0007\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0001\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0001¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/im/itemscard/transformers/StackedItemsClusterCardTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/StackedItemCollectionWithBannerCard;", "Lin/swiggy/android/tejas/im/itemscard/data/ItemsCollectionCardEntity;", "Lcom/swiggy/im/v1/ItemCollectionWithBannerCard;", "itemsClusterCardTransformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicInfoV2;", "dynamicInfoV2Transformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "Lcom/swiggy/im/v1/StackedItemCollectionWithBannerCard$Tab;", "tab", "Lin/swiggy/android/tejas/im/itemscard/data/b;", "transformTab", "(Lcom/swiggy/im/v1/StackedItemCollectionWithBannerCard$Tab;)Lin/swiggy/android/tejas/im/itemscard/data/b;", "", "getBackgroundColor", "(Lcom/swiggy/im/v1/StackedItemCollectionWithBannerCard;)Ljava/lang/String;", "t", "transform", "(Lcom/swiggy/im/v1/StackedItemCollectionWithBannerCard;)Lin/swiggy/android/tejas/im/itemscard/data/ItemsCollectionCardEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedItemsClusterCardTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c dynamicInfoV2Transformer;

    @NotNull
    private final c itemsClusterCardTransformer;

    public StackedItemsClusterCardTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3) {
        j4.u(cVar, cVar2, cVar3);
        this.itemsClusterCardTransformer = cVar;
        this.analyticsTransformer = cVar2;
        this.dynamicInfoV2Transformer = cVar3;
    }

    private final String getBackgroundColor(StackedItemCollectionWithBannerCard stackedItemCollectionWithBannerCard) {
        String strF;
        BackgroundDetails background_details;
        Iterator<T> it = stackedItemCollectionWithBannerCard.getTabs().iterator();
        do {
            String background_color = null;
            if (!it.hasNext()) {
                return null;
            }
            ItemCollectionWithBannerCard content = ((StackedItemCollectionWithBannerCard.Tab) it.next()).getContent();
            if (content != null && (background_details = content.getBackground_details()) != null) {
                background_color = background_details.getBackground_color();
            }
            strF = p.f(background_color);
        } while (strF == null);
        return strF;
    }

    private final b transformTab(StackedItemCollectionWithBannerCard.Tab tab) {
        ItemsCollectionCardEntity itemsCollectionCardEntity;
        ItemCollectionWithBannerCard content = tab.getContent();
        a data = (content == null || (itemsCollectionCardEntity = (ItemsCollectionCardEntity) this.itemsClusterCardTransformer.transform(content)) == null) ? null : itemsCollectionCardEntity.getData();
        TabStyle style = tab.getStyle();
        String name = tab.getName();
        CTA cta = new CTA(tab.getDeep_link(), null, null, null, null, null, null, null, null, null, null, null, 4094, null);
        Analytics analytics = tab.getAnalytics();
        in.swiggy.android.tejas.im.itemscard.data.c cVar = new in.swiggy.android.tejas.im.itemscard.data.c(name, cta, analytics != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics) : null, tab.getSelected(), style != null ? style.getSelected_bg_color() : null, style != null ? style.getUnselected_bg_color() : null, style != null ? style.getSelected_title_color() : null, style != null ? style.getUnselected_title_color() : null, style != null ? style.getSelected_border_color() : null, style != null ? style.getUnselected_border_color() : null, style != null ? style.getSelected_image() : null, style != null ? style.getUnselected_image() : null);
        List listG = data != null ? data.g() : null;
        if (listG == null) {
            listG = EmptyList.f87280a;
        }
        List list = listG;
        CTA ctaE = data != null ? data.e() : null;
        Analytics analytics2 = tab.getAnalytics();
        return new b(cVar, list, ctaE, analytics2 != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics2) : null, tab.getId());
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public ItemsCollectionCardEntity transform(@NotNull StackedItemCollectionWithBannerCard t) {
        t.getClass();
        List<StackedItemCollectionWithBannerCard.Tab> tabs = t.getTabs();
        ArrayList arrayList = new ArrayList(b0.q(tabs, 10));
        Iterator<T> it = tabs.iterator();
        while (it.hasNext()) {
            arrayList.add(transformTab((StackedItemCollectionWithBannerCard.Tab) it.next()));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List<DynamicInfoV2> dynamic_info = t.getDynamic_info();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = dynamic_info.iterator();
        while (it2.hasNext()) {
            in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2 dynamicInfoV2 = (in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2) this.dynamicInfoV2Transformer.transform((DynamicInfoV2) it2.next());
            if (dynamicInfoV2 != null) {
                arrayList2.add(dynamicInfoV2);
            }
        }
        String backgroundColor = getBackgroundColor(t);
        BorderStyle border_style = t.getBorder_style();
        String strF = p.f(border_style != null ? border_style.getColor() : null);
        BorderStyle border_style2 = t.getBorder_style();
        float height = border_style2 != null ? border_style2.getHeight() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        MediaConfig media_config = t.getMedia_config();
        Analytics analytics = t.getAnalytics();
        return new ItemsCollectionCardEntity(new a(null, null, backgroundColor, strF, height, media_config, analytics != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics) : null, arrayList, arrayList2, 3), null, 2, null);
    }
}
