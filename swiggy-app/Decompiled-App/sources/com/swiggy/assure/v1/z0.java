package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class z0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.SlotInfo(zBooleanValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.SlotInfo slotInfo = (Variation.SlotInfo) obj;
        if (slotInfo.getIs_avail()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(slotInfo.getIs_avail()));
        }
        if (!Intrinsics.e(slotInfo.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, slotInfo.getMessage());
        }
        protoWriter.writeBytes(slotInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.SlotInfo slotInfo = (Variation.SlotInfo) obj;
        int iE = slotInfo.unknownFields().e();
        if (slotInfo.getIs_avail()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(slotInfo.getIs_avail()));
        }
        return !Intrinsics.e(slotInfo.getMessage(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, slotInfo.getMessage()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Variation.SlotInfo.a((Variation.SlotInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.SlotInfo slotInfo = (Variation.SlotInfo) obj;
        reverseProtoWriter.writeBytes(slotInfo.unknownFields());
        if (!Intrinsics.e(slotInfo.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, slotInfo.getMessage());
        }
        if (slotInfo.getIs_avail()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(slotInfo.getIs_avail()));
        }
    }
}
