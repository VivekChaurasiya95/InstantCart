package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        RefundCroutonDetails refundCroutonDetailsDecode = null;
        RefundStatusChangedDetails refundStatusChangedDetailsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Payment(refundCroutonDetailsDecode, refundStatusChangedDetailsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                refundCroutonDetailsDecode = RefundCroutonDetails.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                refundStatusChangedDetailsDecode = RefundStatusChangedDetails.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Payment payment = (Payment) obj;
        if (payment.getRefund_crouton_details() != null) {
            RefundCroutonDetails.ADAPTER.encodeWithTag(protoWriter, 1, payment.getRefund_crouton_details());
        }
        if (payment.getRefund_status_changed_details() != null) {
            RefundStatusChangedDetails.ADAPTER.encodeWithTag(protoWriter, 2, payment.getRefund_status_changed_details());
        }
        protoWriter.writeBytes(payment.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Payment payment = (Payment) obj;
        int iE = payment.unknownFields().e();
        if (payment.getRefund_crouton_details() != null) {
            iE += RefundCroutonDetails.ADAPTER.encodedSizeWithTag(1, payment.getRefund_crouton_details());
        }
        return payment.getRefund_status_changed_details() != null ? RefundStatusChangedDetails.ADAPTER.encodedSizeWithTag(2, payment.getRefund_status_changed_details()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Payment payment = (Payment) obj;
        RefundCroutonDetails refund_crouton_details = payment.getRefund_crouton_details();
        RefundCroutonDetails refundCroutonDetailsRedact = refund_crouton_details != null ? RefundCroutonDetails.ADAPTER.redact(refund_crouton_details) : null;
        RefundStatusChangedDetails refund_status_changed_details = payment.getRefund_status_changed_details();
        return new Payment(refundCroutonDetailsRedact, refund_status_changed_details != null ? RefundStatusChangedDetails.ADAPTER.redact(refund_status_changed_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Payment payment = (Payment) obj;
        reverseProtoWriter.writeBytes(payment.unknownFields());
        if (payment.getRefund_status_changed_details() != null) {
            RefundStatusChangedDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 2, payment.getRefund_status_changed_details());
        }
        if (payment.getRefund_crouton_details() != null) {
            RefundCroutonDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 1, payment.getRefund_crouton_details());
        }
    }
}
