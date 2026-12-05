package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        EgregiousCartComms egregiousCartCommsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EgregiousCartResponse(egregiousCartCommsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                egregiousCartCommsDecode = EgregiousCartComms.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EgregiousCartResponse egregiousCartResponse = (EgregiousCartResponse) obj;
        if (egregiousCartResponse.getComms() != null) {
            EgregiousCartComms.ADAPTER.encodeWithTag(protoWriter, 1, egregiousCartResponse.getComms());
        }
        protoWriter.writeBytes(egregiousCartResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EgregiousCartResponse egregiousCartResponse = (EgregiousCartResponse) obj;
        int iE = egregiousCartResponse.unknownFields().e();
        return egregiousCartResponse.getComms() != null ? EgregiousCartComms.ADAPTER.encodedSizeWithTag(1, egregiousCartResponse.getComms()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        EgregiousCartComms comms = ((EgregiousCartResponse) obj).getComms();
        return new EgregiousCartResponse(comms != null ? EgregiousCartComms.ADAPTER.redact(comms) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EgregiousCartResponse egregiousCartResponse = (EgregiousCartResponse) obj;
        reverseProtoWriter.writeBytes(egregiousCartResponse.unknownFields());
        if (egregiousCartResponse.getComms() != null) {
            EgregiousCartComms.ADAPTER.encodeWithTag(reverseProtoWriter, 1, egregiousCartResponse.getComms());
        }
    }
}
