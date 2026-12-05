package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        BaseResponseWrapper baseResponseWrapperDecode = null;
        MetaResponse metaResponseDecode = null;
        String strDecode = "";
        BaseResponseWrapper baseResponseWrapperDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AggregatedResponse(baseResponseWrapperDecode, baseResponseWrapperDecode2, metaResponseDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                baseResponseWrapperDecode = BaseResponseWrapper.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                baseResponseWrapperDecode2 = BaseResponseWrapper.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                metaResponseDecode = MetaResponse.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AggregatedResponse aggregatedResponse = (AggregatedResponse) obj;
        if (aggregatedResponse.getSkeleton_response() != null) {
            BaseResponseWrapper.ADAPTER.encodeWithTag(protoWriter, 1, aggregatedResponse.getSkeleton_response());
        }
        if (aggregatedResponse.getPreferred_bl_response() != null) {
            BaseResponseWrapper.ADAPTER.encodeWithTag(protoWriter, 2, aggregatedResponse.getPreferred_bl_response());
        }
        if (aggregatedResponse.getMeta_fields() != null) {
            MetaResponse.ADAPTER.encodeWithTag(protoWriter, 3, aggregatedResponse.getMeta_fields());
        }
        if (!Intrinsics.e(aggregatedResponse.getSelected_tab(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, aggregatedResponse.getSelected_tab());
        }
        protoWriter.writeBytes(aggregatedResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AggregatedResponse aggregatedResponse = (AggregatedResponse) obj;
        int iE = aggregatedResponse.unknownFields().e();
        if (aggregatedResponse.getSkeleton_response() != null) {
            iE += BaseResponseWrapper.ADAPTER.encodedSizeWithTag(1, aggregatedResponse.getSkeleton_response());
        }
        if (aggregatedResponse.getPreferred_bl_response() != null) {
            iE += BaseResponseWrapper.ADAPTER.encodedSizeWithTag(2, aggregatedResponse.getPreferred_bl_response());
        }
        if (aggregatedResponse.getMeta_fields() != null) {
            iE += MetaResponse.ADAPTER.encodedSizeWithTag(3, aggregatedResponse.getMeta_fields());
        }
        return !Intrinsics.e(aggregatedResponse.getSelected_tab(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, aggregatedResponse.getSelected_tab()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AggregatedResponse aggregatedResponse = (AggregatedResponse) obj;
        BaseResponseWrapper skeleton_response = aggregatedResponse.getSkeleton_response();
        BaseResponseWrapper baseResponseWrapperRedact = skeleton_response != null ? BaseResponseWrapper.ADAPTER.redact(skeleton_response) : null;
        BaseResponseWrapper preferred_bl_response = aggregatedResponse.getPreferred_bl_response();
        BaseResponseWrapper baseResponseWrapperRedact2 = preferred_bl_response != null ? BaseResponseWrapper.ADAPTER.redact(preferred_bl_response) : null;
        MetaResponse meta_fields = aggregatedResponse.getMeta_fields();
        return AggregatedResponse.a(aggregatedResponse, baseResponseWrapperRedact, baseResponseWrapperRedact2, meta_fields != null ? MetaResponse.ADAPTER.redact(meta_fields) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AggregatedResponse aggregatedResponse = (AggregatedResponse) obj;
        reverseProtoWriter.writeBytes(aggregatedResponse.unknownFields());
        if (!Intrinsics.e(aggregatedResponse.getSelected_tab(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, aggregatedResponse.getSelected_tab());
        }
        if (aggregatedResponse.getMeta_fields() != null) {
            MetaResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 3, aggregatedResponse.getMeta_fields());
        }
        if (aggregatedResponse.getPreferred_bl_response() != null) {
            BaseResponseWrapper.ADAPTER.encodeWithTag(reverseProtoWriter, 2, aggregatedResponse.getPreferred_bl_response());
        }
        if (aggregatedResponse.getSkeleton_response() != null) {
            BaseResponseWrapper.ADAPTER.encodeWithTag(reverseProtoWriter, 1, aggregatedResponse.getSkeleton_response());
        }
    }
}
