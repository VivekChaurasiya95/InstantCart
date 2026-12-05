package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        BaseResponseWrapper baseResponseWrapperDecode = null;
        String strDecode = "";
        BaseResponseWrapper baseResponseWrapperDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AggregatedBLResponse(baseResponseWrapperDecode, baseResponseWrapperDecode2, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                baseResponseWrapperDecode = BaseResponseWrapper.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                baseResponseWrapperDecode2 = BaseResponseWrapper.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AggregatedBLResponse aggregatedBLResponse = (AggregatedBLResponse) obj;
        if (aggregatedBLResponse.getSkeleton_response() != null) {
            BaseResponseWrapper.ADAPTER.encodeWithTag(protoWriter, 1, aggregatedBLResponse.getSkeleton_response());
        }
        if (aggregatedBLResponse.getPreferred_tab_response() != null) {
            BaseResponseWrapper.ADAPTER.encodeWithTag(protoWriter, 2, aggregatedBLResponse.getPreferred_tab_response());
        }
        if (!Intrinsics.e(aggregatedBLResponse.getSelected_tab(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, aggregatedBLResponse.getSelected_tab());
        }
        protoWriter.writeBytes(aggregatedBLResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AggregatedBLResponse aggregatedBLResponse = (AggregatedBLResponse) obj;
        int iE = aggregatedBLResponse.unknownFields().e();
        if (aggregatedBLResponse.getSkeleton_response() != null) {
            iE += BaseResponseWrapper.ADAPTER.encodedSizeWithTag(1, aggregatedBLResponse.getSkeleton_response());
        }
        if (aggregatedBLResponse.getPreferred_tab_response() != null) {
            iE += BaseResponseWrapper.ADAPTER.encodedSizeWithTag(2, aggregatedBLResponse.getPreferred_tab_response());
        }
        return !Intrinsics.e(aggregatedBLResponse.getSelected_tab(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, aggregatedBLResponse.getSelected_tab()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AggregatedBLResponse aggregatedBLResponse = (AggregatedBLResponse) obj;
        BaseResponseWrapper skeleton_response = aggregatedBLResponse.getSkeleton_response();
        BaseResponseWrapper baseResponseWrapperRedact = skeleton_response != null ? BaseResponseWrapper.ADAPTER.redact(skeleton_response) : null;
        BaseResponseWrapper preferred_tab_response = aggregatedBLResponse.getPreferred_tab_response();
        return AggregatedBLResponse.a(aggregatedBLResponse, baseResponseWrapperRedact, preferred_tab_response != null ? BaseResponseWrapper.ADAPTER.redact(preferred_tab_response) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AggregatedBLResponse aggregatedBLResponse = (AggregatedBLResponse) obj;
        reverseProtoWriter.writeBytes(aggregatedBLResponse.unknownFields());
        if (!Intrinsics.e(aggregatedBLResponse.getSelected_tab(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, aggregatedBLResponse.getSelected_tab());
        }
        if (aggregatedBLResponse.getPreferred_tab_response() != null) {
            BaseResponseWrapper.ADAPTER.encodeWithTag(reverseProtoWriter, 2, aggregatedBLResponse.getPreferred_tab_response());
        }
        if (aggregatedBLResponse.getSkeleton_response() != null) {
            BaseResponseWrapper.ADAPTER.encodeWithTag(reverseProtoWriter, 1, aggregatedBLResponse.getSkeleton_response());
        }
    }
}
