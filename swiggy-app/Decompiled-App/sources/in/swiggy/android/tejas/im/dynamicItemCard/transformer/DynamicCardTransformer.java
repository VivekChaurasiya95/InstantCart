package in.swiggy.android.tejas.im.dynamicItemCard.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import com.swiggy.im.v1.DynamicCard;
import com.swiggy.im.v1.DynamicCardItem;
import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.tejas.commons.instamart.grid.models.a;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.dynamicItemCard.b;
import in.swiggy.android.tejas.im.dynamicItemCard.d;
import in.swiggy.android.tejas.im.dynamicItemCard.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BY\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001aR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001aR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001a¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/im/dynamicItemCard/transformer/DynamicCardTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/DynamicCard;", "Lin/swiggy/android/tejas/im/dynamicItemCard/a;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "itemStyleTransformer", "Lcom/swiggy/im/v1/ItemCollectionCard;", "Lin/swiggy/android/tejas/commons/instamart/grid/models/a;", "itemCollectionTransformer", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridMediaSection;", "mediaInfoTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "Lcom/swiggy/im/v1/DynamicCardItem;", "cardItem", "Lin/swiggy/android/tejas/im/dynamicItemCard/e;", "transformCardItem", "(Lcom/swiggy/im/v1/DynamicCardItem;)Lin/swiggy/android/tejas/im/dynamicItemCard/e;", "t", "transform", "(Lcom/swiggy/im/v1/DynamicCard;)Lin/swiggy/android/tejas/im/dynamicItemCard/a;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DynamicCardTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c itemCollectionTransformer;

    @NotNull
    private final c itemStyleTransformer;

    @NotNull
    private final c mediaInfoTransformer;

    public DynamicCardTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        this.analyticsTransformer = cVar;
        this.itemStyleTransformer = cVar2;
        this.itemCollectionTransformer = cVar3;
        this.mediaInfoTransformer = cVar4;
    }

    private final e transformCardItem(DynamicCardItem cardItem) {
        ItemCollectionCard item_collection_card = cardItem.getItem_collection_card();
        MediaInfoLayoutCard media_info_layout_card = cardItem.getMedia_info_layout_card();
        if (item_collection_card != null && !item_collection_card.equals(new ItemCollectionCard(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null))) {
            a aVar = (a) this.itemCollectionTransformer.transform(item_collection_card);
            if (aVar != null) {
                return new b(aVar);
            }
            return null;
        }
        if (media_info_layout_card == null || media_info_layout_card.equals(new MediaInfoLayoutCard(null, null, null, null, 0, null, 0, null, 255, null))) {
            return in.swiggy.android.tejas.im.dynamicItemCard.c.INSTANCE;
        }
        GridMediaSection gridMediaSection = (GridMediaSection) this.mediaInfoTransformer.transform(media_info_layout_card);
        if (gridMediaSection != null) {
            return new d(gridMediaSection);
        }
        return null;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public in.swiggy.android.tejas.im.dynamicItemCard.a transform(@NotNull DynamicCard t) {
        t.getClass();
        if (Intrinsics.e(t, new DynamicCard(null, null, null, null, 15, null))) {
            return null;
        }
        c cVar = this.itemStyleTransformer;
        ImageInfoLayoutCard.ItemStyle item_style = t.getItem_style();
        if (item_style == null) {
            item_style = new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null);
        }
        ItemStyle itemStyle = (ItemStyle) cVar.transform(item_style);
        c cVar2 = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar2.transform(analytics);
        List<DynamicCardItem> cards = t.getCards();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = cards.iterator();
        while (it.hasNext()) {
            e eVarTransformCardItem = transformCardItem((DynamicCardItem) it.next());
            if (eVarTransformCardItem != null) {
                arrayList.add(eVarTransformCardItem);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new in.swiggy.android.tejas.im.dynamicItemCard.a(itemStyle, analyticsData, arrayList);
    }
}
