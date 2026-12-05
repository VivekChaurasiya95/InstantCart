package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        MetaInfoResponseV2 metaInfoResponseV2Decode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RatingsMetaInfoResponseV2(iIntValue, strDecode, metaInfoResponseV2Decode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                metaInfoResponseV2Decode = MetaInfoResponseV2.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RatingsMetaInfoResponseV2 ratingsMetaInfoResponseV2 = (RatingsMetaInfoResponseV2) obj;
        if (ratingsMetaInfoResponseV2.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(ratingsMetaInfoResponseV2.getStatus_code()));
        }
        if (!Intrinsics.e(ratingsMetaInfoResponseV2.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, ratingsMetaInfoResponseV2.getStatus_message());
        }
        if (ratingsMetaInfoResponseV2.getMeta_info() != null) {
            MetaInfoResponseV2.ADAPTER.encodeWithTag(protoWriter, 3, ratingsMetaInfoResponseV2.getMeta_info());
        }
        protoWriter.writeBytes(ratingsMetaInfoResponseV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RatingsMetaInfoResponseV2 ratingsMetaInfoResponseV2 = (RatingsMetaInfoResponseV2) obj;
        int iE = ratingsMetaInfoResponseV2.unknownFields().e();
        if (ratingsMetaInfoResponseV2.getStatus_code() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(ratingsMetaInfoResponseV2.getStatus_code()));
        }
        if (!Intrinsics.e(ratingsMetaInfoResponseV2.getStatus_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, ratingsMetaInfoResponseV2.getStatus_message());
        }
        return ratingsMetaInfoResponseV2.getMeta_info() != null ? MetaInfoResponseV2.ADAPTER.encodedSizeWithTag(3, ratingsMetaInfoResponseV2.getMeta_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RatingsMetaInfoResponseV2 ratingsMetaInfoResponseV2 = (RatingsMetaInfoResponseV2) obj;
        MetaInfoResponseV2 meta_info = ratingsMetaInfoResponseV2.getMeta_info();
        return RatingsMetaInfoResponseV2.a(ratingsMetaInfoResponseV2, meta_info != null ? MetaInfoResponseV2.ADAPTER.redact(meta_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RatingsMetaInfoResponseV2 ratingsMetaInfoResponseV2 = (RatingsMetaInfoResponseV2) obj;
        reverseProtoWriter.writeBytes(ratingsMetaInfoResponseV2.unknownFields());
        if (ratingsMetaInfoResponseV2.getMeta_info() != null) {
            MetaInfoResponseV2.ADAPTER.encodeWithTag(reverseProtoWriter, 3, ratingsMetaInfoResponseV2.getMeta_info());
        }
        if (!Intrinsics.e(ratingsMetaInfoResponseV2.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, ratingsMetaInfoResponseV2.getStatus_message());
        }
        if (ratingsMetaInfoResponseV2.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(ratingsMetaInfoResponseV2.getStatus_code()));
        }
    }
}
