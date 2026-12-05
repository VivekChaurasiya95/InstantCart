package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import com.swiggy.gandalf.widgets.v2.Rating;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.dinersone.v1.ActionButton;
import com.swiggy.presentation.dinersone.v1.EntityShortInfo;
import com.swiggy.presentation.dinersone.v1.EntityType;
import com.swiggy.presentation.dinersone.v1.FavouriteEntity;
import com.swiggy.presentation.dinersone.v1.LocationInfo;
import com.swiggy.presentation.dinersone.v1.Outlets;
import com.swiggy.presentation.dinersone.v1.RestaurantType;
import com.swiggy.presentation.dinersone.v1.ShareEntity;
import com.swiggy.presentation.dinersone.v1.TimingsInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ActionButtonData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.CallOutData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityShortInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityShortInfoStyle;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.FavouriteData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ShareData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.TimingsInfoData;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.RatingTransformer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001Bi\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0001\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\"R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010#R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010$¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/EntityInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityShortInfoData;", "Lcom/swiggy/presentation/dinersone/v1/LocationInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;", "locationInfoTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/TimingsInfoTransformer;", "timingsInfoTransformer", "Lcom/swiggy/presentation/dinersone/v1/ActionButton;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ActionButtonData;", "actionButtonTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/RatingTransformer;", "ratingTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/RestaurantShortInfoStyleTransformer;", "restaurantShortInfoStyleTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/RestaurantFavoriteEntityTransformer;", "restaurantFavoriteEntityTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/RestaurantShareEntityTransformer;", "restaurantShareEntityTransformer", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/CallOutTransformer;", "callOutTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/TimingsInfoTransformer;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/RatingTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/RestaurantShortInfoStyleTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/RestaurantFavoriteEntityTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/RestaurantShareEntityTransformer;Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/CallOutTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityShortInfoData;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/TimingsInfoTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/RatingTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/RestaurantShortInfoStyleTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/RestaurantFavoriteEntityTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/RestaurantShareEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/CallOutTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EntityInfoTransformer implements c {

    @NotNull
    private final c actionButtonTransformer;

    @NotNull
    private final CallOutTransformer callOutTransformer;

    @NotNull
    private final c locationInfoTransformer;

    @NotNull
    private final RatingTransformer ratingTransformer;

    @NotNull
    private final RestaurantFavoriteEntityTransformer restaurantFavoriteEntityTransformer;

    @NotNull
    private final RestaurantShareEntityTransformer restaurantShareEntityTransformer;

    @NotNull
    private final RestaurantShortInfoStyleTransformer restaurantShortInfoStyleTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    @NotNull
    private final TimingsInfoTransformer timingsInfoTransformer;

    public EntityInfoTransformer(@NotNull c cVar, @NotNull TimingsInfoTransformer timingsInfoTransformer, @NotNull c cVar2, @NotNull RatingTransformer ratingTransformer, @NotNull RestaurantShortInfoStyleTransformer restaurantShortInfoStyleTransformer, @NotNull RestaurantFavoriteEntityTransformer restaurantFavoriteEntityTransformer, @NotNull RestaurantShareEntityTransformer restaurantShareEntityTransformer, @NotNull g gVar, @NotNull CallOutTransformer callOutTransformer) {
        cVar.getClass();
        timingsInfoTransformer.getClass();
        cVar2.getClass();
        ratingTransformer.getClass();
        restaurantShortInfoStyleTransformer.getClass();
        restaurantFavoriteEntityTransformer.getClass();
        restaurantShareEntityTransformer.getClass();
        gVar.getClass();
        callOutTransformer.getClass();
        this.locationInfoTransformer = cVar;
        this.timingsInfoTransformer = timingsInfoTransformer;
        this.actionButtonTransformer = cVar2;
        this.ratingTransformer = ratingTransformer;
        this.restaurantShortInfoStyleTransformer = restaurantShortInfoStyleTransformer;
        this.restaurantFavoriteEntityTransformer = restaurantFavoriteEntityTransformer;
        this.restaurantShareEntityTransformer = restaurantShareEntityTransformer;
        this.textInfoV2Transformer = gVar;
        this.callOutTransformer = callOutTransformer;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x01f5  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public EntityShortInfoData transform(@NotNull EntityShortInfo t) {
        EntityShortInfo.EventEntityAttributes event_entity_attributes;
        String restaurant_name;
        boolean z;
        EntityType type;
        RestaurantType restaurant_type;
        Outlets outlets;
        t.getClass();
        c cVar = this.locationInfoTransformer;
        LocationInfo location_info = t.getLocation_info();
        if (location_info == null) {
            location_info = new LocationInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo locationInfo = (in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo) cVar.transform(location_info);
        TimingsInfoTransformer timingsInfoTransformer = this.timingsInfoTransformer;
        TimingsInfo timings_info = t.getTimings_info();
        if (timings_info == null) {
            timings_info = new TimingsInfo(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        }
        TimingsInfoData timingsInfoDataTransform = timingsInfoTransformer.transform(timings_info);
        c cVar2 = this.actionButtonTransformer;
        ActionButton call_detail = t.getCall_detail();
        if (call_detail == null) {
            call_detail = new ActionButton(null, null, null, null, null, 31, null);
        }
        ActionButtonData actionButtonData = (ActionButtonData) cVar2.transform(call_detail);
        RatingTransformer ratingTransformer = this.ratingTransformer;
        Rating ratings_info = t.getRatings_info();
        if (ratings_info == null) {
            ratings_info = new Rating(null, null, 0, null, null, null, null, 127, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Rating ratingTransform = ratingTransformer.transform(ratings_info);
        RestaurantShortInfoStyleTransformer restaurantShortInfoStyleTransformer = this.restaurantShortInfoStyleTransformer;
        EntityShortInfo.EntityInfoStyle style = t.getStyle();
        if (style == null) {
            style = new EntityShortInfo.EntityInfoStyle(null, null, null, null, null, 31, null);
        }
        EntityShortInfoStyle entityShortInfoStyleTransform = restaurantShortInfoStyleTransformer.transform(style);
        RestaurantFavoriteEntityTransformer restaurantFavoriteEntityTransformer = this.restaurantFavoriteEntityTransformer;
        FavouriteEntity favourite = t.getFavourite();
        if (favourite == null) {
            favourite = new FavouriteEntity(null, false, null, null, 15, null);
        }
        FavouriteData favouriteDataTransform = restaurantFavoriteEntityTransformer.transform(favourite);
        RestaurantShareEntityTransformer restaurantShareEntityTransformer = this.restaurantShareEntityTransformer;
        ShareEntity share = t.getShare();
        if (share == null) {
            share = new ShareEntity(null, null, null, null, 15, null);
        }
        ShareData shareDataTransform = restaurantShareEntityTransformer.transform(share);
        EntityShortInfo.EntityAttributes entity_attributes = t.getEntity_attributes();
        EntityShortInfo.RestaurantEntityAttributes restaurant_entity_attributes = entity_attributes != null ? entity_attributes.getRestaurant_entity_attributes() : null;
        String str = (restaurant_entity_attributes == null || !restaurant_entity_attributes.getIs_pure_veg()) ? null : MenuItem.VEG;
        Boolean boolValueOf = (restaurant_entity_attributes == null || (outlets = restaurant_entity_attributes.getOutlets()) == null) ? null : Boolean.valueOf(outlets.getHas_multiple_outlets());
        List<String> cuisines = restaurant_entity_attributes != null ? restaurant_entity_attributes.getCuisines() : null;
        String cost_for_two = restaurant_entity_attributes != null ? restaurant_entity_attributes.getCost_for_two() : null;
        EntityShortInfo.EntityTypeInfo type_info = t.getType_info();
        Integer numValueOf = (type_info == null || (restaurant_type = type_info.getRestaurant_type()) == null) ? null : Integer.valueOf(restaurant_type.getF26884a());
        EntityShortInfo.EntityAttributes entity_attributes2 = t.getEntity_attributes();
        if (entity_attributes2 != null) {
            event_entity_attributes = entity_attributes2.getEvent_entity_attributes();
            restaurant_name = null;
        } else {
            event_entity_attributes = null;
            restaurant_name = null;
        }
        String name = t.getName();
        int f26884a = -1;
        int iIntValue = numValueOf != null ? numValueOf.intValue() : -1;
        EntityShortInfo.EntityTypeInfo type_info2 = t.getType_info();
        if (type_info2 != null && (type = type_info2.getType()) != null) {
            f26884a = type.getF26884a();
        }
        if (event_entity_attributes != null) {
            restaurant_name = event_entity_attributes.getRestaurant_name();
        }
        if (restaurant_name == null) {
            restaurant_name = "";
        }
        g gVar = this.textInfoV2Transformer;
        TextInfo title = t.getTitle();
        TextInfoV2 textInfoV2Transform = gVar.transform(title == null ? new TextInfo(null, null, null, false, null, null, null, 127, null) : title);
        CallOutTransformer callOutTransformer = this.callOutTransformer;
        EntityShortInfo.Callout callout = t.getCallout();
        if (callout == null) {
            callout = new EntityShortInfo.Callout(null, null, null, null, null, 31, null);
        }
        CallOutData callOutDataTransform = callOutTransformer.transform(callout);
        if (t.getCallout() == null) {
            z = false;
        } else if (Intrinsics.e(t.getCallout(), new EntityShortInfo.Callout(null, null, null, null, null, 31, null))) {
            z = false;
        } else {
            z = true;
        }
        return new EntityShortInfoData(name, locationInfo, str, cuisines, boolValueOf, cost_for_two, timingsInfoDataTransform, actionButtonData, ratingTransform, entityShortInfoStyleTransform, iIntValue, f26884a, restaurant_name, favouriteDataTransform, shareDataTransform, textInfoV2Transform, callOutDataTransform, z);
    }
}
