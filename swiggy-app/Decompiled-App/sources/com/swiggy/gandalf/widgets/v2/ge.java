package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ge extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        AnyMessage anyMessageDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Masthead(anyMessageDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        Masthead masthead = (Masthead) obj;
        if (masthead.getMasthead_widget() != null) {
            AnyMessage.ADAPTER.encodeWithTag(protoWriter, 1, masthead.getMasthead_widget());
        }
        protoWriter.writeBytes(masthead.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Masthead masthead = (Masthead) obj;
        int iE = masthead.unknownFields().e();
        return masthead.getMasthead_widget() != null ? AnyMessage.ADAPTER.encodedSizeWithTag(1, masthead.getMasthead_widget()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AnyMessage masthead_widget = ((Masthead) obj).getMasthead_widget();
        return new Masthead(masthead_widget != null ? AnyMessage.ADAPTER.redact(masthead_widget) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Masthead masthead = (Masthead) obj;
        reverseProtoWriter.writeBytes(masthead.unknownFields());
        if (masthead.getMasthead_widget() != null) {
            AnyMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 1, masthead.getMasthead_widget());
        }
    }
}
