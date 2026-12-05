package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class bm extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        ViewConfig viewConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackConfig(viewConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        StackConfig stackConfig = (StackConfig) obj;
        if (stackConfig.getView_config() != null) {
            ViewConfig.ADAPTER.encodeWithTag(protoWriter, 1, stackConfig.getView_config());
        }
        protoWriter.writeBytes(stackConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackConfig stackConfig = (StackConfig) obj;
        int iE = stackConfig.unknownFields().e();
        return stackConfig.getView_config() != null ? ViewConfig.ADAPTER.encodedSizeWithTag(1, stackConfig.getView_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ViewConfig view_config = ((StackConfig) obj).getView_config();
        return new StackConfig(view_config != null ? ViewConfig.ADAPTER.redact(view_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackConfig stackConfig = (StackConfig) obj;
        reverseProtoWriter.writeBytes(stackConfig.unknownFields());
        if (stackConfig.getView_config() != null) {
            ViewConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 1, stackConfig.getView_config());
        }
    }
}
