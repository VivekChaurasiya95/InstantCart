package com.swiggy.im.v1;

import com.google.type.Money;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Variation.Price.SalePriceType salePriceTypeDecode = Variation.Price.SalePriceType.SALE_PRICE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Variation.Price.OfferApplied offerAppliedDecode = null;
        Variation.Price.PassPriceDetails passPriceDetailsDecode = null;
        String strDecode = "";
        Money moneyDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.Price.SalePrice(salePriceTypeDecode, moneyDecode, strDecode, offerAppliedDecode, passPriceDetailsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    salePriceTypeDecode = Variation.Price.SalePriceType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                moneyDecode = Money.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                offerAppliedDecode = Variation.Price.OfferApplied.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                passPriceDetailsDecode = Variation.Price.PassPriceDetails.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.Price.SalePrice salePrice = (Variation.Price.SalePrice) obj;
        if (!Intrinsics.e(salePrice.getPrice_type(), Variation.Price.SalePriceType.SALE_PRICE_TYPE_INVALID.INSTANCE)) {
            Variation.Price.SalePriceType.ADAPTER.encodeWithTag(protoWriter, 1, salePrice.getPrice_type());
        }
        if (salePrice.getOffer_price() != null) {
            Money.ADAPTER.encodeWithTag(protoWriter, 2, salePrice.getOffer_price());
        }
        if (!Intrinsics.e(salePrice.getUnit_level_price(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, salePrice.getUnit_level_price());
        }
        if (salePrice.getOffer_details() != null) {
            Variation.Price.OfferApplied.ADAPTER.encodeWithTag(protoWriter, 4, salePrice.getOffer_details());
        }
        Variation.Price.PassPriceDetails.ADAPTER.encodeWithTag(protoWriter, 5, salePrice.getPass_price_details());
        protoWriter.writeBytes(salePrice.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.Price.SalePrice salePrice = (Variation.Price.SalePrice) obj;
        int iE = salePrice.unknownFields().e();
        if (!Intrinsics.e(salePrice.getPrice_type(), Variation.Price.SalePriceType.SALE_PRICE_TYPE_INVALID.INSTANCE)) {
            iE += Variation.Price.SalePriceType.ADAPTER.encodedSizeWithTag(1, salePrice.getPrice_type());
        }
        if (salePrice.getOffer_price() != null) {
            iE += Money.ADAPTER.encodedSizeWithTag(2, salePrice.getOffer_price());
        }
        if (!Intrinsics.e(salePrice.getUnit_level_price(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, salePrice.getUnit_level_price());
        }
        if (salePrice.getOffer_details() != null) {
            iE += Variation.Price.OfferApplied.ADAPTER.encodedSizeWithTag(4, salePrice.getOffer_details());
        }
        return Variation.Price.PassPriceDetails.ADAPTER.encodedSizeWithTag(5, salePrice.getPass_price_details()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Variation.Price.SalePrice salePrice = (Variation.Price.SalePrice) obj;
        Money offer_price = salePrice.getOffer_price();
        Money moneyRedact = offer_price != null ? Money.ADAPTER.redact(offer_price) : null;
        Variation.Price.OfferApplied offer_details = salePrice.getOffer_details();
        Variation.Price.OfferApplied offerAppliedRedact = offer_details != null ? Variation.Price.OfferApplied.ADAPTER.redact(offer_details) : null;
        Variation.Price.PassPriceDetails pass_price_details = salePrice.getPass_price_details();
        return Variation.Price.SalePrice.a(salePrice, moneyRedact, offerAppliedRedact, pass_price_details != null ? Variation.Price.PassPriceDetails.ADAPTER.redact(pass_price_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.Price.SalePrice salePrice = (Variation.Price.SalePrice) obj;
        reverseProtoWriter.writeBytes(salePrice.unknownFields());
        Variation.Price.PassPriceDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 5, salePrice.getPass_price_details());
        if (salePrice.getOffer_details() != null) {
            Variation.Price.OfferApplied.ADAPTER.encodeWithTag(reverseProtoWriter, 4, salePrice.getOffer_details());
        }
        if (!Intrinsics.e(salePrice.getUnit_level_price(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, salePrice.getUnit_level_price());
        }
        if (salePrice.getOffer_price() != null) {
            Money.ADAPTER.encodeWithTag(reverseProtoWriter, 2, salePrice.getOffer_price());
        }
        if (Intrinsics.e(salePrice.getPrice_type(), Variation.Price.SalePriceType.SALE_PRICE_TYPE_INVALID.INSTANCE)) {
            return;
        }
        Variation.Price.SalePriceType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, salePrice.getPrice_type());
    }
}
