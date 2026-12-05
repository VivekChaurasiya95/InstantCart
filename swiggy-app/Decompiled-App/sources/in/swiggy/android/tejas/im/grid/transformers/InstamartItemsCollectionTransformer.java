package in.swiggy.android.tejas.im.grid.transformers;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.RefreshConfig;
import com.swiggy.im.v1.Item;
import com.swiggy.im.v1.ItemCollectionCard;
import com.swiggy.im.v1.Macro;
import com.swiggy.im.v1.VariantAttributesInfo;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.instamart_base.product.InstaUpAnchorTag;
import in.swiggy.android.instamart_base.product.transformers.ImItemTransformer;
import in.swiggy.android.tejas.commons.feature.healthhub.b;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.instamart.grid.models.ItemCollectionRefreshConfig;
import in.swiggy.android.tejas.commons.instamart.grid.models.a;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ClusterThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.FestiveItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B½\u0001\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0001\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0001\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0001\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0001\u0012\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0001\u0012\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u0001¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u0004\u0018\u00010\u00032\u0006\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010#R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010$R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010$R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010$R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010$R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010$R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010$R \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010$¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/im/grid/transformers/InstamartItemsCollectionTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/ItemCollectionCard;", "Lin/swiggy/android/tejas/commons/instamart/grid/models/a;", "Lcom/swiggy/im/v1/Item;", "Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;", "imProductTransformer", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "itemStyleTransformer", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "Lin/swiggy/android/instamart_base/items/ItemWidgetType;", "itemWidgetTypeTransformer", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "Lin/swiggy/android/tejas/commons/listing/grid/model/ClusterThemeType;", "clusterThemeTypeTransformer", "Lcom/swiggy/im/v1/ItemCollectionCard$ThemedItemStyle;", "Lin/swiggy/android/tejas/commons/listing/grid/model/FestiveItemStyle;", "festiveItemStyleTransformer", "Lcom/swiggy/im/v1/VariantAttributesInfo;", "Lin/swiggy/android/tejas/commons/feature/c;", "multivariantTransformer", "Lcom/swiggy/im/v1/Macro;", "Lin/swiggy/android/tejas/commons/feature/healthhub/b;", "nutrientTransformer", "Lcom/swiggy/im/v1/ItemCollectionCard$ItemPlaceholder;", "Lin/swiggy/android/tejas/commons/instamart/grid/models/b;", "itemPlaceholderStyleTransformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/im/v1/ItemCollectionCard;)Lin/swiggy/android/tejas/commons/instamart/grid/models/a;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InstamartItemsCollectionTransformer implements c {

    @NotNull
    private final c clusterThemeTypeTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c festiveItemStyleTransformer;

    @NotNull
    private final c imProductTransformer;

    @NotNull
    private final c itemPlaceholderStyleTransformer;

    @NotNull
    private final c itemStyleTransformer;

    @NotNull
    private final c itemWidgetTypeTransformer;

    @NotNull
    private final c multivariantTransformer;

    @NotNull
    private final c nutrientTransformer;

    public InstamartItemsCollectionTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4, @NotNull c cVar5, @NotNull c cVar6, @NotNull c cVar7, @NotNull c cVar8, @NotNull c cVar9) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        cVar5.getClass();
        cVar6.getClass();
        cVar7.getClass();
        cVar8.getClass();
        cVar9.getClass();
        this.imProductTransformer = cVar;
        this.itemStyleTransformer = cVar2;
        this.itemWidgetTypeTransformer = cVar3;
        this.clusterThemeTypeTransformer = cVar4;
        this.festiveItemStyleTransformer = cVar5;
        this.multivariantTransformer = cVar6;
        this.nutrientTransformer = cVar7;
        this.itemPlaceholderStyleTransformer = cVar8;
        this.ctaTransformer = cVar9;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public a transform(@NotNull ItemCollectionCard t) {
        FestiveItemStyle festiveItemStyle;
        t.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = t.getItems().iterator();
        while (it.hasNext()) {
            IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) this.imProductTransformer.transform((Item) it.next());
            if (iMProductWithAnalytics != null) {
                arrayList.add(iMProductWithAnalytics);
            }
        }
        c cVar = this.itemStyleTransformer;
        ImageInfoLayoutCard.ItemStyle item_style = t.getItem_style();
        if (item_style == null) {
            item_style = new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null);
        }
        ItemStyle itemStyle = (ItemStyle) cVar.transform(item_style);
        ItemWidgetType itemWidgetType = (ItemWidgetType) this.itemWidgetTypeTransformer.transform(t.getView_type());
        if (itemWidgetType == null) {
            itemWidgetType = ItemWidgetType.VIEW_TYPE_INVALID;
        }
        ClusterThemeType clusterThemeType = (ClusterThemeType) this.clusterThemeTypeTransformer.transform(t.getTheme_type());
        if (t.getThemed_item_style() != null) {
            c cVar2 = this.festiveItemStyleTransformer;
            ItemCollectionCard.ThemedItemStyle themed_item_style = t.getThemed_item_style();
            themed_item_style.getClass();
            festiveItemStyle = (FestiveItemStyle) cVar2.transform(themed_item_style);
        } else {
            festiveItemStyle = null;
        }
        c cVar3 = this.multivariantTransformer;
        VariantAttributesInfo variant_attributes = t.getVariant_attributes();
        if (variant_attributes == null) {
            variant_attributes = new VariantAttributesInfo(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.c cVar4 = (in.swiggy.android.tejas.commons.feature.c) cVar3.transform(variant_attributes);
        Macro macro = (Macro) CollectionsKt.firstOrNull(t.getMacro());
        b bVar = macro != null ? (b) this.nutrientTransformer.transform(macro) : null;
        InstaUpAnchorTag instaUpAnchorTag = ImItemTransformer.INSTANCE.instaUpAnchorTag(t.getAnchor_tag());
        c cVar5 = this.itemPlaceholderStyleTransformer;
        ItemCollectionCard.ItemPlaceholder item_placeholder = t.getItem_placeholder();
        if (item_placeholder == null) {
            item_placeholder = new ItemCollectionCard.ItemPlaceholder(null, 0L, null, null, null, 31, null);
        }
        in.swiggy.android.tejas.commons.instamart.grid.models.b bVar2 = (in.swiggy.android.tejas.commons.instamart.grid.models.b) cVar5.transform(item_placeholder);
        Cta cta = t.getCta();
        CTA cta2 = cta != null ? (CTA) this.ctaTransformer.transform(cta) : null;
        RefreshConfig refresh_config = t.getRefresh_config();
        ItemCollectionRefreshConfig itemCollectionRefreshConfig = refresh_config != null ? new ItemCollectionRefreshConfig(refresh_config.getLottie_url(), refresh_config.getEndpoint(), refresh_config.getPlaceholder_key()) : null;
        if (itemStyle != null) {
            return new a(itemWidgetType, arrayList, itemStyle, clusterThemeType, festiveItemStyle, cVar4, bVar, instaUpAnchorTag, bVar2, cta2, itemCollectionRefreshConfig);
        }
        return null;
    }
}
