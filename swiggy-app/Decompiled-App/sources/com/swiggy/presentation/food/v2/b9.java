package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.im.v1.Item;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Dish dishDecode = null;
        Item itemDecode = null;
        Cta ctaDecode = null;
        Cta ctaDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ProductInfo(dishDecode, itemDecode, ctaDecode, ctaDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dishDecode = Dish.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                itemDecode = Item.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode2 = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ProductInfo productInfo = (ProductInfo) obj;
        if (productInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, productInfo.getCta());
        }
        if (productInfo.getSecondary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, productInfo.getSecondary_cta());
        }
        Dish.ADAPTER.encodeWithTag(protoWriter, 1, productInfo.getDish());
        Item.ADAPTER.encodeWithTag(protoWriter, 2, productInfo.getMart_item());
        protoWriter.writeBytes(productInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ProductInfo productInfo = (ProductInfo) obj;
        int iEncodedSizeWithTag = Item.ADAPTER.encodedSizeWithTag(2, productInfo.getMart_item()) + Dish.ADAPTER.encodedSizeWithTag(1, productInfo.getDish()) + productInfo.unknownFields().e();
        if (productInfo.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(3, productInfo.getCta());
        }
        return productInfo.getSecondary_cta() != null ? Cta.ADAPTER.encodedSizeWithTag(4, productInfo.getSecondary_cta()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ProductInfo productInfo = (ProductInfo) obj;
        Dish dish = productInfo.getDish();
        Dish dishRedact = dish != null ? Dish.ADAPTER.redact(dish) : null;
        Item mart_item = productInfo.getMart_item();
        Item itemRedact = mart_item != null ? Item.ADAPTER.redact(mart_item) : null;
        Cta cta = productInfo.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Cta secondary_cta = productInfo.getSecondary_cta();
        return new ProductInfo(dishRedact, itemRedact, ctaRedact, secondary_cta != null ? Cta.ADAPTER.redact(secondary_cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ProductInfo productInfo = (ProductInfo) obj;
        reverseProtoWriter.writeBytes(productInfo.unknownFields());
        Item.ADAPTER.encodeWithTag(reverseProtoWriter, 2, productInfo.getMart_item());
        Dish.ADAPTER.encodeWithTag(reverseProtoWriter, 1, productInfo.getDish());
        if (productInfo.getSecondary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, productInfo.getSecondary_cta());
        }
        if (productInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, productInfo.getCta());
        }
    }
}
