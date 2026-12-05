package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.MediaStyle;
import com.swiggy.gandalf.widgets.v2.Rating;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import com.swiggy.gandalf.widgets.v2.TextContainer;
import com.swiggy.gandalf.widgets.v2.VegClassifier;
import com.swiggy.presentation.food.v2.RestaurantBadges;
import com.swiggy.presentation.food.v2.RestaurantImageBadge;
import com.swiggy.presentation.food.v2.StackedWidgetDinersoneRestaurantInfo;
import com.swiggy.presentation.food.v2.StackedWidgetLocationInfo;
import com.swiggy.presentation.food.v2.StackedWidgetOfferInfoV3;
import com.swiggy.presentation.food.v2.StackedWidgetRestaurantHighlightsV2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.events.grid.transformers.EntityTileTextContainerTransformer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.RestaurantRibbon;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurant;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferInfoV3;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalRestaurantHighlightsV2;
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
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B½\u0001\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0001\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0001\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0001\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0001\u0012\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0001\u0012\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u0001¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u0004\u0018\u00010\u00032\u0006\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010#R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010$R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010$R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010$R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010$R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010$R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010$R \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/StackedWidgetDinersoneRestaurantInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/food/v2/StackedWidgetDinersoneRestaurantInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurant;", "Lcom/swiggy/gandalf/widgets/v2/Rating;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;", "ratingTransformer", "Lcom/swiggy/gandalf/widgets/v2/Media;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "mediaTransformer", "Lcom/swiggy/presentation/food/v2/StackedWidgetLocationInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;", "locationInfoTransformer", "Lcom/swiggy/presentation/food/v2/StackedWidgetOfferInfoV3;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferInfoV3;", "offerInfoV3Transformer", "Lcom/swiggy/presentation/food/v2/RestaurantImageBadge;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/ImageBadge;", "restaurantImageBadgeTransformer", "Lcom/swiggy/gandalf/widgets/v2/Ribbon;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/RestaurantRibbon;", "restaurantRibbonTransformer", "Lcom/swiggy/presentation/food/v2/StackedWidgetRestaurantHighlightsV2;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalRestaurantHighlightsV2;", "vendorHighlightsTransformer", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "accessibilityTransformer", "Lcom/swiggy/gandalf/widgets/v2/TextContainer;", "Lin/swiggy/android/tejas/commons/events/grid/model/TextContainerV2;", "textContainerV2Transformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/food/v2/StackedWidgetDinersoneRestaurantInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurant;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/events/grid/transformers/EntityTileTextContainerTransformer;", "entityTileTextContainerTransform", "Lin/swiggy/android/tejas/commons/events/grid/transformers/EntityTileTextContainerTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedWidgetDinersoneRestaurantInfoTransformer implements c {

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
    private final c vendorHighlightsTransformer;

    public StackedWidgetDinersoneRestaurantInfoTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4, @NotNull c cVar5, @NotNull c cVar6, @NotNull c cVar7, @NotNull c cVar8, @NotNull c cVar9) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        cVar5.getClass();
        cVar6.getClass();
        cVar7.getClass();
        cVar8.getClass();
        cVar9.getClass();
        this.ratingTransformer = cVar;
        this.mediaTransformer = cVar2;
        this.locationInfoTransformer = cVar3;
        this.offerInfoV3Transformer = cVar4;
        this.restaurantImageBadgeTransformer = cVar5;
        this.restaurantRibbonTransformer = cVar6;
        this.vendorHighlightsTransformer = cVar7;
        this.accessibilityTransformer = cVar8;
        this.textContainerV2Transformer = cVar9;
        this.entityTileTextContainerTransform = new EntityTileTextContainerTransformer(cVar9);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public DinersoneRestaurant transform(@NotNull StackedWidgetDinersoneRestaurantInfo t) {
        List<RestaurantImageBadge> image_badges;
        RestaurantImageBadge restaurantImageBadge;
        t.getClass();
        if (t.equals(new StackedWidgetDinersoneRestaurantInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, null, null, null, null, null, null, null, null, false, null, 0L, false, null, null, -1, 31, null))) {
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
        List<StackedWidgetRestaurantHighlightsV2> vendor_highlights = t.getVendor_highlights();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it3 = vendor_highlights.iterator();
        while (it3.hasNext()) {
            LocalRestaurantHighlightsV2 localRestaurantHighlightsV2 = (LocalRestaurantHighlightsV2) this.vendorHighlightsTransformer.transform((StackedWidgetRestaurantHighlightsV2) it3.next());
            if (localRestaurantHighlightsV2 != null) {
                arrayList3.add(localRestaurantHighlightsV2);
            }
        }
        String str = t.getVeg_classifier().getF26765a() == VegClassifier.VEG_CLASSIFIER_VEG.INSTANCE.f26813a ? MenuItem.VEG : null;
        Map<String, TextContainer> text_container_map = t.getText_container_map();
        if (text_container_map.isEmpty()) {
            text_container_map = null;
        }
        EntityTileTextContainer entityTileTextContainerTransform = text_container_map != null ? this.entityTileTextContainerTransform.transform(text_container_map) : null;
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
        StackedWidgetLocationInfo location_info = t.getLocation_info();
        if (location_info == null) {
            location_info = new StackedWidgetLocationInfo(null, null, null, null, null, null, null, null, null, 511, null);
        }
        LocationInfo locationInfo = (LocationInfo) cVar2.transform(location_info);
        String locality = t.getLocality();
        c cVar3 = this.offerInfoV3Transformer;
        StackedWidgetOfferInfoV3 offer_info_v3 = t.getOffer_info_v3();
        if (offer_info_v3 == null) {
            offer_info_v3 = new StackedWidgetOfferInfoV3(null, null, null, null, null, 31, null);
        }
        LocalOfferInfoV3 localOfferInfoV3 = (LocalOfferInfoV3) cVar3.transform(offer_info_v3);
        boolean promoted = t.getPromoted();
        String ad_tracking_id = t.getAd_tracking_id();
        boolean is_favourite = t.getIs_favourite();
        List<String> restaurant_tags = t.getRestaurant_tags();
        c cVar4 = this.accessibilityTransformer;
        ImageInfoLayoutCard.Accessibility accessibility = t.getAccessibility();
        if (accessibility == null) {
            accessibility = new ImageInfoLayoutCard.Accessibility(null, null, null, 7, null);
        }
        return new DinersoneRestaurant(id, name, imageBadge, rating2, cost_for_two, cuisines, arrayList2, fValueOf, arrayList3, locationInfo, locality, restaurantRibbon, localOfferInfoV3, Boolean.valueOf(promoted), ad_tracking_id, Boolean.valueOf(is_favourite), str, null, restaurant_tags, (AccessibilityData) cVar4.transform(accessibility), null, null, boolValueOf, entityTileTextContainerTransform, null, arrayList, 20054016, null);
    }
}
