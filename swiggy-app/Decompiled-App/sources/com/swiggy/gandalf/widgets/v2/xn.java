package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class xn extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SwiggyNotPresent(zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SwiggyNotPresent swiggyNotPresent = (SwiggyNotPresent) obj;
        if (swiggyNotPresent.getSwiggy_not_present()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(swiggyNotPresent.getSwiggy_not_present()));
        }
        protoWriter.writeBytes(swiggyNotPresent.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SwiggyNotPresent swiggyNotPresent = (SwiggyNotPresent) obj;
        int iE = swiggyNotPresent.unknownFields().e();
        return swiggyNotPresent.getSwiggy_not_present() ? ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(swiggyNotPresent.getSwiggy_not_present())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return SwiggyNotPresent.a((SwiggyNotPresent) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SwiggyNotPresent swiggyNotPresent = (SwiggyNotPresent) obj;
        reverseProtoWriter.writeBytes(swiggyNotPresent.unknownFields());
        if (swiggyNotPresent.getSwiggy_not_present()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(swiggyNotPresent.getSwiggy_not_present()));
        }
    }
}
