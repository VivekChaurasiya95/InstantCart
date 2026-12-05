package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SlotDetail(strDecode, arrayList, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(Slot.ADAPTER.decode(protoReader));
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SlotDetail slotDetail = (SlotDetail) obj;
        if (!Intrinsics.e(slotDetail.getEvent_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, slotDetail.getEvent_type());
        }
        Slot.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, slotDetail.getSlots());
        if (!Intrinsics.e(slotDetail.getDay(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, slotDetail.getDay());
        }
        if (!Intrinsics.e(slotDetail.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, slotDetail.getDescription());
        }
        protoWriter.writeBytes(slotDetail.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SlotDetail slotDetail = (SlotDetail) obj;
        int iE = slotDetail.unknownFields().e();
        if (!Intrinsics.e(slotDetail.getEvent_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, slotDetail.getEvent_type());
        }
        int iEncodedSizeWithTag = Slot.ADAPTER.asRepeated().encodedSizeWithTag(2, slotDetail.getSlots()) + iE;
        if (!Intrinsics.e(slotDetail.getDay(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, slotDetail.getDay());
        }
        return !Intrinsics.e(slotDetail.getDescription(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, slotDetail.getDescription()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SlotDetail slotDetail = (SlotDetail) obj;
        return SlotDetail.a(slotDetail, Internal.m256redactElements(slotDetail.getSlots(), Slot.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SlotDetail slotDetail = (SlotDetail) obj;
        reverseProtoWriter.writeBytes(slotDetail.unknownFields());
        if (!Intrinsics.e(slotDetail.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, slotDetail.getDescription());
        }
        if (!Intrinsics.e(slotDetail.getDay(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, slotDetail.getDay());
        }
        Slot.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, slotDetail.getSlots());
        if (Intrinsics.e(slotDetail.getEvent_type(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, slotDetail.getEvent_type());
    }
}
