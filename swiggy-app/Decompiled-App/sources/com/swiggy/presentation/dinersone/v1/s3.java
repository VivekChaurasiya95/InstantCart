package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.MenuImages;
import com.swiggy.gandalf.widgets.v2.PopUpEntity;
import com.swiggy.gandalf.widgets.v2.RichText;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        TicketDetail.DisplayType.DISPLAY_TYPE_INVALID display_type_invalid = TicketDetail.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Extremum extremumDecode = null;
        MenuImages menuImagesDecode = null;
        DealNote dealNoteDecode = null;
        DealNote dealNoteDecode2 = null;
        PopUpEntity popUpEntityDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        int iIntValue = 0;
        int iIntValue2 = 0;
        boolean zBooleanValue3 = false;
        int iIntValue3 = 0;
        int iIntValue4 = 0;
        TicketDetail.DisplayType displayTypeDecode = display_type_invalid;
        DineoutOffer dineoutOfferDecode = null;
        RichText richTextDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TicketDetail(dineoutOfferDecode, richTextDecode, strDecode, strDecode2, zBooleanValue, zBooleanValue2, extremumDecode, iIntValue, menuImagesDecode, strDecode3, dealNoteDecode, iIntValue2, zBooleanValue3, iIntValue3, dealNoteDecode2, popUpEntityDecode, displayTypeDecode, iIntValue4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    dineoutOfferDecode = DineoutOffer.ADAPTER.decode(protoReader);
                    continue;
                case 2:
                    richTextDecode = RichText.ADAPTER.decode(protoReader);
                    continue;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 5:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    continue;
                case 6:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    continue;
                case 7:
                    extremumDecode = Extremum.ADAPTER.decode(protoReader);
                    continue;
                case 8:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    continue;
                case 9:
                    menuImagesDecode = MenuImages.ADAPTER.decode(protoReader);
                    continue;
                case 10:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 11:
                    dealNoteDecode = DealNote.ADAPTER.decode(protoReader);
                    continue;
                case 12:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    continue;
                case 13:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    continue;
                case 14:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    continue;
                case 15:
                    dealNoteDecode2 = DealNote.ADAPTER.decode(protoReader);
                    continue;
                case 16:
                    popUpEntityDecode = PopUpEntity.ADAPTER.decode(protoReader);
                    continue;
                case 17:
                    try {
                        displayTypeDecode = TicketDetail.DisplayType.ADAPTER.decode(protoReader);
                        continue;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        displayTypeDecode = displayTypeDecode;
                        dineoutOfferDecode = dineoutOfferDecode;
                        richTextDecode = richTextDecode;
                    }
                    break;
                case 18:
                    iIntValue4 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    continue;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            displayTypeDecode = displayTypeDecode;
            dineoutOfferDecode = dineoutOfferDecode;
            richTextDecode = richTextDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TicketDetail ticketDetail = (TicketDetail) obj;
        if (ticketDetail.getOffer() != null) {
            DineoutOffer.ADAPTER.encodeWithTag(protoWriter, 1, ticketDetail.getOffer());
        }
        if (ticketDetail.getInventory_details() != null) {
            RichText.ADAPTER.encodeWithTag(protoWriter, 2, ticketDetail.getInventory_details());
        }
        if (!Intrinsics.e(ticketDetail.getDisplay_fee(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, ticketDetail.getDisplay_fee());
        }
        if (!Intrinsics.e(ticketDetail.getStrikethrough_fee(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, ticketDetail.getStrikethrough_fee());
        }
        if (ticketDetail.getIs_sold_out()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(ticketDetail.getIs_sold_out()));
        }
        if (ticketDetail.getIs_super()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(ticketDetail.getIs_super()));
        }
        if (ticketDetail.getMin_max_cover() != null) {
            Extremum.ADAPTER.encodeWithTag(protoWriter, 7, ticketDetail.getMin_max_cover());
        }
        if (ticketDetail.getDeal_price() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, Integer.valueOf(ticketDetail.getDeal_price()));
        }
        if (ticketDetail.getMenu_images() != null) {
            MenuImages.ADAPTER.encodeWithTag(protoWriter, 9, ticketDetail.getMenu_images());
        }
        if (!Intrinsics.e(ticketDetail.getDeal_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, ticketDetail.getDeal_category());
        }
        if (ticketDetail.getDeal_note() != null) {
            DealNote.ADAPTER.encodeWithTag(protoWriter, 11, ticketDetail.getDeal_note());
        }
        if (ticketDetail.getDiscount_percentage() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 12, Integer.valueOf(ticketDetail.getDiscount_percentage()));
        }
        if (ticketDetail.getIs_user_one()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 13, Boolean.valueOf(ticketDetail.getIs_user_one()));
        }
        if (ticketDetail.getTicket_id() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 14, Integer.valueOf(ticketDetail.getTicket_id()));
        }
        if (ticketDetail.getReminder_note() != null) {
            DealNote.ADAPTER.encodeWithTag(protoWriter, 15, ticketDetail.getReminder_note());
        }
        if (ticketDetail.getPop_up() != null) {
            PopUpEntity.ADAPTER.encodeWithTag(protoWriter, 16, ticketDetail.getPop_up());
        }
        if (!Intrinsics.e(ticketDetail.getDisplay_type(), TicketDetail.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE)) {
            TicketDetail.DisplayType.ADAPTER.encodeWithTag(protoWriter, 17, ticketDetail.getDisplay_type());
        }
        if (ticketDetail.getDefault_selection() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 18, Integer.valueOf(ticketDetail.getDefault_selection()));
        }
        protoWriter.writeBytes(ticketDetail.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TicketDetail ticketDetail = (TicketDetail) obj;
        int iE = ticketDetail.unknownFields().e();
        if (ticketDetail.getOffer() != null) {
            iE += DineoutOffer.ADAPTER.encodedSizeWithTag(1, ticketDetail.getOffer());
        }
        if (ticketDetail.getInventory_details() != null) {
            iE += RichText.ADAPTER.encodedSizeWithTag(2, ticketDetail.getInventory_details());
        }
        if (!Intrinsics.e(ticketDetail.getDisplay_fee(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, ticketDetail.getDisplay_fee());
        }
        if (!Intrinsics.e(ticketDetail.getStrikethrough_fee(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, ticketDetail.getStrikethrough_fee());
        }
        if (ticketDetail.getIs_sold_out()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(ticketDetail.getIs_sold_out()));
        }
        if (ticketDetail.getIs_super()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(ticketDetail.getIs_super()));
        }
        if (ticketDetail.getMin_max_cover() != null) {
            iE += Extremum.ADAPTER.encodedSizeWithTag(7, ticketDetail.getMin_max_cover());
        }
        if (ticketDetail.getDeal_price() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(8, Integer.valueOf(ticketDetail.getDeal_price()));
        }
        if (ticketDetail.getMenu_images() != null) {
            iE += MenuImages.ADAPTER.encodedSizeWithTag(9, ticketDetail.getMenu_images());
        }
        if (!Intrinsics.e(ticketDetail.getDeal_category(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, ticketDetail.getDeal_category());
        }
        if (ticketDetail.getDeal_note() != null) {
            iE += DealNote.ADAPTER.encodedSizeWithTag(11, ticketDetail.getDeal_note());
        }
        if (ticketDetail.getDiscount_percentage() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(12, Integer.valueOf(ticketDetail.getDiscount_percentage()));
        }
        if (ticketDetail.getIs_user_one()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(13, Boolean.valueOf(ticketDetail.getIs_user_one()));
        }
        if (ticketDetail.getTicket_id() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(14, Integer.valueOf(ticketDetail.getTicket_id()));
        }
        if (ticketDetail.getReminder_note() != null) {
            iE += DealNote.ADAPTER.encodedSizeWithTag(15, ticketDetail.getReminder_note());
        }
        if (ticketDetail.getPop_up() != null) {
            iE += PopUpEntity.ADAPTER.encodedSizeWithTag(16, ticketDetail.getPop_up());
        }
        if (!Intrinsics.e(ticketDetail.getDisplay_type(), TicketDetail.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE)) {
            iE += TicketDetail.DisplayType.ADAPTER.encodedSizeWithTag(17, ticketDetail.getDisplay_type());
        }
        return ticketDetail.getDefault_selection() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(18, Integer.valueOf(ticketDetail.getDefault_selection())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TicketDetail ticketDetail = (TicketDetail) obj;
        DineoutOffer offer = ticketDetail.getOffer();
        DineoutOffer dineoutOfferRedact = offer != null ? DineoutOffer.ADAPTER.redact(offer) : null;
        RichText inventory_details = ticketDetail.getInventory_details();
        RichText richTextRedact = inventory_details != null ? RichText.ADAPTER.redact(inventory_details) : null;
        Extremum min_max_cover = ticketDetail.getMin_max_cover();
        Extremum extremumRedact = min_max_cover != null ? Extremum.ADAPTER.redact(min_max_cover) : null;
        MenuImages menu_images = ticketDetail.getMenu_images();
        MenuImages menuImagesRedact = menu_images != null ? MenuImages.ADAPTER.redact(menu_images) : null;
        DealNote deal_note = ticketDetail.getDeal_note();
        DealNote dealNoteRedact = deal_note != null ? DealNote.ADAPTER.redact(deal_note) : null;
        DealNote reminder_note = ticketDetail.getReminder_note();
        DealNote dealNoteRedact2 = reminder_note != null ? DealNote.ADAPTER.redact(reminder_note) : null;
        PopUpEntity pop_up = ticketDetail.getPop_up();
        return TicketDetail.a(ticketDetail, dineoutOfferRedact, richTextRedact, extremumRedact, menuImagesRedact, dealNoteRedact, dealNoteRedact2, pop_up != null ? PopUpEntity.ADAPTER.redact(pop_up) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TicketDetail ticketDetail = (TicketDetail) obj;
        reverseProtoWriter.writeBytes(ticketDetail.unknownFields());
        if (ticketDetail.getDefault_selection() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 18, Integer.valueOf(ticketDetail.getDefault_selection()));
        }
        if (!Intrinsics.e(ticketDetail.getDisplay_type(), TicketDetail.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE)) {
            TicketDetail.DisplayType.ADAPTER.encodeWithTag(reverseProtoWriter, 17, ticketDetail.getDisplay_type());
        }
        if (ticketDetail.getPop_up() != null) {
            PopUpEntity.ADAPTER.encodeWithTag(reverseProtoWriter, 16, ticketDetail.getPop_up());
        }
        if (ticketDetail.getReminder_note() != null) {
            DealNote.ADAPTER.encodeWithTag(reverseProtoWriter, 15, ticketDetail.getReminder_note());
        }
        if (ticketDetail.getTicket_id() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 14, Integer.valueOf(ticketDetail.getTicket_id()));
        }
        if (ticketDetail.getIs_user_one()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 13, Boolean.valueOf(ticketDetail.getIs_user_one()));
        }
        if (ticketDetail.getDiscount_percentage() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 12, Integer.valueOf(ticketDetail.getDiscount_percentage()));
        }
        if (ticketDetail.getDeal_note() != null) {
            DealNote.ADAPTER.encodeWithTag(reverseProtoWriter, 11, ticketDetail.getDeal_note());
        }
        if (!Intrinsics.e(ticketDetail.getDeal_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, ticketDetail.getDeal_category());
        }
        if (ticketDetail.getMenu_images() != null) {
            MenuImages.ADAPTER.encodeWithTag(reverseProtoWriter, 9, ticketDetail.getMenu_images());
        }
        if (ticketDetail.getDeal_price() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 8, Integer.valueOf(ticketDetail.getDeal_price()));
        }
        if (ticketDetail.getMin_max_cover() != null) {
            Extremum.ADAPTER.encodeWithTag(reverseProtoWriter, 7, ticketDetail.getMin_max_cover());
        }
        if (ticketDetail.getIs_super()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(ticketDetail.getIs_super()));
        }
        if (ticketDetail.getIs_sold_out()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(ticketDetail.getIs_sold_out()));
        }
        if (!Intrinsics.e(ticketDetail.getStrikethrough_fee(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, ticketDetail.getStrikethrough_fee());
        }
        if (!Intrinsics.e(ticketDetail.getDisplay_fee(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, ticketDetail.getDisplay_fee());
        }
        if (ticketDetail.getInventory_details() != null) {
            RichText.ADAPTER.encodeWithTag(reverseProtoWriter, 2, ticketDetail.getInventory_details());
        }
        if (ticketDetail.getOffer() != null) {
            DineoutOffer.ADAPTER.encodeWithTag(reverseProtoWriter, 1, ticketDetail.getOffer());
        }
    }
}
