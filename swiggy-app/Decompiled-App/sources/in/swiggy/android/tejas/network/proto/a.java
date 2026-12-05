package in.swiggy.android.tejas.network.proto;

import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.NBAV2Widgets;
import com.swiggy.gandalf.widgets.v2.NBAWidgetV2;
import com.swiggy.gandalf.widgets.v2.TooltipV2;
import com.swiggy.presentation.dinersone.v1.BillInput;
import com.swiggy.presentation.dinersone.v1.CtaList;
import com.swiggy.presentation.dinersone.v1.DateAndGuestWidget;
import com.swiggy.presentation.dinersone.v1.DealAndOfferInfo;
import com.swiggy.presentation.dinersone.v1.DealNote;
import com.swiggy.presentation.dinersone.v1.DealTimingInfo;
import com.swiggy.presentation.dinersone.v1.DealsInfo;
import com.swiggy.presentation.dinersone.v1.DinersoneRestaurant;
import com.swiggy.presentation.dinersone.v1.DinersoneRestaurantShortInfo;
import com.swiggy.presentation.dinersone.v1.DinersoneRestaurants;
import com.swiggy.presentation.dinersone.v1.DynamicBanner;
import com.swiggy.presentation.dinersone.v1.EntityInfoWithMasthead;
import com.swiggy.presentation.dinersone.v1.EntityTile;
import com.swiggy.presentation.dinersone.v1.EntityTileList;
import com.swiggy.presentation.dinersone.v1.FeaturedDineoutRestaurants;
import com.swiggy.presentation.dinersone.v1.GenerateBillWidget;
import com.swiggy.presentation.dinersone.v1.NearByDinersoneRestaurants;
import com.swiggy.presentation.dinersone.v1.Nudge;
import com.swiggy.presentation.dinersone.v1.PayAtRestaurantOffers;
import com.swiggy.presentation.dinersone.v1.ResponseWithCta;
import com.swiggy.presentation.dinersone.v1.RestaurantHighlights;
import com.swiggy.presentation.dinersone.v1.RestaurantInfo;
import com.swiggy.presentation.dinersone.v1.ScanWidget;
import com.swiggy.presentation.dinersone.v1.SimilarDinersoneRestaurants;
import com.swiggy.presentation.dinersone.v1.TicketDetail;
import com.swiggy.presentation.dinersone.v2.DigitalMenuConfigResponse;
import com.swiggy.presentation.food.v2.Sku;
import com.swiggy.presentation.food.v2.SkuCollections;
import com.swiggy.presentation.food.v2.ToolBarItem;
import com.swiggy.presentation.food.v2.ToolBarItemList;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a INSTANCE = new a();

    @NotNull
    private static final Map<String, ProtoAdapter<?>> dinersoneProto = p0.g(new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.DinersoneRestaurants", DinersoneRestaurants.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.DinersoneRestaurant", DinersoneRestaurant.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.DealsInfo", DealsInfo.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.DealTimingInfo", DealTimingInfo.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.BillInput", BillInput.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.GenerateBillWidget", GenerateBillWidget.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.CtaList", CtaList.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.DateAndGuestWidget", DateAndGuestWidget.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.DealAndOfferInfo", DealAndOfferInfo.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.DealNote", DealNote.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.EntityTileList", EntityTileList.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.DynamicBanner", DynamicBanner.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.DinersoneRestaurantShortInfo", DinersoneRestaurantShortInfo.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.EntityInfoWithMasthead", EntityInfoWithMasthead.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.EntityTile", EntityTile.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.PayAtRestaurantOffers", PayAtRestaurantOffers.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.RestaurantHighlights", RestaurantHighlights.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.RestaurantInfo", RestaurantInfo.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.Nudge", Nudge.ADAPTER), new Pair("type.googleapis.com/swiggy.gandalf.widgets.v2.NBAV2Widgets", NBAV2Widgets.ADAPTER), new Pair("type.googleapis.com/swiggy.gandalf.widgets.v2.NBAWidgetV2", NBAWidgetV2.ADAPTER), new Pair("type.googleapis.com/swiggy.gandalf.widgets.v2.TooltipV2", TooltipV2.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.ScanWidget", ScanWidget.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.TicketDetail", TicketDetail.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.ResponseWithCta", ResponseWithCta.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.food.v2.Sku", Sku.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.food.v2.SkuCollections", SkuCollections.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.food.v2.ToolBarItem", ToolBarItem.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v2.DigitalMenuConfigResponse", DigitalMenuConfigResponse.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.FeaturedDineoutRestaurants", FeaturedDineoutRestaurants.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.NearByDinersoneRestaurants", NearByDinersoneRestaurants.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.dinersone.v1.SimilarDinersoneRestaurants", SimilarDinersoneRestaurants.ADAPTER), new Pair("type.googleapis.com/swiggy.presentation.food.v2.ToolBarItemList", ToolBarItemList.ADAPTER));

    private a() {
    }

    public static Map a() {
        return dinersoneProto;
    }
}
