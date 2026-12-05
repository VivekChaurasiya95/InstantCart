package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        ToolBar.Sla slaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ToolBar(slaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                slaDecode = ToolBar.Sla.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ToolBar toolBar = (ToolBar) obj;
        if (toolBar.getSla() != null) {
            ToolBar.Sla.ADAPTER.encodeWithTag(protoWriter, 1, toolBar.getSla());
        }
        protoWriter.writeBytes(toolBar.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ToolBar toolBar = (ToolBar) obj;
        int iE = toolBar.unknownFields().e();
        return toolBar.getSla() != null ? ToolBar.Sla.ADAPTER.encodedSizeWithTag(1, toolBar.getSla()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ToolBar.Sla sla = ((ToolBar) obj).getSla();
        return new ToolBar(sla != null ? ToolBar.Sla.ADAPTER.redact(sla) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ToolBar toolBar = (ToolBar) obj;
        reverseProtoWriter.writeBytes(toolBar.unknownFields());
        if (toolBar.getSla() != null) {
            ToolBar.Sla.ADAPTER.encodeWithTag(reverseProtoWriter, 1, toolBar.getSla());
        }
    }
}
