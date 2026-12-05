package com.swiggy.dinersone.deals.v1;

import com.google.type.Money;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        DurationOfTheWeek.DURATION_OF_THE_WEEK_INVALID duration_of_the_week_invalid = DurationOfTheWeek.DURATION_OF_THE_WEEK_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        AggregatedOfferType.AGGREGATED_OFFER_TYPE_INVALID aggregated_offer_type_invalid = AggregatedOfferType.AGGREGATED_OFFER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        boolean zBooleanValue = false;
        Money moneyDecode = null;
        DineoutOfferPresentationInfo dineoutOfferPresentationInfoDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        AggregatedOfferType aggregatedOfferTypeDecode = aggregated_offer_type_invalid;
        DurationOfTheWeek durationOfTheWeekDecode = duration_of_the_week_invalid;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DineoutAggregatedOfferInfo(strDecode, iIntValue, moneyDecode, strDecode2, durationOfTheWeekDecode, arrayList, aggregatedOfferTypeDecode, dineoutOfferPresentationInfoDecode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList = arrayList;
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    arrayList = arrayList;
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 3:
                    arrayList = arrayList;
                    moneyDecode = Money.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    arrayList = arrayList;
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    aggregatedOfferTypeDecode = aggregatedOfferTypeDecode;
                    strDecode = strDecode;
                    try {
                        strDecode = strDecode;
                        durationOfTheWeekDecode = DurationOfTheWeek.ADAPTER.decode(protoReader);
                        arrayList = arrayList;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        strDecode = strDecode;
                    }
                    aggregatedOfferTypeDecode = aggregatedOfferTypeDecode;
                    break;
                case 6:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    strDecode = strDecode;
                    aggregatedOfferTypeDecode = aggregatedOfferTypeDecode;
                    break;
                case 7:
                    try {
                        aggregatedOfferTypeDecode = AggregatedOfferType.ADAPTER.decode(protoReader);
                        arrayList = arrayList;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        strDecode = strDecode;
                        aggregatedOfferTypeDecode = aggregatedOfferTypeDecode;
                    }
                    break;
                case 8:
                    dineoutOfferPresentationInfoDecode = DineoutOfferPresentationInfo.ADAPTER.decode(protoReader);
                    arrayList = arrayList;
                    break;
                case 9:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = strDecode;
                    aggregatedOfferTypeDecode = aggregatedOfferTypeDecode;
                    break;
            }
            arrayList = arrayList;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DineoutAggregatedOfferInfo dineoutAggregatedOfferInfo = (DineoutAggregatedOfferInfo) obj;
        if (!Intrinsics.e(dineoutAggregatedOfferInfo.getAggregated_offer_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dineoutAggregatedOfferInfo.getAggregated_offer_name());
        }
        if (dineoutAggregatedOfferInfo.getAggregated_offer_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(dineoutAggregatedOfferInfo.getAggregated_offer_value()));
        }
        if (dineoutAggregatedOfferInfo.getAggregated_offer_amount() != null) {
            Money.ADAPTER.encodeWithTag(protoWriter, 3, dineoutAggregatedOfferInfo.getAggregated_offer_amount());
        }
        if (!Intrinsics.e(dineoutAggregatedOfferInfo.getAggregated_offer_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, dineoutAggregatedOfferInfo.getAggregated_offer_description());
        }
        if (!Intrinsics.e(dineoutAggregatedOfferInfo.getAggregated_offer_duration_of_the_week(), DurationOfTheWeek.DURATION_OF_THE_WEEK_INVALID.INSTANCE)) {
            DurationOfTheWeek.ADAPTER.encodeWithTag(protoWriter, 5, dineoutAggregatedOfferInfo.getAggregated_offer_duration_of_the_week());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 6, dineoutAggregatedOfferInfo.getAggregated_offer_terms_and_conditions());
        if (!Intrinsics.e(dineoutAggregatedOfferInfo.getAggregated_offer_type(), AggregatedOfferType.AGGREGATED_OFFER_TYPE_INVALID.INSTANCE)) {
            AggregatedOfferType.ADAPTER.encodeWithTag(protoWriter, 7, dineoutAggregatedOfferInfo.getAggregated_offer_type());
        }
        if (dineoutAggregatedOfferInfo.getDineout_offer_presentation_info() != null) {
            DineoutOfferPresentationInfo.ADAPTER.encodeWithTag(protoWriter, 8, dineoutAggregatedOfferInfo.getDineout_offer_presentation_info());
        }
        if (dineoutAggregatedOfferInfo.getIs_super()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, Boolean.valueOf(dineoutAggregatedOfferInfo.getIs_super()));
        }
        protoWriter.writeBytes(dineoutAggregatedOfferInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DineoutAggregatedOfferInfo dineoutAggregatedOfferInfo = (DineoutAggregatedOfferInfo) obj;
        int iE = dineoutAggregatedOfferInfo.unknownFields().e();
        if (!Intrinsics.e(dineoutAggregatedOfferInfo.getAggregated_offer_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dineoutAggregatedOfferInfo.getAggregated_offer_name());
        }
        if (dineoutAggregatedOfferInfo.getAggregated_offer_value() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(dineoutAggregatedOfferInfo.getAggregated_offer_value()));
        }
        if (dineoutAggregatedOfferInfo.getAggregated_offer_amount() != null) {
            iE += Money.ADAPTER.encodedSizeWithTag(3, dineoutAggregatedOfferInfo.getAggregated_offer_amount());
        }
        if (!Intrinsics.e(dineoutAggregatedOfferInfo.getAggregated_offer_description(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, dineoutAggregatedOfferInfo.getAggregated_offer_description());
        }
        if (!Intrinsics.e(dineoutAggregatedOfferInfo.getAggregated_offer_duration_of_the_week(), DurationOfTheWeek.DURATION_OF_THE_WEEK_INVALID.INSTANCE)) {
            iE += DurationOfTheWeek.ADAPTER.encodedSizeWithTag(5, dineoutAggregatedOfferInfo.getAggregated_offer_duration_of_the_week());
        }
        int iEncodedSizeWithTag = ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(6, dineoutAggregatedOfferInfo.getAggregated_offer_terms_and_conditions()) + iE;
        if (!Intrinsics.e(dineoutAggregatedOfferInfo.getAggregated_offer_type(), AggregatedOfferType.AGGREGATED_OFFER_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += AggregatedOfferType.ADAPTER.encodedSizeWithTag(7, dineoutAggregatedOfferInfo.getAggregated_offer_type());
        }
        if (dineoutAggregatedOfferInfo.getDineout_offer_presentation_info() != null) {
            iEncodedSizeWithTag += DineoutOfferPresentationInfo.ADAPTER.encodedSizeWithTag(8, dineoutAggregatedOfferInfo.getDineout_offer_presentation_info());
        }
        return dineoutAggregatedOfferInfo.getIs_super() ? ProtoAdapter.BOOL.encodedSizeWithTag(9, Boolean.valueOf(dineoutAggregatedOfferInfo.getIs_super())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DineoutAggregatedOfferInfo dineoutAggregatedOfferInfo = (DineoutAggregatedOfferInfo) obj;
        Money aggregated_offer_amount = dineoutAggregatedOfferInfo.getAggregated_offer_amount();
        Money moneyRedact = aggregated_offer_amount != null ? Money.ADAPTER.redact(aggregated_offer_amount) : null;
        DineoutOfferPresentationInfo dineout_offer_presentation_info = dineoutAggregatedOfferInfo.getDineout_offer_presentation_info();
        return DineoutAggregatedOfferInfo.a(dineoutAggregatedOfferInfo, moneyRedact, dineout_offer_presentation_info != null ? DineoutOfferPresentationInfo.ADAPTER.redact(dineout_offer_presentation_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DineoutAggregatedOfferInfo dineoutAggregatedOfferInfo = (DineoutAggregatedOfferInfo) obj;
        reverseProtoWriter.writeBytes(dineoutAggregatedOfferInfo.unknownFields());
        if (dineoutAggregatedOfferInfo.getIs_super()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 9, Boolean.valueOf(dineoutAggregatedOfferInfo.getIs_super()));
        }
        if (dineoutAggregatedOfferInfo.getDineout_offer_presentation_info() != null) {
            DineoutOfferPresentationInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 8, dineoutAggregatedOfferInfo.getDineout_offer_presentation_info());
        }
        if (!Intrinsics.e(dineoutAggregatedOfferInfo.getAggregated_offer_type(), AggregatedOfferType.AGGREGATED_OFFER_TYPE_INVALID.INSTANCE)) {
            AggregatedOfferType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, dineoutAggregatedOfferInfo.getAggregated_offer_type());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 6, dineoutAggregatedOfferInfo.getAggregated_offer_terms_and_conditions());
        if (!Intrinsics.e(dineoutAggregatedOfferInfo.getAggregated_offer_duration_of_the_week(), DurationOfTheWeek.DURATION_OF_THE_WEEK_INVALID.INSTANCE)) {
            DurationOfTheWeek.ADAPTER.encodeWithTag(reverseProtoWriter, 5, dineoutAggregatedOfferInfo.getAggregated_offer_duration_of_the_week());
        }
        if (!Intrinsics.e(dineoutAggregatedOfferInfo.getAggregated_offer_description(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, dineoutAggregatedOfferInfo.getAggregated_offer_description());
        }
        if (dineoutAggregatedOfferInfo.getAggregated_offer_amount() != null) {
            Money.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dineoutAggregatedOfferInfo.getAggregated_offer_amount());
        }
        if (dineoutAggregatedOfferInfo.getAggregated_offer_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(dineoutAggregatedOfferInfo.getAggregated_offer_value()));
        }
        if (Intrinsics.e(dineoutAggregatedOfferInfo.getAggregated_offer_name(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, dineoutAggregatedOfferInfo.getAggregated_offer_name());
    }
}
