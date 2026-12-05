package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        LogoCtx logoCtxDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DiscountCalloutInfo(strDecode, logoCtxDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DiscountCalloutInfo discountCalloutInfo = (DiscountCalloutInfo) obj;
        if (!Intrinsics.e(discountCalloutInfo.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, discountCalloutInfo.getMessage());
        }
        if (discountCalloutInfo.getLogo_ctx() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 2, discountCalloutInfo.getLogo_ctx());
        }
        protoWriter.writeBytes(discountCalloutInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DiscountCalloutInfo discountCalloutInfo = (DiscountCalloutInfo) obj;
        int iE = discountCalloutInfo.unknownFields().e();
        if (!Intrinsics.e(discountCalloutInfo.getMessage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, discountCalloutInfo.getMessage());
        }
        return discountCalloutInfo.getLogo_ctx() != null ? LogoCtx.ADAPTER.encodedSizeWithTag(2, discountCalloutInfo.getLogo_ctx()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DiscountCalloutInfo discountCalloutInfo = (DiscountCalloutInfo) obj;
        LogoCtx logo_ctx = discountCalloutInfo.getLogo_ctx();
        return DiscountCalloutInfo.a(discountCalloutInfo, logo_ctx != null ? LogoCtx.ADAPTER.redact(logo_ctx) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DiscountCalloutInfo discountCalloutInfo = (DiscountCalloutInfo) obj;
        reverseProtoWriter.writeBytes(discountCalloutInfo.unknownFields());
        if (discountCalloutInfo.getLogo_ctx() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 2, discountCalloutInfo.getLogo_ctx());
        }
        if (Intrinsics.e(discountCalloutInfo.getMessage(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, discountCalloutInfo.getMessage());
    }
}
