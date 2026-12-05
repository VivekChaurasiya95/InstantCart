package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ba extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HeaderDetails(textInfoDecode, textInfoDecode2, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        HeaderDetails headerDetails = (HeaderDetails) obj;
        if (headerDetails.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, headerDetails.getTitle());
        }
        if (headerDetails.getSub_title() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, headerDetails.getSub_title());
        }
        if (headerDetails.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, headerDetails.getCta());
        }
        protoWriter.writeBytes(headerDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HeaderDetails headerDetails = (HeaderDetails) obj;
        int iE = headerDetails.unknownFields().e();
        if (headerDetails.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, headerDetails.getTitle());
        }
        if (headerDetails.getSub_title() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, headerDetails.getSub_title());
        }
        return headerDetails.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(3, headerDetails.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        HeaderDetails headerDetails = (HeaderDetails) obj;
        TextInfo title = headerDetails.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        TextInfo sub_title = headerDetails.getSub_title();
        TextInfo textInfoRedact2 = sub_title != null ? TextInfo.ADAPTER.redact(sub_title) : null;
        Cta cta = headerDetails.getCta();
        return new HeaderDetails(textInfoRedact, textInfoRedact2, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HeaderDetails headerDetails = (HeaderDetails) obj;
        reverseProtoWriter.writeBytes(headerDetails.unknownFields());
        if (headerDetails.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, headerDetails.getCta());
        }
        if (headerDetails.getSub_title() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, headerDetails.getSub_title());
        }
        if (headerDetails.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, headerDetails.getTitle());
        }
    }
}
