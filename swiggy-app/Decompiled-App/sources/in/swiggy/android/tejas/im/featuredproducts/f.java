package in.swiggy.android.tejas.im.featuredproducts;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DynamicCreativeInfoCard;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import com.swiggy.im.v1.Feature;
import com.swiggy.im.v1.FeatureType;
import com.swiggy.im.v1.FeaturedProductsCard;
import com.swiggy.im.v1.FeaturedProductsCardStyling;
import com.swiggy.im.v1.FeaturedProductsWidgetViewType;
import com.swiggy.im.v1.Header;
import com.swiggy.im.v1.Item;
import com.swiggy.im.v1.ItemCollectionCard;
import com.swiggy.im.v1.MultiCategoryCard;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.im.featuredproducts.data.FeaturedProductsEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private static final e Companion = new e(0);

    @Deprecated
    @NotNull
    public static final String EXTRA_IS_INSTA_UP = "isInstaUp";

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dynamicCreativeConfigTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c imProductTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c linearGradientTransformer;

    public f(in.swiggy.android.tejas.im.product.a aVar, in.swiggy.android.tejas.commons.gradient.d dVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.feature.dynamicwidget.transformer.a aVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.imProductTransformer = aVar;
        this.linearGradientTransformer = dVar;
        this.ctaTransformer = cVar;
        this.analyticsTransformer = cVar2;
        this.dynamicCreativeConfigTransformer = aVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        a aVar;
        MediaInfoLayoutCard media_info_layout_card;
        List<AnyMessage> info;
        DynamicCreativeInfoCard dynamicCreativeInfoCard;
        LinearGradient gradient;
        LinearGradient gradient2;
        String sub_text_color;
        Header header_;
        String text_color;
        Header header_2;
        String sub_text;
        String text;
        String icon;
        FeaturedProductsCard featuredProductsCard = (FeaturedProductsCard) obj;
        featuredProductsCard.getClass();
        DynamicCreativeConfig dynamicCreativeConfig = null;
        if (!featuredProductsCard.equals(new FeaturedProductsCard(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null))) {
            FeaturedProductsWidgetViewType view_type = featuredProductsCard.getView_type();
            if (Intrinsics.e(view_type, FeaturedProductsWidgetViewType.FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INSTA_UP.INSTANCE) || Intrinsics.e(view_type, FeaturedProductsWidgetViewType.FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_DYNAMIC_INSTA_UP.INSTANCE)) {
                List<Item> items = featuredProductsCard.getItems();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = items.iterator();
                while (it.hasNext()) {
                    IMProductWithAnalytics iMProductWithAnalyticsCopy$default = (IMProductWithAnalytics) this.imProductTransformer.transform((Item) it.next());
                    if (iMProductWithAnalyticsCopy$default != null) {
                        AnalyticsData analyticsData = iMProductWithAnalyticsCopy$default.getAnalyticsData();
                        if (analyticsData != null) {
                            Map<String, String> extraData = analyticsData.getExtraData();
                            LinkedHashMap linkedHashMap = extraData != null ? new LinkedHashMap(extraData) : new LinkedHashMap();
                            linkedHashMap.put(EXTRA_IS_INSTA_UP, "true");
                            iMProductWithAnalyticsCopy$default = IMProductWithAnalytics.copy$default(iMProductWithAnalyticsCopy$default, null, analyticsData.copyWithExtraParams(linkedHashMap), null, null, null, false, 61, null);
                        }
                    } else {
                        iMProductWithAnalyticsCopy$default = null;
                    }
                    if (iMProductWithAnalyticsCopy$default != null) {
                        arrayList.add(iMProductWithAnalyticsCopy$default);
                    }
                }
                Header header_3 = featuredProductsCard.getHeader_();
                String str = (header_3 == null || (icon = header_3.getIcon()) == null) ? "" : icon;
                Header header_4 = featuredProductsCard.getHeader_();
                String str2 = (header_4 == null || (text = header_4.getText()) == null) ? "" : text;
                Header header_5 = featuredProductsCard.getHeader_();
                String str3 = (header_5 == null || (sub_text = header_5.getSub_text()) == null) ? "" : sub_text;
                Header header_6 = featuredProductsCard.getHeader_();
                String text_color2 = (header_6 == null || (text_color = header_6.getText_color()) == null || text_color.length() <= 0 || (header_2 = featuredProductsCard.getHeader_()) == null) ? null : header_2.getText_color();
                Header header_7 = featuredProductsCard.getHeader_();
                b bVar = new b(str, str2, str3, text_color2, (header_7 == null || (sub_text_color = header_7.getSub_text_color()) == null || sub_text_color.length() <= 0 || (header_ = featuredProductsCard.getHeader_()) == null) ? null : header_.getSub_text_color());
                FeaturedProductsCardStyling styling = featuredProductsCard.getStyling();
                if (styling != null) {
                    String text_color3 = styling.getText_color();
                    String str4 = text_color3.length() == 0 ? null : text_color3;
                    String sub_text_color2 = styling.getSub_text_color();
                    String str5 = sub_text_color2.length() == 0 ? null : sub_text_color2;
                    String shimmer_color = styling.getShimmer_color();
                    String str6 = shimmer_color.length() == 0 ? null : shimmer_color;
                    String loader_text_color = styling.getLoader_text_color();
                    String str7 = loader_text_color.length() == 0 ? null : loader_text_color;
                    MultiCategoryCard.Background background = styling.getBackground();
                    in.swiggy.android.tejas.commons.gradient.b bVar2 = (background == null || (gradient2 = background.getGradient()) == null) ? null : (in.swiggy.android.tejas.commons.gradient.b) this.linearGradientTransformer.transform(gradient2);
                    MultiCategoryCard.Background text_background = styling.getText_background();
                    in.swiggy.android.tejas.commons.gradient.b bVar3 = (text_background == null || (gradient = text_background.getGradient()) == null) ? null : (in.swiggy.android.tejas.commons.gradient.b) this.linearGradientTransformer.transform(gradient);
                    ItemCollectionCard.ViewType item_view_type = styling.getItem_view_type();
                    aVar = new a(str4, str5, str6, str7, bVar2, bVar3, item_view_type != null ? item_view_type.toString() : null);
                } else {
                    aVar = new a(null, null, null, null, null, null, null);
                }
                List<Feature> features = featuredProductsCard.getFeatures();
                ArrayList arrayList2 = new ArrayList(b0.q(features, 10));
                for (Feature feature : features) {
                    String title = feature.getTitle();
                    String icon2 = feature.getIcon();
                    List<String> labels = feature.getLabels();
                    String title_color = feature.getTitle_color().length() > 0 ? feature.getTitle_color() : null;
                    String label_text_color = feature.getLabel_text_color().length() > 0 ? feature.getLabel_text_color() : null;
                    FeatureType type = feature.getType();
                    arrayList2.add(new c(title, icon2, labels, title_color, label_text_color, Intrinsics.e(type, FeatureType.FEATURE_TYPE_INSTA_UP_PRODUCT.INSTANCE) ? FeaturedProductsHighlightType.INSTA_UP_PRODUCT_ATTRIBUTE : Intrinsics.e(type, FeatureType.FEATURE_TYPE_REGULAR_PRODUCT.INSTANCE) ? FeaturedProductsHighlightType.REGULAR_PRODUCT_ATTRIBUTE : FeaturedProductsHighlightType.INVALID));
                }
                Cta cta = featuredProductsCard.getCta();
                CTA cta2 = cta != null ? (CTA) this.ctaTransformer.transform(cta) : null;
                String text2 = featuredProductsCard.getText();
                String sub_text2 = featuredProductsCard.getSub_text();
                String loader_text = featuredProductsCard.getLoader_text().length() > 0 ? featuredProductsCard.getLoader_text() : null;
                in.swiggy.android.tejas.commons.transformers.c cVar = this.analyticsTransformer;
                Analytics analytics = featuredProductsCard.getAnalytics();
                if (analytics == null) {
                    analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                }
                in.swiggy.android.tejas.im.featuredproducts.data.a aVar2 = new in.swiggy.android.tejas.im.featuredproducts.data.a(arrayList, bVar, text2, sub_text2, aVar, arrayList2, cta2, loader_text, (AnalyticsData) cVar.transform(analytics));
                String widget_id = featuredProductsCard.getWidget_id();
                if (Intrinsics.e(view_type, FeaturedProductsWidgetViewType.FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_DYNAMIC_INSTA_UP.INSTANCE) && (media_info_layout_card = featuredProductsCard.getMedia_info_layout_card()) != null && (info = media_info_layout_card.getInfo()) != null) {
                    Iterator<T> it2 = info.iterator();
                    do {
                        if (!it2.hasNext()) {
                            dynamicCreativeInfoCard = null;
                            break;
                        }
                        dynamicCreativeInfoCard = (DynamicCreativeInfoCard) ((AnyMessage) it2.next()).unpackOrNull(DynamicCreativeInfoCard.ADAPTER);
                    } while (dynamicCreativeInfoCard == null);
                    if (dynamicCreativeInfoCard != null) {
                        dynamicCreativeConfig = (DynamicCreativeConfig) this.dynamicCreativeConfigTransformer.transform(dynamicCreativeInfoCard);
                    }
                }
                return new FeaturedProductsEntity(widget_id, aVar2, dynamicCreativeConfig);
            }
        }
        return null;
    }
}
