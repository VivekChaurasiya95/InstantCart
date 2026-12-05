package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class tj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RefundDetailsCTAMeta(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RefundDetailsCTAMeta refundDetailsCTAMeta = (RefundDetailsCTAMeta) obj;
        if (!Intrinsics.e(refundDetailsCTAMeta.getComposite_refund_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, refundDetailsCTAMeta.getComposite_refund_id());
        }
        protoWriter.writeBytes(refundDetailsCTAMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RefundDetailsCTAMeta refundDetailsCTAMeta = (RefundDetailsCTAMeta) obj;
        int iE = refundDetailsCTAMeta.unknownFields().e();
        return !Intrinsics.e(refundDetailsCTAMeta.getComposite_refund_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, refundDetailsCTAMeta.getComposite_refund_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RefundDetailsCTAMeta.a((RefundDetailsCTAMeta) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RefundDetailsCTAMeta refundDetailsCTAMeta = (RefundDetailsCTAMeta) obj;
        reverseProtoWriter.writeBytes(refundDetailsCTAMeta.unknownFields());
        if (Intrinsics.e(refundDetailsCTAMeta.getComposite_refund_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, refundDetailsCTAMeta.getComposite_refund_id());
    }
}
