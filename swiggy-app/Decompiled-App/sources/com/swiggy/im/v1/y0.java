package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Label;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Label labelDecode = null;
        Label labelDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InfoDetail(labelDecode, labelDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                labelDecode = Label.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                labelDecode2 = Label.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InfoDetail infoDetail = (InfoDetail) obj;
        if (infoDetail.getLabel() != null) {
            Label.ADAPTER.encodeWithTag(protoWriter, 1, infoDetail.getLabel());
        }
        if (infoDetail.getValue_() != null) {
            Label.ADAPTER.encodeWithTag(protoWriter, 2, infoDetail.getValue_());
        }
        protoWriter.writeBytes(infoDetail.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InfoDetail infoDetail = (InfoDetail) obj;
        int iE = infoDetail.unknownFields().e();
        if (infoDetail.getLabel() != null) {
            iE += Label.ADAPTER.encodedSizeWithTag(1, infoDetail.getLabel());
        }
        return infoDetail.getValue_() != null ? Label.ADAPTER.encodedSizeWithTag(2, infoDetail.getValue_()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        InfoDetail infoDetail = (InfoDetail) obj;
        Label label = infoDetail.getLabel();
        Label labelRedact = label != null ? Label.ADAPTER.redact(label) : null;
        Label value_ = infoDetail.getValue_();
        return new InfoDetail(labelRedact, value_ != null ? Label.ADAPTER.redact(value_) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InfoDetail infoDetail = (InfoDetail) obj;
        reverseProtoWriter.writeBytes(infoDetail.unknownFields());
        if (infoDetail.getValue_() != null) {
            Label.ADAPTER.encodeWithTag(reverseProtoWriter, 2, infoDetail.getValue_());
        }
        if (infoDetail.getLabel() != null) {
            Label.ADAPTER.encodeWithTag(reverseProtoWriter, 1, infoDetail.getLabel());
        }
    }
}
