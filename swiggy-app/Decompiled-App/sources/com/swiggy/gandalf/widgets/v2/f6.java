package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Engagement(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Engagement engagement = (Engagement) obj;
        if (!Intrinsics.e(engagement.getEngagement_entity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, engagement.getEngagement_entity_type());
        }
        if (!Intrinsics.e(engagement.getEngagement_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, engagement.getEngagement_id());
        }
        protoWriter.writeBytes(engagement.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Engagement engagement = (Engagement) obj;
        int iE = engagement.unknownFields().e();
        if (!Intrinsics.e(engagement.getEngagement_entity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, engagement.getEngagement_entity_type());
        }
        return !Intrinsics.e(engagement.getEngagement_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, engagement.getEngagement_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Engagement.a((Engagement) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Engagement engagement = (Engagement) obj;
        reverseProtoWriter.writeBytes(engagement.unknownFields());
        if (!Intrinsics.e(engagement.getEngagement_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, engagement.getEngagement_id());
        }
        if (Intrinsics.e(engagement.getEngagement_entity_type(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, engagement.getEngagement_entity_type());
    }
}
