package in.swiggy.android.widget_instamart_item.databinding;

import android.text.Spanned;
import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonsui.utils.TrackableObservableBoolean;
import in.swiggy.android.commonsui.utils.TrackableObservableField;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Rating;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TicketInfo;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.widget.instamart.item.component.FullWidthHorizontalComponent;
import in.swiggy.android.widget.instamart.item.component.HorizontalOpenItemComponent;
import in.swiggy.android.widget.instamart.item.component.ItemPassComponent;
import in.swiggy.android.widget.instamart.item.component.ItemPassComponentPriceFirst;
import in.swiggy.android.widget.instamart.item.component.MultiCategoryRecentlyBrowsedDynamicItemComponent;
import in.swiggy.android.widget.instamart.item.component.MultiCategoryRecentlyBrowsedItemComponent;
import in.swiggy.android.widget.instamart.item.component.MultiCategoryYGTIItemComponent;
import in.swiggy.android.widget.instamart.item.component.MultiCategoryYmallItemComponent;
import in.swiggy.android.widget.instamart.item.component.OpenFullItemV3Component;
import in.swiggy.android.widget.instamart.item.component.OpenItemV3Component;
import in.swiggy.android.widget.instamart.item.component.OpenItemV4Component;
import in.swiggy.android.widget.instamart.item.component.OpenItemV4ComponentPriceFirst;
import in.swiggy.android.widget.instamart.item.component.OpenItemV4LiteComponent;
import in.swiggy.android.widget.instamart.item.component.OpenXSmallItemV3Component;
import in.swiggy.android.widget.instamart.item.component.StealDealOpenItemV3Component;
import in.swiggy.android.widget.instamart.item.component.ThemedOpenItemV4ComponentPriceFirst;
import in.swiggy.android.widget.instamart.item.component.ThreeColumnCardItemComponent;
import in.swiggy.android.widget.instamart.item.component.TopPicksComponent;
import in.swiggy.android.widget.instamart.item.component.ValuePerceptionItem;
import in.swiggy.android.widget.instamart.item.component.YGTIV2Component;
import in.swiggy.android.widget.instamart.item.component.b1;
import in.swiggy.android.widget.instamart.item.component.reels.VideoReelItemComponent;
import in.swiggy.android.widget.instamart.item.component.shoppingList.MultiCategoryShoppingListItemComponent;
import in.swiggy.android.widget.instamart.item.component.ymal.MultiCategoryYmallDynamicItemComponent;
import in.swiggy.android.widget.instamart.item.grid.viewModel.a1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.g0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.h1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.h2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.k1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.k2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.l0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.l2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.m0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.m1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.n2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.o2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.p0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.p2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.q1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.s0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.v0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.x1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.y0;
import in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.ui.NearbyRxCardSingleItem;
import in.swiggy.android.widgetitem.dishfirst.item.RecommendedDishFirstImmersiveCompactItemDefault;
import in.swiggy.android.widgetitem.dishfirst.item.RecommendedDishFirstImmersiveCompactItemWithValueOffer;
import in.swiggy.dls.componentkit.deals.DealInfoCard;
import in.swiggy.dls.componentkit.srp.CompactMenuItem;
import in.swiggy.dls.componentkit.textbanner.TextBanner;
import in.swiggy.dls.componentkit.ticket.TicketInfoCard;
import in.swiggy.dls.im.componentkit.items.n0;
import in.swiggy.dls.im.componentkit.items.z0;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends androidx.databinding.z {
    public final /* synthetic */ int w;
    public long x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view, int i2) {
        super(5, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                ItemPassComponent itemPassComponent = (ItemPassComponent) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(4, view, gVar);
                this.y = itemPassComponent;
                this.x = -1L;
                itemPassComponent.setTag(null);
                K(view);
                t();
                break;
            case 2:
                ItemPassComponentPriceFirst itemPassComponentPriceFirst = (ItemPassComponentPriceFirst) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(4, view, gVar);
                this.y = itemPassComponentPriceFirst;
                this.x = -1L;
                itemPassComponentPriceFirst.setTag(null);
                K(view);
                t();
                break;
            case 3:
                ValuePerceptionItem valuePerceptionItem = (ValuePerceptionItem) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = valuePerceptionItem;
                this.x = -1L;
                valuePerceptionItem.setTag(null);
                K(view);
                t();
                break;
            case 4:
                OpenFullItemV3Component openFullItemV3Component = (OpenFullItemV3Component) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(8, view, gVar);
                this.y = openFullItemV3Component;
                this.x = -1L;
                openFullItemV3Component.setTag(null);
                K(view);
                t();
                break;
            case 5:
                HorizontalOpenItemComponent horizontalOpenItemComponent = (HorizontalOpenItemComponent) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = horizontalOpenItemComponent;
                this.x = -1L;
                horizontalOpenItemComponent.setTag(null);
                K(view);
                t();
                break;
            case 6:
                OpenItemV3Component openItemV3Component = (OpenItemV3Component) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(6, view, gVar);
                this.y = openItemV3Component;
                this.x = -1L;
                openItemV3Component.setTag(null);
                K(view);
                t();
                break;
            case 7:
                OpenItemV4Component openItemV4Component = (OpenItemV4Component) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(7, view, gVar);
                this.y = openItemV4Component;
                this.x = -1L;
                openItemV4Component.setTag(null);
                K(view);
                t();
                break;
            case 8:
                OpenItemV4LiteComponent openItemV4LiteComponent = (OpenItemV4LiteComponent) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(5, view, gVar);
                this.y = openItemV4LiteComponent;
                this.x = -1L;
                openItemV4LiteComponent.setTag(null);
                K(view);
                t();
                break;
            case 9:
                OpenItemV4ComponentPriceFirst openItemV4ComponentPriceFirst = (OpenItemV4ComponentPriceFirst) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(7, view, gVar);
                this.y = openItemV4ComponentPriceFirst;
                this.x = -1L;
                openItemV4ComponentPriceFirst.setTag(null);
                K(view);
                t();
                break;
            case 10:
                OpenXSmallItemV3Component openXSmallItemV3Component = (OpenXSmallItemV3Component) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(6, view, gVar);
                this.y = openXSmallItemV3Component;
                this.x = -1L;
                openXSmallItemV3Component.setTag(null);
                K(view);
                t();
                break;
            case 11:
                MultiCategoryRecentlyBrowsedItemComponent multiCategoryRecentlyBrowsedItemComponent = (MultiCategoryRecentlyBrowsedItemComponent) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = multiCategoryRecentlyBrowsedItemComponent;
                this.x = -1L;
                multiCategoryRecentlyBrowsedItemComponent.setTag(null);
                K(view);
                t();
                break;
            case 12:
                MultiCategoryRecentlyBrowsedDynamicItemComponent multiCategoryRecentlyBrowsedDynamicItemComponent = (MultiCategoryRecentlyBrowsedDynamicItemComponent) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = multiCategoryRecentlyBrowsedDynamicItemComponent;
                this.x = -1L;
                multiCategoryRecentlyBrowsedDynamicItemComponent.setTag(null);
                K(view);
                t();
                break;
            case 13:
                MultiCategoryShoppingListItemComponent multiCategoryShoppingListItemComponent = (MultiCategoryShoppingListItemComponent) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = multiCategoryShoppingListItemComponent;
                this.x = -1L;
                multiCategoryShoppingListItemComponent.setTag(null);
                K(view);
                t();
                break;
            case 14:
                StealDealOpenItemV3Component stealDealOpenItemV3Component = (StealDealOpenItemV3Component) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(3, view, gVar);
                this.y = stealDealOpenItemV3Component;
                this.x = -1L;
                stealDealOpenItemV3Component.setTag(null);
                K(view);
                t();
                break;
            case 15:
                ThemedOpenItemV4ComponentPriceFirst themedOpenItemV4ComponentPriceFirst = (ThemedOpenItemV4ComponentPriceFirst) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(7, view, gVar);
                this.y = themedOpenItemV4ComponentPriceFirst;
                this.x = -1L;
                themedOpenItemV4ComponentPriceFirst.setTag(null);
                K(view);
                t();
                break;
            case 16:
                TopPicksComponent topPicksComponent = (TopPicksComponent) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = topPicksComponent;
                this.x = -1L;
                topPicksComponent.setTag(null);
                K(view);
                t();
                break;
            case 17:
                Object[] objArrX = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(6, view, gVar);
                this.x = -1L;
                VideoReelItemComponent videoReelItemComponent = (VideoReelItemComponent) objArrX[0];
                this.z = videoReelItemComponent;
                videoReelItemComponent.setTag(null);
                K(view);
                t();
                break;
            case 18:
                MultiCategoryYmallItemComponent multiCategoryYmallItemComponent = (MultiCategoryYmallItemComponent) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = multiCategoryYmallItemComponent;
                this.x = -1L;
                multiCategoryYmallItemComponent.setTag(null);
                K(view);
                t();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                MultiCategoryYmallDynamicItemComponent multiCategoryYmallDynamicItemComponent = (MultiCategoryYmallDynamicItemComponent) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = multiCategoryYmallDynamicItemComponent;
                this.x = -1L;
                multiCategoryYmallDynamicItemComponent.setTag(null);
                K(view);
                t();
                break;
            case 20:
                MultiCategoryYGTIItemComponent multiCategoryYGTIItemComponent = (MultiCategoryYGTIItemComponent) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = multiCategoryYGTIItemComponent;
                this.x = -1L;
                multiCategoryYGTIItemComponent.setTag(null);
                K(view);
                t();
                break;
            case 21:
                YGTIV2Component yGTIV2Component = (YGTIV2Component) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = yGTIV2Component;
                this.x = -1L;
                yGTIV2Component.setTag(null);
                K(view);
                t();
                break;
            case 22:
                ThreeColumnCardItemComponent threeColumnCardItemComponent = (ThreeColumnCardItemComponent) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = threeColumnCardItemComponent;
                this.x = -1L;
                threeColumnCardItemComponent.setTag(null);
                K(view);
                t();
                break;
            case 23:
                DealInfoCard dealInfoCard = (DealInfoCard) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = dealInfoCard;
                this.x = -1L;
                dealInfoCard.setTag(null);
                K(view);
                t();
                break;
            case 24:
                NearbyRxCardSingleItem nearbyRxCardSingleItem = (NearbyRxCardSingleItem) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = nearbyRxCardSingleItem;
                this.x = -1L;
                nearbyRxCardSingleItem.setTag(null);
                K(view);
                t();
                break;
            case 25:
                TextBanner textBanner = (TextBanner) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = textBanner;
                this.x = -1L;
                textBanner.setTag(null);
                K(view);
                t();
                break;
            case 26:
                TicketInfoCard ticketInfoCard = (TicketInfoCard) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = ticketInfoCard;
                this.x = -1L;
                ticketInfoCard.setTag(null);
                K(view);
                t();
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Object[] objArrX2 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(2, view, gVar);
                this.x = -1L;
                CompactMenuItem compactMenuItem = (CompactMenuItem) objArrX2[0];
                this.z = compactMenuItem;
                compactMenuItem.setTag(null);
                K(view);
                t();
                break;
            case 28:
                RecommendedDishFirstImmersiveCompactItemDefault recommendedDishFirstImmersiveCompactItemDefault = (RecommendedDishFirstImmersiveCompactItemDefault) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = recommendedDishFirstImmersiveCompactItemDefault;
                this.x = -1L;
                recommendedDishFirstImmersiveCompactItemDefault.setTag((Object) null);
                K(view);
                t();
                break;
            case 29:
                RecommendedDishFirstImmersiveCompactItemWithValueOffer recommendedDishFirstImmersiveCompactItemWithValueOffer = (RecommendedDishFirstImmersiveCompactItemWithValueOffer) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(3, view, gVar);
                this.y = recommendedDishFirstImmersiveCompactItemWithValueOffer;
                this.x = -1L;
                recommendedDishFirstImmersiveCompactItemWithValueOffer.setTag((Object) null);
                K(view);
                t();
                break;
            default:
                FullWidthHorizontalComponent fullWidthHorizontalComponent = (FullWidthHorizontalComponent) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                this.y = fullWidthHorizontalComponent;
                this.x = -1L;
                fullWidthHorizontalComponent.setTag(null);
                K(view);
                t();
                break;
        }
    }

    private final void A0() {
        long j2;
        in.swiggy.dls.componentkit.ticket.datamodels.b bVar;
        List<String> offers;
        CTA cta;
        CtaMetaInfo meta;
        String ctaTextColor;
        String footerText;
        String ctaText;
        String headerText;
        String value;
        String distanceString;
        String value2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.widget_item_ticket_info.e eVar = (in.swiggy.android.widget_item_ticket_info.e) this.z;
        long j3 = j2 & 3;
        if (j3 == 0 || eVar == null) {
            bVar = null;
        } else {
            String str = "";
            DinersoneRestaurantEntity dinersoneRestaurantEntity = eVar.f79418a;
            String strB0 = CollectionsKt.b0(dinersoneRestaurantEntity.getData().getCuisines(), null, null, null, new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(14), 31);
            String name = dinersoneRestaurantEntity.getData().getName();
            String str2 = name == null ? "" : name;
            Rating rating = dinersoneRestaurantEntity.getData().getRating();
            String str3 = (rating == null || (value2 = rating.getValue()) == null) ? "" : value2;
            String locality = dinersoneRestaurantEntity.getData().getLocality();
            String str4 = locality == null ? "" : locality;
            LocationInfo locationInfo = dinersoneRestaurantEntity.getData().getLocationInfo();
            String str5 = (locationInfo == null || (distanceString = locationInfo.getDistanceString()) == null) ? "" : distanceString;
            Boolean promoted = dinersoneRestaurantEntity.getData().getPromoted();
            boolean zBooleanValue = promoted != null ? promoted.booleanValue() : false;
            in.swiggy.android.mvvm.services.k kVar = eVar.f79422f;
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            int i2 = in.swiggy.android.widget_item_ticket_info.c.a11y_string_for_voucher_card;
            String name2 = dinersoneRestaurantEntity.getData().getName();
            if (name2 == null) {
                name2 = "";
            }
            String locality2 = dinersoneRestaurantEntity.getData().getLocality();
            if (locality2 == null) {
                locality2 = "";
            }
            Rating rating2 = dinersoneRestaurantEntity.getData().getRating();
            in.swiggy.dls.componentkit.ticket.datamodels.a aVar = new in.swiggy.dls.componentkit.ticket.datamodels.a(str2, str3, str4, str5, strB0, zBooleanValue, kVar.d(i2, name2, locality2, (rating2 == null || (value = rating2.getValue()) == null) ? "" : value, strB0), new in.swiggy.android.widget_item_ticket_info.d(eVar, 0));
            TicketInfo ticketInfo = dinersoneRestaurantEntity.getData().getTicketInfo();
            String str6 = (ticketInfo == null || (headerText = ticketInfo.getHeaderText()) == null) ? "" : headerText;
            TicketInfo ticketInfo2 = dinersoneRestaurantEntity.getData().getTicketInfo();
            String str7 = (ticketInfo2 == null || (ctaText = ticketInfo2.getCtaText()) == null) ? "" : ctaText;
            in.swiggy.android.widget_item_ticket_info.d dVar = new in.swiggy.android.widget_item_ticket_info.d(eVar, 1);
            TicketInfo ticketInfo3 = dinersoneRestaurantEntity.getData().getTicketInfo();
            if (ticketInfo3 == null || (offers = ticketInfo3.getOffers()) == null) {
                offers = EmptyList.f87280a;
            }
            List<String> list = offers;
            TicketInfo ticketInfo4 = dinersoneRestaurantEntity.getData().getTicketInfo();
            String str8 = (ticketInfo4 == null || (footerText = ticketInfo4.getFooterText()) == null) ? "" : footerText;
            TicketInfo ticketInfo5 = dinersoneRestaurantEntity.getData().getTicketInfo();
            CardThemeColor cardThemeColorA = in.swiggy.android.dlsutils.a.a(ticketInfo5 != null ? ticketInfo5.getBackgroundColor() : null, CardThemeColor.COLOR_BACKGROUND_PRIMARY);
            TicketInfo ticketInfo6 = dinersoneRestaurantEntity.getData().getTicketInfo();
            if (ticketInfo6 != null && (cta = ticketInfo6.getCta()) != null && (meta = cta.getMeta()) != null && (ctaTextColor = meta.getCtaTextColor()) != null) {
                str = ctaTextColor;
            }
            bVar = new in.swiggy.dls.componentkit.ticket.datamodels.b(aVar, new in.swiggy.dls.componentkit.ticket.datamodels.c(str6, str7, dVar, list, str8, cardThemeColorA, in.swiggy.android.dlsutils.e.c(str, "text_color_high_emphasis")));
        }
        if (j3 != 0) {
            ((TicketInfoCard) this.y).setDataModel(bVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    private final void B0() {
        long j2;
        int i2;
        Pair<? extends Spanned, String> pair;
        int iIntValue;
        in.swiggy.dls.componentkit.srp.b bVarP0;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.widgetitem.dishfirst.h hVar = (in.swiggy.android.widgetitem.dishfirst.h) this.y;
        int i3 = 0;
        in.swiggy.dls.componentkit.srp.b bVar = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                pair = null;
            } else {
                ObservableField observableField = hVar != null ? hVar.K : null;
                R(0, observableField);
                if (observableField != null) {
                    pair = (Pair) observableField.e();
                } else {
                    pair = null;
                }
            }
            if ((j2 & 12) == 0 || hVar == null) {
                iIntValue = 0;
                bVarP0 = null;
            } else {
                iIntValue = ((Number) hVar.E.getF87262a()).intValue();
                bVarP0 = hVar.P0();
            }
            if ((j2 & 14) != 0) {
                ObservableInt observableInt = hVar != null ? hVar.F : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                }
            }
            i2 = i3;
            i3 = iIntValue;
            bVar = bVarP0;
        } else {
            i2 = 0;
            pair = null;
        }
        if ((12 & j2) != 0) {
            ((CompactMenuItem) this.z).setMinHeight(i3);
            ((CompactMenuItem) this.z).setDataModel(bVar);
        }
        if ((j2 & 13) != 0) {
            ((CompactMenuItem) this.z).setUpdatePricing(pair);
        }
        if ((j2 & 14) != 0) {
            ((CompactMenuItem) this.z).setQuantity(i2);
        }
    }

    private final void G0() {
        long j2;
        int i2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.widgetitem.dishfirst.k kVar = (in.swiggy.android.widgetitem.dishfirst.k) this.z;
        in.swiggy.dls.componentkit.menuitem.c0 c0Var = null;
        int i3 = 0;
        if ((15 & j2) != 0) {
            int iB = ((j2 & 12) == 0 || kVar == null) ? 0 : kVar.b();
            if ((j2 & 13) != 0) {
                ObservableInt observableInt = kVar != null ? kVar.W1 : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableField observableFieldY0 = kVar != null ? kVar.Y0() : null;
                R(1, observableFieldY0);
                if (observableFieldY0 != null) {
                    c0Var = (in.swiggy.dls.componentkit.menuitem.c0) observableFieldY0.e();
                }
            }
            i2 = i3;
            i3 = iB;
        } else {
            i2 = 0;
        }
        if ((12 & j2) != 0) {
            com.facebook.appevents.c.k0((RecommendedDishFirstImmersiveCompactItemDefault) this.y, i3);
        }
        if ((j2 & 14) != 0) {
            ((RecommendedDishFirstImmersiveCompactItemDefault) this.y).setDataModel(c0Var);
        }
        if ((j2 & 13) != 0) {
            ((RecommendedDishFirstImmersiveCompactItemDefault) this.y).setQuantity(i2);
        }
    }

    private final boolean I0(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.x |= 32;
        }
        return true;
    }

    private final boolean J0(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.x |= 2;
        }
        return true;
    }

    private final boolean K0(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.x |= 2;
        }
        return true;
    }

    private final boolean L0(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.x |= 2;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:46:0x008e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:49:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    /* JADX WARN: Code duplicated, block: B:53:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00be  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:88:0x0100  */
    /* JADX WARN: Code duplicated, block: B:91:0x0107  */
    /* JADX WARN: Code duplicated, block: B:92:0x0113  */
    /* JADX WARN: Code duplicated, block: B:93:0x011c  */
    private final void Z() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        View.OnClickListener onClickListener;
        n0 n0Var;
        int i3;
        n0 n0VarF1;
        boolean z;
        int i4;
        boolean z2;
        in.swiggy.android.widget.instamart.item.kit.helpers.m mVar;
        boolean z3;
        int i5;
        int i6;
        n0 n0Var2;
        long j7;
        int i7;
        View.OnClickListener onClickListenerQ2;
        boolean z4;
        in.swiggy.android.widget.instamart.item.grid.viewModel.c cVar;
        in.swiggy.android.widget.instamart.item.kit.helpers.d dVar;
        TrackableObservableBoolean trackableObservableBoolean;
        TrackableObservableField trackableObservableField;
        ObservableBoolean observableBoolean;
        in.swiggy.android.widget.instamart.item.kit.model.a aVar;
        long j8;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        h1 h1Var = (h1) this.z;
        if ((255 & j2) != 0) {
            if ((j2 & 193) == 0) {
                i5 = 0;
            } else {
                ObservableInt observableInt = h1Var != null ? h1Var.C : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i5 = observableInt.b;
                } else {
                    i5 = 0;
                }
            }
            if ((j2 & 194) == 0) {
                i6 = 0;
            } else {
                ObservableInt observableInt2 = h1Var != null ? h1Var.q : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i6 = observableInt2.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 196) != 0) {
                ObservableField observableField = h1Var != null ? h1Var.U : null;
                j5 = 224;
                R(2, observableField);
                n0Var2 = observableField != null ? (n0) observableField.e() : null;
                j7 = j2 & 192;
                if (j7 != 0) {
                    if (h1Var != null) {
                        n0VarF1 = h1Var.F1();
                        j6 = 208;
                        aVar = h1Var.M;
                        onClickListenerQ2 = h1Var.q2();
                    } else {
                        j6 = 208;
                        n0VarF1 = null;
                        aVar = null;
                        onClickListenerQ2 = null;
                    }
                    if (aVar != null) {
                        i7 = aVar.f74440e;
                    } else {
                        i7 = 0;
                    }
                    if (i7 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (j7 != 0) {
                        if (z3) {
                            j8 = 512;
                        } else {
                            j8 = 256;
                        }
                        j2 |= j8;
                    }
                } else {
                    j6 = 208;
                    n0VarF1 = null;
                    i7 = 0;
                    onClickListenerQ2 = null;
                    z3 = false;
                }
                if ((j2 & 200) != 0) {
                    if (h1Var != null) {
                        observableBoolean = h1Var.r;
                    } else {
                        observableBoolean = null;
                    }
                    j3 = 200;
                    R(3, observableBoolean);
                    z4 = observableBoolean != null ? observableBoolean.b : false;
                    if ((240 & j2) != 0) {
                        if (h1Var != null) {
                            cVar = h1Var.u;
                        } else {
                            cVar = null;
                        }
                        if (cVar != null) {
                            dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get();
                        } else {
                            dVar = null;
                        }
                        if ((j2 & j6) != 0) {
                            if (dVar != null) {
                                trackableObservableField = dVar.f74389c;
                            } else {
                                trackableObservableField = null;
                            }
                            j4 = 192;
                            R(4, trackableObservableField);
                            mVar = trackableObservableField != null ? (in.swiggy.android.widget.instamart.item.kit.helpers.m) trackableObservableField.b : null;
                            if ((j2 & j5) == 0) {
                                int i8 = i5;
                                n0Var = n0Var2;
                                i2 = i6;
                                onClickListener = onClickListenerQ2;
                                i4 = i7;
                                z = z4;
                                i3 = i8;
                                z2 = false;
                            } else {
                                if (dVar != null) {
                                    trackableObservableBoolean = dVar.b;
                                } else {
                                    trackableObservableBoolean = null;
                                }
                                R(5, trackableObservableBoolean);
                                if (trackableObservableBoolean != null) {
                                    z2 = trackableObservableBoolean.b;
                                    int i9 = i5;
                                    n0Var = n0Var2;
                                    i2 = i6;
                                    onClickListener = onClickListenerQ2;
                                    i4 = i7;
                                    z = z4;
                                    i3 = i9;
                                } else {
                                    int i10 = i5;
                                    n0Var = n0Var2;
                                    i2 = i6;
                                    onClickListener = onClickListenerQ2;
                                    i4 = i7;
                                    z = z4;
                                    i3 = i10;
                                    z2 = false;
                                }
                            }
                        } else {
                            j4 = 192;
                        }
                        if ((j2 & j5) == 0) {
                            int i11 = i5;
                            n0Var = n0Var2;
                            i2 = i6;
                            onClickListener = onClickListenerQ2;
                            i4 = i7;
                            z = z4;
                            i3 = i11;
                            z2 = false;
                        } else {
                            if (dVar != null) {
                                trackableObservableBoolean = dVar.b;
                            } else {
                                trackableObservableBoolean = null;
                            }
                            R(5, trackableObservableBoolean);
                            if (trackableObservableBoolean != null) {
                                z2 = trackableObservableBoolean.b;
                                int i12 = i5;
                                n0Var = n0Var2;
                                i2 = i6;
                                onClickListener = onClickListenerQ2;
                                i4 = i7;
                                z = z4;
                                i3 = i12;
                            } else {
                                int i13 = i5;
                                n0Var = n0Var2;
                                i2 = i6;
                                onClickListener = onClickListenerQ2;
                                i4 = i7;
                                z = z4;
                                i3 = i13;
                                z2 = false;
                            }
                        }
                    } else {
                        j4 = 192;
                        int i14 = i5;
                        n0Var = n0Var2;
                        i2 = i6;
                        onClickListener = onClickListenerQ2;
                        i4 = i7;
                        z = z4;
                        i3 = i14;
                        z2 = false;
                        mVar = null;
                    }
                } else {
                    j3 = 200;
                }
                if ((240 & j2) != 0) {
                    if (h1Var != null) {
                        cVar = h1Var.u;
                    } else {
                        cVar = null;
                    }
                    if (cVar != null) {
                        dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get();
                    } else {
                        dVar = null;
                    }
                    if ((j2 & j6) != 0) {
                        if (dVar != null) {
                            trackableObservableField = dVar.f74389c;
                        } else {
                            trackableObservableField = null;
                        }
                        j4 = 192;
                        R(4, trackableObservableField);
                        if (trackableObservableField != null) {
                        }
                        if ((j2 & j5) == 0) {
                            int i15 = i5;
                            n0Var = n0Var2;
                            i2 = i6;
                            onClickListener = onClickListenerQ2;
                            i4 = i7;
                            z = z4;
                            i3 = i15;
                            z2 = false;
                        } else {
                            if (dVar != null) {
                                trackableObservableBoolean = dVar.b;
                            } else {
                                trackableObservableBoolean = null;
                            }
                            R(5, trackableObservableBoolean);
                            if (trackableObservableBoolean != null) {
                                z2 = trackableObservableBoolean.b;
                                int i16 = i5;
                                n0Var = n0Var2;
                                i2 = i6;
                                onClickListener = onClickListenerQ2;
                                i4 = i7;
                                z = z4;
                                i3 = i16;
                            } else {
                                int i17 = i5;
                                n0Var = n0Var2;
                                i2 = i6;
                                onClickListener = onClickListenerQ2;
                                i4 = i7;
                                z = z4;
                                i3 = i17;
                                z2 = false;
                            }
                        }
                    } else {
                        j4 = 192;
                    }
                    if ((j2 & j5) == 0) {
                        int i18 = i5;
                        n0Var = n0Var2;
                        i2 = i6;
                        onClickListener = onClickListenerQ2;
                        i4 = i7;
                        z = z4;
                        i3 = i18;
                        z2 = false;
                    } else {
                        if (dVar != null) {
                            trackableObservableBoolean = dVar.b;
                        } else {
                            trackableObservableBoolean = null;
                        }
                        R(5, trackableObservableBoolean);
                        if (trackableObservableBoolean != null) {
                            z2 = trackableObservableBoolean.b;
                            int i19 = i5;
                            n0Var = n0Var2;
                            i2 = i6;
                            onClickListener = onClickListenerQ2;
                            i4 = i7;
                            z = z4;
                            i3 = i19;
                        } else {
                            int i110 = i5;
                            n0Var = n0Var2;
                            i2 = i6;
                            onClickListener = onClickListenerQ2;
                            i4 = i7;
                            z = z4;
                            i3 = i110;
                            z2 = false;
                        }
                    }
                } else {
                    j4 = 192;
                    int i111 = i5;
                    n0Var = n0Var2;
                    i2 = i6;
                    onClickListener = onClickListenerQ2;
                    i4 = i7;
                    z = z4;
                    i3 = i111;
                    z2 = false;
                    mVar = null;
                }
            } else {
                j5 = 224;
            }
            j7 = j2 & 192;
            if (j7 != 0) {
                if (h1Var != null) {
                    n0VarF1 = h1Var.F1();
                    j6 = 208;
                    aVar = h1Var.M;
                    onClickListenerQ2 = h1Var.q2();
                } else {
                    j6 = 208;
                    n0VarF1 = null;
                    aVar = null;
                    onClickListenerQ2 = null;
                }
                if (aVar != null) {
                    i7 = aVar.f74440e;
                } else {
                    i7 = 0;
                }
                if (i7 > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (j7 != 0) {
                    if (z3) {
                        j8 = 512;
                    } else {
                        j8 = 256;
                    }
                    j2 |= j8;
                }
            } else {
                j6 = 208;
                n0VarF1 = null;
                i7 = 0;
                onClickListenerQ2 = null;
                z3 = false;
            }
            if ((j2 & 200) != 0) {
                if (h1Var != null) {
                    observableBoolean = h1Var.r;
                } else {
                    observableBoolean = null;
                }
                j3 = 200;
                R(3, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((240 & j2) != 0) {
                    if (h1Var != null) {
                        cVar = h1Var.u;
                    } else {
                        cVar = null;
                    }
                    if (cVar != null) {
                        dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get();
                    } else {
                        dVar = null;
                    }
                    if ((j2 & j6) != 0) {
                        if (dVar != null) {
                            trackableObservableField = dVar.f74389c;
                        } else {
                            trackableObservableField = null;
                        }
                        j4 = 192;
                        R(4, trackableObservableField);
                        if (trackableObservableField != null) {
                        }
                        if ((j2 & j5) == 0) {
                            int i112 = i5;
                            n0Var = n0Var2;
                            i2 = i6;
                            onClickListener = onClickListenerQ2;
                            i4 = i7;
                            z = z4;
                            i3 = i112;
                            z2 = false;
                        } else {
                            if (dVar != null) {
                                trackableObservableBoolean = dVar.b;
                            } else {
                                trackableObservableBoolean = null;
                            }
                            R(5, trackableObservableBoolean);
                            if (trackableObservableBoolean != null) {
                                z2 = trackableObservableBoolean.b;
                                int i113 = i5;
                                n0Var = n0Var2;
                                i2 = i6;
                                onClickListener = onClickListenerQ2;
                                i4 = i7;
                                z = z4;
                                i3 = i113;
                            } else {
                                int i114 = i5;
                                n0Var = n0Var2;
                                i2 = i6;
                                onClickListener = onClickListenerQ2;
                                i4 = i7;
                                z = z4;
                                i3 = i114;
                                z2 = false;
                            }
                        }
                    } else {
                        j4 = 192;
                    }
                    if ((j2 & j5) == 0) {
                        int i115 = i5;
                        n0Var = n0Var2;
                        i2 = i6;
                        onClickListener = onClickListenerQ2;
                        i4 = i7;
                        z = z4;
                        i3 = i115;
                        z2 = false;
                    } else {
                        if (dVar != null) {
                            trackableObservableBoolean = dVar.b;
                        } else {
                            trackableObservableBoolean = null;
                        }
                        R(5, trackableObservableBoolean);
                        if (trackableObservableBoolean != null) {
                            z2 = trackableObservableBoolean.b;
                            int i116 = i5;
                            n0Var = n0Var2;
                            i2 = i6;
                            onClickListener = onClickListenerQ2;
                            i4 = i7;
                            z = z4;
                            i3 = i116;
                        } else {
                            int i117 = i5;
                            n0Var = n0Var2;
                            i2 = i6;
                            onClickListener = onClickListenerQ2;
                            i4 = i7;
                            z = z4;
                            i3 = i117;
                            z2 = false;
                        }
                    }
                } else {
                    j4 = 192;
                    int i118 = i5;
                    n0Var = n0Var2;
                    i2 = i6;
                    onClickListener = onClickListenerQ2;
                    i4 = i7;
                    z = z4;
                    i3 = i118;
                    z2 = false;
                    mVar = null;
                }
            } else {
                j3 = 200;
            }
            if ((240 & j2) != 0) {
                if (h1Var != null) {
                    cVar = h1Var.u;
                } else {
                    cVar = null;
                }
                if (cVar != null) {
                    dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get();
                } else {
                    dVar = null;
                }
                if ((j2 & j6) != 0) {
                    if (dVar != null) {
                        trackableObservableField = dVar.f74389c;
                    } else {
                        trackableObservableField = null;
                    }
                    j4 = 192;
                    R(4, trackableObservableField);
                    if (trackableObservableField != null) {
                    }
                    if ((j2 & j5) == 0) {
                        int i119 = i5;
                        n0Var = n0Var2;
                        i2 = i6;
                        onClickListener = onClickListenerQ2;
                        i4 = i7;
                        z = z4;
                        i3 = i119;
                        z2 = false;
                    } else {
                        if (dVar != null) {
                            trackableObservableBoolean = dVar.b;
                        } else {
                            trackableObservableBoolean = null;
                        }
                        R(5, trackableObservableBoolean);
                        if (trackableObservableBoolean != null) {
                            z2 = trackableObservableBoolean.b;
                            int i1110 = i5;
                            n0Var = n0Var2;
                            i2 = i6;
                            onClickListener = onClickListenerQ2;
                            i4 = i7;
                            z = z4;
                            i3 = i1110;
                        } else {
                            int i1111 = i5;
                            n0Var = n0Var2;
                            i2 = i6;
                            onClickListener = onClickListenerQ2;
                            i4 = i7;
                            z = z4;
                            i3 = i1111;
                            z2 = false;
                        }
                    }
                } else {
                    j4 = 192;
                }
                if ((j2 & j5) == 0) {
                    int i1112 = i5;
                    n0Var = n0Var2;
                    i2 = i6;
                    onClickListener = onClickListenerQ2;
                    i4 = i7;
                    z = z4;
                    i3 = i1112;
                    z2 = false;
                } else {
                    if (dVar != null) {
                        trackableObservableBoolean = dVar.b;
                    } else {
                        trackableObservableBoolean = null;
                    }
                    R(5, trackableObservableBoolean);
                    if (trackableObservableBoolean != null) {
                        z2 = trackableObservableBoolean.b;
                        int i1113 = i5;
                        n0Var = n0Var2;
                        i2 = i6;
                        onClickListener = onClickListenerQ2;
                        i4 = i7;
                        z = z4;
                        i3 = i1113;
                    } else {
                        int i1114 = i5;
                        n0Var = n0Var2;
                        i2 = i6;
                        onClickListener = onClickListenerQ2;
                        i4 = i7;
                        z = z4;
                        i3 = i1114;
                        z2 = false;
                    }
                }
            } else {
                j4 = 192;
                int i1115 = i5;
                n0Var = n0Var2;
                i2 = i6;
                onClickListener = onClickListenerQ2;
                i4 = i7;
                z = z4;
                i3 = i1115;
                z2 = false;
                mVar = null;
            }
        } else {
            j3 = 200;
            j4 = 192;
            j5 = 224;
            j6 = 208;
            i2 = 0;
            onClickListener = null;
            n0Var = null;
            i3 = 0;
            n0VarF1 = null;
            z = false;
            i4 = 0;
            z2 = false;
            mVar = null;
            z3 = false;
        }
        long j9 = j2 & j4;
        if (j9 == 0) {
            i4 = 0;
        } else if (!z3) {
            i4 = -1;
        }
        if (j9 != 0) {
            com.facebook.appevents.c.k0((OpenItemV3Component) this.y, i4);
            ((OpenItemV3Component) this.y).setOnClickListener(onClickListener);
            ((OpenItemV3Component) this.y).setDataModel(n0VarF1);
        }
        if ((j2 & j3) != 0) {
            ((OpenItemV3Component) this.y).b(z);
        }
        if ((j2 & 194) != 0) {
            ((OpenItemV3Component) this.y).setQuantity(i2);
        }
        if ((j2 & j5) != 0) {
            ((OpenItemV3Component) this.y).setFavorite(z2);
        }
        if ((j2 & j6) != 0) {
            com.google.android.gms.ads.y.T((OpenItemV3Component) this.y, mVar);
        }
        if ((j2 & 196) != 0) {
            ((OpenItemV3Component) this.y).setUpdatedDataModel(n0Var);
        }
        if ((j2 & 193) != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.U((OpenItemV3Component) this.y, h1Var, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0126  */
    /* JADX WARN: Code duplicated, block: B:104:0x0134  */
    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x0085  */
    /* JADX WARN: Code duplicated, block: B:43:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0090  */
    /* JADX WARN: Code duplicated, block: B:46:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0096  */
    /* JADX WARN: Code duplicated, block: B:49:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x009c  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:87:0x0104  */
    /* JADX WARN: Code duplicated, block: B:90:0x010c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0111  */
    /* JADX WARN: Code duplicated, block: B:95:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x011c  */
    /* JADX WARN: Code duplicated, block: B:97:0x011f  */
    private final void a0() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        n0 n0Var;
        n0 n0Var2;
        int i3;
        in.swiggy.android.commons.utils.l lVar;
        boolean z;
        in.swiggy.android.widget.instamart.item.grid.viewModel.v vVar;
        int i4;
        in.swiggy.android.widget.instamart.item.kit.helpers.m mVar;
        boolean z2;
        boolean z3;
        int i5;
        int i6;
        long j7;
        int i7;
        n0 n0VarY2;
        boolean z4;
        in.swiggy.android.widget.instamart.item.grid.viewModel.c cVar;
        in.swiggy.android.widget.instamart.item.kit.helpers.d dVar;
        TrackableObservableBoolean trackableObservableBoolean;
        TrackableObservableField trackableObservableField;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        in.swiggy.android.widget.instamart.item.kit.model.a aVar;
        long j8;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        q1 q1Var = (q1) this.z;
        if ((511 & j2) != 0) {
            if ((j2 & 385) == 0) {
                i5 = 0;
            } else {
                ObservableInt observableInt = q1Var != null ? q1Var.C : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i5 = observableInt.b;
                } else {
                    i5 = 0;
                }
            }
            if ((j2 & 386) == 0) {
                i6 = 0;
            } else {
                ObservableInt observableInt2 = q1Var != null ? q1Var.q : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i6 = observableInt2.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 388) != 0) {
                ObservableField observableField2 = q1Var != null ? q1Var.U : null;
                j5 = 416;
                R(2, observableField2);
                n0 n0Var3 = observableField2 != null ? (n0) observableField2.e() : null;
                j7 = j2 & 384;
                i7 = 3;
                if (j7 != 0) {
                    if (q1Var != null) {
                        n0VarY2 = q1Var.y2();
                        j6 = 400;
                        aVar = q1Var.M;
                        vVar = new in.swiggy.android.widget.instamart.item.grid.viewModel.v(q1Var, i7);
                    } else {
                        j6 = 400;
                        aVar = null;
                        vVar = null;
                        n0VarY2 = null;
                    }
                    if (aVar != null) {
                        i4 = aVar.f74440e;
                    } else {
                        i4 = 0;
                    }
                    if (i4 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (j7 != 0) {
                        if (z3) {
                            j8 = FileUtils.ONE_KB;
                        } else {
                            j8 = 512;
                        }
                        j2 |= j8;
                    }
                } else {
                    j6 = 400;
                    i4 = 0;
                    vVar = null;
                    z3 = false;
                    n0VarY2 = null;
                }
                if ((j2 & 392) == 0) {
                    z4 = false;
                } else {
                    if (q1Var != null) {
                        observableBoolean = q1Var.r;
                    } else {
                        observableBoolean = null;
                    }
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j2 & 448) != 0) {
                    if (q1Var != null) {
                        observableField = q1Var.g1;
                    } else {
                        observableField = null;
                    }
                    j3 = 448;
                    R(6, observableField);
                    lVar = observableField != null ? (in.swiggy.android.commons.utils.l) observableField.e() : null;
                    if ((432 & j2) != 0) {
                        if (q1Var != null) {
                            cVar = q1Var.u;
                        } else {
                            cVar = null;
                        }
                        if (cVar != null) {
                            dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get();
                        } else {
                            dVar = null;
                        }
                        if ((j2 & j6) != 0) {
                            if (dVar != null) {
                                trackableObservableField = dVar.f74389c;
                            } else {
                                trackableObservableField = null;
                            }
                            j4 = 392;
                            R(4, trackableObservableField);
                            mVar = trackableObservableField != null ? (in.swiggy.android.widget.instamart.item.kit.helpers.m) trackableObservableField.b : null;
                            if ((j2 & j5) != 0) {
                                if (dVar != null) {
                                    trackableObservableBoolean = dVar.b;
                                } else {
                                    trackableObservableBoolean = null;
                                }
                                R(5, trackableObservableBoolean);
                                if (trackableObservableBoolean != null) {
                                    z2 = trackableObservableBoolean.b;
                                    i4 = i4;
                                }
                                z = z4;
                                i3 = i5;
                                n0Var2 = n0Var3;
                                i2 = i6;
                                n0Var = n0VarY2;
                            }
                        } else {
                            j4 = 392;
                        }
                        if ((j2 & j5) != 0) {
                            if (dVar != null) {
                                trackableObservableBoolean = dVar.b;
                            } else {
                                trackableObservableBoolean = null;
                            }
                            R(5, trackableObservableBoolean);
                            if (trackableObservableBoolean != null) {
                                z2 = trackableObservableBoolean.b;
                                i4 = i4;
                            }
                            z = z4;
                            i3 = i5;
                            n0Var2 = n0Var3;
                            i2 = i6;
                            n0Var = n0VarY2;
                        }
                    } else {
                        j4 = 392;
                        mVar = null;
                    }
                    z2 = false;
                    z = z4;
                    i3 = i5;
                    n0Var2 = n0Var3;
                    i2 = i6;
                    n0Var = n0VarY2;
                } else {
                    j3 = 448;
                }
                if ((432 & j2) != 0) {
                    if (q1Var != null) {
                        cVar = q1Var.u;
                    } else {
                        cVar = null;
                    }
                    if (cVar != null) {
                        dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get();
                    } else {
                        dVar = null;
                    }
                    if ((j2 & j6) != 0) {
                        if (dVar != null) {
                            trackableObservableField = dVar.f74389c;
                        } else {
                            trackableObservableField = null;
                        }
                        j4 = 392;
                        R(4, trackableObservableField);
                        if (trackableObservableField != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (dVar != null) {
                                trackableObservableBoolean = dVar.b;
                            } else {
                                trackableObservableBoolean = null;
                            }
                            R(5, trackableObservableBoolean);
                            if (trackableObservableBoolean != null) {
                                z2 = trackableObservableBoolean.b;
                                i4 = i4;
                            }
                            z = z4;
                            i3 = i5;
                            n0Var2 = n0Var3;
                            i2 = i6;
                            n0Var = n0VarY2;
                        }
                    } else {
                        j4 = 392;
                    }
                    if ((j2 & j5) != 0) {
                        if (dVar != null) {
                            trackableObservableBoolean = dVar.b;
                        } else {
                            trackableObservableBoolean = null;
                        }
                        R(5, trackableObservableBoolean);
                        if (trackableObservableBoolean != null) {
                            z2 = trackableObservableBoolean.b;
                            i4 = i4;
                        }
                        z = z4;
                        i3 = i5;
                        n0Var2 = n0Var3;
                        i2 = i6;
                        n0Var = n0VarY2;
                    }
                } else {
                    j4 = 392;
                    mVar = null;
                }
                z2 = false;
                z = z4;
                i3 = i5;
                n0Var2 = n0Var3;
                i2 = i6;
                n0Var = n0VarY2;
            } else {
                j5 = 416;
            }
            j7 = j2 & 384;
            i7 = 3;
            if (j7 != 0) {
                if (q1Var != null) {
                    n0VarY2 = q1Var.y2();
                    j6 = 400;
                    aVar = q1Var.M;
                    vVar = new in.swiggy.android.widget.instamart.item.grid.viewModel.v(q1Var, i7);
                } else {
                    j6 = 400;
                    aVar = null;
                    vVar = null;
                    n0VarY2 = null;
                }
                if (aVar != null) {
                    i4 = aVar.f74440e;
                } else {
                    i4 = 0;
                }
                if (i4 > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (j7 != 0) {
                    if (z3) {
                        j8 = FileUtils.ONE_KB;
                    } else {
                        j8 = 512;
                    }
                    j2 |= j8;
                }
            } else {
                j6 = 400;
                i4 = 0;
                vVar = null;
                z3 = false;
                n0VarY2 = null;
            }
            if ((j2 & 392) == 0) {
                z4 = false;
            } else {
                if (q1Var != null) {
                    observableBoolean = q1Var.r;
                } else {
                    observableBoolean = null;
                }
                R(3, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                } else {
                    z4 = false;
                }
            }
            if ((j2 & 448) != 0) {
                if (q1Var != null) {
                    observableField = q1Var.g1;
                } else {
                    observableField = null;
                }
                j3 = 448;
                R(6, observableField);
                if (observableField != null) {
                }
                if ((432 & j2) != 0) {
                    if (q1Var != null) {
                        cVar = q1Var.u;
                    } else {
                        cVar = null;
                    }
                    if (cVar != null) {
                        dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get();
                    } else {
                        dVar = null;
                    }
                    if ((j2 & j6) != 0) {
                        if (dVar != null) {
                            trackableObservableField = dVar.f74389c;
                        } else {
                            trackableObservableField = null;
                        }
                        j4 = 392;
                        R(4, trackableObservableField);
                        if (trackableObservableField != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (dVar != null) {
                                trackableObservableBoolean = dVar.b;
                            } else {
                                trackableObservableBoolean = null;
                            }
                            R(5, trackableObservableBoolean);
                            if (trackableObservableBoolean != null) {
                                z2 = trackableObservableBoolean.b;
                                i4 = i4;
                            }
                            z = z4;
                            i3 = i5;
                            n0Var2 = n0Var3;
                            i2 = i6;
                            n0Var = n0VarY2;
                        }
                    } else {
                        j4 = 392;
                    }
                    if ((j2 & j5) != 0) {
                        if (dVar != null) {
                            trackableObservableBoolean = dVar.b;
                        } else {
                            trackableObservableBoolean = null;
                        }
                        R(5, trackableObservableBoolean);
                        if (trackableObservableBoolean != null) {
                            z2 = trackableObservableBoolean.b;
                            i4 = i4;
                        }
                        z = z4;
                        i3 = i5;
                        n0Var2 = n0Var3;
                        i2 = i6;
                        n0Var = n0VarY2;
                    }
                } else {
                    j4 = 392;
                    mVar = null;
                }
                z2 = false;
                z = z4;
                i3 = i5;
                n0Var2 = n0Var3;
                i2 = i6;
                n0Var = n0VarY2;
            } else {
                j3 = 448;
            }
            if ((432 & j2) != 0) {
                if (q1Var != null) {
                    cVar = q1Var.u;
                } else {
                    cVar = null;
                }
                if (cVar != null) {
                    dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get();
                } else {
                    dVar = null;
                }
                if ((j2 & j6) != 0) {
                    if (dVar != null) {
                        trackableObservableField = dVar.f74389c;
                    } else {
                        trackableObservableField = null;
                    }
                    j4 = 392;
                    R(4, trackableObservableField);
                    if (trackableObservableField != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (dVar != null) {
                            trackableObservableBoolean = dVar.b;
                        } else {
                            trackableObservableBoolean = null;
                        }
                        R(5, trackableObservableBoolean);
                        if (trackableObservableBoolean != null) {
                            z2 = trackableObservableBoolean.b;
                            i4 = i4;
                        }
                        z = z4;
                        i3 = i5;
                        n0Var2 = n0Var3;
                        i2 = i6;
                        n0Var = n0VarY2;
                    }
                } else {
                    j4 = 392;
                }
                if ((j2 & j5) != 0) {
                    if (dVar != null) {
                        trackableObservableBoolean = dVar.b;
                    } else {
                        trackableObservableBoolean = null;
                    }
                    R(5, trackableObservableBoolean);
                    if (trackableObservableBoolean != null) {
                        z2 = trackableObservableBoolean.b;
                        i4 = i4;
                    }
                    z = z4;
                    i3 = i5;
                    n0Var2 = n0Var3;
                    i2 = i6;
                    n0Var = n0VarY2;
                }
            } else {
                j4 = 392;
                mVar = null;
            }
            z2 = false;
            z = z4;
            i3 = i5;
            n0Var2 = n0Var3;
            i2 = i6;
            n0Var = n0VarY2;
        } else {
            j3 = 448;
            j4 = 392;
            j5 = 416;
            j6 = 400;
            i2 = 0;
            n0Var = null;
            n0Var2 = null;
            i3 = 0;
            lVar = null;
            z = false;
            vVar = null;
            i4 = 0;
            mVar = null;
            z2 = false;
            z3 = false;
        }
        long j9 = j2 & 384;
        if (j9 == 0) {
            i4 = 0;
        } else if (!z3) {
            i4 = -1;
        }
        if (j9 != 0) {
            com.facebook.appevents.c.k0((OpenItemV4Component) this.y, i4);
            ((OpenItemV4Component) this.y).setOnClickListener(vVar);
            ((OpenItemV4Component) this.y).setDataModel(n0Var);
        }
        if ((j2 & j4) != 0) {
            ((OpenItemV4Component) this.y).b(z);
        }
        if ((j2 & 386) != 0) {
            ((OpenItemV4Component) this.y).setQuantity(i2);
        }
        if ((j2 & j5) != 0) {
            ((OpenItemV4Component) this.y).setFavorite(z2);
        }
        if ((j2 & j6) != 0) {
            com.google.android.gms.ads.y.T((OpenItemV4Component) this.y, mVar);
        }
        if ((j2 & j3) != 0) {
            ((OpenItemV4Component) this.y).setSwitchItemAnimationEvent(lVar);
        }
        if ((j2 & 388) != 0) {
            ((OpenItemV4Component) this.y).setUpdatedDataModel(n0Var2);
        }
        if ((j2 & 385) != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.U((OpenItemV4Component) this.y, q1Var, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0134  */
    /* JADX WARN: Code duplicated, block: B:105:0x015b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x015e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0160  */
    /* JADX WARN: Code duplicated, block: B:110:0x0163  */
    /* JADX WARN: Code duplicated, block: B:113:0x017e  */
    /* JADX WARN: Code duplicated, block: B:116:0x018b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0198  */
    /* JADX WARN: Code duplicated, block: B:122:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:125:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:128:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:131:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0068  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:88:0x0107  */
    /* JADX WARN: Code duplicated, block: B:89:0x010c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0117  */
    /* JADX WARN: Code duplicated, block: B:95:0x011a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0121  */
    /* JADX WARN: Code duplicated, block: B:99:0x012c  */
    private final void c0() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        boolean z3;
        n0 n0Var;
        n0 n0Var2;
        in.swiggy.android.commons.utils.l lVar;
        in.swiggy.android.widget.instamart.item.grid.viewModel.v vVar;
        in.swiggy.android.widget.instamart.item.kit.helpers.m mVar;
        long j7;
        int i5;
        int i6;
        n0 n0Var3;
        n0 n0VarY2;
        boolean z4;
        in.swiggy.android.widget.instamart.item.grid.viewModel.c cVar;
        in.swiggy.android.widget.instamart.item.kit.helpers.d dVar;
        TrackableObservableBoolean trackableObservableBoolean;
        TrackableObservableField trackableObservableField;
        in.swiggy.android.widget.instamart.item.kit.model.a aVar;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        m1 m1Var = (m1) this.z;
        long j8 = 384;
        if ((511 & j2) != 0) {
            if ((j2 & 385) == 0) {
                i5 = 0;
            } else {
                ObservableInt observableInt = m1Var != null ? m1Var.C : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i5 = observableInt.b;
                } else {
                    i5 = 0;
                }
            }
            j4 = 416;
            if ((j2 & 386) == 0) {
                i6 = 0;
            } else {
                ObservableInt observableInt2 = m1Var != null ? m1Var.q : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i6 = observableInt2.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 388) == 0) {
                n0Var3 = null;
            } else {
                ObservableField observableField = m1Var != null ? m1Var.U : null;
                R(2, observableField);
                if (observableField != null) {
                    n0Var3 = (n0) observableField.e();
                } else {
                    n0Var3 = null;
                }
            }
            long j9 = j2 & 384;
            j5 = 400;
            int i7 = 3;
            if (j9 != 0) {
                if (m1Var != null) {
                    n0VarY2 = m1Var.y2();
                    j6 = 448;
                    aVar = m1Var.M;
                    vVar = new in.swiggy.android.widget.instamart.item.grid.viewModel.v(m1Var, i7);
                } else {
                    j6 = 448;
                    n0VarY2 = null;
                    aVar = null;
                    vVar = null;
                }
                i4 = aVar != null ? aVar.f74440e : 0;
                z3 = i4 > 0;
                if (j9 != 0) {
                    j2 |= z3 ? FileUtils.ONE_KB : 512L;
                }
            } else {
                j6 = 448;
                i4 = 0;
                z3 = false;
                n0VarY2 = null;
                vVar = null;
            }
            if ((j2 & 392) == 0) {
                z4 = false;
            } else {
                ObservableBoolean observableBoolean = m1Var != null ? m1Var.r : null;
                R(3, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                } else {
                    z4 = false;
                }
            }
            if ((j2 & j6) != 0) {
                ObservableField observableField2 = m1Var != null ? m1Var.g1 : null;
                j3 = 392;
                R(6, observableField2);
                lVar = observableField2 != null ? (in.swiggy.android.commons.utils.l) observableField2.e() : null;
                if ((432 & j2) != 0) {
                    if (m1Var != null) {
                        cVar = m1Var.u;
                    } else {
                        cVar = null;
                    }
                    if (cVar != null) {
                        dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get();
                    } else {
                        dVar = null;
                    }
                    if ((j2 & 400) != 0) {
                        if (dVar != null) {
                            trackableObservableField = dVar.f74389c;
                        } else {
                            trackableObservableField = null;
                        }
                        j8 = 384;
                        R(4, trackableObservableField);
                        mVar = trackableObservableField != null ? (in.swiggy.android.widget.instamart.item.kit.helpers.m) trackableObservableField.b : null;
                        if ((j2 & 416) == 0) {
                            int i8 = i5;
                            n0Var2 = n0Var3;
                            n0Var = n0VarY2;
                            z = z4;
                            i3 = i6;
                            i2 = i8;
                            z2 = false;
                        } else {
                            if (dVar != null) {
                                trackableObservableBoolean = dVar.b;
                            } else {
                                trackableObservableBoolean = null;
                            }
                            R(5, trackableObservableBoolean);
                            if (trackableObservableBoolean != null) {
                                z2 = trackableObservableBoolean.b;
                                int i9 = i5;
                                n0Var2 = n0Var3;
                                n0Var = n0VarY2;
                                z = z4;
                                i3 = i6;
                                i2 = i9;
                            } else {
                                int i10 = i5;
                                n0Var2 = n0Var3;
                                n0Var = n0VarY2;
                                z = z4;
                                i3 = i6;
                                i2 = i10;
                                z2 = false;
                            }
                        }
                    } else {
                        j8 = 384;
                    }
                    if ((j2 & 416) == 0) {
                        int i11 = i5;
                        n0Var2 = n0Var3;
                        n0Var = n0VarY2;
                        z = z4;
                        i3 = i6;
                        i2 = i11;
                        z2 = false;
                    } else {
                        if (dVar != null) {
                            trackableObservableBoolean = dVar.b;
                        } else {
                            trackableObservableBoolean = null;
                        }
                        R(5, trackableObservableBoolean);
                        if (trackableObservableBoolean != null) {
                            z2 = trackableObservableBoolean.b;
                            int i12 = i5;
                            n0Var2 = n0Var3;
                            n0Var = n0VarY2;
                            z = z4;
                            i3 = i6;
                            i2 = i12;
                        } else {
                            int i13 = i5;
                            n0Var2 = n0Var3;
                            n0Var = n0VarY2;
                            z = z4;
                            i3 = i6;
                            i2 = i13;
                            z2 = false;
                        }
                    }
                } else {
                    int i14 = i5;
                    n0Var2 = n0Var3;
                    n0Var = n0VarY2;
                    z = z4;
                    i3 = i6;
                    i2 = i14;
                    z2 = false;
                }
                j7 = j2 & j8;
                if (j7 == 0) {
                    i4 = 0;
                } else if (!z3) {
                    i4 = -1;
                }
                if (j7 != 0) {
                    ((OpenItemV4ComponentPriceFirst) this.y).setOnClickListener(vVar);
                    ((OpenItemV4ComponentPriceFirst) this.y).setDataModel(n0Var);
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a0((OpenItemV4ComponentPriceFirst) this.y, 0, i4);
                }
                if ((j2 & j3) != 0) {
                    ((OpenItemV4ComponentPriceFirst) this.y).b(z);
                }
                if ((j2 & 386) != 0) {
                    ((OpenItemV4ComponentPriceFirst) this.y).setQuantity(i3);
                }
                if ((j2 & j4) != 0) {
                    ((OpenItemV4ComponentPriceFirst) this.y).setFavorite(z2);
                }
                if ((j2 & j5) != 0) {
                    com.google.android.gms.ads.y.T((OpenItemV4ComponentPriceFirst) this.y, mVar);
                }
                if ((j2 & j6) != 0) {
                    ((OpenItemV4ComponentPriceFirst) this.y).setSwitchItemAnimationEvent(lVar);
                }
                if ((j2 & 388) != 0) {
                    ((OpenItemV4ComponentPriceFirst) this.y).setUpdatedDataModel(n0Var2);
                }
                if ((j2 & 385) != 0) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.U((OpenItemV4ComponentPriceFirst) this.y, m1Var, i2);
                }
            }
            j3 = 392;
            if ((432 & j2) != 0) {
                if (m1Var != null) {
                    cVar = m1Var.u;
                } else {
                    cVar = null;
                }
                if (cVar != null) {
                    dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get();
                } else {
                    dVar = null;
                }
                if ((j2 & 400) != 0) {
                    if (dVar != null) {
                        trackableObservableField = dVar.f74389c;
                    } else {
                        trackableObservableField = null;
                    }
                    j8 = 384;
                    R(4, trackableObservableField);
                    if (trackableObservableField != null) {
                    }
                    if ((j2 & 416) == 0) {
                        int i15 = i5;
                        n0Var2 = n0Var3;
                        n0Var = n0VarY2;
                        z = z4;
                        i3 = i6;
                        i2 = i15;
                        z2 = false;
                    } else {
                        if (dVar != null) {
                            trackableObservableBoolean = dVar.b;
                        } else {
                            trackableObservableBoolean = null;
                        }
                        R(5, trackableObservableBoolean);
                        if (trackableObservableBoolean != null) {
                            z2 = trackableObservableBoolean.b;
                            int i16 = i5;
                            n0Var2 = n0Var3;
                            n0Var = n0VarY2;
                            z = z4;
                            i3 = i6;
                            i2 = i16;
                        } else {
                            int i17 = i5;
                            n0Var2 = n0Var3;
                            n0Var = n0VarY2;
                            z = z4;
                            i3 = i6;
                            i2 = i17;
                            z2 = false;
                        }
                    }
                } else {
                    j8 = 384;
                }
                if ((j2 & 416) == 0) {
                    int i18 = i5;
                    n0Var2 = n0Var3;
                    n0Var = n0VarY2;
                    z = z4;
                    i3 = i6;
                    i2 = i18;
                    z2 = false;
                } else {
                    if (dVar != null) {
                        trackableObservableBoolean = dVar.b;
                    } else {
                        trackableObservableBoolean = null;
                    }
                    R(5, trackableObservableBoolean);
                    if (trackableObservableBoolean != null) {
                        z2 = trackableObservableBoolean.b;
                        int i19 = i5;
                        n0Var2 = n0Var3;
                        n0Var = n0VarY2;
                        z = z4;
                        i3 = i6;
                        i2 = i19;
                    } else {
                        int i110 = i5;
                        n0Var2 = n0Var3;
                        n0Var = n0VarY2;
                        z = z4;
                        i3 = i6;
                        i2 = i110;
                        z2 = false;
                    }
                }
            } else {
                int i111 = i5;
                n0Var2 = n0Var3;
                n0Var = n0VarY2;
                z = z4;
                i3 = i6;
                i2 = i111;
                z2 = false;
            }
            j7 = j2 & j8;
            if (j7 == 0) {
                i4 = 0;
            } else if (!z3) {
                i4 = -1;
            }
            if (j7 != 0) {
                ((OpenItemV4ComponentPriceFirst) this.y).setOnClickListener(vVar);
                ((OpenItemV4ComponentPriceFirst) this.y).setDataModel(n0Var);
                in.swiggy.android.widget.grid.rxcards.view.di.b.a0((OpenItemV4ComponentPriceFirst) this.y, 0, i4);
            }
            if ((j2 & j3) != 0) {
                ((OpenItemV4ComponentPriceFirst) this.y).b(z);
            }
            if ((j2 & 386) != 0) {
                ((OpenItemV4ComponentPriceFirst) this.y).setQuantity(i3);
            }
            if ((j2 & j4) != 0) {
                ((OpenItemV4ComponentPriceFirst) this.y).setFavorite(z2);
            }
            if ((j2 & j5) != 0) {
                com.google.android.gms.ads.y.T((OpenItemV4ComponentPriceFirst) this.y, mVar);
            }
            if ((j2 & j6) != 0) {
                ((OpenItemV4ComponentPriceFirst) this.y).setSwitchItemAnimationEvent(lVar);
            }
            if ((j2 & 388) != 0) {
                ((OpenItemV4ComponentPriceFirst) this.y).setUpdatedDataModel(n0Var2);
            }
            if ((j2 & 385) != 0) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.U((OpenItemV4ComponentPriceFirst) this.y, m1Var, i2);
            }
        }
        j3 = 392;
        j4 = 416;
        j5 = 400;
        j6 = 448;
        i2 = 0;
        i3 = 0;
        z = false;
        i4 = 0;
        z2 = false;
        z3 = false;
        n0Var = null;
        n0Var2 = null;
        lVar = null;
        vVar = null;
        mVar = null;
        j7 = j2 & j8;
        if (j7 == 0) {
            i4 = 0;
        } else if (!z3) {
            i4 = -1;
        }
        if (j7 != 0) {
            ((OpenItemV4ComponentPriceFirst) this.y).setOnClickListener(vVar);
            ((OpenItemV4ComponentPriceFirst) this.y).setDataModel(n0Var);
            in.swiggy.android.widget.grid.rxcards.view.di.b.a0((OpenItemV4ComponentPriceFirst) this.y, 0, i4);
        }
        if ((j2 & j3) != 0) {
            ((OpenItemV4ComponentPriceFirst) this.y).b(z);
        }
        if ((j2 & 386) != 0) {
            ((OpenItemV4ComponentPriceFirst) this.y).setQuantity(i3);
        }
        if ((j2 & j4) != 0) {
            ((OpenItemV4ComponentPriceFirst) this.y).setFavorite(z2);
        }
        if ((j2 & j5) != 0) {
            com.google.android.gms.ads.y.T((OpenItemV4ComponentPriceFirst) this.y, mVar);
        }
        if ((j2 & j6) != 0) {
            ((OpenItemV4ComponentPriceFirst) this.y).setSwitchItemAnimationEvent(lVar);
        }
        if ((j2 & 388) != 0) {
            ((OpenItemV4ComponentPriceFirst) this.y).setUpdatedDataModel(n0Var2);
        }
        if ((j2 & 385) != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.U((OpenItemV4ComponentPriceFirst) this.y, m1Var, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0068  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:87:0x0101  */
    private final void d0() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        in.swiggy.android.widget.instamart.item.grid.viewModel.v vVar;
        n0 n0VarN2;
        int i3;
        n0 n0Var;
        int i4;
        boolean z;
        in.swiggy.android.widget.instamart.item.kit.helpers.m mVar;
        boolean z2;
        boolean z3;
        n0 n0Var2;
        TrackableObservableBoolean trackableObservableBoolean;
        in.swiggy.android.widget.instamart.item.kit.model.a aVar;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        x1 x1Var = (x1) this.z;
        if ((255 & j2) != 0) {
            if ((j2 & 193) == 0) {
                i4 = 0;
            } else {
                ObservableInt observableInt = x1Var != null ? x1Var.C : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i4 = observableInt.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & 194) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt2 = x1Var != null ? x1Var.q : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                } else {
                    i3 = 0;
                }
            }
            int i5 = 2;
            j4 = 224;
            if ((j2 & 196) == 0) {
                n0Var2 = null;
            } else {
                ObservableField observableField = x1Var != null ? x1Var.U : null;
                R(2, observableField);
                if (observableField != null) {
                    n0Var2 = (n0) observableField.e();
                } else {
                    n0Var2 = null;
                }
            }
            long j6 = j2 & 192;
            if (j6 != 0) {
                if (x1Var != null) {
                    n0VarN2 = x1Var.n2();
                    j5 = 208;
                    aVar = x1Var.M;
                    vVar = new in.swiggy.android.widget.instamart.item.grid.viewModel.v(x1Var, i5);
                } else {
                    j5 = 208;
                    aVar = null;
                    vVar = null;
                    n0VarN2 = null;
                }
                i2 = aVar != null ? aVar.f74440e : 0;
                z3 = i2 > 0;
                if (j6 != 0) {
                    j2 |= z3 ? 512L : 256L;
                }
            } else {
                j5 = 208;
                i2 = 0;
                vVar = null;
                n0VarN2 = null;
                z3 = false;
            }
            if ((j2 & 200) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = x1Var != null ? x1Var.r : null;
                R(3, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 240) != 0) {
                in.swiggy.android.widget.instamart.item.grid.viewModel.c cVar = x1Var != null ? x1Var.u : null;
                in.swiggy.android.widget.instamart.item.kit.helpers.d dVar = cVar != null ? (in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get() : null;
                if ((j2 & j5) != 0) {
                    j3 = 200;
                    TrackableObservableField trackableObservableField = dVar != null ? dVar.f74389c : null;
                    R(4, trackableObservableField);
                    mVar = trackableObservableField != null ? (in.swiggy.android.widget.instamart.item.kit.helpers.m) trackableObservableField.b : null;
                    if ((j2 & 224) != 0) {
                        if (dVar != null) {
                            trackableObservableBoolean = dVar.b;
                        } else {
                            trackableObservableBoolean = null;
                        }
                        R(5, trackableObservableBoolean);
                        if (trackableObservableBoolean != null) {
                            n0 n0Var3 = n0Var2;
                            i3 = i3;
                            vVar = vVar;
                            z = z;
                            n0Var = n0Var3;
                            z2 = trackableObservableBoolean.b;
                            i4 = i4;
                            n0VarN2 = n0VarN2;
                        }
                    }
                    n0Var = n0Var2;
                } else {
                    j3 = 200;
                }
                if ((j2 & 224) != 0) {
                    if (dVar != null) {
                        trackableObservableBoolean = dVar.b;
                    } else {
                        trackableObservableBoolean = null;
                    }
                    R(5, trackableObservableBoolean);
                    if (trackableObservableBoolean != null) {
                        n0 n0Var4 = n0Var2;
                        i3 = i3;
                        vVar = vVar;
                        z = z;
                        n0Var = n0Var4;
                        z2 = trackableObservableBoolean.b;
                        i4 = i4;
                        n0VarN2 = n0VarN2;
                    }
                }
                n0Var = n0Var2;
            } else {
                j3 = 200;
                n0Var = n0Var2;
                mVar = null;
            }
            z2 = false;
        } else {
            j3 = 200;
            j4 = 224;
            j5 = 208;
            i2 = 0;
            vVar = null;
            n0VarN2 = null;
            i3 = 0;
            n0Var = null;
            i4 = 0;
            z = false;
            mVar = null;
            z2 = false;
            z3 = false;
        }
        long j7 = 192 & j2;
        if (j7 == 0) {
            i2 = 0;
        } else if (!z3) {
            i2 = -1;
        }
        if (j7 != 0) {
            com.facebook.appevents.c.k0((OpenXSmallItemV3Component) this.y, i2);
            ((OpenXSmallItemV3Component) this.y).setOnClickListener(vVar);
            ((OpenXSmallItemV3Component) this.y).setDataModel(n0VarN2);
        }
        if ((j2 & j3) != 0) {
            ((OpenXSmallItemV3Component) this.y).b(z);
        }
        if ((j2 & 194) != 0) {
            ((OpenXSmallItemV3Component) this.y).setQuantity(i3);
        }
        if ((j2 & j4) != 0) {
            ((OpenXSmallItemV3Component) this.y).setFavorite(z2);
        }
        if ((j2 & j5) != 0) {
            com.google.android.gms.ads.y.T((OpenXSmallItemV3Component) this.y, mVar);
        }
        if ((j2 & 196) != 0) {
            ((OpenXSmallItemV3Component) this.y).setUpdatedDataModel(n0Var);
        }
        if ((j2 & 193) != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.U((OpenXSmallItemV3Component) this.y, x1Var, i4);
        }
    }

    private final void e0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        p0 p0Var = (p0) this.z;
        long j3 = j2 & 3;
        in.swiggy.android.widget.instamart.item.component.q qVarF0 = (j3 == 0 || p0Var == null) ? null : p0Var.F0();
        if (j3 != 0) {
            ((MultiCategoryRecentlyBrowsedItemComponent) this.y).setDataModel(qVarF0);
        }
    }

    private final void f0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        p0 p0Var = (p0) this.z;
        long j3 = j2 & 3;
        in.swiggy.android.widget.instamart.item.component.q qVarF0 = (j3 == 0 || p0Var == null) ? null : p0Var.F0();
        if (j3 != 0) {
            ((MultiCategoryRecentlyBrowsedDynamicItemComponent) this.y).setDataModel(qVarF0);
        }
    }

    private final void i0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        s0 s0Var = (s0) this.z;
        long j3 = j2 & 3;
        in.swiggy.android.widget.instamart.item.component.shoppingList.g gVarF0 = (j3 == 0 || s0Var == null) ? null : s0Var.F0();
        if (j3 != 0) {
            ((MultiCategoryShoppingListItemComponent) this.y).setDataModel(gVarF0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0076  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x0087  */
    private final void j0() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        in.swiggy.android.widget.instamart.item.grid.viewModel.v vVar;
        n0 n0VarF1;
        z0 z0Var;
        ObservableInt observableInt;
        synchronized (this) {
            j2 = this.x;
            j3 = 0;
            this.x = 0L;
        }
        h2 h2Var = (h2) this.z;
        int i3 = 0;
        if ((31 & j2) != 0) {
            if ((j2 & 24) == 0 || h2Var == null) {
                vVar = null;
                n0VarF1 = null;
            } else {
                n0VarF1 = h2Var.F1();
                vVar = new in.swiggy.android.widget.instamart.item.grid.viewModel.v(h2Var, 4);
            }
            if ((j2 & 25) == j3) {
                i2 = 0;
            } else {
                ObservableInt observableInt2 = h2Var != null ? h2Var.C : null;
                R(0, observableInt2);
                if (observableInt2 != null) {
                    i2 = observableInt2.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 26) != j3) {
                j5 = 28;
                ObservableField observableField = h2Var != null ? h2Var.k2 : null;
                R(1, observableField);
                if (observableField != null) {
                    z0Var = (z0) observableField.e();
                }
                if ((j2 & j5) != j3) {
                    if (h2Var != null) {
                        observableInt = h2Var.q;
                    } else {
                        observableInt = null;
                    }
                    j4 = 26;
                    R(2, observableInt);
                    if (observableInt != null) {
                        i3 = observableInt.b;
                    }
                } else {
                    j4 = 26;
                }
            } else {
                j5 = 28;
            }
            z0Var = null;
            if ((j2 & j5) != j3) {
                if (h2Var != null) {
                    observableInt = h2Var.q;
                } else {
                    observableInt = null;
                }
                j4 = 26;
                R(2, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                }
            } else {
                j4 = 26;
            }
        } else {
            j3 = 0;
            j4 = 26;
            j5 = 28;
            i2 = 0;
            vVar = null;
            n0VarF1 = null;
            z0Var = null;
        }
        if ((j2 & 24) != j3) {
            ((StealDealOpenItemV3Component) this.y).setOnClickListener(vVar);
            ((StealDealOpenItemV3Component) this.y).setDataModel(n0VarF1);
        }
        if ((j2 & j4) != j3) {
            ((StealDealOpenItemV3Component) this.y).setClaimable(z0Var);
        }
        if ((j2 & j5) != j3) {
            ((StealDealOpenItemV3Component) this.y).setQuantity(i3);
        }
        if ((j2 & 25) != j3) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.U((StealDealOpenItemV3Component) this.y, h2Var, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0137  */
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0087  */
    /* JADX WARN: Code duplicated, block: B:43:0x0092  */
    /* JADX WARN: Code duplicated, block: B:44:0x0095  */
    /* JADX WARN: Code duplicated, block: B:46:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x009b  */
    /* JADX WARN: Code duplicated, block: B:49:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00db  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:82:0x0101  */
    /* JADX WARN: Code duplicated, block: B:84:0x0105  */
    /* JADX WARN: Code duplicated, block: B:85:0x0108  */
    /* JADX WARN: Code duplicated, block: B:88:0x010f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0114  */
    /* JADX WARN: Code duplicated, block: B:93:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x011f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0122  */
    /* JADX WARN: Code duplicated, block: B:98:0x0129  */
    private final void l0() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        n0 n0Var;
        n0 n0Var2;
        int i3;
        in.swiggy.android.commons.utils.l lVar;
        boolean z;
        in.swiggy.dls.im.componentkit.items.l lVar2;
        in.swiggy.android.widget.instamart.item.grid.viewModel.v vVar;
        int i4;
        in.swiggy.android.widget.instamart.item.kit.helpers.m mVar;
        boolean z2;
        boolean z3;
        int i5;
        int i6;
        long j7;
        int i7;
        n0 n0VarY2;
        boolean z4;
        in.swiggy.android.widget.instamart.item.grid.viewModel.c cVar;
        in.swiggy.android.widget.instamart.item.kit.helpers.d dVar;
        TrackableObservableBoolean trackableObservableBoolean;
        TrackableObservableField trackableObservableField;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        in.swiggy.android.widget.instamart.item.kit.model.a aVar;
        long j8;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        k2 k2Var = (k2) this.z;
        if ((511 & j2) != 0) {
            if ((j2 & 385) == 0) {
                i5 = 0;
            } else {
                ObservableInt observableInt = k2Var != null ? k2Var.C : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i5 = observableInt.b;
                } else {
                    i5 = 0;
                }
            }
            if ((j2 & 386) == 0) {
                i6 = 0;
            } else {
                ObservableInt observableInt2 = k2Var != null ? k2Var.q : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i6 = observableInt2.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 388) != 0) {
                ObservableField observableField2 = k2Var != null ? k2Var.U : null;
                j4 = 416;
                R(2, observableField2);
                n0 n0Var3 = observableField2 != null ? (n0) observableField2.e() : null;
                j7 = j2 & 384;
                i7 = 3;
                if (j7 != 0) {
                    if (k2Var != null) {
                        n0VarY2 = k2Var.y2();
                        j5 = 400;
                        aVar = k2Var.M;
                        lVar2 = k2Var.r2;
                        j6 = 448;
                        vVar = new in.swiggy.android.widget.instamart.item.grid.viewModel.v(k2Var, i7);
                    } else {
                        j5 = 400;
                        j6 = 448;
                        aVar = null;
                        lVar2 = null;
                        vVar = null;
                        n0VarY2 = null;
                    }
                    if (aVar != null) {
                        i4 = aVar.f74440e;
                    } else {
                        i4 = 0;
                    }
                    if (i4 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (j7 != 0) {
                        if (z3) {
                            j8 = FileUtils.ONE_KB;
                        } else {
                            j8 = 512;
                        }
                        j2 |= j8;
                    }
                } else {
                    j5 = 400;
                    j6 = 448;
                    i4 = 0;
                    lVar2 = null;
                    vVar = null;
                    z3 = false;
                    n0VarY2 = null;
                }
                if ((j2 & 392) == 0) {
                    z4 = false;
                } else {
                    if (k2Var != null) {
                        observableBoolean = k2Var.r;
                    } else {
                        observableBoolean = null;
                    }
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j2 & j6) == 0) {
                    lVar = null;
                } else {
                    if (k2Var != null) {
                        observableField = k2Var.g1;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        lVar = (in.swiggy.android.commons.utils.l) observableField.e();
                    } else {
                        lVar = null;
                    }
                }
                if ((j2 & 432) != 0) {
                    if (k2Var != null) {
                        cVar = k2Var.u;
                    } else {
                        cVar = null;
                    }
                    if (cVar != null) {
                        dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get();
                    } else {
                        dVar = null;
                    }
                    if ((j2 & j5) != 0) {
                        j3 = 392;
                        if (dVar != null) {
                            trackableObservableField = dVar.f74389c;
                        } else {
                            trackableObservableField = null;
                        }
                        R(4, trackableObservableField);
                        mVar = trackableObservableField != null ? (in.swiggy.android.widget.instamart.item.kit.helpers.m) trackableObservableField.b : null;
                        if ((j2 & j4) != 0) {
                            if (dVar != null) {
                                trackableObservableBoolean = dVar.b;
                            } else {
                                trackableObservableBoolean = null;
                            }
                            R(5, trackableObservableBoolean);
                            if (trackableObservableBoolean != null) {
                                z2 = trackableObservableBoolean.b;
                                i4 = i4;
                            }
                            z = z4;
                            i3 = i5;
                            n0Var2 = n0Var3;
                            i2 = i6;
                            n0Var = n0VarY2;
                        }
                    } else {
                        j3 = 392;
                    }
                    if ((j2 & j4) != 0) {
                        if (dVar != null) {
                            trackableObservableBoolean = dVar.b;
                        } else {
                            trackableObservableBoolean = null;
                        }
                        R(5, trackableObservableBoolean);
                        if (trackableObservableBoolean != null) {
                            z2 = trackableObservableBoolean.b;
                            i4 = i4;
                        }
                        z = z4;
                        i3 = i5;
                        n0Var2 = n0Var3;
                        i2 = i6;
                        n0Var = n0VarY2;
                    }
                } else {
                    j3 = 392;
                    mVar = null;
                }
                z2 = false;
                z = z4;
                i3 = i5;
                n0Var2 = n0Var3;
                i2 = i6;
                n0Var = n0VarY2;
            } else {
                j4 = 416;
            }
            j7 = j2 & 384;
            i7 = 3;
            if (j7 != 0) {
                if (k2Var != null) {
                    n0VarY2 = k2Var.y2();
                    j5 = 400;
                    aVar = k2Var.M;
                    lVar2 = k2Var.r2;
                    j6 = 448;
                    vVar = new in.swiggy.android.widget.instamart.item.grid.viewModel.v(k2Var, i7);
                } else {
                    j5 = 400;
                    j6 = 448;
                    aVar = null;
                    lVar2 = null;
                    vVar = null;
                    n0VarY2 = null;
                }
                if (aVar != null) {
                    i4 = aVar.f74440e;
                } else {
                    i4 = 0;
                }
                if (i4 > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (j7 != 0) {
                    if (z3) {
                        j8 = FileUtils.ONE_KB;
                    } else {
                        j8 = 512;
                    }
                    j2 |= j8;
                }
            } else {
                j5 = 400;
                j6 = 448;
                i4 = 0;
                lVar2 = null;
                vVar = null;
                z3 = false;
                n0VarY2 = null;
            }
            if ((j2 & 392) == 0) {
                z4 = false;
            } else {
                if (k2Var != null) {
                    observableBoolean = k2Var.r;
                } else {
                    observableBoolean = null;
                }
                R(3, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                } else {
                    z4 = false;
                }
            }
            if ((j2 & j6) == 0) {
                lVar = null;
            } else {
                if (k2Var != null) {
                    observableField = k2Var.g1;
                } else {
                    observableField = null;
                }
                R(6, observableField);
                if (observableField != null) {
                    lVar = (in.swiggy.android.commons.utils.l) observableField.e();
                } else {
                    lVar = null;
                }
            }
            if ((j2 & 432) != 0) {
                if (k2Var != null) {
                    cVar = k2Var.u;
                } else {
                    cVar = null;
                }
                if (cVar != null) {
                    dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get();
                } else {
                    dVar = null;
                }
                if ((j2 & j5) != 0) {
                    j3 = 392;
                    if (dVar != null) {
                        trackableObservableField = dVar.f74389c;
                    } else {
                        trackableObservableField = null;
                    }
                    R(4, trackableObservableField);
                    if (trackableObservableField != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (dVar != null) {
                            trackableObservableBoolean = dVar.b;
                        } else {
                            trackableObservableBoolean = null;
                        }
                        R(5, trackableObservableBoolean);
                        if (trackableObservableBoolean != null) {
                            z2 = trackableObservableBoolean.b;
                            i4 = i4;
                        }
                        z = z4;
                        i3 = i5;
                        n0Var2 = n0Var3;
                        i2 = i6;
                        n0Var = n0VarY2;
                    }
                } else {
                    j3 = 392;
                }
                if ((j2 & j4) != 0) {
                    if (dVar != null) {
                        trackableObservableBoolean = dVar.b;
                    } else {
                        trackableObservableBoolean = null;
                    }
                    R(5, trackableObservableBoolean);
                    if (trackableObservableBoolean != null) {
                        z2 = trackableObservableBoolean.b;
                        i4 = i4;
                    }
                    z = z4;
                    i3 = i5;
                    n0Var2 = n0Var3;
                    i2 = i6;
                    n0Var = n0VarY2;
                }
            } else {
                j3 = 392;
                mVar = null;
            }
            z2 = false;
            z = z4;
            i3 = i5;
            n0Var2 = n0Var3;
            i2 = i6;
            n0Var = n0VarY2;
        } else {
            j3 = 392;
            j4 = 416;
            j5 = 400;
            j6 = 448;
            i2 = 0;
            n0Var = null;
            n0Var2 = null;
            i3 = 0;
            lVar = null;
            z = false;
            lVar2 = null;
            vVar = null;
            i4 = 0;
            mVar = null;
            z2 = false;
            z3 = false;
        }
        long j9 = 384 & j2;
        if (j9 == 0) {
            i4 = 0;
        } else if (!z3) {
            i4 = -1;
        }
        if (j9 != 0) {
            com.facebook.appevents.c.k0((ThemedOpenItemV4ComponentPriceFirst) this.y, i4);
            ((ThemedOpenItemV4ComponentPriceFirst) this.y).setOnClickListener(vVar);
            ((ThemedOpenItemV4ComponentPriceFirst) this.y).setDataModel(n0Var);
            ((ThemedOpenItemV4ComponentPriceFirst) this.y).setFestiveItemStyle(lVar2);
        }
        if ((j2 & j3) != 0) {
            ((ThemedOpenItemV4ComponentPriceFirst) this.y).b(z);
        }
        if ((j2 & 386) != 0) {
            ((ThemedOpenItemV4ComponentPriceFirst) this.y).setQuantity(i2);
        }
        if ((j2 & j4) != 0) {
            ((ThemedOpenItemV4ComponentPriceFirst) this.y).setFavorite(z2);
        }
        if ((j2 & j5) != 0) {
            com.google.android.gms.ads.y.T((ThemedOpenItemV4ComponentPriceFirst) this.y, mVar);
        }
        if ((j2 & j6) != 0) {
            ((ThemedOpenItemV4ComponentPriceFirst) this.y).setSwitchItemAnimationEvent(lVar);
        }
        if ((j2 & 388) != 0) {
            ((ThemedOpenItemV4ComponentPriceFirst) this.y).setUpdatedDataModel(n0Var2);
        }
        if ((j2 & 385) != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.U((ThemedOpenItemV4ComponentPriceFirst) this.y, k2Var, i3);
        }
    }

    private final void m0() {
        long j2;
        long j3;
        b1 b1Var;
        Variation variation;
        Price price;
        synchronized (this) {
            j2 = this.x;
            j3 = 0;
            this.x = 0L;
        }
        n2 n2Var = (n2) this.z;
        long j4 = 7 & j2;
        int i2 = 0;
        b1 b1Var2 = null;
        if (j4 != 0) {
            if ((j2 & 6) == 0 || n2Var == null) {
                b1Var = null;
            } else {
                in.swiggy.android.widget.instamart.item.dependencies.a aVar = n2Var.G;
                in.swiggy.android.tejas.im.topPicks.data.d dVar = n2Var.D;
                Iterator<T> it = dVar.c().getVariations().iterator();
                do {
                    if (!it.hasNext()) {
                        variation = (Variation) CollectionsKt.firstOrNull(dVar.c().getVariations());
                        break;
                    }
                    variation = (Variation) it.next();
                } while (!variation.isListingVariant());
                b1Var = new b1(new in.swiggy.android.dls.imageloading.e(dVar.b(), in.swiggy.android.commonsui.utils.dls.j.a(aVar.f74128f, n2Var.E, null, null, false, false, 1022), in.swiggy.android.commonsui.utils.dls.i.c(aVar.f74129g, in.swiggy.android.widget_instamart_item.d.top_picks_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24)), in.swiggy.android.instamart.utils.b.d(variation), (variation == null || (price = variation.getPrice()) == null) ? "" : in.swiggy.android.instamart.utils.b.i(price.getDiscounted()), n2Var.Q0(in.swiggy.android.dls.addbutton.u.f43985c), new in.swiggy.android.widget.instamart.item.grid.viewModel.e(n2Var, 9));
            }
            ObservableInt observableInt = n2Var != null ? n2Var.q : null;
            R(0, observableInt);
            i2 = observableInt != null ? observableInt.b : 0;
            b1Var2 = b1Var;
        } else {
            j3 = 0;
        }
        if ((j2 & 6) != j3) {
            ((TopPicksComponent) this.y).setDataModel(b1Var2);
        }
        if (j4 != 0) {
            ((TopPicksComponent) this.y).setQuantity(i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0098  */
    /* JADX WARN: Code duplicated, block: B:53:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:83:0x0103  */
    /* JADX WARN: Code duplicated, block: B:86:0x0110  */
    /* JADX WARN: Code duplicated, block: B:89:0x011d  */
    /* JADX WARN: Code duplicated, block: B:92:0x012a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0137  */
    private final void n0() {
        long j2;
        long j3;
        long j4;
        int i2;
        boolean z;
        in.swiggy.android.widget.instamart.item.component.reels.g gVarI0;
        in.swiggy.android.dls.imageloading.e eVar;
        boolean z2;
        boolean z3;
        in.swiggy.android.widget.instamart.item.component.reels.a aVar;
        int iF;
        boolean z4;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.widget.instamart.item.grid.viewModel.reels.d dVar = (in.swiggy.android.widget.instamart.item.grid.viewModel.reels.d) this.y;
        if ((255 & j2) != 0) {
            if ((j2 & 193) == 0) {
                eVar = null;
            } else {
                ObservableField observableField2 = dVar != null ? dVar.C : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    eVar = (in.swiggy.android.dls.imageloading.e) observableField2.e();
                } else {
                    eVar = null;
                }
            }
            if ((j2 & 194) != 0) {
                ObservableField observableField3 = dVar != null ? dVar.B : null;
                R(1, observableField3);
                iF = androidx.databinding.z.F(observableField3 != null ? (Integer) observableField3.e() : null);
            } else {
                iF = 0;
            }
            gVarI0 = ((j2 & 192) == 0 || dVar == null) ? null : dVar.I0();
            if ((j2 & 196) != 0) {
                j3 = 224;
                ObservableBoolean observableBoolean3 = dVar != null ? dVar.A : null;
                R(2, observableBoolean3);
                z2 = observableBoolean3 != null ? observableBoolean3.b : false;
                if ((j2 & 200) != 0) {
                    if (dVar != null) {
                        observableBoolean2 = dVar.y;
                    } else {
                        observableBoolean2 = null;
                    }
                    j4 = 208;
                    R(3, observableBoolean2);
                    z3 = observableBoolean2 != null ? observableBoolean2.b : false;
                    if ((j2 & j4) == 0) {
                        z4 = false;
                    } else {
                        if (dVar != null) {
                            observableBoolean = dVar.z;
                        } else {
                            observableBoolean = null;
                        }
                        R(4, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                        } else {
                            z4 = false;
                        }
                    }
                    if ((j2 & j3) != 0) {
                        if (dVar != null) {
                            observableField = dVar.D;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        if (observableField != null) {
                            aVar = (in.swiggy.android.widget.instamart.item.component.reels.a) observableField.e();
                            i2 = iF;
                            z = z4;
                        }
                        if ((192 & j2) != 0) {
                            ((VideoReelItemComponent) this.z).setDataModel(gVarI0);
                        }
                        if ((j2 & j4) != 0) {
                            ((VideoReelItemComponent) this.z).setSuppressThumbnailHideCrossfade(z);
                        }
                        if ((j2 & 200) != 0) {
                            ((VideoReelItemComponent) this.z).setShowThumbnail(z3);
                        }
                        if ((j2 & 196) != 0) {
                            ((VideoReelItemComponent) this.z).setShowPlayIcon(z2);
                        }
                        if ((j2 & 193) != 0) {
                            ((VideoReelItemComponent) this.z).setThumbnailImageData(eVar);
                        }
                        if ((j2 & 194) != 0) {
                            ((VideoReelItemComponent) this.z).setBorderColorArgb(i2);
                        }
                        if ((j2 & j3) != 0) {
                            ((VideoReelItemComponent) this.z).setVideoPlayerHelper(aVar);
                        }
                    }
                    i2 = iF;
                    z = z4;
                } else {
                    j4 = 208;
                }
                if ((j2 & j4) == 0) {
                    z4 = false;
                } else {
                    if (dVar != null) {
                        observableBoolean = dVar.z;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j2 & j3) != 0) {
                    if (dVar != null) {
                        observableField = dVar.D;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        aVar = (in.swiggy.android.widget.instamart.item.component.reels.a) observableField.e();
                        i2 = iF;
                        z = z4;
                    }
                    if ((192 & j2) != 0) {
                        ((VideoReelItemComponent) this.z).setDataModel(gVarI0);
                    }
                    if ((j2 & j4) != 0) {
                        ((VideoReelItemComponent) this.z).setSuppressThumbnailHideCrossfade(z);
                    }
                    if ((j2 & 200) != 0) {
                        ((VideoReelItemComponent) this.z).setShowThumbnail(z3);
                    }
                    if ((j2 & 196) != 0) {
                        ((VideoReelItemComponent) this.z).setShowPlayIcon(z2);
                    }
                    if ((j2 & 193) != 0) {
                        ((VideoReelItemComponent) this.z).setThumbnailImageData(eVar);
                    }
                    if ((j2 & 194) != 0) {
                        ((VideoReelItemComponent) this.z).setBorderColorArgb(i2);
                    }
                    if ((j2 & j3) != 0) {
                        ((VideoReelItemComponent) this.z).setVideoPlayerHelper(aVar);
                    }
                }
                i2 = iF;
                z = z4;
            } else {
                j3 = 224;
            }
            if ((j2 & 200) != 0) {
                if (dVar != null) {
                    observableBoolean2 = dVar.y;
                } else {
                    observableBoolean2 = null;
                }
                j4 = 208;
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j2 & j4) == 0) {
                    z4 = false;
                } else {
                    if (dVar != null) {
                        observableBoolean = dVar.z;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j2 & j3) != 0) {
                    if (dVar != null) {
                        observableField = dVar.D;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        aVar = (in.swiggy.android.widget.instamart.item.component.reels.a) observableField.e();
                        i2 = iF;
                        z = z4;
                    }
                    if ((192 & j2) != 0) {
                        ((VideoReelItemComponent) this.z).setDataModel(gVarI0);
                    }
                    if ((j2 & j4) != 0) {
                        ((VideoReelItemComponent) this.z).setSuppressThumbnailHideCrossfade(z);
                    }
                    if ((j2 & 200) != 0) {
                        ((VideoReelItemComponent) this.z).setShowThumbnail(z3);
                    }
                    if ((j2 & 196) != 0) {
                        ((VideoReelItemComponent) this.z).setShowPlayIcon(z2);
                    }
                    if ((j2 & 193) != 0) {
                        ((VideoReelItemComponent) this.z).setThumbnailImageData(eVar);
                    }
                    if ((j2 & 194) != 0) {
                        ((VideoReelItemComponent) this.z).setBorderColorArgb(i2);
                    }
                    if ((j2 & j3) != 0) {
                        ((VideoReelItemComponent) this.z).setVideoPlayerHelper(aVar);
                    }
                }
                i2 = iF;
                z = z4;
            } else {
                j4 = 208;
            }
            if ((j2 & j4) == 0) {
                z4 = false;
            } else {
                if (dVar != null) {
                    observableBoolean = dVar.z;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                } else {
                    z4 = false;
                }
            }
            if ((j2 & j3) != 0) {
                if (dVar != null) {
                    observableField = dVar.D;
                } else {
                    observableField = null;
                }
                R(5, observableField);
                if (observableField != null) {
                    aVar = (in.swiggy.android.widget.instamart.item.component.reels.a) observableField.e();
                    i2 = iF;
                    z = z4;
                }
                if ((192 & j2) != 0) {
                    ((VideoReelItemComponent) this.z).setDataModel(gVarI0);
                }
                if ((j2 & j4) != 0) {
                    ((VideoReelItemComponent) this.z).setSuppressThumbnailHideCrossfade(z);
                }
                if ((j2 & 200) != 0) {
                    ((VideoReelItemComponent) this.z).setShowThumbnail(z3);
                }
                if ((j2 & 196) != 0) {
                    ((VideoReelItemComponent) this.z).setShowPlayIcon(z2);
                }
                if ((j2 & 193) != 0) {
                    ((VideoReelItemComponent) this.z).setThumbnailImageData(eVar);
                }
                if ((j2 & 194) != 0) {
                    ((VideoReelItemComponent) this.z).setBorderColorArgb(i2);
                }
                if ((j2 & j3) != 0) {
                    ((VideoReelItemComponent) this.z).setVideoPlayerHelper(aVar);
                }
            }
            i2 = iF;
            z = z4;
        } else {
            j3 = 224;
            j4 = 208;
            i2 = 0;
            z = false;
            gVarI0 = null;
            eVar = null;
            z2 = false;
            z3 = false;
        }
        aVar = null;
        if ((192 & j2) != 0) {
            ((VideoReelItemComponent) this.z).setDataModel(gVarI0);
        }
        if ((j2 & j4) != 0) {
            ((VideoReelItemComponent) this.z).setSuppressThumbnailHideCrossfade(z);
        }
        if ((j2 & 200) != 0) {
            ((VideoReelItemComponent) this.z).setShowThumbnail(z3);
        }
        if ((j2 & 196) != 0) {
            ((VideoReelItemComponent) this.z).setShowPlayIcon(z2);
        }
        if ((j2 & 193) != 0) {
            ((VideoReelItemComponent) this.z).setThumbnailImageData(eVar);
        }
        if ((j2 & 194) != 0) {
            ((VideoReelItemComponent) this.z).setBorderColorArgb(i2);
        }
        if ((j2 & j3) != 0) {
            ((VideoReelItemComponent) this.z).setVideoPlayerHelper(aVar);
        }
    }

    private final void p0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        y0 y0Var = (y0) this.z;
        long j3 = j2 & 3;
        in.swiggy.android.widget.instamart.item.component.shoppingList.h hVarF0 = (j3 == 0 || y0Var == null) ? null : y0Var.F0();
        if (j3 != 0) {
            ((MultiCategoryYmallItemComponent) this.y).setDataModel(hVarF0);
        }
    }

    private final void q0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        y0 y0Var = (y0) this.z;
        long j3 = j2 & 3;
        in.swiggy.android.widget.instamart.item.component.shoppingList.h hVarF0 = (j3 == 0 || y0Var == null) ? null : y0Var.F0();
        if (j3 != 0) {
            ((MultiCategoryYmallDynamicItemComponent) this.y).setDataModel(hVarF0);
        }
    }

    private final void t0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        v0 v0Var = (v0) this.z;
        long j3 = j2 & 3;
        in.swiggy.android.widget.instamart.item.component.r rVarF0 = (j3 == 0 || v0Var == null) ? null : v0Var.F0();
        if (j3 != 0) {
            ((MultiCategoryYGTIItemComponent) this.y).setDataModel(rVarF0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    private final void v0() {
        long j2;
        n0 n0Var;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        p2 p2Var = (p2) this.z;
        int i2 = 0;
        n0 n0Var2 = null;
        if ((15 & j2) != 0) {
            n0 n0VarF1 = ((j2 & 12) == 0 || p2Var == null) ? null : p2Var.F1();
            if ((j2 & 13) == 0) {
                n0Var = null;
            } else {
                ObservableField observableField = p2Var != null ? p2Var.I : null;
                R(0, observableField);
                if (observableField != null) {
                    n0Var = (n0) observableField.e();
                } else {
                    n0Var = null;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableInt observableInt = p2Var != null ? p2Var.q : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                }
            }
            n0Var2 = n0VarF1;
        } else {
            n0Var = null;
        }
        if ((12 & j2) != 0) {
            ((YGTIV2Component) this.y).setDataModel(n0Var2);
        }
        if ((13 & j2) != 0) {
            ((YGTIV2Component) this.y).setUpdatedDataModel(n0Var);
        }
        if ((j2 & 14) != 0) {
            ((YGTIV2Component) this.y).setQuantity(i2);
        }
    }

    private final void w0() {
        long j2;
        long j3;
        in.swiggy.android.widget.instamart.item.component.d dVar;
        in.swiggy.android.widget.instamart.item.component.d dVar2;
        String str;
        List<String> images;
        List<String> images2;
        synchronized (this) {
            j2 = this.x;
            j3 = 0;
            this.x = 0L;
        }
        l2 l2Var = (l2) this.z;
        long j4 = 7 & j2;
        long j5 = 6;
        int i2 = 0;
        if (j4 != 0) {
            if ((j2 & 6) == 0 || l2Var == null) {
                dVar2 = null;
            } else {
                in.swiggy.android.widget.instamart.item.dependencies.a aVar = l2Var.G;
                IMProductWithAnalytics iMProductWithAnalytics = l2Var.D;
                Variation variationE = in.swiggy.android.instamart.utils.b.e(iMProductWithAnalytics.getItem());
                if (variationE == null || (images2 = variationE.getImages()) == null || (str = (String) CollectionsKt.firstOrNull(images2)) == null) {
                    str = "";
                }
                in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(str, in.swiggy.android.commonsui.utils.dls.j.a(aVar.f74128f, l2Var.E, Integer.valueOf(aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_85dp)), Integer.valueOf(aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_85dp)), false, false, 1010), in.swiggy.android.commonsui.utils.dls.i.c(aVar.f74129g, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24));
                if (variationE == null || (images = variationE.getImages()) == null) {
                    images = EmptyList.f87280a;
                }
                dVar2 = new in.swiggy.android.widget.instamart.item.component.d(eVar, images, iMProductWithAnalytics.getItem().getDisplayName(), variationE != null ? in.swiggy.android.instamart.utils.b.g(variationE) : null, new in.swiggy.android.widget.instamart.item.grid.viewModel.e(l2Var, 8), l2Var.i1());
            }
            ObservableInt observableInt = l2Var != null ? l2Var.C : null;
            R(0, observableInt);
            i2 = observableInt != null ? observableInt.b : 0;
            dVar = dVar2;
        } else {
            j3 = 0;
            j5 = 6;
            dVar = null;
        }
        if ((j2 & j5) != j3) {
            ((ThreeColumnCardItemComponent) this.y).setDataModel(dVar);
        }
        if (j4 != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.U((ThreeColumnCardItemComponent) this.y, l2Var, i2);
        }
    }

    private final void x0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.widget_item_booking_card.c cVar = (in.swiggy.android.widget_item_booking_card.c) this.z;
        long j3 = j2 & 3;
        in.swiggy.dls.componentkit.deals.datamodels.b bVarF0 = (j3 == 0 || cVar == null) ? null : cVar.F0();
        if (j3 != 0) {
            ((DealInfoCard) this.y).setDataModel(bVarF0);
        }
    }

    private final void y0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.widget_item_dinersone_restaurant.u uVar = (in.swiggy.android.widget_item_dinersone_restaurant.u) this.z;
        long j3 = j2 & 3;
        in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a aVarV0 = (j3 == 0 || uVar == null) ? null : uVar.V0();
        if (j3 != 0) {
            ((NearbyRxCardSingleItem) this.y).setDataModel(aVarV0);
        }
    }

    private final void z0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.widget_item_textbanner.d dVar = (in.swiggy.android.widget_item_textbanner.d) this.z;
        long j3 = j2 & 3;
        in.swiggy.dls.componentkit.textbanner.d dVarA = (j3 == 0 || dVar == null) ? null : dVar.a();
        if (j3 != 0) {
            ((TextBanner) this.y).setDataModel(dVarA);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
            case 0:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 16;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 1:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 2:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 3:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 4:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 7:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 128;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            case 5:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 6:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 16;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 5) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 32;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 7:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            case 8:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 16;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 9:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            case 10:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 16;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 5) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 32;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 11:
                return false;
            case 12:
                return false;
            case 13:
                return false;
            case 14:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 15:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            case 16:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 17:
                return I0(i2, i3, obj);
            case 18:
                return false;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return false;
            case 20:
                return false;
            case 21:
                return J0(i2, i3, obj);
            case 22:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 23:
                return false;
            case 24:
                return false;
            case 25:
                return false;
            case 26:
                return false;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return K0(i2, i3, obj);
            case 28:
                return L0(i2, i3, obj);
            default:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.instamart.item.grid.viewModel.c0) obj;
                synchronized (this) {
                    this.x |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 1:
                if (225 != i2) {
                    return false;
                }
                this.z = (m0) obj;
                synchronized (this) {
                    this.x |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 2:
                if (225 != i2) {
                    return false;
                }
                this.z = (l0) obj;
                synchronized (this) {
                    this.x |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 3:
                if (225 != i2) {
                    return false;
                }
                this.z = (o2) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 4:
                if (225 != i2) {
                    return false;
                }
                this.z = (a1) obj;
                synchronized (this) {
                    this.x |= 256;
                    break;
                }
                c(225);
                C();
                return true;
            case 5:
                if (225 != i2) {
                    return false;
                }
                this.z = (g0) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 6:
                if (225 != i2) {
                    return false;
                }
                this.z = (h1) obj;
                synchronized (this) {
                    this.x |= 64;
                    break;
                }
                c(225);
                C();
                return true;
            case 7:
                if (225 != i2) {
                    return false;
                }
                this.z = (q1) obj;
                synchronized (this) {
                    this.x |= 128;
                    break;
                }
                c(225);
                C();
                return true;
            case 8:
                if (225 != i2) {
                    return false;
                }
                this.z = (k1) obj;
                synchronized (this) {
                    this.x |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 9:
                if (225 != i2) {
                    return false;
                }
                this.z = (m1) obj;
                synchronized (this) {
                    this.x |= 128;
                    break;
                }
                c(225);
                C();
                return true;
            case 10:
                if (225 != i2) {
                    return false;
                }
                this.z = (x1) obj;
                synchronized (this) {
                    this.x |= 64;
                    break;
                }
                c(225);
                C();
                return true;
            case 11:
                if (225 != i2) {
                    return false;
                }
                this.z = (p0) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 12:
                if (225 != i2) {
                    return false;
                }
                this.z = (p0) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 13:
                if (225 != i2) {
                    return false;
                }
                this.z = (s0) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 14:
                if (225 != i2) {
                    return false;
                }
                this.z = (h2) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 15:
                if (225 != i2) {
                    return false;
                }
                this.z = (k2) obj;
                synchronized (this) {
                    this.x |= 128;
                    break;
                }
                c(225);
                C();
                return true;
            case 16:
                if (225 != i2) {
                    return false;
                }
                this.z = (n2) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 17:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.widget.instamart.item.grid.viewModel.reels.d) obj;
                synchronized (this) {
                    this.x |= 64;
                    break;
                }
                c(225);
                C();
                return true;
            case 18:
                if (225 != i2) {
                    return false;
                }
                this.z = (y0) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (225 != i2) {
                    return false;
                }
                this.z = (y0) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 20:
                if (225 != i2) {
                    return false;
                }
                this.z = (v0) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 21:
                if (225 != i2) {
                    return false;
                }
                this.z = (p2) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 22:
                if (225 != i2) {
                    return false;
                }
                this.z = (l2) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 23:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget_item_booking_card.c) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 24:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget_item_dinersone_restaurant.u) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 25:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget_item_textbanner.d) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 26:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget_item_ticket_info.e) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.widgetitem.dishfirst.h) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 28:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widgetitem.dishfirst.k) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widgetitem.dishfirst.j) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x014b  */
    /* JADX WARN: Code duplicated, block: B:143:0x018e  */
    /* JADX WARN: Code duplicated, block: B:152:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:167:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:223:0x028d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x028f  */
    /* JADX WARN: Code duplicated, block: B:225:0x0292  */
    /* JADX WARN: Code duplicated, block: B:228:0x0298  */
    /* JADX WARN: Code duplicated, block: B:257:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:266:0x0316  */
    /* JADX WARN: Code duplicated, block: B:27:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:282:0x0342  */
    /* JADX WARN: Code duplicated, block: B:285:0x034a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:286:0x034c  */
    /* JADX WARN: Code duplicated, block: B:287:0x0355  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:290:0x035b  */
    /* JADX WARN: Code duplicated, block: B:291:0x035e  */
    /* JADX WARN: Code duplicated, block: B:294:0x0365 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:295:0x0367  */
    /* JADX WARN: Code duplicated, block: B:297:0x0372  */
    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    /* JADX WARN: Code duplicated, block: B:300:0x037a  */
    /* JADX WARN: Code duplicated, block: B:301:0x037d  */
    /* JADX WARN: Code duplicated, block: B:305:0x0387 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:306:0x0389  */
    /* JADX WARN: Code duplicated, block: B:307:0x038c  */
    /* JADX WARN: Code duplicated, block: B:309:0x038f  */
    /* JADX WARN: Code duplicated, block: B:310:0x0396  */
    /* JADX WARN: Code duplicated, block: B:313:0x039d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:314:0x039f  */
    /* JADX WARN: Code duplicated, block: B:315:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:318:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:319:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:322:0x03b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:323:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:324:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:327:0x03be  */
    /* JADX WARN: Code duplicated, block: B:328:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:329:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code duplicated, block: B:332:0x03cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:333:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:335:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:338:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:339:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:35:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0083  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:399:0x04df  */
    /* JADX WARN: Code duplicated, block: B:405:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    /* JADX WARN: Code duplicated, block: B:413:0x0515  */
    /* JADX WARN: Code duplicated, block: B:440:0x058f  */
    /* JADX WARN: Code duplicated, block: B:441:0x0591  */
    /* JADX WARN: Code duplicated, block: B:444:0x059e  */
    /* JADX WARN: Code duplicated, block: B:446:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:457:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:462:0x05de  */
    /* JADX WARN: Code duplicated, block: B:468:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:473:0x060f  */
    /* JADX WARN: Code duplicated, block: B:480:0x0623  */
    /* JADX WARN: Code duplicated, block: B:483:0x062d  */
    /* JADX WARN: Code duplicated, block: B:484:0x0635  */
    /* JADX WARN: Code duplicated, block: B:490:0x0662  */
    /* JADX WARN: Code duplicated, block: B:493:0x0671  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:512:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:538:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:559:0x072b  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:600:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:626:0x0806  */
    /* JADX WARN: Code duplicated, block: B:647:0x0842  */
    /* JADX WARN: Code duplicated, block: B:709:0x0922 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:710:0x0924  */
    /* JADX WARN: Code duplicated, block: B:712:0x0928  */
    /* JADX WARN: Code duplicated, block: B:715:0x092f  */
    /* JADX WARN: Code duplicated, block: B:716:0x0936  */
    /* JADX WARN: Code duplicated, block: B:719:0x093f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:720:0x0941  */
    /* JADX WARN: Code duplicated, block: B:721:0x0944  */
    /* JADX WARN: Code duplicated, block: B:724:0x094a  */
    /* JADX WARN: Code duplicated, block: B:725:0x094d  */
    /* JADX WARN: Code duplicated, block: B:728:0x0956 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:729:0x0958  */
    /* JADX WARN: Code duplicated, block: B:730:0x095b  */
    /* JADX WARN: Code duplicated, block: B:733:0x0961  */
    /* JADX WARN: Code duplicated, block: B:734:0x0964  */
    /* JADX WARN: Code duplicated, block: B:737:0x096d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:738:0x096f  */
    /* JADX WARN: Code duplicated, block: B:739:0x0972  */
    /* JADX WARN: Code duplicated, block: B:742:0x0978  */
    /* JADX WARN: Code duplicated, block: B:743:0x0985  */
    /* JADX WARN: Code duplicated, block: B:798:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:802:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [in.swiggy.android.widget.instamart.item.component.FullWidthHorizontalComponent] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r45v0, types: [androidx.databinding.z, in.swiggy.android.widget_instamart_item.databinding.a] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r15v21 java.lang.Object, still in use, count: 2, list:
          (r15v21 java.lang.Object) from 0x04db: PHI (r15 I:??) = (r15v15 java.lang.Object), (r15v21 java.lang.Object) binds: [B:396:0x04da, B:793:0x04db] A[DONT_GENERATE, DONT_INLINE]
          (r15v21 java.lang.Object) from 0x04d1: CHECK_CAST (in.swiggy.android.instamart_base.product.Variation) (r15v21 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 2628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget_instamart_item.databinding.a.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            case 5:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 6:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            case 7:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
            case 8:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th9) {
                        throw th9;
                    }
                }
            case 9:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th10) {
                        throw th10;
                    }
                }
            case 10:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th11) {
                        throw th11;
                    }
                }
            case 11:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th12) {
                        throw th12;
                    }
                }
            case 12:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th13) {
                        throw th13;
                    }
                }
            case 13:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th14) {
                        throw th14;
                    }
                }
            case 14:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th15) {
                        throw th15;
                    }
                }
            case 15:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th16) {
                        throw th16;
                    }
                }
            case 16:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th17) {
                        throw th17;
                    }
                }
            case 17:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th18) {
                        throw th18;
                    }
                }
            case 18:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th19) {
                        throw th19;
                    }
                }
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th20) {
                        throw th20;
                    }
                }
            case 20:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th21) {
                        throw th21;
                    }
                }
            case 21:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th22) {
                        throw th22;
                    }
                }
            case 22:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th23) {
                        throw th23;
                    }
                }
            case 23:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th24) {
                        throw th24;
                    }
                }
            case 24:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th25) {
                        throw th25;
                    }
                }
            case 25:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th26) {
                        throw th26;
                    }
                }
            case 26:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th27) {
                        throw th27;
                    }
                }
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th28) {
                        throw th28;
                    }
                }
            case 28:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th29) {
                        throw th29;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th30) {
                        throw th30;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.x = 64L;
                    break;
                }
                C();
                return;
            case 1:
                synchronized (this) {
                    this.x = 32L;
                    break;
                }
                C();
                return;
            case 2:
                synchronized (this) {
                    this.x = 32L;
                    break;
                }
                C();
                return;
            case 3:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 4:
                synchronized (this) {
                    this.x = 512L;
                    break;
                }
                C();
                return;
            case 5:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 6:
                synchronized (this) {
                    this.x = 128L;
                    break;
                }
                C();
                return;
            case 7:
                synchronized (this) {
                    this.x = 256L;
                    break;
                }
                C();
                return;
            case 8:
                synchronized (this) {
                    this.x = 64L;
                    break;
                }
                C();
                return;
            case 9:
                synchronized (this) {
                    this.x = 256L;
                    break;
                }
                C();
                return;
            case 10:
                synchronized (this) {
                    this.x = 128L;
                    break;
                }
                C();
                return;
            case 11:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 12:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 13:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 14:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
            case 15:
                synchronized (this) {
                    this.x = 256L;
                    break;
                }
                C();
                return;
            case 16:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 17:
                synchronized (this) {
                    this.x = 128L;
                    break;
                }
                C();
                return;
            case 18:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 20:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 21:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 22:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 23:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 24:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 25:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 26:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 28:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
        }
    }
}
