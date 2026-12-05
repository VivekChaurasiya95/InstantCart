package in.swiggy.android.tejas.feature.reels.food;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.Rating;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.food.v2.Bytes;
import com.swiggy.presentation.food.v2.DishInfo;
import com.swiggy.presentation.food.v2.RestaurantInfo;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.feature.reels.d;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c menuItemTransformer;

    @NotNull
    private final c restaurantTransformer;

    public b(c cVar, c cVar2, c cVar3, c cVar4) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        this.menuItemTransformer = cVar;
        this.restaurantTransformer = cVar2;
        this.analyticsTransformer = cVar3;
        this.ctaTransformer = cVar4;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Integer numValueOf;
        DishInfo dishInfo;
        RestaurantInfo restaurantInfo;
        String id;
        Media.BytesVideoSource video_source;
        Bytes bytes = (Bytes) obj;
        bytes.getClass();
        try {
            Media media = (Media) CollectionsKt.firstOrNull(bytes.getMedia_files());
            numValueOf = (media == null || (video_source = media.getVideo_source()) == null) ? 0 : Integer.valueOf(video_source.getF26884a());
        } catch (Exception e2) {
            w.l("SwiggyBytes", e2);
            numValueOf = null;
        }
        String thumbnail = bytes.getThumbnail();
        Bytes.LogoCtx logo = bytes.getLogo();
        String image_id = logo != null ? logo.getImage_id() : null;
        String str = image_id == null ? "" : image_id;
        Media media2 = (Media) CollectionsKt.firstOrNull(bytes.getMedia_files());
        String str2 = (media2 == null || (id = media2.getId()) == null) ? "" : id;
        String entity_id = bytes.getEntity_id();
        Bytes.ShareEntity share = bytes.getShare();
        String url = share != null ? share.getUrl() : null;
        String str3 = url == null ? "" : url;
        TextInfo subtitle = bytes.getSubtitle();
        String info = subtitle != null ? subtitle.getInfo() : null;
        String str4 = info == null ? "" : info;
        TextInfo subheading = bytes.getSubheading();
        String info2 = subheading != null ? subheading.getInfo() : null;
        String str5 = info2 == null ? "" : info2;
        Rating ratings_info = bytes.getRatings_info();
        String value_ = ratings_info != null ? ratings_info.getValue_() : null;
        String str6 = value_ == null ? "" : value_;
        c cVar = this.ctaTransformer;
        Cta cta = bytes.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        CTA cta3 = cta2 == null ? new CTA(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null) : cta2;
        TextInfo title = bytes.getTitle();
        String info3 = title != null ? title.getInfo() : null;
        String str7 = info3 == null ? "" : info3;
        Bytes.FavouriteEntity favourite = bytes.getFavourite();
        boolean is_favourite = favourite != null ? favourite.getIs_favourite() : false;
        c cVar2 = this.analyticsTransformer;
        Analytics analytics = bytes.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar2.transform(analytics);
        List<Bytes.Offer> offers = bytes.getOffers();
        ArrayList arrayList = new ArrayList(b0.q(offers, 10));
        for (Bytes.Offer offer : offers) {
            String image_id2 = offer.getImage_id();
            String text = offer.getText();
            String id2 = offer.getId();
            c cVar3 = this.ctaTransformer;
            Cta cta4 = offer.getCta();
            if (cta4 == null) {
                cta4 = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
            }
            CTA cta5 = (CTA) cVar3.transform(cta4);
            arrayList.add(new in.swiggy.android.tejas.commons.feature.reels.a(image_id2, text, id2, cta5 == null ? new CTA(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null) : cta5, offer.getDeal_category()));
        }
        String delivery_time = bytes.getDelivery_time();
        c cVar4 = this.menuItemTransformer;
        Bytes.MetaInfo meta_info = bytes.getMeta_info();
        if (meta_info == null || (dishInfo = meta_info.getMenu_item()) == null) {
            dishInfo = new DishInfo(null, null, null, null, null, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, 0, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, false, null, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, null, null, null, null, 0, null, false, false, null, null, null, null, false, null, null, null, false, null, null, null, null, null, null, false, null, null, null, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, -1, -1, 33554431, null);
        }
        MenuItem menuItem = (MenuItem) cVar4.transform(dishInfo);
        c cVar5 = this.restaurantTransformer;
        Bytes.MetaInfo meta_info2 = bytes.getMeta_info();
        if (meta_info2 == null || (restaurantInfo = meta_info2.getRestaurant()) == null) {
            restaurantInfo = new RestaurantInfo(null, null, null, null, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, null, 0L, null, null, false, null, null, null, null, null, false, false, null, null, null, false, false, null, null, null, null, false, null, false, false, null, null, null, false, null, null, 0, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, false, false, null, null, null, null, false, null, null, null, false, false, null, null, null, null, null, null, false, null, -1, -1, -1, -1, 511, null);
        }
        return new d(thumbnail, str, str2, entity_id, str3, str4, str5, str6, cta3, str7, is_favourite, analyticsData, arrayList, delivery_time, menuItem, (Restaurant) cVar5.transform(restaurantInfo), bytes.getContent_id(), numValueOf);
    }
}
