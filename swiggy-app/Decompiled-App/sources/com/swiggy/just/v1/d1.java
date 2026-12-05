package com.swiggy.just.v1;

import com.google.type.Money;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Money moneyDecode = null;
        Money moneyDecode2 = null;
        Variation.Price.OfferApplied offerAppliedDecode = null;
        Variation.Price.MaxSaverPrice maxSaverPriceDecode = null;
        Variation.Price.FlashSalePriceDetails flashSalePriceDetailsDecode = null;
        Variation.Price.ReferencePrice referencePriceDecode = null;
        String strDecode = "";
        Money moneyDecode3 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.Price(moneyDecode, moneyDecode3, strDecode, moneyDecode2, offerAppliedDecode, maxSaverPriceDecode, flashSalePriceDetailsDecode, referencePriceDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                    referencePriceDecode = Variation.Price.ReferencePrice.ADAPTER.decode(protoReader);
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
        if (price.getReference_price() != null) {
            Variation.Price.ReferencePrice.ADAPTER.encodeWithTag(protoWriter, 8, price.getReference_price());
        }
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
        return price.getReference_price() != null ? Variation.Price.ReferencePrice.ADAPTER.encodedSizeWithTag(8, price.getReference_price()) + iE : iE;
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
        Variation.Price.FlashSalePriceDetails flashSalePriceDetailsRedact = flash_sale_price_details != null ? Variation.Price.FlashSalePriceDetails.ADAPTER.redact(flash_sale_price_details) : null;
        Variation.Price.ReferencePrice reference_price = price.getReference_price();
        return Variation.Price.a(price, moneyRedact, moneyRedact2, moneyRedact3, offerAppliedRedact, maxSaverPriceRedact, flashSalePriceDetailsRedact, reference_price != null ? Variation.Price.ReferencePrice.ADAPTER.redact(reference_price) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.Price price = (Variation.Price) obj;
        reverseProtoWriter.writeBytes(price.unknownFields());
        if (price.getReference_price() != null) {
            Variation.Price.ReferencePrice.ADAPTER.encodeWithTag(reverseProtoWriter, 8, price.getReference_price());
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
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, price.getUnit_level_price());
        }
        if (price.getOffer_price() != null) {
            Money.ADAPTER.encodeWithTag(reverseProtoWriter, 2, price.getOffer_price());
        }
        if (price.getMrp() != null) {
            Money.ADAPTER.encodeWithTag(reverseProtoWriter, 1, price.getMrp());
        }
    }
}
