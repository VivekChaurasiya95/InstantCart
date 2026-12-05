package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Deal.Price priceDecode = null;
        String strDecode = "";
        TextInfo textInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Deal.DineCashPrice(priceDecode, textInfoDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                priceDecode = Deal.Price.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Deal.DineCashPrice dineCashPrice = (Deal.DineCashPrice) obj;
        if (dineCashPrice.getPrice() != null) {
            Deal.Price.ADAPTER.encodeWithTag(protoWriter, 1, dineCashPrice.getPrice());
        }
        if (dineCashPrice.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, dineCashPrice.getText());
        }
        if (!Intrinsics.e(dineCashPrice.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, dineCashPrice.getIcon());
        }
        protoWriter.writeBytes(dineCashPrice.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Deal.DineCashPrice dineCashPrice = (Deal.DineCashPrice) obj;
        int iE = dineCashPrice.unknownFields().e();
        if (dineCashPrice.getPrice() != null) {
            iE += Deal.Price.ADAPTER.encodedSizeWithTag(1, dineCashPrice.getPrice());
        }
        if (dineCashPrice.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(3, dineCashPrice.getText());
        }
        return !Intrinsics.e(dineCashPrice.getIcon(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, dineCashPrice.getIcon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Deal.DineCashPrice dineCashPrice = (Deal.DineCashPrice) obj;
        Deal.Price price = dineCashPrice.getPrice();
        Deal.Price priceRedact = price != null ? Deal.Price.ADAPTER.redact(price) : null;
        TextInfo text = dineCashPrice.getText();
        return Deal.DineCashPrice.a(dineCashPrice, priceRedact, text != null ? TextInfo.ADAPTER.redact(text) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Deal.DineCashPrice dineCashPrice = (Deal.DineCashPrice) obj;
        reverseProtoWriter.writeBytes(dineCashPrice.unknownFields());
        if (!Intrinsics.e(dineCashPrice.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, dineCashPrice.getIcon());
        }
        if (dineCashPrice.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dineCashPrice.getText());
        }
        if (dineCashPrice.getPrice() != null) {
            Deal.Price.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dineCashPrice.getPrice());
        }
    }
}
