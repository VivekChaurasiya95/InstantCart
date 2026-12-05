package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        AnyMessage anyMessageDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CreativeTemplateValue(anyMessageDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                anyMessageDecode = AnyMessage.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CreativeTemplateValue creativeTemplateValue = (CreativeTemplateValue) obj;
        if (creativeTemplateValue.getValue_() != null) {
            AnyMessage.ADAPTER.encodeWithTag(protoWriter, 1, creativeTemplateValue.getValue_());
        }
        protoWriter.writeBytes(creativeTemplateValue.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CreativeTemplateValue creativeTemplateValue = (CreativeTemplateValue) obj;
        int iE = creativeTemplateValue.unknownFields().e();
        return creativeTemplateValue.getValue_() != null ? AnyMessage.ADAPTER.encodedSizeWithTag(1, creativeTemplateValue.getValue_()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AnyMessage value_ = ((CreativeTemplateValue) obj).getValue_();
        return new CreativeTemplateValue(value_ != null ? AnyMessage.ADAPTER.redact(value_) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CreativeTemplateValue creativeTemplateValue = (CreativeTemplateValue) obj;
        reverseProtoWriter.writeBytes(creativeTemplateValue.unknownFields());
        if (creativeTemplateValue.getValue_() != null) {
            AnyMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 1, creativeTemplateValue.getValue_());
        }
    }
}
