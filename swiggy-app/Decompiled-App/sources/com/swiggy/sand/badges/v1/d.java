package com.swiggy.sand.badges.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BadgesListObject(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(BadgeObject.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BadgesListObject badgesListObject = (BadgesListObject) obj;
        BadgeObject.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, badgesListObject.getBadge_object());
        protoWriter.writeBytes(badgesListObject.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BadgesListObject badgesListObject = (BadgesListObject) obj;
        return BadgeObject.ADAPTER.asRepeated().encodedSizeWithTag(1, badgesListObject.getBadge_object()) + badgesListObject.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new BadgesListObject(Internal.m256redactElements(((BadgesListObject) obj).getBadge_object(), BadgeObject.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BadgesListObject badgesListObject = (BadgesListObject) obj;
        reverseProtoWriter.writeBytes(badgesListObject.unknownFields());
        BadgeObject.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, badgesListObject.getBadge_object());
    }
}
