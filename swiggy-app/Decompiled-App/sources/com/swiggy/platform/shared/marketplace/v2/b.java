package com.swiggy.platform.shared.marketplace.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MarketPlaceContext(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MarketPlaceContext marketPlaceContext = (MarketPlaceContext) obj;
        if (!Intrinsics.e(marketPlaceContext.getMarketplace_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, marketPlaceContext.getMarketplace_id());
        }
        if (!Intrinsics.e(marketPlaceContext.getBusiness_line_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, marketPlaceContext.getBusiness_line_id());
        }
        protoWriter.writeBytes(marketPlaceContext.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MarketPlaceContext marketPlaceContext = (MarketPlaceContext) obj;
        int iE = marketPlaceContext.unknownFields().e();
        if (!Intrinsics.e(marketPlaceContext.getMarketplace_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, marketPlaceContext.getMarketplace_id());
        }
        return !Intrinsics.e(marketPlaceContext.getBusiness_line_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, marketPlaceContext.getBusiness_line_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return MarketPlaceContext.a((MarketPlaceContext) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MarketPlaceContext marketPlaceContext = (MarketPlaceContext) obj;
        reverseProtoWriter.writeBytes(marketPlaceContext.unknownFields());
        if (!Intrinsics.e(marketPlaceContext.getBusiness_line_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, marketPlaceContext.getBusiness_line_id());
        }
        if (Intrinsics.e(marketPlaceContext.getMarketplace_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, marketPlaceContext.getMarketplace_id());
    }
}
