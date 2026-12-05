package com.swiggy.presentation.food.v2;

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
public final class nc extends ProtoAdapter {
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
                return new StackedWidgetSlotDetail(strDecode, arrayList, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(StackedWidgetSlot.ADAPTER.decode(protoReader));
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
        StackedWidgetSlotDetail stackedWidgetSlotDetail = (StackedWidgetSlotDetail) obj;
        if (!Intrinsics.e(stackedWidgetSlotDetail.getEvent_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, stackedWidgetSlotDetail.getEvent_type());
        }
        StackedWidgetSlot.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, stackedWidgetSlotDetail.getSlots());
        if (!Intrinsics.e(stackedWidgetSlotDetail.getDay(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, stackedWidgetSlotDetail.getDay());
        }
        if (!Intrinsics.e(stackedWidgetSlotDetail.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, stackedWidgetSlotDetail.getDescription());
        }
        protoWriter.writeBytes(stackedWidgetSlotDetail.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidgetSlotDetail stackedWidgetSlotDetail = (StackedWidgetSlotDetail) obj;
        int iE = stackedWidgetSlotDetail.unknownFields().e();
        if (!Intrinsics.e(stackedWidgetSlotDetail.getEvent_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, stackedWidgetSlotDetail.getEvent_type());
        }
        int iEncodedSizeWithTag = StackedWidgetSlot.ADAPTER.asRepeated().encodedSizeWithTag(2, stackedWidgetSlotDetail.getSlots()) + iE;
        if (!Intrinsics.e(stackedWidgetSlotDetail.getDay(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, stackedWidgetSlotDetail.getDay());
        }
        return !Intrinsics.e(stackedWidgetSlotDetail.getDescription(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, stackedWidgetSlotDetail.getDescription()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidgetSlotDetail stackedWidgetSlotDetail = (StackedWidgetSlotDetail) obj;
        return StackedWidgetSlotDetail.a(stackedWidgetSlotDetail, Internal.m256redactElements(stackedWidgetSlotDetail.getSlots(), StackedWidgetSlot.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidgetSlotDetail stackedWidgetSlotDetail = (StackedWidgetSlotDetail) obj;
        reverseProtoWriter.writeBytes(stackedWidgetSlotDetail.unknownFields());
        if (!Intrinsics.e(stackedWidgetSlotDetail.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, stackedWidgetSlotDetail.getDescription());
        }
        if (!Intrinsics.e(stackedWidgetSlotDetail.getDay(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, stackedWidgetSlotDetail.getDay());
        }
        StackedWidgetSlot.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, stackedWidgetSlotDetail.getSlots());
        if (Intrinsics.e(stackedWidgetSlotDetail.getEvent_type(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, stackedWidgetSlotDetail.getEvent_type());
    }
}
