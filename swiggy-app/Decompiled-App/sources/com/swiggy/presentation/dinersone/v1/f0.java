package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient;
import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.cp;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27063a;

    public f0(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.presentation.dinersone.v1.DineoutDeal", syntax, (Object) null, "swiggy/presentation/dinersone/v1/dinersone.proto");
        this.f27063a = LazyKt.lazy(new cp(11));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DineoutDeal.BookingCardType.BOOKING_CARD_TYPE_INVALID booking_card_type_invalid = DineoutDeal.BookingCardType.BOOKING_CARD_TYPE_INVALID.INSTANCE;
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        DineoutDeal.BookingCardType bookingCardTypeDecode = booking_card_type_invalid;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        DealDateInfo dealDateInfoDecode = null;
        DinersoneRestaurantInfo dinersoneRestaurantInfoDecode = null;
        LogoCtx logoCtxDecode = null;
        LogoCtx logoCtxDecode2 = null;
        TextStyle textStyleDecode = null;
        LeftToRightLinearGradient leftToRightLinearGradientDecode = null;
        DealValidityInfo dealValidityInfoDecode = null;
        DineoutDeal.GuestInfo guestInfoDecode = null;
        RichText richTextDecode = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        BorderStyle borderStyleDecode = null;
        TextInfo textInfoDecode = null;
        Cta ctaDecode = null;
        int iIntValue = 0;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DineoutDeal(strDecode6, dealDateInfoDecode, strDecode7, iIntValue, dinersoneRestaurantInfoDecode, logoCtxDecode, arrayList, logoCtxDecode2, strDecode, linkedHashMap, textStyleDecode, leftToRightLinearGradientDecode, strDecode2, dealValidityInfoDecode, strDecode3, guestInfoDecode, strDecode4, richTextDecode, accessibilityDecode, borderStyleDecode, textInfoDecode, bookingCardTypeDecode, arrayList2, strDecode5, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList2 = arrayList2;
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    arrayList2 = arrayList2;
                    dealDateInfoDecode = DealDateInfo.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    arrayList2 = arrayList2;
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    arrayList2 = arrayList2;
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 5:
                    arrayList2 = arrayList2;
                    dinersoneRestaurantInfoDecode = DinersoneRestaurantInfo.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    arrayList2 = arrayList2;
                    logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    arrayList2 = arrayList2;
                    strDecode7 = strDecode7;
                    strDecode = strDecode;
                    arrayList.add(Cta.ADAPTER.decode(protoReader));
                    strDecode7 = strDecode7;
                    strDecode = strDecode;
                    break;
                case 8:
                    arrayList2 = arrayList2;
                    logoCtxDecode2 = LogoCtx.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    arrayList2 = arrayList2;
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    arrayList2 = arrayList2;
                    strDecode7 = strDecode7;
                    strDecode = strDecode;
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27063a.getF87262a()).decode(protoReader));
                    strDecode7 = strDecode7;
                    strDecode = strDecode;
                    break;
                case 11:
                    arrayList2 = arrayList2;
                    textStyleDecode = TextStyle.ADAPTER.decode(protoReader);
                    break;
                case 12:
                    arrayList2 = arrayList2;
                    leftToRightLinearGradientDecode = LeftToRightLinearGradient.ADAPTER.decode(protoReader);
                    break;
                case 13:
                    arrayList2 = arrayList2;
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 14:
                    arrayList2 = arrayList2;
                    dealValidityInfoDecode = DealValidityInfo.ADAPTER.decode(protoReader);
                    break;
                case 15:
                    arrayList2 = arrayList2;
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 16:
                    arrayList2 = arrayList2;
                    guestInfoDecode = DineoutDeal.GuestInfo.ADAPTER.decode(protoReader);
                    break;
                case 17:
                    arrayList2 = arrayList2;
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 18:
                    arrayList2 = arrayList2;
                    richTextDecode = RichText.ADAPTER.decode(protoReader);
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    arrayList2 = arrayList2;
                    accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                    break;
                case 20:
                    arrayList2 = arrayList2;
                    borderStyleDecode = BorderStyle.ADAPTER.decode(protoReader);
                    break;
                case 21:
                    arrayList2 = arrayList2;
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 22:
                    try {
                        bookingCardTypeDecode = DineoutDeal.BookingCardType.ADAPTER.decode(protoReader);
                        arrayList2 = arrayList2;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        strDecode7 = strDecode7;
                        strDecode = strDecode;
                    }
                    break;
                case 23:
                    arrayList2.add(Nudge.ADAPTER.decode(protoReader));
                    strDecode7 = strDecode7;
                    strDecode = strDecode;
                    break;
                case 24:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList2 = arrayList2;
                    break;
                case 25:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    arrayList2 = arrayList2;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode7 = strDecode7;
                    strDecode = strDecode;
                    break;
            }
            arrayList2 = arrayList2;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DineoutDeal dineoutDeal = (DineoutDeal) obj;
        reverseProtoWriter.writeBytes(dineoutDeal.unknownFields());
        if (dineoutDeal.getCard_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 25, dineoutDeal.getCard_cta());
        }
        if (!Intrinsics.e(dineoutDeal.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 24, dineoutDeal.getBackground_image());
        }
        Nudge.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 23, dineoutDeal.getNudges());
        if (!Intrinsics.e(dineoutDeal.getBooking_card_type(), DineoutDeal.BookingCardType.BOOKING_CARD_TYPE_INVALID.INSTANCE)) {
            DineoutDeal.BookingCardType.ADAPTER.encodeWithTag(reverseProtoWriter, 22, dineoutDeal.getBooking_card_type());
        }
        if (dineoutDeal.getTicket_count_info() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 21, dineoutDeal.getTicket_count_info());
        }
        if (dineoutDeal.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 20, dineoutDeal.getBorder_style());
        }
        if (dineoutDeal.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 19, dineoutDeal.getAccessibility());
        }
        if (dineoutDeal.getCallout_text() != null) {
            RichText.ADAPTER.encodeWithTag(reverseProtoWriter, 18, dineoutDeal.getCallout_text());
        }
        if (!Intrinsics.e(dineoutDeal.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 17, dineoutDeal.getOrder_id());
        }
        if (dineoutDeal.getGuest_info() != null) {
            DineoutDeal.GuestInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 16, dineoutDeal.getGuest_info());
        }
        if (!Intrinsics.e(dineoutDeal.getCustomer_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 15, dineoutDeal.getCustomer_name());
        }
        if (dineoutDeal.getDeal_validity_info() != null) {
            DealValidityInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 14, dineoutDeal.getDeal_validity_info());
        }
        if (!Intrinsics.e(dineoutDeal.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, dineoutDeal.getTitle());
        }
        if (dineoutDeal.getBackground_gradient() != null) {
            LeftToRightLinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 12, dineoutDeal.getBackground_gradient());
        }
        if (dineoutDeal.getBooking_status_style() != null) {
            TextStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 11, dineoutDeal.getBooking_status_style());
        }
        ((ProtoAdapter) this.f27063a.getF87262a()).encodeWithTag(reverseProtoWriter, 10, dineoutDeal.getTicket_ctx());
        if (!Intrinsics.e(dineoutDeal.getDeal_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, dineoutDeal.getDeal_category());
        }
        if (dineoutDeal.getOne_exclusive_logo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 8, dineoutDeal.getOne_exclusive_logo());
        }
        Cta.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 7, dineoutDeal.getCta());
        if (dineoutDeal.getOffer_logo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 6, dineoutDeal.getOffer_logo());
        }
        if (dineoutDeal.getRestaurant_info() != null) {
            DinersoneRestaurantInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 5, dineoutDeal.getRestaurant_info());
        }
        if (dineoutDeal.getGuest_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(dineoutDeal.getGuest_count()));
        }
        if (!Intrinsics.e(dineoutDeal.getSlot_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, dineoutDeal.getSlot_type());
        }
        if (dineoutDeal.getDate_time_info() != null) {
            DealDateInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, dineoutDeal.getDate_time_info());
        }
        if (Intrinsics.e(dineoutDeal.getBooking_status(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, dineoutDeal.getBooking_status());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DineoutDeal dineoutDeal = (DineoutDeal) obj;
        int iE = dineoutDeal.unknownFields().e();
        if (!Intrinsics.e(dineoutDeal.getBooking_status(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dineoutDeal.getBooking_status());
        }
        if (dineoutDeal.getDate_time_info() != null) {
            iE += DealDateInfo.ADAPTER.encodedSizeWithTag(2, dineoutDeal.getDate_time_info());
        }
        if (!Intrinsics.e(dineoutDeal.getSlot_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, dineoutDeal.getSlot_type());
        }
        if (dineoutDeal.getGuest_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(dineoutDeal.getGuest_count()));
        }
        if (dineoutDeal.getRestaurant_info() != null) {
            iE += DinersoneRestaurantInfo.ADAPTER.encodedSizeWithTag(5, dineoutDeal.getRestaurant_info());
        }
        if (dineoutDeal.getOffer_logo() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(6, dineoutDeal.getOffer_logo());
        }
        ProtoAdapter<Cta> protoAdapter = Cta.ADAPTER;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(7, dineoutDeal.getCta()) + iE;
        if (dineoutDeal.getOne_exclusive_logo() != null) {
            iEncodedSizeWithTag += LogoCtx.ADAPTER.encodedSizeWithTag(8, dineoutDeal.getOne_exclusive_logo());
        }
        if (!Intrinsics.e(dineoutDeal.getDeal_category(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(9, dineoutDeal.getDeal_category());
        }
        int iEncodedSizeWithTag2 = ((ProtoAdapter) this.f27063a.getF87262a()).encodedSizeWithTag(10, dineoutDeal.getTicket_ctx()) + iEncodedSizeWithTag;
        if (dineoutDeal.getBooking_status_style() != null) {
            iEncodedSizeWithTag2 += TextStyle.ADAPTER.encodedSizeWithTag(11, dineoutDeal.getBooking_status_style());
        }
        if (dineoutDeal.getBackground_gradient() != null) {
            iEncodedSizeWithTag2 += LeftToRightLinearGradient.ADAPTER.encodedSizeWithTag(12, dineoutDeal.getBackground_gradient());
        }
        if (!Intrinsics.e(dineoutDeal.getTitle(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(13, dineoutDeal.getTitle());
        }
        if (dineoutDeal.getDeal_validity_info() != null) {
            iEncodedSizeWithTag2 += DealValidityInfo.ADAPTER.encodedSizeWithTag(14, dineoutDeal.getDeal_validity_info());
        }
        if (!Intrinsics.e(dineoutDeal.getCustomer_name(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(15, dineoutDeal.getCustomer_name());
        }
        if (dineoutDeal.getGuest_info() != null) {
            iEncodedSizeWithTag2 += DineoutDeal.GuestInfo.ADAPTER.encodedSizeWithTag(16, dineoutDeal.getGuest_info());
        }
        if (!Intrinsics.e(dineoutDeal.getOrder_id(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(17, dineoutDeal.getOrder_id());
        }
        if (dineoutDeal.getCallout_text() != null) {
            iEncodedSizeWithTag2 += RichText.ADAPTER.encodedSizeWithTag(18, dineoutDeal.getCallout_text());
        }
        if (dineoutDeal.getAccessibility() != null) {
            iEncodedSizeWithTag2 += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(19, dineoutDeal.getAccessibility());
        }
        if (dineoutDeal.getBorder_style() != null) {
            iEncodedSizeWithTag2 += BorderStyle.ADAPTER.encodedSizeWithTag(20, dineoutDeal.getBorder_style());
        }
        if (dineoutDeal.getTicket_count_info() != null) {
            iEncodedSizeWithTag2 += TextInfo.ADAPTER.encodedSizeWithTag(21, dineoutDeal.getTicket_count_info());
        }
        if (!Intrinsics.e(dineoutDeal.getBooking_card_type(), DineoutDeal.BookingCardType.BOOKING_CARD_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += DineoutDeal.BookingCardType.ADAPTER.encodedSizeWithTag(22, dineoutDeal.getBooking_card_type());
        }
        int iEncodedSizeWithTag3 = Nudge.ADAPTER.asRepeated().encodedSizeWithTag(23, dineoutDeal.getNudges()) + iEncodedSizeWithTag2;
        if (!Intrinsics.e(dineoutDeal.getBackground_image(), "")) {
            iEncodedSizeWithTag3 += ProtoAdapter.STRING.encodedSizeWithTag(24, dineoutDeal.getBackground_image());
        }
        return dineoutDeal.getCard_cta() != null ? protoAdapter.encodedSizeWithTag(25, dineoutDeal.getCard_cta()) + iEncodedSizeWithTag3 : iEncodedSizeWithTag3;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DineoutDeal dineoutDeal = (DineoutDeal) obj;
        DealDateInfo date_time_info = dineoutDeal.getDate_time_info();
        DealDateInfo dealDateInfoRedact = date_time_info != null ? DealDateInfo.ADAPTER.redact(date_time_info) : null;
        DinersoneRestaurantInfo restaurant_info = dineoutDeal.getRestaurant_info();
        DinersoneRestaurantInfo dinersoneRestaurantInfoRedact = restaurant_info != null ? DinersoneRestaurantInfo.ADAPTER.redact(restaurant_info) : null;
        LogoCtx offer_logo = dineoutDeal.getOffer_logo();
        LogoCtx logoCtxRedact = offer_logo != null ? LogoCtx.ADAPTER.redact(offer_logo) : null;
        List<Cta> cta = dineoutDeal.getCta();
        ProtoAdapter<Cta> protoAdapter = Cta.ADAPTER;
        List listM256redactElements = Internal.m256redactElements(cta, protoAdapter);
        LogoCtx one_exclusive_logo = dineoutDeal.getOne_exclusive_logo();
        LogoCtx logoCtxRedact2 = one_exclusive_logo != null ? LogoCtx.ADAPTER.redact(one_exclusive_logo) : null;
        TextStyle booking_status_style = dineoutDeal.getBooking_status_style();
        TextStyle textStyleRedact = booking_status_style != null ? TextStyle.ADAPTER.redact(booking_status_style) : null;
        LeftToRightLinearGradient background_gradient = dineoutDeal.getBackground_gradient();
        LeftToRightLinearGradient leftToRightLinearGradientRedact = background_gradient != null ? LeftToRightLinearGradient.ADAPTER.redact(background_gradient) : null;
        DealValidityInfo deal_validity_info = dineoutDeal.getDeal_validity_info();
        DealValidityInfo dealValidityInfoRedact = deal_validity_info != null ? DealValidityInfo.ADAPTER.redact(deal_validity_info) : null;
        DineoutDeal.GuestInfo guest_info = dineoutDeal.getGuest_info();
        DineoutDeal.GuestInfo guestInfoRedact = guest_info != null ? DineoutDeal.GuestInfo.ADAPTER.redact(guest_info) : null;
        RichText callout_text = dineoutDeal.getCallout_text();
        RichText richTextRedact = callout_text != null ? RichText.ADAPTER.redact(callout_text) : null;
        ImageInfoLayoutCard.Accessibility accessibility = dineoutDeal.getAccessibility();
        ImageInfoLayoutCard.Accessibility accessibilityRedact = accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null;
        BorderStyle border_style = dineoutDeal.getBorder_style();
        BorderStyle borderStyleRedact = border_style != null ? BorderStyle.ADAPTER.redact(border_style) : null;
        TextInfo ticket_count_info = dineoutDeal.getTicket_count_info();
        TextInfo textInfoRedact = ticket_count_info != null ? TextInfo.ADAPTER.redact(ticket_count_info) : null;
        DealDateInfo dealDateInfo = dealDateInfoRedact;
        List listM256redactElements2 = Internal.m256redactElements(dineoutDeal.getNudges(), Nudge.ADAPTER);
        Cta card_cta = dineoutDeal.getCard_cta();
        return DineoutDeal.a(dineoutDeal, dealDateInfo, dinersoneRestaurantInfoRedact, logoCtxRedact, listM256redactElements, logoCtxRedact2, textStyleRedact, leftToRightLinearGradientRedact, dealValidityInfoRedact, guestInfoRedact, richTextRedact, accessibilityRedact, borderStyleRedact, textInfoRedact, listM256redactElements2, card_cta != null ? protoAdapter.redact(card_cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DineoutDeal dineoutDeal = (DineoutDeal) obj;
        if (!Intrinsics.e(dineoutDeal.getBooking_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dineoutDeal.getBooking_status());
        }
        if (dineoutDeal.getDate_time_info() != null) {
            DealDateInfo.ADAPTER.encodeWithTag(protoWriter, 2, dineoutDeal.getDate_time_info());
        }
        if (!Intrinsics.e(dineoutDeal.getSlot_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, dineoutDeal.getSlot_type());
        }
        if (dineoutDeal.getGuest_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(dineoutDeal.getGuest_count()));
        }
        if (dineoutDeal.getRestaurant_info() != null) {
            DinersoneRestaurantInfo.ADAPTER.encodeWithTag(protoWriter, 5, dineoutDeal.getRestaurant_info());
        }
        if (dineoutDeal.getOffer_logo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 6, dineoutDeal.getOffer_logo());
        }
        ProtoAdapter<Cta> protoAdapter = Cta.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 7, dineoutDeal.getCta());
        if (dineoutDeal.getOne_exclusive_logo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 8, dineoutDeal.getOne_exclusive_logo());
        }
        if (!Intrinsics.e(dineoutDeal.getDeal_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, dineoutDeal.getDeal_category());
        }
        ((ProtoAdapter) this.f27063a.getF87262a()).encodeWithTag(protoWriter, 10, dineoutDeal.getTicket_ctx());
        if (dineoutDeal.getBooking_status_style() != null) {
            TextStyle.ADAPTER.encodeWithTag(protoWriter, 11, dineoutDeal.getBooking_status_style());
        }
        if (dineoutDeal.getBackground_gradient() != null) {
            LeftToRightLinearGradient.ADAPTER.encodeWithTag(protoWriter, 12, dineoutDeal.getBackground_gradient());
        }
        if (!Intrinsics.e(dineoutDeal.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, dineoutDeal.getTitle());
        }
        if (dineoutDeal.getDeal_validity_info() != null) {
            DealValidityInfo.ADAPTER.encodeWithTag(protoWriter, 14, dineoutDeal.getDeal_validity_info());
        }
        if (!Intrinsics.e(dineoutDeal.getCustomer_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 15, dineoutDeal.getCustomer_name());
        }
        if (dineoutDeal.getGuest_info() != null) {
            DineoutDeal.GuestInfo.ADAPTER.encodeWithTag(protoWriter, 16, dineoutDeal.getGuest_info());
        }
        if (!Intrinsics.e(dineoutDeal.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 17, dineoutDeal.getOrder_id());
        }
        if (dineoutDeal.getCallout_text() != null) {
            RichText.ADAPTER.encodeWithTag(protoWriter, 18, dineoutDeal.getCallout_text());
        }
        if (dineoutDeal.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 19, dineoutDeal.getAccessibility());
        }
        if (dineoutDeal.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(protoWriter, 20, dineoutDeal.getBorder_style());
        }
        if (dineoutDeal.getTicket_count_info() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 21, dineoutDeal.getTicket_count_info());
        }
        if (!Intrinsics.e(dineoutDeal.getBooking_card_type(), DineoutDeal.BookingCardType.BOOKING_CARD_TYPE_INVALID.INSTANCE)) {
            DineoutDeal.BookingCardType.ADAPTER.encodeWithTag(protoWriter, 22, dineoutDeal.getBooking_card_type());
        }
        Nudge.ADAPTER.asRepeated().encodeWithTag(protoWriter, 23, dineoutDeal.getNudges());
        if (!Intrinsics.e(dineoutDeal.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 24, dineoutDeal.getBackground_image());
        }
        if (dineoutDeal.getCard_cta() != null) {
            protoAdapter.encodeWithTag(protoWriter, 25, dineoutDeal.getCard_cta());
        }
        protoWriter.writeBytes(dineoutDeal.unknownFields());
    }
}
