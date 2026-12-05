package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.dinersone.v1.City;
import com.swiggy.presentation.dinersone.v1.DealDateInfo;
import com.swiggy.presentation.dinersone.v1.DealValidityInfo;
import com.swiggy.presentation.dinersone.v1.DineoutDeal;
import com.swiggy.presentation.dinersone.v1.DinersoneRestaurantInfo;
import com.swiggy.presentation.dinersone.v1.LocationInfo;
import com.swiggy.presentation.dinersone.v1.LogoCtx;
import com.swiggy.presentation.dinersone.v1.Nudge;
import com.swiggy.presentation.dinersone.v1.TextStyle;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BookingCardType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DateTimeInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Deal;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GuestInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.OfferDetails;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.PhoneDetails;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RestaurantInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TicketCost;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.w;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B-\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/DealTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DineoutDeal;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Deal;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeTransformer;", "nudgeTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeTransformer;)V", "Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType;", "type", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BookingCardType;", "mapBookingCardType", "(Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BookingCardType;", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/DineoutDeal;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Deal;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeTransformer;", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DealTransformer implements c {

    @NotNull
    public static final String BASE_PRICE = "basePrice";

    @NotNull
    public static final String EFFECTIVE_PRICE = "effectivePrice";

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final NudgeTransformer nudgeTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    public DealTransformer(@NotNull c cVar, @NotNull g gVar, @NotNull NudgeTransformer nudgeTransformer) {
        cVar.getClass();
        gVar.getClass();
        nudgeTransformer.getClass();
        this.ctaTransformer = cVar;
        this.textInfoV2Transformer = gVar;
        this.nudgeTransformer = nudgeTransformer;
    }

    private final BookingCardType mapBookingCardType(DineoutDeal.BookingCardType type) {
        return Intrinsics.e(type, DineoutDeal.BookingCardType.BOOKING_CARD_TYPE_V2.INSTANCE) ? BookingCardType.BOOKING_CARD_TYPE_V2 : BookingCardType.DEFAULT;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public Deal transform(@NotNull DineoutDeal t) {
        List listE0;
        String phone_number;
        String alt_text;
        String title_color;
        String title;
        LocationInfo location_info;
        LocationInfo location_info2;
        LocationInfo location_info3;
        City city;
        GradientStyle gradient_style;
        GradientStyle gradient_style2;
        List<String> colours;
        t.getClass();
        DealValidityInfo deal_validity_info = t.getDeal_validity_info();
        in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealValidityInfo dealValidityInfo = (Intrinsics.e(deal_validity_info, new DealValidityInfo(null, null, null, 0, null, 31, null)) || deal_validity_info == null) ? null : new in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealValidityInfo(deal_validity_info.getAvailability_day(), deal_validity_info.getAvailability_time(), deal_validity_info.getValidity_date());
        Nudge nudge = (Nudge) CollectionsKt.firstOrNull(t.getNudges());
        NudgeData nudgeDataTransform = nudge != null ? this.nudgeTransformer.transform(nudge) : null;
        DealDateInfo date_time_info = t.getDate_time_info();
        if (date_time_info == null) {
            date_time_info = new DealDateInfo(null, null, 0, null, 0L, null, null, null, null, null, null, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
        }
        String title2 = t.getTitle();
        DateTimeInfo dateTimeInfo = new DateTimeInfo(date_time_info.getDay(), date_time_info.getDate(), date_time_info.getTime_string());
        String booking_status = t.getBooking_status();
        TextStyle booking_status_style = t.getBooking_status_style();
        String color = booking_status_style != null ? booking_status_style.getColor() : null;
        String str = color == null ? "" : color;
        String slot_type = t.getSlot_type();
        String deal_category = t.getDeal_category();
        DineoutDeal.GuestInfo guest_info = t.getGuest_info();
        String title3 = guest_info != null ? guest_info.getTitle() : null;
        if (title3 == null) {
            title3 = "";
        }
        DineoutDeal.GuestInfo guest_info2 = t.getGuest_info();
        String subtitle = guest_info2 != null ? guest_info2.getSubtitle() : null;
        if (subtitle == null) {
            subtitle = "";
        }
        DealInfo dealInfo = new DealInfo(dateTimeInfo, dealValidityInfo, booking_status, str, slot_type, deal_category, new GuestInfo(title3, subtitle), new TicketCost(t.getTicket_ctx().get(BASE_PRICE), t.getTicket_ctx().get(EFFECTIVE_PRICE)));
        LogoCtx offer_logo = t.getOffer_logo();
        String logo = offer_logo != null ? offer_logo.getLogo() : null;
        String str2 = logo == null ? "" : logo;
        LogoCtx offer_logo2 = t.getOffer_logo();
        if (offer_logo2 == null || (gradient_style2 = offer_logo2.getGradient_style()) == null || (colours = gradient_style2.getColours()) == null || (listE0 = CollectionsKt.E0(colours)) == null) {
            listE0 = EmptyList.f87280a;
        }
        List list = listE0;
        LogoCtx offer_logo3 = t.getOffer_logo();
        in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GradientStyle gradientStyle = new in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GradientStyle(list, (offer_logo3 == null || (gradient_style = offer_logo3.getGradient_style()) == null) ? 0 : gradient_style.getGradient_angle(), null, 0, 0, 28, null);
        LogoCtx offer_logo4 = t.getOffer_logo();
        String text = offer_logo4 != null ? offer_logo4.getText() : null;
        String str3 = text == null ? "" : text;
        LogoCtx one_exclusive_logo = t.getOne_exclusive_logo();
        String logo2 = one_exclusive_logo != null ? one_exclusive_logo.getLogo() : null;
        String str4 = logo2 == null ? "" : logo2;
        LogoCtx offer_logo5 = t.getOffer_logo();
        String text_color = offer_logo5 != null ? offer_logo5.getText_color() : null;
        String str5 = text_color == null ? "" : text_color;
        g gVar = this.textInfoV2Transformer;
        TextInfo ticket_count_info = t.getTicket_count_info();
        if (ticket_count_info == null) {
            ticket_count_info = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        OfferDetails offerDetails = new OfferDetails(str2, gradientStyle, str3, str4, str5, gVar.transform(ticket_count_info));
        DinersoneRestaurantInfo restaurant_info = t.getRestaurant_info();
        String name = restaurant_info != null ? restaurant_info.getName() : null;
        String str6 = name == null ? "" : name;
        DinersoneRestaurantInfo restaurant_info2 = t.getRestaurant_info();
        String locality = restaurant_info2 != null ? restaurant_info2.getLocality() : null;
        String str7 = locality == null ? "" : locality;
        DinersoneRestaurantInfo restaurant_info3 = t.getRestaurant_info();
        String name2 = (restaurant_info3 == null || (location_info3 = restaurant_info3.getLocation_info()) == null || (city = location_info3.getCity()) == null) ? null : city.getName();
        DinersoneRestaurantInfo restaurant_info4 = t.getRestaurant_info();
        String lat = (restaurant_info4 == null || (location_info2 = restaurant_info4.getLocation_info()) == null) ? null : location_info2.getLat();
        if (lat == null) {
            lat = "";
        }
        Double dF = w.f(lat);
        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double dDoubleValue2 = dF != null ? dF.doubleValue() : 0.0d;
        DinersoneRestaurantInfo restaurant_info5 = t.getRestaurant_info();
        String str8 = (restaurant_info5 == null || (location_info = restaurant_info5.getLocation_info()) == null) ? null : location_info.getLong();
        if (str8 == null) {
            str8 = "";
        }
        Double dF2 = w.f(str8);
        if (dF2 != null) {
            dDoubleValue = dF2.doubleValue();
        }
        in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocationInfo locationInfo = new in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocationInfo(dDoubleValue2, dDoubleValue);
        DinersoneRestaurantInfo restaurant_info6 = t.getRestaurant_info();
        RestaurantInfo restaurantInfo = new RestaurantInfo(str6, str7, name2, locationInfo, restaurant_info6 != null ? restaurant_info6.getId() : null);
        DinersoneRestaurantInfo restaurant_info7 = t.getRestaurant_info();
        if (restaurant_info7 == null || (phone_number = restaurant_info7.getPhone_number()) == null) {
            phone_number = r4;
        }
        PhoneDetails phoneDetails = new PhoneDetails(phone_number);
        List<Cta> cta = t.getCta();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = cta.iterator();
        while (it.hasNext()) {
            CTA cta2 = (CTA) this.ctaTransformer.transform((Cta) it.next());
            if (cta2 != null) {
                arrayList.add(cta2);
            }
        }
        String order_id = t.getOrder_id();
        RichText callout_text = t.getCallout_text();
        String str9 = (callout_text == null || (title = callout_text.getTitle()) == null) ? r4 : title;
        RichText callout_text2 = t.getCallout_text();
        String str10 = (callout_text2 == null || (title_color = callout_text2.getTitle_color()) == null) ? r4 : title_color;
        ImageInfoLayoutCard.Accessibility accessibility = t.getAccessibility();
        String str11 = (accessibility == null || (alt_text = accessibility.getAlt_text()) == null) ? r4 : alt_text;
        BorderStyle border_style = t.getBorder_style();
        String color2 = border_style != null ? border_style.getColor() : null;
        BorderStyle border_style2 = t.getBorder_style();
        return new Deal(title2, dealInfo, offerDetails, restaurantInfo, phoneDetails, arrayList, str9, str10, order_id, str11, new WidgetBorder(color2, border_style2 != null ? border_style2.getHeight() : b.DEFAULT_ASPECT_RATIO), mapBookingCardType(t.getBooking_card_type()), nudgeDataTransform);
    }
}
