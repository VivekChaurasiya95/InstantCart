package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        ViewConfig viewConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BoxConfig(viewConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                viewConfigDecode = ViewConfig.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BoxConfig boxConfig = (BoxConfig) obj;
        if (boxConfig.getView_config() != null) {
            ViewConfig.ADAPTER.encodeWithTag(protoWriter, 1, boxConfig.getView_config());
        }
        protoWriter.writeBytes(boxConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BoxConfig boxConfig = (BoxConfig) obj;
        int iE = boxConfig.unknownFields().e();
        return boxConfig.getView_config() != null ? ViewConfig.ADAPTER.encodedSizeWithTag(1, boxConfig.getView_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ViewConfig view_config = ((BoxConfig) obj).getView_config();
        return new BoxConfig(view_config != null ? ViewConfig.ADAPTER.redact(view_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BoxConfig boxConfig = (BoxConfig) obj;
        reverseProtoWriter.writeBytes(boxConfig.unknownFields());
        if (boxConfig.getView_config() != null) {
            ViewConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 1, boxConfig.getView_config());
        }
    }
}
