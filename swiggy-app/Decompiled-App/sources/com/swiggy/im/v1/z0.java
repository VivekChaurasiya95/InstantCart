package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InfoDetailAction(ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InfoDetailAction infoDetailAction = (InfoDetailAction) obj;
        if (infoDetailAction.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 1, infoDetailAction.getCta());
        }
        protoWriter.writeBytes(infoDetailAction.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InfoDetailAction infoDetailAction = (InfoDetailAction) obj;
        int iE = infoDetailAction.unknownFields().e();
        return infoDetailAction.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(1, infoDetailAction.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Cta cta = ((InfoDetailAction) obj).getCta();
        return new InfoDetailAction(cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InfoDetailAction infoDetailAction = (InfoDetailAction) obj;
        reverseProtoWriter.writeBytes(infoDetailAction.unknownFields());
        if (infoDetailAction.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, infoDetailAction.getCta());
        }
    }
}
