package in.swiggy.android.tejas.im.inlinebanner.trasnformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.im.v1.InlineBanner;
import com.swiggy.im.v1.Item;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.grid.transformers.InstamartItemsViewTypeTransformer;
import in.swiggy.android.tejas.im.inlinebanner.data.InlineBannerEntity;
import in.swiggy.android.tejas.im.inlinebanner.data.InlineBannerWidgetType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c headerTransformer;

    @NotNull
    private final c itemStyleTransformer;

    @NotNull
    private final c itemTransformer;

    @NotNull
    private final c itemWidgetTypeTransformer;

    @NotNull
    private final c layoutTransformer;

    public a(c cVar, in.swiggy.android.tejas.im.product.a aVar, InstamartItemsViewTypeTransformer instamartItemsViewTypeTransformer, c cVar2, c cVar3, in.swiggy.android.tejas.feature.home.transformers.multicreative.a aVar2) {
        j4.u(cVar, cVar2, cVar3);
        this.analyticsTransformer = cVar;
        this.itemTransformer = aVar;
        this.itemWidgetTypeTransformer = instamartItemsViewTypeTransformer;
        this.layoutTransformer = cVar2;
        this.headerTransformer = cVar3;
        this.itemStyleTransformer = aVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ArrayList arrayList;
        Header header_;
        InlineBanner inlineBanner = (InlineBanner) obj;
        inlineBanner.getClass();
        if (!inlineBanner.equals(new InlineBanner(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null))) {
            InlineBannerWidgetType inlineBannerWidgetType = Intrinsics.e(inlineBanner.getWidget_type(), InlineBanner.WidgetType.WIDGET_TYPE_HEADER_STRIP.INSTANCE) ? InlineBannerWidgetType.HEADER_STRIP : InlineBannerWidgetType.SPONSORED;
            boolean z = inlineBannerWidgetType == InlineBannerWidgetType.HEADER_STRIP;
            List<Item> items = inlineBanner.getItems();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) this.itemTransformer.transform((Item) it.next());
                if (iMProductWithAnalytics != null) {
                    arrayList2.add(iMProductWithAnalytics);
                }
            }
            if (!z || !arrayList2.isEmpty()) {
                String title = inlineBanner.getTitle();
                String logo_id = inlineBanner.getLogo_id();
                String creative_asset_id = inlineBanner.getCreative_asset_id();
                String ad_tag = inlineBanner.getAd_tag();
                c cVar = this.analyticsTransformer;
                Analytics analytics = inlineBanner.getAnalytics();
                if (analytics == null) {
                    analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                }
                AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
                String collection_id = inlineBanner.getCollection_id();
                ItemWidgetType itemWidgetType = (ItemWidgetType) this.itemWidgetTypeTransformer.transform(inlineBanner.getView_type());
                if (itemWidgetType == null) {
                    itemWidgetType = ItemWidgetType.VIEW_TYPE_INVALID;
                }
                ItemWidgetType itemWidgetType2 = itemWidgetType;
                Layout layout = inlineBanner.getLayout();
                GridLayout gridLayout = layout != null ? (GridLayout) this.layoutTransformer.transform(layout) : null;
                ImageInfoLayoutCard.ItemStyle item_style = inlineBanner.getItem_style();
                ItemStyle itemStyle = item_style != null ? (ItemStyle) this.itemStyleTransformer.transform(item_style) : null;
                GridHeaderData gridHeaderData = (!z || (header_ = inlineBanner.getHeader_()) == null) ? null : (GridHeaderData) this.headerTransformer.transform(header_);
                if (z) {
                    List<Item> header_items = inlineBanner.getHeader_items();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator<T> it2 = header_items.iterator();
                    while (it2.hasNext()) {
                        InlineBanner inlineBanner2 = inlineBanner;
                        IMProductWithAnalytics iMProductWithAnalytics2 = (IMProductWithAnalytics) this.itemTransformer.transform((Item) it2.next());
                        if (iMProductWithAnalytics2 != null) {
                            arrayList3.add(iMProductWithAnalytics2);
                        }
                        inlineBanner = inlineBanner2;
                    }
                    arrayList = arrayList3;
                } else {
                    arrayList = null;
                }
                return new InlineBannerEntity(inlineBanner.getWidget_id(), new in.swiggy.android.tejas.im.inlinebanner.data.a(collection_id, title, logo_id, creative_asset_id, ad_tag, arrayList2, analyticsData, itemWidgetType2, inlineBannerWidgetType, gridLayout, itemStyle, gridHeaderData, arrayList));
            }
        }
        return null;
    }
}
