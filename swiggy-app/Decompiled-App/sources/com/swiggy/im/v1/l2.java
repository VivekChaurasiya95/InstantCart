package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        LoudCallout loudCalloutDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LoudCalloutCard(loudCalloutDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                loudCalloutDecode = LoudCallout.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LoudCalloutCard loudCalloutCard = (LoudCalloutCard) obj;
        if (loudCalloutCard.getLoud_callout() != null) {
            LoudCallout.ADAPTER.encodeWithTag(protoWriter, 1, loudCalloutCard.getLoud_callout());
        }
        protoWriter.writeBytes(loudCalloutCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LoudCalloutCard loudCalloutCard = (LoudCalloutCard) obj;
        int iE = loudCalloutCard.unknownFields().e();
        return loudCalloutCard.getLoud_callout() != null ? LoudCallout.ADAPTER.encodedSizeWithTag(1, loudCalloutCard.getLoud_callout()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LoudCallout loud_callout = ((LoudCalloutCard) obj).getLoud_callout();
        return new LoudCalloutCard(loud_callout != null ? LoudCallout.ADAPTER.redact(loud_callout) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LoudCalloutCard loudCalloutCard = (LoudCalloutCard) obj;
        reverseProtoWriter.writeBytes(loudCalloutCard.unknownFields());
        if (loudCalloutCard.getLoud_callout() != null) {
            LoudCallout.ADAPTER.encodeWithTag(reverseProtoWriter, 1, loudCalloutCard.getLoud_callout());
        }
    }
}
