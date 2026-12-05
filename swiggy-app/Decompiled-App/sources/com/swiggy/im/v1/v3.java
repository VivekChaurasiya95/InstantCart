package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PrintDetails(ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PrintDetails printDetails = (PrintDetails) obj;
        if (printDetails.getUpload_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 1, printDetails.getUpload_cta());
        }
        protoWriter.writeBytes(printDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PrintDetails printDetails = (PrintDetails) obj;
        int iE = printDetails.unknownFields().e();
        return printDetails.getUpload_cta() != null ? Cta.ADAPTER.encodedSizeWithTag(1, printDetails.getUpload_cta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Cta upload_cta = ((PrintDetails) obj).getUpload_cta();
        return new PrintDetails(upload_cta != null ? Cta.ADAPTER.redact(upload_cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PrintDetails printDetails = (PrintDetails) obj;
        reverseProtoWriter.writeBytes(printDetails.unknownFields());
        if (printDetails.getUpload_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, printDetails.getUpload_cta());
        }
    }
}
