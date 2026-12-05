package com.swiggy.assure.v1;

import com.google.type.Money;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class s0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Money moneyDecode = null;
        Money moneyDecode2 = null;
        Variation.Price.OfferApplied offerAppliedDecode = null;
        Variation.Price.MaxSaverPrice maxSaverPriceDecode = null;
        Variation.Price.FlashSalePriceDetails flashSalePriceDetailsDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        Money moneyDecode3 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.Price(moneyDecode, moneyDecode3, strDecode, moneyDecode2, offerAppliedDecode, maxSaverPriceDecode, flashSalePriceDetailsDecode, strDecode2, strDecode3, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    moneyDecode = Money.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    moneyDecode3 = Money.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    moneyDecode2 = Money.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    offerAppliedDecode = Variation.Price.OfferApplied.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    maxSaverPriceDecode = Variation.Price.MaxSaverPrice.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    flashSalePriceDetailsDecode = Variation.Price.FlashSalePriceDetails.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.Price price = (Variation.Price) obj;
        if (price.getMrp() != null) {
            Money.ADAPTER.encodeWithTag(protoWriter, 1, price.getMrp());
        }
        if (price.getOffer_price() != null) {
            Money.ADAPTER.encodeWithTag(protoWriter, 2, price.getOffer_price());
        }
        if (!Intrinsics.e(price.getUnit_level_price(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, price.getUnit_level_price());
        }
        if (price.getDiscount_value() != null) {
            Money.ADAPTER.encodeWithTag(protoWriter, 4, price.getDiscount_value());
        }
        if (price.getOffer_applied() != null) {
            Variation.Price.OfferApplied.ADAPTER.encodeWithTag(protoWriter, 5, price.getOffer_applied());
        }
        if (price.getMax_saver_price() != null) {
            Variation.Price.MaxSaverPrice.ADAPTER.encodeWithTag(protoWriter, 6, price.getMax_saver_price());
        }
        if (price.getFlash_sale_price_details() != null) {
            Variation.Price.FlashSalePriceDetails.ADAPTER.encodeWithTag(protoWriter, 7, price.getFlash_sale_price_details());
        }
        if (!Intrinsics.e(price.getBase_price(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, price.getBase_price());
        }
        if (!Intrinsics.e(price.getFinal_price(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, price.getFinal_price());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 10, price.getLaddering_discounts());
        protoWriter.writeBytes(price.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.Price price = (Variation.Price) obj;
        int iE = price.unknownFields().e();
        if (price.getMrp() != null) {
            iE += Money.ADAPTER.encodedSizeWithTag(1, price.getMrp());
        }
        if (price.getOffer_price() != null) {
            iE += Money.ADAPTER.encodedSizeWithTag(2, price.getOffer_price());
        }
        if (!Intrinsics.e(price.getUnit_level_price(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, price.getUnit_level_price());
        }
        if (price.getDiscount_value() != null) {
            iE += Money.ADAPTER.encodedSizeWithTag(4, price.getDiscount_value());
        }
        if (price.getOffer_applied() != null) {
            iE += Variation.Price.OfferApplied.ADAPTER.encodedSizeWithTag(5, price.getOffer_applied());
        }
        if (price.getMax_saver_price() != null) {
            iE += Variation.Price.MaxSaverPrice.ADAPTER.encodedSizeWithTag(6, price.getMax_saver_price());
        }
        if (price.getFlash_sale_price_details() != null) {
            iE += Variation.Price.FlashSalePriceDetails.ADAPTER.encodedSizeWithTag(7, price.getFlash_sale_price_details());
        }
        if (!Intrinsics.e(price.getBase_price(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, price.getBase_price());
        }
        if (!Intrinsics.e(price.getFinal_price(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, price.getFinal_price());
        }
        return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(10, price.getLaddering_discounts()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Variation.Price price = (Variation.Price) obj;
        Money mrp = price.getMrp();
        Money moneyRedact = mrp != null ? Money.ADAPTER.redact(mrp) : null;
        Money offer_price = price.getOffer_price();
        Money moneyRedact2 = offer_price != null ? Money.ADAPTER.redact(offer_price) : null;
        Money discount_value = price.getDiscount_value();
        Money moneyRedact3 = discount_value != null ? Money.ADAPTER.redact(discount_value) : null;
        Variation.Price.OfferApplied offer_applied = price.getOffer_applied();
        Variation.Price.OfferApplied offerAppliedRedact = offer_applied != null ? Variation.Price.OfferApplied.ADAPTER.redact(offer_applied) : null;
        Variation.Price.MaxSaverPrice max_saver_price = price.getMax_saver_price();
        Variation.Price.MaxSaverPrice maxSaverPriceRedact = max_saver_price != null ? Variation.Price.MaxSaverPrice.ADAPTER.redact(max_saver_price) : null;
        Variation.Price.FlashSalePriceDetails flash_sale_price_details = price.getFlash_sale_price_details();
        return Variation.Price.a(price, moneyRedact, moneyRedact2, moneyRedact3, offerAppliedRedact, maxSaverPriceRedact, flash_sale_price_details != null ? Variation.Price.FlashSalePriceDetails.ADAPTER.redact(flash_sale_price_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.Price price = (Variation.Price) obj;
        reverseProtoWriter.writeBytes(price.unknownFields());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 10, price.getLaddering_discounts());
        if (!Intrinsics.e(price.getFinal_price(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 9, price.getFinal_price());
        }
        if (!Intrinsics.e(price.getBase_price(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 8, price.getBase_price());
        }
        if (price.getFlash_sale_price_details() != null) {
            Variation.Price.FlashSalePriceDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 7, price.getFlash_sale_price_details());
        }
        if (price.getMax_saver_price() != null) {
            Variation.Price.MaxSaverPrice.ADAPTER.encodeWithTag(reverseProtoWriter, 6, price.getMax_saver_price());
        }
        if (price.getOffer_applied() != null) {
            Variation.Price.OfferApplied.ADAPTER.encodeWithTag(reverseProtoWriter, 5, price.getOffer_applied());
        }
        if (price.getDiscount_value() != null) {
            Money.ADAPTER.encodeWithTag(reverseProtoWriter, 4, price.getDiscount_value());
        }
        if (!Intrinsics.e(price.getUnit_level_price(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, price.getUnit_level_price());
        }
        if (price.getOffer_price() != null) {
            Money.ADAPTER.encodeWithTag(reverseProtoWriter, 2, price.getOffer_price());
        }
        if (price.getMrp() != null) {
            Money.ADAPTER.encodeWithTag(reverseProtoWriter, 1, price.getMrp());
        }
    }
}
