package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RefundStatusChangedDetails(zBooleanValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RefundStatusChangedDetails refundStatusChangedDetails = (RefundStatusChangedDetails) obj;
        if (refundStatusChangedDetails.getIs_user_refund_status_changed()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(refundStatusChangedDetails.getIs_user_refund_status_changed()));
        }
        if (!Intrinsics.e(refundStatusChangedDetails.getRefund_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, refundStatusChangedDetails.getRefund_id());
        }
        protoWriter.writeBytes(refundStatusChangedDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RefundStatusChangedDetails refundStatusChangedDetails = (RefundStatusChangedDetails) obj;
        int iE = refundStatusChangedDetails.unknownFields().e();
        if (refundStatusChangedDetails.getIs_user_refund_status_changed()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(refundStatusChangedDetails.getIs_user_refund_status_changed()));
        }
        return !Intrinsics.e(refundStatusChangedDetails.getRefund_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, refundStatusChangedDetails.getRefund_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RefundStatusChangedDetails.a((RefundStatusChangedDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RefundStatusChangedDetails refundStatusChangedDetails = (RefundStatusChangedDetails) obj;
        reverseProtoWriter.writeBytes(refundStatusChangedDetails.unknownFields());
        if (!Intrinsics.e(refundStatusChangedDetails.getRefund_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, refundStatusChangedDetails.getRefund_id());
        }
        if (refundStatusChangedDetails.getIs_user_refund_status_changed()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(refundStatusChangedDetails.getIs_user_refund_status_changed()));
        }
    }
}
