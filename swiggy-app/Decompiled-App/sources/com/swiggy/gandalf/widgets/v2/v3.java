package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CompositeMessage(strDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CompositeMessage compositeMessage = (CompositeMessage) obj;
        if (!Intrinsics.e(compositeMessage.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, compositeMessage.getText());
        }
        if (compositeMessage.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 2, compositeMessage.getCta());
        }
        protoWriter.writeBytes(compositeMessage.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CompositeMessage compositeMessage = (CompositeMessage) obj;
        int iE = compositeMessage.unknownFields().e();
        if (!Intrinsics.e(compositeMessage.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, compositeMessage.getText());
        }
        return compositeMessage.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(2, compositeMessage.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CompositeMessage compositeMessage = (CompositeMessage) obj;
        Cta cta = compositeMessage.getCta();
        return CompositeMessage.a(compositeMessage, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CompositeMessage compositeMessage = (CompositeMessage) obj;
        reverseProtoWriter.writeBytes(compositeMessage.unknownFields());
        if (compositeMessage.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, compositeMessage.getCta());
        }
        if (Intrinsics.e(compositeMessage.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, compositeMessage.getText());
    }
}
