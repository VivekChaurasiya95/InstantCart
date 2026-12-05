package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EntityShortInfo.EventEntityAttributes(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EntityShortInfo.EventEntityAttributes eventEntityAttributes = (EntityShortInfo.EventEntityAttributes) obj;
        if (!Intrinsics.e(eventEntityAttributes.getRestaurant_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, eventEntityAttributes.getRestaurant_name());
        }
        protoWriter.writeBytes(eventEntityAttributes.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EntityShortInfo.EventEntityAttributes eventEntityAttributes = (EntityShortInfo.EventEntityAttributes) obj;
        int iE = eventEntityAttributes.unknownFields().e();
        return !Intrinsics.e(eventEntityAttributes.getRestaurant_name(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, eventEntityAttributes.getRestaurant_name()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return EntityShortInfo.EventEntityAttributes.a((EntityShortInfo.EventEntityAttributes) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EntityShortInfo.EventEntityAttributes eventEntityAttributes = (EntityShortInfo.EventEntityAttributes) obj;
        reverseProtoWriter.writeBytes(eventEntityAttributes.unknownFields());
        if (Intrinsics.e(eventEntityAttributes.getRestaurant_name(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, eventEntityAttributes.getRestaurant_name());
    }
}
