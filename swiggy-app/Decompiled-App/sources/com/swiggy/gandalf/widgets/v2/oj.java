package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class oj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Redirect(ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        Redirect redirect = (Redirect) obj;
        if (redirect.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 1, redirect.getCta());
        }
        protoWriter.writeBytes(redirect.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Redirect redirect = (Redirect) obj;
        int iE = redirect.unknownFields().e();
        return redirect.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(1, redirect.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Cta cta = ((Redirect) obj).getCta();
        return new Redirect(cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Redirect redirect = (Redirect) obj;
        reverseProtoWriter.writeBytes(redirect.unknownFields());
        if (redirect.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, redirect.getCta());
        }
    }
}
