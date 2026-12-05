package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CtaBehaviourMeta(iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CtaBehaviourMeta ctaBehaviourMeta = (CtaBehaviourMeta) obj;
        if (ctaBehaviourMeta.getVisibility_onscroll_percent() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(ctaBehaviourMeta.getVisibility_onscroll_percent()));
        }
        protoWriter.writeBytes(ctaBehaviourMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CtaBehaviourMeta ctaBehaviourMeta = (CtaBehaviourMeta) obj;
        int iE = ctaBehaviourMeta.unknownFields().e();
        return ctaBehaviourMeta.getVisibility_onscroll_percent() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(ctaBehaviourMeta.getVisibility_onscroll_percent())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CtaBehaviourMeta.a((CtaBehaviourMeta) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CtaBehaviourMeta ctaBehaviourMeta = (CtaBehaviourMeta) obj;
        reverseProtoWriter.writeBytes(ctaBehaviourMeta.unknownFields());
        if (ctaBehaviourMeta.getVisibility_onscroll_percent() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(ctaBehaviourMeta.getVisibility_onscroll_percent()));
        }
    }
}
