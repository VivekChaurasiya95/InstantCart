package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Button;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.Tag;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        DineoutRestaurantInfo.ContentAlignment contentAlignmentDecode = DineoutRestaurantInfo.ContentAlignment.CONTENT_ALIGNMENT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        TextInfo textInfoDecode = null;
        DineoutRestaurantInfo.Offers offersDecode = null;
        com.swiggy.gandalf.widgets.v2.Icon iconDecode = null;
        Button buttonDecode = null;
        BookingSlots bookingSlotsDecode = null;
        DineoutRestaurantInfo.Content contentDecode = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            DineoutRestaurantInfo.ContentAlignment contentAlignment = contentAlignmentDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DineoutRestaurantInfo(strDecode4, strDecode5, strDecode, textInfoDecode, arrayList, offersDecode, iconDecode, zBooleanValue, zBooleanValue2, strDecode2, arrayList2, buttonDecode, arrayList3, contentAlignment, bookingSlotsDecode, contentDecode, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    contentAlignmentDecode = contentAlignment;
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    contentAlignmentDecode = contentAlignment;
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    contentAlignmentDecode = contentAlignment;
                    break;
                case 4:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    contentAlignmentDecode = contentAlignment;
                    break;
                case 5:
                    arrayList.add(TextInfo.ADAPTER.decode(protoReader));
                    contentAlignmentDecode = contentAlignment;
                    strDecode4 = strDecode4;
                    strDecode5 = strDecode5;
                    strDecode = strDecode;
                    break;
                case 6:
                    offersDecode = DineoutRestaurantInfo.Offers.ADAPTER.decode(protoReader);
                    contentAlignmentDecode = contentAlignment;
                    break;
                case 7:
                    iconDecode = com.swiggy.gandalf.widgets.v2.Icon.ADAPTER.decode(protoReader);
                    contentAlignmentDecode = contentAlignment;
                    break;
                case 8:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    contentAlignmentDecode = contentAlignment;
                    break;
                case 9:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    contentAlignmentDecode = contentAlignment;
                    break;
                case 10:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    contentAlignmentDecode = contentAlignment;
                    break;
                case 11:
                    arrayList2.add(Tag.ADAPTER.decode(protoReader));
                    contentAlignmentDecode = contentAlignment;
                    strDecode4 = strDecode4;
                    strDecode5 = strDecode5;
                    strDecode = strDecode;
                    break;
                case 12:
                    buttonDecode = Button.ADAPTER.decode(protoReader);
                    contentAlignmentDecode = contentAlignment;
                    break;
                case 13:
                    arrayList3.add(Media.ADAPTER.decode(protoReader));
                    contentAlignmentDecode = contentAlignment;
                    strDecode4 = strDecode4;
                    strDecode5 = strDecode5;
                    strDecode = strDecode;
                    break;
                case 14:
                    try {
                        contentAlignmentDecode = DineoutRestaurantInfo.ContentAlignment.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        contentAlignmentDecode = contentAlignment;
                        strDecode4 = strDecode4;
                        strDecode5 = strDecode5;
                        strDecode = strDecode;
                    }
                    break;
                case 15:
                    bookingSlotsDecode = BookingSlots.ADAPTER.decode(protoReader);
                    contentAlignmentDecode = contentAlignment;
                    break;
                case 16:
                    contentDecode = DineoutRestaurantInfo.Content.ADAPTER.decode(protoReader);
                    contentAlignmentDecode = contentAlignment;
                    break;
                case 17:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    contentAlignmentDecode = contentAlignment;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    contentAlignmentDecode = contentAlignment;
                    strDecode4 = strDecode4;
                    strDecode5 = strDecode5;
                    strDecode = strDecode;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DineoutRestaurantInfo dineoutRestaurantInfo = (DineoutRestaurantInfo) obj;
        if (!Intrinsics.e(dineoutRestaurantInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dineoutRestaurantInfo.getId());
        }
        if (!Intrinsics.e(dineoutRestaurantInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dineoutRestaurantInfo.getName());
        }
        if (!Intrinsics.e(dineoutRestaurantInfo.getRating(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, dineoutRestaurantInfo.getRating());
        }
        if (dineoutRestaurantInfo.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 4, dineoutRestaurantInfo.getTitle());
        }
        TextInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, dineoutRestaurantInfo.getSecondary_info());
        if (dineoutRestaurantInfo.getOffers() != null) {
            DineoutRestaurantInfo.Offers.ADAPTER.encodeWithTag(protoWriter, 6, dineoutRestaurantInfo.getOffers());
        }
        if (dineoutRestaurantInfo.getBrand_logo() != null) {
            com.swiggy.gandalf.widgets.v2.Icon.ADAPTER.encodeWithTag(protoWriter, 7, dineoutRestaurantInfo.getBrand_logo());
        }
        if (dineoutRestaurantInfo.getIs_favourite()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(dineoutRestaurantInfo.getIs_favourite()));
        }
        if (dineoutRestaurantInfo.getPromoted()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, Boolean.valueOf(dineoutRestaurantInfo.getPromoted()));
        }
        if (!Intrinsics.e(dineoutRestaurantInfo.getAd_tracking_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, dineoutRestaurantInfo.getAd_tracking_id());
        }
        Tag.ADAPTER.asRepeated().encodeWithTag(protoWriter, 11, dineoutRestaurantInfo.getTags());
        if (dineoutRestaurantInfo.getPrimary_button() != null) {
            Button.ADAPTER.encodeWithTag(protoWriter, 12, dineoutRestaurantInfo.getPrimary_button());
        }
        Media.ADAPTER.asRepeated().encodeWithTag(protoWriter, 13, dineoutRestaurantInfo.getMedia_files());
        if (!Intrinsics.e(dineoutRestaurantInfo.getContent_alignment(), DineoutRestaurantInfo.ContentAlignment.CONTENT_ALIGNMENT_INVALID.INSTANCE)) {
            DineoutRestaurantInfo.ContentAlignment.ADAPTER.encodeWithTag(protoWriter, 14, dineoutRestaurantInfo.getContent_alignment());
        }
        if (dineoutRestaurantInfo.getSlots() != null) {
            BookingSlots.ADAPTER.encodeWithTag(protoWriter, 15, dineoutRestaurantInfo.getSlots());
        }
        if (dineoutRestaurantInfo.getDescription() != null) {
            DineoutRestaurantInfo.Content.ADAPTER.encodeWithTag(protoWriter, 16, dineoutRestaurantInfo.getDescription());
        }
        if (!Intrinsics.e(dineoutRestaurantInfo.getBrand_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 17, dineoutRestaurantInfo.getBrand_id());
        }
        protoWriter.writeBytes(dineoutRestaurantInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DineoutRestaurantInfo dineoutRestaurantInfo = (DineoutRestaurantInfo) obj;
        int iE = dineoutRestaurantInfo.unknownFields().e();
        if (!Intrinsics.e(dineoutRestaurantInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dineoutRestaurantInfo.getId());
        }
        if (!Intrinsics.e(dineoutRestaurantInfo.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dineoutRestaurantInfo.getName());
        }
        if (!Intrinsics.e(dineoutRestaurantInfo.getRating(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, dineoutRestaurantInfo.getRating());
        }
        if (dineoutRestaurantInfo.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(4, dineoutRestaurantInfo.getTitle());
        }
        int iEncodedSizeWithTag = TextInfo.ADAPTER.asRepeated().encodedSizeWithTag(5, dineoutRestaurantInfo.getSecondary_info()) + iE;
        if (dineoutRestaurantInfo.getOffers() != null) {
            iEncodedSizeWithTag += DineoutRestaurantInfo.Offers.ADAPTER.encodedSizeWithTag(6, dineoutRestaurantInfo.getOffers());
        }
        if (dineoutRestaurantInfo.getBrand_logo() != null) {
            iEncodedSizeWithTag += com.swiggy.gandalf.widgets.v2.Icon.ADAPTER.encodedSizeWithTag(7, dineoutRestaurantInfo.getBrand_logo());
        }
        if (dineoutRestaurantInfo.getIs_favourite()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(dineoutRestaurantInfo.getIs_favourite()));
        }
        if (dineoutRestaurantInfo.getPromoted()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(9, Boolean.valueOf(dineoutRestaurantInfo.getPromoted()));
        }
        if (!Intrinsics.e(dineoutRestaurantInfo.getAd_tracking_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(10, dineoutRestaurantInfo.getAd_tracking_id());
        }
        int iEncodedSizeWithTag2 = Tag.ADAPTER.asRepeated().encodedSizeWithTag(11, dineoutRestaurantInfo.getTags()) + iEncodedSizeWithTag;
        if (dineoutRestaurantInfo.getPrimary_button() != null) {
            iEncodedSizeWithTag2 += Button.ADAPTER.encodedSizeWithTag(12, dineoutRestaurantInfo.getPrimary_button());
        }
        int iEncodedSizeWithTag3 = Media.ADAPTER.asRepeated().encodedSizeWithTag(13, dineoutRestaurantInfo.getMedia_files()) + iEncodedSizeWithTag2;
        if (!Intrinsics.e(dineoutRestaurantInfo.getContent_alignment(), DineoutRestaurantInfo.ContentAlignment.CONTENT_ALIGNMENT_INVALID.INSTANCE)) {
            iEncodedSizeWithTag3 += DineoutRestaurantInfo.ContentAlignment.ADAPTER.encodedSizeWithTag(14, dineoutRestaurantInfo.getContent_alignment());
        }
        if (dineoutRestaurantInfo.getSlots() != null) {
            iEncodedSizeWithTag3 += BookingSlots.ADAPTER.encodedSizeWithTag(15, dineoutRestaurantInfo.getSlots());
        }
        if (dineoutRestaurantInfo.getDescription() != null) {
            iEncodedSizeWithTag3 += DineoutRestaurantInfo.Content.ADAPTER.encodedSizeWithTag(16, dineoutRestaurantInfo.getDescription());
        }
        return !Intrinsics.e(dineoutRestaurantInfo.getBrand_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(17, dineoutRestaurantInfo.getBrand_id()) + iEncodedSizeWithTag3 : iEncodedSizeWithTag3;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DineoutRestaurantInfo dineoutRestaurantInfo = (DineoutRestaurantInfo) obj;
        TextInfo title = dineoutRestaurantInfo.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        List listM256redactElements = Internal.m256redactElements(dineoutRestaurantInfo.getSecondary_info(), TextInfo.ADAPTER);
        DineoutRestaurantInfo.Offers offers = dineoutRestaurantInfo.getOffers();
        DineoutRestaurantInfo.Offers offersRedact = offers != null ? DineoutRestaurantInfo.Offers.ADAPTER.redact(offers) : null;
        com.swiggy.gandalf.widgets.v2.Icon brand_logo = dineoutRestaurantInfo.getBrand_logo();
        com.swiggy.gandalf.widgets.v2.Icon iconRedact = brand_logo != null ? com.swiggy.gandalf.widgets.v2.Icon.ADAPTER.redact(brand_logo) : null;
        List listM256redactElements2 = Internal.m256redactElements(dineoutRestaurantInfo.getTags(), Tag.ADAPTER);
        Button primary_button = dineoutRestaurantInfo.getPrimary_button();
        Button buttonRedact = primary_button != null ? Button.ADAPTER.redact(primary_button) : null;
        List listM256redactElements3 = Internal.m256redactElements(dineoutRestaurantInfo.getMedia_files(), Media.ADAPTER);
        BookingSlots slots = dineoutRestaurantInfo.getSlots();
        BookingSlots bookingSlotsRedact = slots != null ? BookingSlots.ADAPTER.redact(slots) : null;
        DineoutRestaurantInfo.Content description = dineoutRestaurantInfo.getDescription();
        return DineoutRestaurantInfo.a(dineoutRestaurantInfo, textInfoRedact, listM256redactElements, offersRedact, iconRedact, listM256redactElements2, buttonRedact, listM256redactElements3, bookingSlotsRedact, description != null ? DineoutRestaurantInfo.Content.ADAPTER.redact(description) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DineoutRestaurantInfo dineoutRestaurantInfo = (DineoutRestaurantInfo) obj;
        reverseProtoWriter.writeBytes(dineoutRestaurantInfo.unknownFields());
        if (!Intrinsics.e(dineoutRestaurantInfo.getBrand_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 17, dineoutRestaurantInfo.getBrand_id());
        }
        if (dineoutRestaurantInfo.getDescription() != null) {
            DineoutRestaurantInfo.Content.ADAPTER.encodeWithTag(reverseProtoWriter, 16, dineoutRestaurantInfo.getDescription());
        }
        if (dineoutRestaurantInfo.getSlots() != null) {
            BookingSlots.ADAPTER.encodeWithTag(reverseProtoWriter, 15, dineoutRestaurantInfo.getSlots());
        }
        if (!Intrinsics.e(dineoutRestaurantInfo.getContent_alignment(), DineoutRestaurantInfo.ContentAlignment.CONTENT_ALIGNMENT_INVALID.INSTANCE)) {
            DineoutRestaurantInfo.ContentAlignment.ADAPTER.encodeWithTag(reverseProtoWriter, 14, dineoutRestaurantInfo.getContent_alignment());
        }
        Media.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 13, dineoutRestaurantInfo.getMedia_files());
        if (dineoutRestaurantInfo.getPrimary_button() != null) {
            Button.ADAPTER.encodeWithTag(reverseProtoWriter, 12, dineoutRestaurantInfo.getPrimary_button());
        }
        Tag.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 11, dineoutRestaurantInfo.getTags());
        if (!Intrinsics.e(dineoutRestaurantInfo.getAd_tracking_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, dineoutRestaurantInfo.getAd_tracking_id());
        }
        if (dineoutRestaurantInfo.getPromoted()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 9, Boolean.valueOf(dineoutRestaurantInfo.getPromoted()));
        }
        if (dineoutRestaurantInfo.getIs_favourite()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(dineoutRestaurantInfo.getIs_favourite()));
        }
        if (dineoutRestaurantInfo.getBrand_logo() != null) {
            com.swiggy.gandalf.widgets.v2.Icon.ADAPTER.encodeWithTag(reverseProtoWriter, 7, dineoutRestaurantInfo.getBrand_logo());
        }
        if (dineoutRestaurantInfo.getOffers() != null) {
            DineoutRestaurantInfo.Offers.ADAPTER.encodeWithTag(reverseProtoWriter, 6, dineoutRestaurantInfo.getOffers());
        }
        ProtoAdapter<TextInfo> protoAdapter = TextInfo.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 5, dineoutRestaurantInfo.getSecondary_info());
        if (dineoutRestaurantInfo.getTitle() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, dineoutRestaurantInfo.getTitle());
        }
        if (!Intrinsics.e(dineoutRestaurantInfo.getRating(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, dineoutRestaurantInfo.getRating());
        }
        if (!Intrinsics.e(dineoutRestaurantInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dineoutRestaurantInfo.getName());
        }
        if (Intrinsics.e(dineoutRestaurantInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, dineoutRestaurantInfo.getId());
    }
}
