package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class sj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        RefundStatus refundStatusDecode = RefundStatus.REFUND_STATUS_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RefundDetails(strDecode, strDecode2, refundStatusDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    refundStatusDecode = RefundStatus.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RefundDetails refundDetails = (RefundDetails) obj;
        if (!Intrinsics.e(refundDetails.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, refundDetails.getLink());
        }
        if (!Intrinsics.e(refundDetails.getRefund_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, refundDetails.getRefund_id());
        }
        if (!Intrinsics.e(refundDetails.getRefund_status(), RefundStatus.REFUND_STATUS_INVALID.INSTANCE)) {
            RefundStatus.ADAPTER.encodeWithTag(protoWriter, 3, refundDetails.getRefund_status());
        }
        protoWriter.writeBytes(refundDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RefundDetails refundDetails = (RefundDetails) obj;
        int iE = refundDetails.unknownFields().e();
        if (!Intrinsics.e(refundDetails.getLink(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, refundDetails.getLink());
        }
        if (!Intrinsics.e(refundDetails.getRefund_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, refundDetails.getRefund_id());
        }
        return !Intrinsics.e(refundDetails.getRefund_status(), RefundStatus.REFUND_STATUS_INVALID.INSTANCE) ? RefundStatus.ADAPTER.encodedSizeWithTag(3, refundDetails.getRefund_status()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RefundDetails.a((RefundDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RefundDetails refundDetails = (RefundDetails) obj;
        reverseProtoWriter.writeBytes(refundDetails.unknownFields());
        if (!Intrinsics.e(refundDetails.getRefund_status(), RefundStatus.REFUND_STATUS_INVALID.INSTANCE)) {
            RefundStatus.ADAPTER.encodeWithTag(reverseProtoWriter, 3, refundDetails.getRefund_status());
        }
        if (!Intrinsics.e(refundDetails.getRefund_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, refundDetails.getRefund_id());
        }
        if (Intrinsics.e(refundDetails.getLink(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, refundDetails.getLink());
    }
}
