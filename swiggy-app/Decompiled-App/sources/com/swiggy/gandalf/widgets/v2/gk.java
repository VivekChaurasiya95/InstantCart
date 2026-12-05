package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import j$.time.Instant;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class gk extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0028. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x002b. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        boolean zBooleanValue = false;
        Instant instantDecode = null;
        SuccessResponse successResponseDecode = null;
        FailureResponse failureResponseDecode = null;
        SkeletonAPISuccessResponse skeletonAPISuccessResponseDecode = null;
        PollingResponse pollingResponseDecode = null;
        AggregatedBLResponse aggregatedBLResponseDecode = null;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode8;
            if (iNextTag == -1) {
                return new Response(str, str2, strDecode9, zBooleanValue, strDecode2, instantDecode, strDecode3, successResponseDecode, failureResponseDecode, skeletonAPISuccessResponseDecode, pollingResponseDecode, aggregatedBLResponseDecode, strDecode4, strDecode5, strDecode6, strDecode7, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    break;
                case 2:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 3:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 6:
                    instantDecode = ProtoAdapter.INSTANT.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 9:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 10:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 11:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                default:
                    switch (iNextTag) {
                        case 21:
                            successResponseDecode = SuccessResponse.ADAPTER.decode(protoReader);
                            strDecode8 = str2;
                            strDecode = str;
                            break;
                        case 22:
                            failureResponseDecode = FailureResponse.ADAPTER.decode(protoReader);
                            strDecode8 = str2;
                            strDecode = str;
                            break;
                        case 23:
                            skeletonAPISuccessResponseDecode = SkeletonAPISuccessResponse.ADAPTER.decode(protoReader);
                            strDecode8 = str2;
                            strDecode = str;
                            break;
                        case 24:
                            pollingResponseDecode = PollingResponse.ADAPTER.decode(protoReader);
                            strDecode8 = str2;
                            strDecode = str;
                            break;
                        case 25:
                            aggregatedBLResponseDecode = AggregatedBLResponse.ADAPTER.decode(protoReader);
                            strDecode8 = str2;
                            strDecode = str;
                            break;
                        default:
                            protoReader.readUnknownField(iNextTag);
                            strDecode = str;
                            strDecode8 = str2;
                            break;
                    }
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Response response = (Response) obj;
        if (!Intrinsics.e(response.getTid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, response.getTid());
        }
        if (!Intrinsics.e(response.getSid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, response.getSid());
        }
        if (!Intrinsics.e(response.getDevice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, response.getDevice_id());
        }
        if (response.getBcp_mode()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(response.getBcp_mode()));
        }
        if (!Intrinsics.e(response.getRequest_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, response.getRequest_id());
        }
        if (response.getApi_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(protoWriter, 6, response.getApi_time());
        }
        if (!Intrinsics.e(response.getSource(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, response.getSource());
        }
        if (!Intrinsics.e(response.getJid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, response.getJid());
        }
        if (!Intrinsics.e(response.getEncoded_location_ctx(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, response.getEncoded_location_ctx());
        }
        if (!Intrinsics.e(response.getEncoded_loyalty_ctx(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, response.getEncoded_loyalty_ctx());
        }
        if (!Intrinsics.e(response.getFirst_psegment_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, response.getFirst_psegment_id());
        }
        SuccessResponse.ADAPTER.encodeWithTag(protoWriter, 21, response.getSuccess());
        FailureResponse.ADAPTER.encodeWithTag(protoWriter, 22, response.getFailure());
        SkeletonAPISuccessResponse.ADAPTER.encodeWithTag(protoWriter, 23, response.getSkeleton());
        PollingResponse.ADAPTER.encodeWithTag(protoWriter, 24, response.getPolling_widgets());
        AggregatedBLResponse.ADAPTER.encodeWithTag(protoWriter, 25, response.getAggregated_bl_response());
        protoWriter.writeBytes(response.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Response response = (Response) obj;
        int iE = response.unknownFields().e();
        if (!Intrinsics.e(response.getTid(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, response.getTid());
        }
        if (!Intrinsics.e(response.getSid(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, response.getSid());
        }
        if (!Intrinsics.e(response.getDevice_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, response.getDevice_id());
        }
        if (response.getBcp_mode()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(response.getBcp_mode()));
        }
        if (!Intrinsics.e(response.getRequest_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, response.getRequest_id());
        }
        if (response.getApi_time() != null) {
            iE += ProtoAdapter.INSTANT.encodedSizeWithTag(6, response.getApi_time());
        }
        if (!Intrinsics.e(response.getSource(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, response.getSource());
        }
        int iEncodedSizeWithTag = AggregatedBLResponse.ADAPTER.encodedSizeWithTag(25, response.getAggregated_bl_response()) + PollingResponse.ADAPTER.encodedSizeWithTag(24, response.getPolling_widgets()) + SkeletonAPISuccessResponse.ADAPTER.encodedSizeWithTag(23, response.getSkeleton()) + FailureResponse.ADAPTER.encodedSizeWithTag(22, response.getFailure()) + SuccessResponse.ADAPTER.encodedSizeWithTag(21, response.getSuccess()) + iE;
        if (!Intrinsics.e(response.getJid(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(8, response.getJid());
        }
        if (!Intrinsics.e(response.getEncoded_location_ctx(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(9, response.getEncoded_location_ctx());
        }
        if (!Intrinsics.e(response.getEncoded_loyalty_ctx(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(10, response.getEncoded_loyalty_ctx());
        }
        return !Intrinsics.e(response.getFirst_psegment_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(11, response.getFirst_psegment_id()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Response response = (Response) obj;
        Instant api_time = response.getApi_time();
        Instant instantRedact = api_time != null ? ProtoAdapter.INSTANT.redact(api_time) : null;
        SuccessResponse success = response.getSuccess();
        SuccessResponse successResponseRedact = success != null ? SuccessResponse.ADAPTER.redact(success) : null;
        FailureResponse failure = response.getFailure();
        FailureResponse failureResponseRedact = failure != null ? FailureResponse.ADAPTER.redact(failure) : null;
        SkeletonAPISuccessResponse skeleton = response.getSkeleton();
        SkeletonAPISuccessResponse skeletonAPISuccessResponseRedact = skeleton != null ? SkeletonAPISuccessResponse.ADAPTER.redact(skeleton) : null;
        PollingResponse polling_widgets = response.getPolling_widgets();
        PollingResponse pollingResponseRedact = polling_widgets != null ? PollingResponse.ADAPTER.redact(polling_widgets) : null;
        AggregatedBLResponse aggregated_bl_response = response.getAggregated_bl_response();
        return Response.a(response, instantRedact, successResponseRedact, failureResponseRedact, skeletonAPISuccessResponseRedact, pollingResponseRedact, aggregated_bl_response != null ? AggregatedBLResponse.ADAPTER.redact(aggregated_bl_response) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Response response = (Response) obj;
        reverseProtoWriter.writeBytes(response.unknownFields());
        AggregatedBLResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 25, response.getAggregated_bl_response());
        PollingResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 24, response.getPolling_widgets());
        SkeletonAPISuccessResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 23, response.getSkeleton());
        FailureResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 22, response.getFailure());
        SuccessResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 21, response.getSuccess());
        if (!Intrinsics.e(response.getFirst_psegment_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, response.getFirst_psegment_id());
        }
        if (!Intrinsics.e(response.getEncoded_loyalty_ctx(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, response.getEncoded_loyalty_ctx());
        }
        if (!Intrinsics.e(response.getEncoded_location_ctx(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, response.getEncoded_location_ctx());
        }
        if (!Intrinsics.e(response.getJid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, response.getJid());
        }
        if (!Intrinsics.e(response.getSource(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, response.getSource());
        }
        if (response.getApi_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(reverseProtoWriter, 6, response.getApi_time());
        }
        if (!Intrinsics.e(response.getRequest_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, response.getRequest_id());
        }
        if (response.getBcp_mode()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(response.getBcp_mode()));
        }
        if (!Intrinsics.e(response.getDevice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, response.getDevice_id());
        }
        if (!Intrinsics.e(response.getSid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, response.getSid());
        }
        if (Intrinsics.e(response.getTid(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, response.getTid());
    }
}
