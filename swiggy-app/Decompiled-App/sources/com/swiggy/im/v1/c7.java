package com.swiggy.im.v1;

import com.google.type.Money;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Money moneyDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        int iIntValue = 0;
        Money moneyDecode2 = null;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.Price.FlashSalePriceDetails(moneyDecode, moneyDecode2, strDecode5, strDecode, iIntValue, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    moneyDecode = Money.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    moneyDecode2 = Money.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.Price.FlashSalePriceDetails flashSalePriceDetails = (Variation.Price.FlashSalePriceDetails) obj;
        if (flashSalePriceDetails.getFlash_sale_price() != null) {
            Money.ADAPTER.encodeWithTag(protoWriter, 1, flashSalePriceDetails.getFlash_sale_price());
        }
        if (flashSalePriceDetails.getNon_flash_sale_price() != null) {
            Money.ADAPTER.encodeWithTag(protoWriter, 2, flashSalePriceDetails.getNon_flash_sale_price());
        }
        if (!Intrinsics.e(flashSalePriceDetails.getNon_flash_sale_listing_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, flashSalePriceDetails.getNon_flash_sale_listing_description());
        }
        if (!Intrinsics.e(flashSalePriceDetails.getNon_flash_sale_unit_level_price(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, flashSalePriceDetails.getNon_flash_sale_unit_level_price());
        }
        if (flashSalePriceDetails.getRedemption_units() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(flashSalePriceDetails.getRedemption_units()));
        }
        if (!Intrinsics.e(flashSalePriceDetails.getRedemption_limit_exceeded_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, flashSalePriceDetails.getRedemption_limit_exceeded_message());
        }
        if (!Intrinsics.e(flashSalePriceDetails.getFlash_sale_end_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, flashSalePriceDetails.getFlash_sale_end_time());
        }
        if (!Intrinsics.e(flashSalePriceDetails.getRedemption_limit_exceeded_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, flashSalePriceDetails.getRedemption_limit_exceeded_title());
        }
        protoWriter.writeBytes(flashSalePriceDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.Price.FlashSalePriceDetails flashSalePriceDetails = (Variation.Price.FlashSalePriceDetails) obj;
        int iE = flashSalePriceDetails.unknownFields().e();
        if (flashSalePriceDetails.getFlash_sale_price() != null) {
            iE += Money.ADAPTER.encodedSizeWithTag(1, flashSalePriceDetails.getFlash_sale_price());
        }
        if (flashSalePriceDetails.getNon_flash_sale_price() != null) {
            iE += Money.ADAPTER.encodedSizeWithTag(2, flashSalePriceDetails.getNon_flash_sale_price());
        }
        if (!Intrinsics.e(flashSalePriceDetails.getNon_flash_sale_listing_description(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, flashSalePriceDetails.getNon_flash_sale_listing_description());
        }
        if (!Intrinsics.e(flashSalePriceDetails.getNon_flash_sale_unit_level_price(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, flashSalePriceDetails.getNon_flash_sale_unit_level_price());
        }
        if (flashSalePriceDetails.getRedemption_units() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(flashSalePriceDetails.getRedemption_units()));
        }
        if (!Intrinsics.e(flashSalePriceDetails.getRedemption_limit_exceeded_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, flashSalePriceDetails.getRedemption_limit_exceeded_message());
        }
        if (!Intrinsics.e(flashSalePriceDetails.getFlash_sale_end_time(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, flashSalePriceDetails.getFlash_sale_end_time());
        }
        return !Intrinsics.e(flashSalePriceDetails.getRedemption_limit_exceeded_title(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(8, flashSalePriceDetails.getRedemption_limit_exceeded_title()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Variation.Price.FlashSalePriceDetails flashSalePriceDetails = (Variation.Price.FlashSalePriceDetails) obj;
        Money flash_sale_price = flashSalePriceDetails.getFlash_sale_price();
        Money moneyRedact = flash_sale_price != null ? Money.ADAPTER.redact(flash_sale_price) : null;
        Money non_flash_sale_price = flashSalePriceDetails.getNon_flash_sale_price();
        return Variation.Price.FlashSalePriceDetails.a(flashSalePriceDetails, moneyRedact, non_flash_sale_price != null ? Money.ADAPTER.redact(non_flash_sale_price) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.Price.FlashSalePriceDetails flashSalePriceDetails = (Variation.Price.FlashSalePriceDetails) obj;
        reverseProtoWriter.writeBytes(flashSalePriceDetails.unknownFields());
        if (!Intrinsics.e(flashSalePriceDetails.getRedemption_limit_exceeded_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, flashSalePriceDetails.getRedemption_limit_exceeded_title());
        }
        if (!Intrinsics.e(flashSalePriceDetails.getFlash_sale_end_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, flashSalePriceDetails.getFlash_sale_end_time());
        }
        if (!Intrinsics.e(flashSalePriceDetails.getRedemption_limit_exceeded_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, flashSalePriceDetails.getRedemption_limit_exceeded_message());
        }
        if (flashSalePriceDetails.getRedemption_units() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(flashSalePriceDetails.getRedemption_units()));
        }
        if (!Intrinsics.e(flashSalePriceDetails.getNon_flash_sale_unit_level_price(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, flashSalePriceDetails.getNon_flash_sale_unit_level_price());
        }
        if (!Intrinsics.e(flashSalePriceDetails.getNon_flash_sale_listing_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, flashSalePriceDetails.getNon_flash_sale_listing_description());
        }
        if (flashSalePriceDetails.getNon_flash_sale_price() != null) {
            Money.ADAPTER.encodeWithTag(reverseProtoWriter, 2, flashSalePriceDetails.getNon_flash_sale_price());
        }
        if (flashSalePriceDetails.getFlash_sale_price() != null) {
            Money.ADAPTER.encodeWithTag(reverseProtoWriter, 1, flashSalePriceDetails.getFlash_sale_price());
        }
    }
}
