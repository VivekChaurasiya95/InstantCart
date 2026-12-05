package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class of extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Header headerDecode = null;
        AnyMessage anyMessageDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MultiTypeCreativeWidget(headerDecode, anyMessageDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                headerDecode = Header.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                anyMessageDecode = AnyMessage.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MultiTypeCreativeWidget multiTypeCreativeWidget = (MultiTypeCreativeWidget) obj;
        if (multiTypeCreativeWidget.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(protoWriter, 1, multiTypeCreativeWidget.getHeader_());
        }
        if (multiTypeCreativeWidget.getWidget_info() != null) {
            AnyMessage.ADAPTER.encodeWithTag(protoWriter, 2, multiTypeCreativeWidget.getWidget_info());
        }
        protoWriter.writeBytes(multiTypeCreativeWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MultiTypeCreativeWidget multiTypeCreativeWidget = (MultiTypeCreativeWidget) obj;
        int iE = multiTypeCreativeWidget.unknownFields().e();
        if (multiTypeCreativeWidget.getHeader_() != null) {
            iE += Header.ADAPTER.encodedSizeWithTag(1, multiTypeCreativeWidget.getHeader_());
        }
        return multiTypeCreativeWidget.getWidget_info() != null ? AnyMessage.ADAPTER.encodedSizeWithTag(2, multiTypeCreativeWidget.getWidget_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MultiTypeCreativeWidget multiTypeCreativeWidget = (MultiTypeCreativeWidget) obj;
        Header header_ = multiTypeCreativeWidget.getHeader_();
        Header headerRedact = header_ != null ? Header.ADAPTER.redact(header_) : null;
        AnyMessage widget_info = multiTypeCreativeWidget.getWidget_info();
        return new MultiTypeCreativeWidget(headerRedact, widget_info != null ? AnyMessage.ADAPTER.redact(widget_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MultiTypeCreativeWidget multiTypeCreativeWidget = (MultiTypeCreativeWidget) obj;
        reverseProtoWriter.writeBytes(multiTypeCreativeWidget.unknownFields());
        if (multiTypeCreativeWidget.getWidget_info() != null) {
            AnyMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 2, multiTypeCreativeWidget.getWidget_info());
        }
        if (multiTypeCreativeWidget.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(reverseProtoWriter, 1, multiTypeCreativeWidget.getHeader_());
        }
    }
}
