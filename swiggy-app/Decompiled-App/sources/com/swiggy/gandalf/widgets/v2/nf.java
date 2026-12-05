package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class nf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Padding paddingDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MultiTypeCreativeLayout(paddingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                paddingDecode = Padding.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MultiTypeCreativeLayout multiTypeCreativeLayout = (MultiTypeCreativeLayout) obj;
        if (multiTypeCreativeLayout.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 1, multiTypeCreativeLayout.getWidget_padding());
        }
        protoWriter.writeBytes(multiTypeCreativeLayout.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MultiTypeCreativeLayout multiTypeCreativeLayout = (MultiTypeCreativeLayout) obj;
        int iE = multiTypeCreativeLayout.unknownFields().e();
        return multiTypeCreativeLayout.getWidget_padding() != null ? Padding.ADAPTER.encodedSizeWithTag(1, multiTypeCreativeLayout.getWidget_padding()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Padding widget_padding = ((MultiTypeCreativeLayout) obj).getWidget_padding();
        return new MultiTypeCreativeLayout(widget_padding != null ? Padding.ADAPTER.redact(widget_padding) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MultiTypeCreativeLayout multiTypeCreativeLayout = (MultiTypeCreativeLayout) obj;
        reverseProtoWriter.writeBytes(multiTypeCreativeLayout.unknownFields());
        if (multiTypeCreativeLayout.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 1, multiTypeCreativeLayout.getWidget_padding());
        }
    }
}
