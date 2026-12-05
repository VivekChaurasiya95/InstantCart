package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.food.v2.DineoutRestaurant;
import com.swiggy.presentation.food.v2.DineoutRestaurantInfo;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallFlatTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Offer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mediaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public q(in.swiggy.android.tejas.commons.transformers.c cVar, MediaTransformer mediaTransformer, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        j4.u(cVar, cVar2, cVar3);
        this.textInfoTransformer = cVar;
        this.mediaTransformer = mediaTransformer;
        this.analyticsTransformer = cVar2;
        this.ctaTransformer = cVar3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final DineoutRestaurantSmallFlatTileData transform(DineoutRestaurant dineoutRestaurant) {
        DineoutRestaurantInfo info;
        TextInfoV2 textInfoV2;
        Offer offer;
        TextInfoV2 textInfoV3;
        List<DineoutRestaurantInfo.Offers.OfferInfo> offer_list;
        dineoutRestaurant.getClass();
        if (!Intrinsics.e(dineoutRestaurant.getWidget_type(), DineoutRestaurant.WidgetType.WIDGET_TYPE_SMALL_FLAT_TILE.INSTANCE) || (info = dineoutRestaurant.getInfo()) == null) {
            return null;
        }
        DineoutRestaurantInfo.Offers offers = info.getOffers();
        DineoutRestaurantInfo.Offers.OfferInfo offerInfo = (offers == null || (offer_list = offers.getOffer_list()) == null) ? null : (DineoutRestaurantInfo.Offers.OfferInfo) CollectionsKt.firstOrNull(offer_list);
        String id = info.getId();
        Media media = (Media) CollectionsKt.firstOrNull(info.getMedia_files());
        in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media media2 = media != null ? (in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media) this.mediaTransformer.transform(media) : null;
        boolean promoted = info.getPromoted();
        TextInfo title = info.getTitle();
        if (title == null || (textInfoV3 = (TextInfoV2) this.textInfoTransformer.transform(title)) == null) {
            String name = info.getName();
            if (StringsKt.T(name)) {
                name = null;
            }
            textInfoV2 = name != null ? new TextInfoV2(name, null, null, 28) : null;
        } else {
            textInfoV2 = textInfoV3;
        }
        String rating = info.getRating();
        List<TextInfo> secondary_info = info.getSecondary_info();
        TextInfoV2 textInfoV4 = secondary_info != null ? (TextInfoV2) this.textInfoTransformer.transform(secondary_info.get(0)) : null;
        if (offerInfo != null) {
            String logo = offerInfo.getLogo();
            boolean show_separator = offerInfo.getShow_separator();
            TextInfo text = offerInfo.getText();
            TextInfoV2 textInfoV5 = text != null ? (TextInfoV2) this.textInfoTransformer.transform(text) : null;
            String icon = offerInfo.getIcon();
            String background_color = offerInfo.getBackground_color();
            Layout.CornerRadius corner_radius = offerInfo.getCorner_radius();
            offer = new Offer(logo, show_separator, textInfoV5, icon, background_color, corner_radius != null ? new CornerRadius(corner_radius.getTop_left(), corner_radius.getTop_right(), corner_radius.getBottom_left(), corner_radius.getBottom_right()) : null);
        } else {
            info = info;
            offer = null;
        }
        Cta cta = dineoutRestaurant.getCta();
        CTA cta2 = cta != null ? (CTA) this.ctaTransformer.transform(cta) : null;
        Analytics analytics = dineoutRestaurant.getAnalytics();
        return new DineoutRestaurantSmallFlatTileData(id, media2, promoted, textInfoV2, rating, textInfoV4, offer, cta2, analytics != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics) : null, info.getAd_tracking_id());
    }
}
