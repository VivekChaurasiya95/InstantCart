package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        LogoCtx logoCtxDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HighLights(logoCtxDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        HighLights highLights = (HighLights) obj;
        if (highLights.getLogo_ctx() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 1, highLights.getLogo_ctx());
        }
        protoWriter.writeBytes(highLights.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HighLights highLights = (HighLights) obj;
        int iE = highLights.unknownFields().e();
        return highLights.getLogo_ctx() != null ? LogoCtx.ADAPTER.encodedSizeWithTag(1, highLights.getLogo_ctx()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LogoCtx logo_ctx = ((HighLights) obj).getLogo_ctx();
        return new HighLights(logo_ctx != null ? LogoCtx.ADAPTER.redact(logo_ctx) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HighLights highLights = (HighLights) obj;
        reverseProtoWriter.writeBytes(highLights.unknownFields());
        if (highLights.getLogo_ctx() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 1, highLights.getLogo_ctx());
        }
    }
}
