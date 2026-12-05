package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        AnyMessage anyMessageDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GridElements(anyMessageDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        GridElements gridElements = (GridElements) obj;
        if (gridElements.getInfo_with_style() != null) {
            AnyMessage.ADAPTER.encodeWithTag(protoWriter, 1, gridElements.getInfo_with_style());
        }
        protoWriter.writeBytes(gridElements.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GridElements gridElements = (GridElements) obj;
        int iE = gridElements.unknownFields().e();
        return gridElements.getInfo_with_style() != null ? AnyMessage.ADAPTER.encodedSizeWithTag(1, gridElements.getInfo_with_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AnyMessage info_with_style = ((GridElements) obj).getInfo_with_style();
        return new GridElements(info_with_style != null ? AnyMessage.ADAPTER.redact(info_with_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GridElements gridElements = (GridElements) obj;
        reverseProtoWriter.writeBytes(gridElements.unknownFields());
        if (gridElements.getInfo_with_style() != null) {
            AnyMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 1, gridElements.getInfo_with_style());
        }
    }
}
