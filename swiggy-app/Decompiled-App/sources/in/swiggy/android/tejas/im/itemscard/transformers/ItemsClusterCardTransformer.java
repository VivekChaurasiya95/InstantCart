package in.swiggy.android.tejas.im.itemscard.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
import com.swiggy.im.v1.ItemCollectionWithBannerCard;
import com.swiggy.im.v1.ItemWidget;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.CardListStyle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import in.swiggy.android.tejas.im.itemscard.data.a;
import in.swiggy.android.tejas.im.shoppingList.ItemWidgetEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BY\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/im/itemscard/transformers/ItemsClusterCardTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/ItemCollectionWithBannerCard;", "Lin/swiggy/android/tejas/im/itemscard/data/ItemsCollectionCardEntity;", "Lcom/swiggy/im/v1/ItemWidget;", "Lin/swiggy/android/tejas/im/shoppingList/ItemWidgetEntity;", "itemWidgetTransformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicInfoV2;", "dynamicInfoV2Transformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/im/v1/ItemCollectionWithBannerCard;)Lin/swiggy/android/tejas/im/itemscard/data/ItemsCollectionCardEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemsClusterCardTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c dynamicInfoV2Transformer;

    @NotNull
    private final c itemWidgetTransformer;

    public ItemsClusterCardTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        this.itemWidgetTransformer = cVar;
        this.analyticsTransformer = cVar2;
        this.ctaTransformer = cVar3;
        this.dynamicInfoV2Transformer = cVar4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public ItemsCollectionCardEntity transform(@NotNull ItemCollectionWithBannerCard t) {
        t.getClass();
        List<ItemWidget> item_widgets = t.getItem_widgets();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = item_widgets.iterator();
        while (it.hasNext()) {
            ItemWidgetEntity itemWidgetEntity = (ItemWidgetEntity) this.itemWidgetTransformer.transform((ItemWidget) it.next());
            if (itemWidgetEntity != null) {
                arrayList.add(itemWidgetEntity);
            }
        }
        Analytics analytics = t.getAnalytics();
        CardListStyle cardListStyle = null;
        Object[] objArr = 0;
        AnalyticsData analyticsData = analytics != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics) : null;
        Cta cta = t.getCta();
        CTA cta2 = cta != null ? (CTA) this.ctaTransformer.transform(cta) : null;
        List<DynamicInfoV2> dynamic_info = t.getDynamic_info();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = dynamic_info.iterator();
        while (it2.hasNext()) {
            in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2 dynamicInfoV2 = (in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2) this.dynamicInfoV2Transformer.transform((DynamicInfoV2) it2.next());
            if (dynamicInfoV2 != null) {
                arrayList2.add(dynamicInfoV2);
            }
        }
        BackgroundDetails background_details = t.getBackground_details();
        return new ItemsCollectionCardEntity(new a(arrayList, cta2, background_details != null ? background_details.getBackground_color() : null, null, b.DEFAULT_ASPECT_RATIO, t.getMedia_config(), analyticsData, null, arrayList2, 152), cardListStyle, 2, objArr == true ? 1 : 0);
    }
}
