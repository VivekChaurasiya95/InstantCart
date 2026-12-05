package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        SuccessResponse successResponseDecode = null;
        FailureResponse failureResponseDecode = null;
        SkeletonAPISuccessResponse skeletonAPISuccessResponseDecode = null;
        PollingResponse pollingResponseDecode = null;
        AggregatedBLResponse aggregatedBLResponseDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BaseResponseWrapper(successResponseDecode, failureResponseDecode, skeletonAPISuccessResponseDecode, pollingResponseDecode, aggregatedBLResponseDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                successResponseDecode = SuccessResponse.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                failureResponseDecode = FailureResponse.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                skeletonAPISuccessResponseDecode = SkeletonAPISuccessResponse.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                pollingResponseDecode = PollingResponse.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                aggregatedBLResponseDecode = AggregatedBLResponse.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BaseResponseWrapper baseResponseWrapper = (BaseResponseWrapper) obj;
        SuccessResponse.ADAPTER.encodeWithTag(protoWriter, 1, baseResponseWrapper.getSuccess());
        FailureResponse.ADAPTER.encodeWithTag(protoWriter, 2, baseResponseWrapper.getFailure());
        SkeletonAPISuccessResponse.ADAPTER.encodeWithTag(protoWriter, 3, baseResponseWrapper.getSkeleton());
        PollingResponse.ADAPTER.encodeWithTag(protoWriter, 4, baseResponseWrapper.getPolling_widgets());
        AggregatedBLResponse.ADAPTER.encodeWithTag(protoWriter, 5, baseResponseWrapper.getAggregated_bl_response());
        protoWriter.writeBytes(baseResponseWrapper.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BaseResponseWrapper baseResponseWrapper = (BaseResponseWrapper) obj;
        return AggregatedBLResponse.ADAPTER.encodedSizeWithTag(5, baseResponseWrapper.getAggregated_bl_response()) + PollingResponse.ADAPTER.encodedSizeWithTag(4, baseResponseWrapper.getPolling_widgets()) + SkeletonAPISuccessResponse.ADAPTER.encodedSizeWithTag(3, baseResponseWrapper.getSkeleton()) + FailureResponse.ADAPTER.encodedSizeWithTag(2, baseResponseWrapper.getFailure()) + SuccessResponse.ADAPTER.encodedSizeWithTag(1, baseResponseWrapper.getSuccess()) + baseResponseWrapper.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BaseResponseWrapper baseResponseWrapper = (BaseResponseWrapper) obj;
        SuccessResponse success = baseResponseWrapper.getSuccess();
        SuccessResponse successResponseRedact = success != null ? SuccessResponse.ADAPTER.redact(success) : null;
        FailureResponse failure = baseResponseWrapper.getFailure();
        FailureResponse failureResponseRedact = failure != null ? FailureResponse.ADAPTER.redact(failure) : null;
        SkeletonAPISuccessResponse skeleton = baseResponseWrapper.getSkeleton();
        SkeletonAPISuccessResponse skeletonAPISuccessResponseRedact = skeleton != null ? SkeletonAPISuccessResponse.ADAPTER.redact(skeleton) : null;
        PollingResponse polling_widgets = baseResponseWrapper.getPolling_widgets();
        PollingResponse pollingResponseRedact = polling_widgets != null ? PollingResponse.ADAPTER.redact(polling_widgets) : null;
        AggregatedBLResponse aggregated_bl_response = baseResponseWrapper.getAggregated_bl_response();
        return new BaseResponseWrapper(successResponseRedact, failureResponseRedact, skeletonAPISuccessResponseRedact, pollingResponseRedact, aggregated_bl_response != null ? AggregatedBLResponse.ADAPTER.redact(aggregated_bl_response) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BaseResponseWrapper baseResponseWrapper = (BaseResponseWrapper) obj;
        reverseProtoWriter.writeBytes(baseResponseWrapper.unknownFields());
        AggregatedBLResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 5, baseResponseWrapper.getAggregated_bl_response());
        PollingResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 4, baseResponseWrapper.getPolling_widgets());
        SkeletonAPISuccessResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 3, baseResponseWrapper.getSkeleton());
        FailureResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 2, baseResponseWrapper.getFailure());
        SuccessResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 1, baseResponseWrapper.getSuccess());
    }
}
