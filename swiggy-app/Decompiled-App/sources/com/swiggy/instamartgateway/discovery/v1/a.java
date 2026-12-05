package com.swiggy.instamartgateway.discovery.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.FailureResponse;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        protoReader.getClass();
        long jBeginMessage = protoReader.beginMessage();
        SuccessResponse successResponseDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        FailureResponse failureResponseDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EvaluatePageResponse(successResponseDecode, failureResponseDecode, strDecode, strDecode2, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    successResponseDecode = SuccessResponse.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    failureResponseDecode = FailureResponse.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EvaluatePageResponse evaluatePageResponse = (EvaluatePageResponse) obj;
        protoWriter.getClass();
        evaluatePageResponse.getClass();
        if (!Intrinsics.e(evaluatePageResponse.getRequest_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, evaluatePageResponse.getRequest_id());
        }
        if (!Intrinsics.e(evaluatePageResponse.getTid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, evaluatePageResponse.getTid());
        }
        if (!Intrinsics.e(evaluatePageResponse.getSid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, evaluatePageResponse.getSid());
        }
        if (!Intrinsics.e(evaluatePageResponse.getJid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, evaluatePageResponse.getJid());
        }
        if (!Intrinsics.e(evaluatePageResponse.getEncoded_loyalty_ctx(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, evaluatePageResponse.getEncoded_loyalty_ctx());
        }
        SuccessResponse.ADAPTER.encodeWithTag(protoWriter, 1, evaluatePageResponse.getSuccess());
        FailureResponse.ADAPTER.encodeWithTag(protoWriter, 2, evaluatePageResponse.getFailure());
        protoWriter.writeBytes(evaluatePageResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EvaluatePageResponse evaluatePageResponse = (EvaluatePageResponse) obj;
        evaluatePageResponse.getClass();
        int iEncodedSizeWithTag = FailureResponse.ADAPTER.encodedSizeWithTag(2, evaluatePageResponse.getFailure()) + SuccessResponse.ADAPTER.encodedSizeWithTag(1, evaluatePageResponse.getSuccess()) + evaluatePageResponse.unknownFields().e();
        if (!Intrinsics.e(evaluatePageResponse.getRequest_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, evaluatePageResponse.getRequest_id());
        }
        if (!Intrinsics.e(evaluatePageResponse.getTid(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(4, evaluatePageResponse.getTid());
        }
        if (!Intrinsics.e(evaluatePageResponse.getSid(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, evaluatePageResponse.getSid());
        }
        if (!Intrinsics.e(evaluatePageResponse.getJid(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(6, evaluatePageResponse.getJid());
        }
        return !Intrinsics.e(evaluatePageResponse.getEncoded_loyalty_ctx(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, evaluatePageResponse.getEncoded_loyalty_ctx()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        EvaluatePageResponse evaluatePageResponse = (EvaluatePageResponse) obj;
        evaluatePageResponse.getClass();
        SuccessResponse success = evaluatePageResponse.getSuccess();
        SuccessResponse successResponseRedact = success != null ? SuccessResponse.ADAPTER.redact(success) : null;
        FailureResponse failure = evaluatePageResponse.getFailure();
        return EvaluatePageResponse.a(evaluatePageResponse, successResponseRedact, failure != null ? FailureResponse.ADAPTER.redact(failure) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EvaluatePageResponse evaluatePageResponse = (EvaluatePageResponse) obj;
        reverseProtoWriter.getClass();
        evaluatePageResponse.getClass();
        reverseProtoWriter.writeBytes(evaluatePageResponse.unknownFields());
        FailureResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 2, evaluatePageResponse.getFailure());
        SuccessResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 1, evaluatePageResponse.getSuccess());
        if (!Intrinsics.e(evaluatePageResponse.getEncoded_loyalty_ctx(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, evaluatePageResponse.getEncoded_loyalty_ctx());
        }
        if (!Intrinsics.e(evaluatePageResponse.getJid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, evaluatePageResponse.getJid());
        }
        if (!Intrinsics.e(evaluatePageResponse.getSid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, evaluatePageResponse.getSid());
        }
        if (!Intrinsics.e(evaluatePageResponse.getTid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, evaluatePageResponse.getTid());
        }
        if (Intrinsics.e(evaluatePageResponse.getRequest_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, evaluatePageResponse.getRequest_id());
    }
}
