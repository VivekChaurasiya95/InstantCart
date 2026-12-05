package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import com.swiggy.platform.shared.marketplace.v1.MarketPlaceId;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        MarketPlaceId marketPlaceIdDecode = MarketPlaceId.MARKET_PLACE_ID_INVALID.INSTANCE;
        BusinessLine businessLineDecode = BusinessLine.BUSINESS_LINE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        ClientCtx clientCtxDecode = null;
        while (true) {
            BusinessLine businessLine = businessLineDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new RequestCtx(marketPlaceIdDecode, businessLine, clientCtxDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    try {
                        marketPlaceIdDecode = MarketPlaceId.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                } else if (iNextTag == 2) {
                    try {
                        businessLineDecode = BusinessLine.ADAPTER.decode(protoReader);
                        break;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                } else if (iNextTag == 3) {
                    clientCtxDecode = ClientCtx.ADAPTER.decode(protoReader);
                } else if (iNextTag != 4) {
                    protoReader.readUnknownField(iNextTag);
                } else {
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RequestCtx requestCtx = (RequestCtx) obj;
        if (!Intrinsics.e(requestCtx.getMarket_place_id(), MarketPlaceId.MARKET_PLACE_ID_INVALID.INSTANCE)) {
            MarketPlaceId.ADAPTER.encodeWithTag(protoWriter, 1, requestCtx.getMarket_place_id());
        }
        if (!Intrinsics.e(requestCtx.getMarketplace_business_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            BusinessLine.ADAPTER.encodeWithTag(protoWriter, 2, requestCtx.getMarketplace_business_line());
        }
        if (requestCtx.getClient_ctx() != null) {
            ClientCtx.ADAPTER.encodeWithTag(protoWriter, 3, requestCtx.getClient_ctx());
        }
        if (!Intrinsics.e(requestCtx.getRequest_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, requestCtx.getRequest_id());
        }
        protoWriter.writeBytes(requestCtx.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RequestCtx requestCtx = (RequestCtx) obj;
        int iE = requestCtx.unknownFields().e();
        if (!Intrinsics.e(requestCtx.getMarket_place_id(), MarketPlaceId.MARKET_PLACE_ID_INVALID.INSTANCE)) {
            iE += MarketPlaceId.ADAPTER.encodedSizeWithTag(1, requestCtx.getMarket_place_id());
        }
        if (!Intrinsics.e(requestCtx.getMarketplace_business_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            iE += BusinessLine.ADAPTER.encodedSizeWithTag(2, requestCtx.getMarketplace_business_line());
        }
        if (requestCtx.getClient_ctx() != null) {
            iE += ClientCtx.ADAPTER.encodedSizeWithTag(3, requestCtx.getClient_ctx());
        }
        return !Intrinsics.e(requestCtx.getRequest_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, requestCtx.getRequest_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RequestCtx requestCtx = (RequestCtx) obj;
        ClientCtx client_ctx = requestCtx.getClient_ctx();
        return RequestCtx.a(requestCtx, client_ctx != null ? ClientCtx.ADAPTER.redact(client_ctx) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RequestCtx requestCtx = (RequestCtx) obj;
        reverseProtoWriter.writeBytes(requestCtx.unknownFields());
        if (!Intrinsics.e(requestCtx.getRequest_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, requestCtx.getRequest_id());
        }
        if (requestCtx.getClient_ctx() != null) {
            ClientCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 3, requestCtx.getClient_ctx());
        }
        if (!Intrinsics.e(requestCtx.getMarketplace_business_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            BusinessLine.ADAPTER.encodeWithTag(reverseProtoWriter, 2, requestCtx.getMarketplace_business_line());
        }
        if (Intrinsics.e(requestCtx.getMarket_place_id(), MarketPlaceId.MARKET_PLACE_ID_INVALID.INSTANCE)) {
            return;
        }
        MarketPlaceId.ADAPTER.encodeWithTag(reverseProtoWriter, 1, requestCtx.getMarket_place_id());
    }
}
