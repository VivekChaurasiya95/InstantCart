package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ld extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TradeCampaignHeader(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TradeCampaignHeader tradeCampaignHeader = (TradeCampaignHeader) obj;
        if (!Intrinsics.e(tradeCampaignHeader.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, tradeCampaignHeader.getHeader_());
        }
        if (!Intrinsics.e(tradeCampaignHeader.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, tradeCampaignHeader.getDescription());
        }
        if (!Intrinsics.e(tradeCampaignHeader.getMin_cart_amount(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, tradeCampaignHeader.getMin_cart_amount());
        }
        if (!Intrinsics.e(tradeCampaignHeader.getDiscount_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, tradeCampaignHeader.getDiscount_type());
        }
        protoWriter.writeBytes(tradeCampaignHeader.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TradeCampaignHeader tradeCampaignHeader = (TradeCampaignHeader) obj;
        int iE = tradeCampaignHeader.unknownFields().e();
        if (!Intrinsics.e(tradeCampaignHeader.getHeader_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, tradeCampaignHeader.getHeader_());
        }
        if (!Intrinsics.e(tradeCampaignHeader.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, tradeCampaignHeader.getDescription());
        }
        if (!Intrinsics.e(tradeCampaignHeader.getMin_cart_amount(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, tradeCampaignHeader.getMin_cart_amount());
        }
        return !Intrinsics.e(tradeCampaignHeader.getDiscount_type(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, tradeCampaignHeader.getDiscount_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TradeCampaignHeader.a((TradeCampaignHeader) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TradeCampaignHeader tradeCampaignHeader = (TradeCampaignHeader) obj;
        reverseProtoWriter.writeBytes(tradeCampaignHeader.unknownFields());
        if (!Intrinsics.e(tradeCampaignHeader.getDiscount_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, tradeCampaignHeader.getDiscount_type());
        }
        if (!Intrinsics.e(tradeCampaignHeader.getMin_cart_amount(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, tradeCampaignHeader.getMin_cart_amount());
        }
        if (!Intrinsics.e(tradeCampaignHeader.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, tradeCampaignHeader.getDescription());
        }
        if (Intrinsics.e(tradeCampaignHeader.getHeader_(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, tradeCampaignHeader.getHeader_());
    }
}
