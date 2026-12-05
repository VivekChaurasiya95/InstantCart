package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        int iIntValue = 0;
        RefundCroutonDetailsCTA refundCroutonDetailsCTADecode = null;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RefundCroutonDetails(strDecode, strDecode3, strDecode4, iIntValue, strDecode2, refundCroutonDetailsCTADecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    refundCroutonDetailsCTADecode = RefundCroutonDetailsCTA.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RefundCroutonDetails refundCroutonDetails = (RefundCroutonDetails) obj;
        if (!Intrinsics.e(refundCroutonDetails.getStatus(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, refundCroutonDetails.getStatus());
        }
        if (!Intrinsics.e(refundCroutonDetails.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, refundCroutonDetails.getTitle());
        }
        if (!Intrinsics.e(refundCroutonDetails.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, refundCroutonDetails.getSub_title());
        }
        if (refundCroutonDetails.getPriority() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(refundCroutonDetails.getPriority()));
        }
        if (!Intrinsics.e(refundCroutonDetails.getRefund_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, refundCroutonDetails.getRefund_id());
        }
        if (refundCroutonDetails.getCta() != null) {
            RefundCroutonDetailsCTA.ADAPTER.encodeWithTag(protoWriter, 6, refundCroutonDetails.getCta());
        }
        protoWriter.writeBytes(refundCroutonDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RefundCroutonDetails refundCroutonDetails = (RefundCroutonDetails) obj;
        int iE = refundCroutonDetails.unknownFields().e();
        if (!Intrinsics.e(refundCroutonDetails.getStatus(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, refundCroutonDetails.getStatus());
        }
        if (!Intrinsics.e(refundCroutonDetails.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, refundCroutonDetails.getTitle());
        }
        if (!Intrinsics.e(refundCroutonDetails.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, refundCroutonDetails.getSub_title());
        }
        if (refundCroutonDetails.getPriority() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(refundCroutonDetails.getPriority()));
        }
        if (!Intrinsics.e(refundCroutonDetails.getRefund_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, refundCroutonDetails.getRefund_id());
        }
        return refundCroutonDetails.getCta() != null ? RefundCroutonDetailsCTA.ADAPTER.encodedSizeWithTag(6, refundCroutonDetails.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RefundCroutonDetails refundCroutonDetails = (RefundCroutonDetails) obj;
        RefundCroutonDetailsCTA cta = refundCroutonDetails.getCta();
        return RefundCroutonDetails.a(refundCroutonDetails, cta != null ? RefundCroutonDetailsCTA.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RefundCroutonDetails refundCroutonDetails = (RefundCroutonDetails) obj;
        reverseProtoWriter.writeBytes(refundCroutonDetails.unknownFields());
        if (refundCroutonDetails.getCta() != null) {
            RefundCroutonDetailsCTA.ADAPTER.encodeWithTag(reverseProtoWriter, 6, refundCroutonDetails.getCta());
        }
        if (!Intrinsics.e(refundCroutonDetails.getRefund_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, refundCroutonDetails.getRefund_id());
        }
        if (refundCroutonDetails.getPriority() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(refundCroutonDetails.getPriority()));
        }
        if (!Intrinsics.e(refundCroutonDetails.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, refundCroutonDetails.getSub_title());
        }
        if (!Intrinsics.e(refundCroutonDetails.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, refundCroutonDetails.getTitle());
        }
        if (Intrinsics.e(refundCroutonDetails.getStatus(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, refundCroutonDetails.getStatus());
    }
}
