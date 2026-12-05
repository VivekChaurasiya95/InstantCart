package in.swiggy.android.tejas.commons.oldapi.utils;

import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import in.swiggy.android.tejas.commons.feature.listing.base.BaseCard;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.RestaurantCard;
import in.swiggy.android.tejas.commons.oldapi.models.offers.CouponMenuCard;
import in.swiggy.android.tejas.commons.oldapi.models.reorder.ReorderCard;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DeeplinkData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.StaffTemperatureData;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.TrackDeTippingCard;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.TrackDecoratedV2Card;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.TrackDelInstructionsCard;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.TrackDiscoverMilestoneCard;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.TrackDoubleExtraLargeCard;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.TrackExtraLargeCard;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.TrackFYIBannerCard;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.TrackLargeCard;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.TrackMarketingCard;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.TrackMediaCollectionCard;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.TrackMediaImageCard;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.TrackMediaVideoCard;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.TrackSmallCard;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d extends in.swiggy.android.commons.utils.gson.typeAdaptorFactory.a {

    @NotNull
    public static final String BASE_SUBTYPE = "subtype";

    @NotNull
    public static final String BASE_TYPE = "type";

    @NotNull
    public static final String POP_SUBTYPE = "subType";
    private TypeAdapter<BaseCard> baseTypeAdapter;
    private TypeAdapter<String> cardTypeAdapter;
    private TypeAdapter<JsonElement> elementAdapter;

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    private static final String TAG = d.class.getSimpleName();

    @NotNull
    private final HashMap<String, TypeAdapter<? extends BaseCard>> adapters = new HashMap<>();

    @NotNull
    private final HashMap<String, Class<? extends BaseCard>> cardTypeSubtypeMap = new HashMap<>();

    @Override // in.swiggy.android.commons.utils.gson.typeAdaptorFactory.a
    public final TypeAdapter a(in.swiggy.android.commons.utils.gson.a aVar, TypeToken typeToken) {
        typeToken.getClass();
        if (!BaseCard.class.isAssignableFrom(typeToken.getRawType())) {
            return null;
        }
        this.cardTypeSubtypeMap.put("restaurantbasic", RestaurantCard.class);
        this.cardTypeSubtypeMap.put("menuCouponCardbasic", CouponMenuCard.class);
        this.cardTypeSubtypeMap.put("smallCardbasic", TrackSmallCard.class);
        this.cardTypeSubtypeMap.put("smallCardV2basic", TrackDecoratedV2Card.class);
        this.cardTypeSubtypeMap.put("largeCardbasic", TrackLargeCard.class);
        this.cardTypeSubtypeMap.put("extraLargeCardbasic", TrackExtraLargeCard.class);
        this.cardTypeSubtypeMap.put("doubleExtraLargeCardbasic", TrackDoubleExtraLargeCard.class);
        this.cardTypeSubtypeMap.put("mediaCollectionCardbasic", TrackMediaCollectionCard.class);
        this.cardTypeSubtypeMap.put("mediaCardimage", TrackMediaImageCard.class);
        this.cardTypeSubtypeMap.put("mediaCardvideo", TrackMediaVideoCard.class);
        this.cardTypeSubtypeMap.put("instructionCardbasic", TrackDelInstructionsCard.class);
        this.cardTypeSubtypeMap.put("deliveryTipCardbasic", TrackDeTippingCard.class);
        this.cardTypeSubtypeMap.put("marketingWidgetbasic", TrackMarketingCard.class);
        this.cardTypeSubtypeMap.put("FYIBannerbasic", TrackFYIBannerCard.class);
        this.cardTypeSubtypeMap.put("DiscoverMilestoneWidgetbasic", TrackDiscoverMilestoneCard.class);
        this.cardTypeSubtypeMap.put("reorderbasic", ReorderCard.class);
        this.cardTypeSubtypeMap.put("STAFF_TEMPERATURE", StaffTemperatureData.class);
        this.cardTypeSubtypeMap.put("DEEPLINK", DeeplinkData.class);
        for (Map.Entry<String, Class<? extends BaseCard>> entry : this.cardTypeSubtypeMap.entrySet()) {
            this.adapters.put(entry.getKey(), aVar.f31976a.getDelegateAdapter(this, TypeToken.get((Class) entry.getValue())));
        }
        this.baseTypeAdapter = aVar.f31976a.getDelegateAdapter(this, TypeToken.get(BaseCard.class));
        this.elementAdapter = aVar.f31976a.getAdapter(JsonElement.class);
        this.cardTypeAdapter = aVar.f31976a.getAdapter(String.class);
        TypeAdapter typeAdapterNullSafe = new c(this).nullSafe();
        typeAdapterNullSafe.getClass();
        return typeAdapterNullSafe;
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}
