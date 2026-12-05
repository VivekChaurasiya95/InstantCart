package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.MediaStyle;
import com.swiggy.gandalf.widgets.v2.Rating;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import com.swiggy.gandalf.widgets.v2.TextContainer;
import com.swiggy.gandalf.widgets.v2.VegClassifier;
import com.swiggy.presentation.dinersone.v1.DinersoneRestaurantInfo;
import com.swiggy.presentation.dinersone.v1.LocationInfo;
import com.swiggy.presentation.dinersone.v1.OfferInfoV3;
import com.swiggy.presentation.dinersone.v1.RestaurantHighlightsV2;
import com.swiggy.presentation.dinersone.v1.TicketListing;
import com.swiggy.presentation.dinersone.v1.TicketListingInfo;
import com.swiggy.presentation.food.v2.RestaurantBadges;
import com.swiggy.presentation.food.v2.RestaurantImageBadge;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.events.grid.transformers.EntityTileTextContainerTransformer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.RestaurantRibbon;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurant;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferInfoV3;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalRestaurantHighlightsV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RestaurantDisplayType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TicketInfo;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ImageBadge;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BÑ\u0001\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0001\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0001\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0001\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0001\u0012\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0001\u0012\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u0001\u0012\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u0001¢\u0006\u0004\b\"\u0010#J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u0004\u0018\u00010\u00032\u0006\u0010)\u001a\u00020\u0002H\u0016¢\u0006\u0004\b*\u0010+R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010,R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010,R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010,R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010,R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010,R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010,R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010,R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010,R \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010,R \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/DinersoneRestaurantInfoEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurantInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurant;", "Lcom/swiggy/gandalf/widgets/v2/Rating;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;", "ratingTransformer", "Lcom/swiggy/gandalf/widgets/v2/Media;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "mediaTransformer", "Lcom/swiggy/presentation/dinersone/v1/LocationInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;", "locationInfoTransformer", "Lcom/swiggy/presentation/dinersone/v1/OfferInfoV3;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferInfoV3;", "offerInfoV3Transformer", "Lcom/swiggy/presentation/food/v2/RestaurantImageBadge;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/ImageBadge;", "restaurantImageBadgeTransformer", "Lcom/swiggy/gandalf/widgets/v2/Ribbon;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/RestaurantRibbon;", "restaurantRibbonTransformer", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlightsV2;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalRestaurantHighlightsV2;", "vendorHighlightsTransformer", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "accessibilityTransformer", "Lcom/swiggy/presentation/dinersone/v1/TicketListing;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TicketInfo;", "ticketInfoTransformer", "Lcom/swiggy/gandalf/widgets/v2/TextContainer;", "Lin/swiggy/android/tejas/commons/events/grid/model/TextContainerV2;", "textContainerV2Transformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType;", "displayType", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantDisplayType;", "getRestaurantDisplayType", "(Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantDisplayType;", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurantInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurant;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/events/grid/transformers/EntityTileTextContainerTransformer;", "entityTileTextContainerTransform", "Lin/swiggy/android/tejas/commons/events/grid/transformers/EntityTileTextContainerTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DinersoneRestaurantInfoEntityTransformer implements c {

    @NotNull
    private final c accessibilityTransformer;

    @NotNull
    private final EntityTileTextContainerTransformer entityTileTextContainerTransform;

    @NotNull
    private final c locationInfoTransformer;

    @NotNull
    private final c mediaTransformer;

    @NotNull
    private final c offerInfoV3Transformer;

    @NotNull
    private final c ratingTransformer;

    @NotNull
    private final c restaurantImageBadgeTransformer;

    @NotNull
    private final c restaurantRibbonTransformer;

    @NotNull
    private final c textContainerV2Transformer;

    @NotNull
    private final c ticketInfoTransformer;

    @NotNull
    private final c vendorHighlightsTransformer;

    public DinersoneRestaurantInfoEntityTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4, @NotNull c cVar5, @NotNull c cVar6, @NotNull c cVar7, @NotNull c cVar8, @NotNull c cVar9, @NotNull c cVar10) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        cVar5.getClass();
        cVar6.getClass();
        cVar7.getClass();
        cVar8.getClass();
        cVar9.getClass();
        cVar10.getClass();
        this.ratingTransformer = cVar;
        this.mediaTransformer = cVar2;
        this.locationInfoTransformer = cVar3;
        this.offerInfoV3Transformer = cVar4;
        this.restaurantImageBadgeTransformer = cVar5;
        this.restaurantRibbonTransformer = cVar6;
        this.vendorHighlightsTransformer = cVar7;
        this.accessibilityTransformer = cVar8;
        this.ticketInfoTransformer = cVar9;
        this.textContainerV2Transformer = cVar10;
        this.entityTileTextContainerTransform = new EntityTileTextContainerTransformer(cVar10);
    }

    private final RestaurantDisplayType getRestaurantDisplayType(com.swiggy.presentation.dinersone.v1.RestaurantDisplayType displayType) {
        if (Intrinsics.e(displayType, com.swiggy.presentation.dinersone.v1.RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_CARD_BOT.INSTANCE)) {
            return RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_CARD_BOT;
        }
        if (Intrinsics.e(displayType, com.swiggy.presentation.dinersone.v1.RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_CARD_WITH_TICKET_INFO.INSTANCE)) {
            return RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_CARD_WITH_TICKET_INFO;
        }
        if (Intrinsics.e(displayType, com.swiggy.presentation.dinersone.v1.RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_DEFAULT.INSTANCE)) {
            return RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_DEFAULT;
        }
        if (Intrinsics.e(displayType, com.swiggy.presentation.dinersone.v1.RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE)) {
            return RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID;
        }
        if (displayType instanceof com.swiggy.presentation.dinersone.v1.RestaurantDisplayType.Unrecognized) {
            return RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID;
        }
        p.j();
        return null;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public DinersoneRestaurant transform(@NotNull DinersoneRestaurantInfo t) {
        TicketListing ticketListing;
        List<RestaurantImageBadge> image_badges;
        RestaurantImageBadge restaurantImageBadge;
        t.getClass();
        if (t.equals(new DinersoneRestaurantInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, null, null, -1, 4095, null))) {
            return null;
        }
        RestaurantBadges badges = t.getBadges();
        ImageBadge imageBadge = (badges == null || (image_badges = badges.getImage_badges()) == null || (restaurantImageBadge = (RestaurantImageBadge) CollectionsKt.firstOrNull(image_badges)) == null) ? null : (ImageBadge) this.restaurantImageBadgeTransformer.transform(restaurantImageBadge);
        Ribbon ribbon = (Ribbon) CollectionsKt.firstOrNull(t.getRibbon());
        RestaurantRibbon restaurantRibbon = ribbon != null ? (RestaurantRibbon) this.restaurantRibbonTransformer.transform(ribbon) : null;
        List<Ribbon> ribbon_v2 = t.getRibbon_v2();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = ribbon_v2.iterator();
        while (it.hasNext()) {
            RestaurantRibbon restaurantRibbon2 = (RestaurantRibbon) this.restaurantRibbonTransformer.transform((Ribbon) it.next());
            if (restaurantRibbon2 != null) {
                arrayList.add(restaurantRibbon2);
            }
        }
        MediaStyle media_style = t.getMedia_style();
        Float fValueOf = media_style != null ? Float.valueOf(media_style.getAspect_ratio()) : null;
        MediaStyle media_style2 = t.getMedia_style();
        Boolean boolValueOf = media_style2 != null ? Boolean.valueOf(media_style2.getShow_bottom_arc()) : null;
        List<Media> media_files = t.getMedia_files();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = media_files.iterator();
        while (it2.hasNext()) {
            in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media media = (in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media) this.mediaTransformer.transform((Media) it2.next());
            if (media != null) {
                arrayList2.add(media);
            }
        }
        List<RestaurantHighlightsV2> vendor_highlights = t.getVendor_highlights();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it3 = vendor_highlights.iterator();
        while (it3.hasNext()) {
            LocalRestaurantHighlightsV2 localRestaurantHighlightsV2 = (LocalRestaurantHighlightsV2) this.vendorHighlightsTransformer.transform((RestaurantHighlightsV2) it3.next());
            if (localRestaurantHighlightsV2 != null) {
                arrayList3.add(localRestaurantHighlightsV2);
            }
        }
        String str = t.getVeg_classifier().getF26678a() == VegClassifier.VEG_CLASSIFIER_VEG.INSTANCE.f26813a ? MenuItem.VEG : null;
        Map<String, TextContainer> text_container_map = t.getText_container_map();
        EntityTileTextContainer entityTileTextContainerTransform = text_container_map.isEmpty() ? null : this.entityTileTextContainerTransform.transform(text_container_map);
        String id = t.getId();
        String name = t.getName();
        c cVar = this.ratingTransformer;
        Rating rating = t.getRating();
        if (rating == null) {
            rating = new Rating(null, null, 0, null, null, null, null, 127, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Rating rating2 = (in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Rating) cVar.transform(rating);
        String cost_for_two = t.getCost_for_two();
        List<String> cuisines = t.getCuisines();
        c cVar2 = this.locationInfoTransformer;
        LocationInfo location_info = t.getLocation_info();
        if (location_info == null) {
            location_info = new LocationInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo locationInfo = (in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo) cVar2.transform(location_info);
        String locality = t.getLocality();
        c cVar3 = this.offerInfoV3Transformer;
        OfferInfoV3 offer_info_v3 = t.getOffer_info_v3();
        if (offer_info_v3 == null) {
            offer_info_v3 = new OfferInfoV3(null, null, null, null, null, 31, null);
        }
        LocalOfferInfoV3 localOfferInfoV3 = (LocalOfferInfoV3) cVar3.transform(offer_info_v3);
        Boolean boolValueOf2 = Boolean.valueOf(t.getPromoted());
        String ad_tracking_id = t.getAd_tracking_id();
        Boolean boolValueOf3 = Boolean.valueOf(t.getIs_favourite());
        List<String> restaurant_tags = t.getRestaurant_tags();
        c cVar4 = this.accessibilityTransformer;
        ImageInfoLayoutCard.Accessibility accessibility = t.getAccessibility();
        if (accessibility == null) {
            accessibility = new ImageInfoLayoutCard.Accessibility(null, null, null, 7, null);
        }
        AccessibilityData accessibilityData = (AccessibilityData) cVar4.transform(accessibility);
        c cVar5 = this.ticketInfoTransformer;
        TicketListingInfo ticket_listing_info = t.getTicket_listing_info();
        if (ticket_listing_info == null || (ticketListing = ticket_listing_info.getTicket_listing()) == null) {
            ticketListing = new TicketListing(null, null, null, null, null, null, null, null, 255, null);
        }
        return new DinersoneRestaurant(id, name, imageBadge, rating2, cost_for_two, cuisines, arrayList2, fValueOf, arrayList3, locationInfo, locality, restaurantRibbon, localOfferInfoV3, boolValueOf2, ad_tracking_id, boolValueOf3, str, null, restaurant_tags, accessibilityData, (TicketInfo) cVar5.transform(ticketListing), getRestaurantDisplayType(t.getDisplay_type()), boolValueOf, entityTileTextContainerTransform, t.getMarker_comms(), arrayList, 131072, null);
    }
}
