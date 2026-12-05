package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Limiter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        int iIntValue2 = 0;
        boolean zBooleanValue = false;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        Limiter limiterDecode = null;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SlotGroup(iIntValue, strDecode, strDecode5, iIntValue2, strDecode2, arrayList, strDecode3, zBooleanValue, limiterDecode, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    arrayList.add(TimeSlot.ADAPTER.decode(protoReader));
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 9:
                    limiterDecode = Limiter.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SlotGroup slotGroup = (SlotGroup) obj;
        if (slotGroup.getId() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(slotGroup.getId()));
        }
        if (!Intrinsics.e(slotGroup.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, slotGroup.getTitle());
        }
        if (!Intrinsics.e(slotGroup.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, slotGroup.getSubtitle());
        }
        if (slotGroup.getAvailable_inventory_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(slotGroup.getAvailable_inventory_count()));
        }
        if (!Intrinsics.e(slotGroup.getAvailable_inventory_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, slotGroup.getAvailable_inventory_text());
        }
        TimeSlot.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, slotGroup.getSlots());
        if (!Intrinsics.e(slotGroup.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, slotGroup.getIcon_url());
        }
        if (slotGroup.getIs_slot_group_expanded()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(slotGroup.getIs_slot_group_expanded()));
        }
        if (slotGroup.getLimiter_info() != null) {
            Limiter.ADAPTER.encodeWithTag(protoWriter, 9, slotGroup.getLimiter_info());
        }
        if (!Intrinsics.e(slotGroup.getSlot_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, slotGroup.getSlot_id());
        }
        protoWriter.writeBytes(slotGroup.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SlotGroup slotGroup = (SlotGroup) obj;
        int iE = slotGroup.unknownFields().e();
        if (slotGroup.getId() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(slotGroup.getId()));
        }
        if (!Intrinsics.e(slotGroup.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, slotGroup.getTitle());
        }
        if (!Intrinsics.e(slotGroup.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, slotGroup.getSubtitle());
        }
        if (slotGroup.getAvailable_inventory_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(slotGroup.getAvailable_inventory_count()));
        }
        if (!Intrinsics.e(slotGroup.getAvailable_inventory_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, slotGroup.getAvailable_inventory_text());
        }
        int iEncodedSizeWithTag = TimeSlot.ADAPTER.asRepeated().encodedSizeWithTag(6, slotGroup.getSlots()) + iE;
        if (!Intrinsics.e(slotGroup.getIcon_url(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, slotGroup.getIcon_url());
        }
        if (slotGroup.getIs_slot_group_expanded()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(slotGroup.getIs_slot_group_expanded()));
        }
        if (slotGroup.getLimiter_info() != null) {
            iEncodedSizeWithTag += Limiter.ADAPTER.encodedSizeWithTag(9, slotGroup.getLimiter_info());
        }
        return !Intrinsics.e(slotGroup.getSlot_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(10, slotGroup.getSlot_id()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SlotGroup slotGroup = (SlotGroup) obj;
        List listM256redactElements = Internal.m256redactElements(slotGroup.getSlots(), TimeSlot.ADAPTER);
        Limiter limiter_info = slotGroup.getLimiter_info();
        return SlotGroup.a(slotGroup, listM256redactElements, limiter_info != null ? Limiter.ADAPTER.redact(limiter_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SlotGroup slotGroup = (SlotGroup) obj;
        reverseProtoWriter.writeBytes(slotGroup.unknownFields());
        if (!Intrinsics.e(slotGroup.getSlot_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, slotGroup.getSlot_id());
        }
        if (slotGroup.getLimiter_info() != null) {
            Limiter.ADAPTER.encodeWithTag(reverseProtoWriter, 9, slotGroup.getLimiter_info());
        }
        if (slotGroup.getIs_slot_group_expanded()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(slotGroup.getIs_slot_group_expanded()));
        }
        if (!Intrinsics.e(slotGroup.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, slotGroup.getIcon_url());
        }
        TimeSlot.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, slotGroup.getSlots());
        if (!Intrinsics.e(slotGroup.getAvailable_inventory_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, slotGroup.getAvailable_inventory_text());
        }
        if (slotGroup.getAvailable_inventory_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(slotGroup.getAvailable_inventory_count()));
        }
        if (!Intrinsics.e(slotGroup.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, slotGroup.getSubtitle());
        }
        if (!Intrinsics.e(slotGroup.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, slotGroup.getTitle());
        }
        if (slotGroup.getId() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(slotGroup.getId()));
        }
    }
}
