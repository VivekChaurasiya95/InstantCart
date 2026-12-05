package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        DealDateInfo.DisplayType displayTypeDecode = DealDateInfo.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        int iIntValue = 0;
        boolean zBooleanValue = false;
        Styles stylesDecode = null;
        long jLongValue = 0;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        while (true) {
            DealDateInfo.DisplayType displayType = displayTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DealDateInfo(strDecode3, strDecode4, iIntValue, strDecode5, jLongValue, arrayList, strDecode6, strDecode, stylesDecode, strDecode2, displayType, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    displayTypeDecode = displayType;
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    displayTypeDecode = displayType;
                    break;
                case 3:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    displayTypeDecode = displayType;
                    break;
                case 4:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    displayTypeDecode = displayType;
                    break;
                case 5:
                    displayTypeDecode = displayType;
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    strDecode3 = strDecode3;
                    break;
                case 6:
                    arrayList.add(SlotGroup.ADAPTER.decode(protoReader));
                    displayTypeDecode = displayType;
                    strDecode3 = strDecode3;
                    strDecode5 = strDecode5;
                    strDecode6 = strDecode6;
                    break;
                case 7:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    displayTypeDecode = displayType;
                    break;
                case 8:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    displayTypeDecode = displayType;
                    break;
                case 9:
                    stylesDecode = Styles.ADAPTER.decode(protoReader);
                    displayTypeDecode = displayType;
                    break;
                case 10:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    displayTypeDecode = displayType;
                    break;
                case 11:
                    try {
                        displayTypeDecode = DealDateInfo.DisplayType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        displayTypeDecode = displayType;
                        strDecode3 = strDecode3;
                        strDecode5 = strDecode5;
                        strDecode6 = strDecode6;
                    }
                    break;
                case 12:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    displayTypeDecode = displayType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    displayTypeDecode = displayType;
                    strDecode3 = strDecode3;
                    strDecode5 = strDecode5;
                    strDecode6 = strDecode6;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DealDateInfo dealDateInfo = (DealDateInfo) obj;
        if (!Intrinsics.e(dealDateInfo.getDay(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dealDateInfo.getDay());
        }
        if (!Intrinsics.e(dealDateInfo.getDate(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dealDateInfo.getDate());
        }
        if (dealDateInfo.getAvailable_inventory_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(dealDateInfo.getAvailable_inventory_count()));
        }
        if (!Intrinsics.e(dealDateInfo.getInventory_sold_out(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, dealDateInfo.getInventory_sold_out());
        }
        if (dealDateInfo.getTime() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 5, Long.valueOf(dealDateInfo.getTime()));
        }
        SlotGroup.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, dealDateInfo.getSlot_groups());
        if (!Intrinsics.e(dealDateInfo.getTime_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, dealDateInfo.getTime_string());
        }
        if (!Intrinsics.e(dealDateInfo.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, dealDateInfo.getSubtext());
        }
        if (dealDateInfo.getSlot_styles() != null) {
            Styles.ADAPTER.encodeWithTag(protoWriter, 9, dealDateInfo.getSlot_styles());
        }
        if (!Intrinsics.e(dealDateInfo.getMonth(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, dealDateInfo.getMonth());
        }
        if (!Intrinsics.e(dealDateInfo.getDate_display_type(), DealDateInfo.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE)) {
            DealDateInfo.DisplayType.ADAPTER.encodeWithTag(protoWriter, 11, dealDateInfo.getDate_display_type());
        }
        if (dealDateInfo.getIs_default_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 12, Boolean.valueOf(dealDateInfo.getIs_default_selected()));
        }
        protoWriter.writeBytes(dealDateInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DealDateInfo dealDateInfo = (DealDateInfo) obj;
        int iE = dealDateInfo.unknownFields().e();
        if (!Intrinsics.e(dealDateInfo.getDay(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dealDateInfo.getDay());
        }
        if (!Intrinsics.e(dealDateInfo.getDate(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dealDateInfo.getDate());
        }
        if (dealDateInfo.getAvailable_inventory_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(dealDateInfo.getAvailable_inventory_count()));
        }
        if (!Intrinsics.e(dealDateInfo.getInventory_sold_out(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, dealDateInfo.getInventory_sold_out());
        }
        if (dealDateInfo.getTime() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(5, Long.valueOf(dealDateInfo.getTime()));
        }
        int iEncodedSizeWithTag = SlotGroup.ADAPTER.asRepeated().encodedSizeWithTag(6, dealDateInfo.getSlot_groups()) + iE;
        if (!Intrinsics.e(dealDateInfo.getTime_string(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, dealDateInfo.getTime_string());
        }
        if (!Intrinsics.e(dealDateInfo.getSubtext(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(8, dealDateInfo.getSubtext());
        }
        if (dealDateInfo.getSlot_styles() != null) {
            iEncodedSizeWithTag += Styles.ADAPTER.encodedSizeWithTag(9, dealDateInfo.getSlot_styles());
        }
        if (!Intrinsics.e(dealDateInfo.getMonth(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(10, dealDateInfo.getMonth());
        }
        if (!Intrinsics.e(dealDateInfo.getDate_display_type(), DealDateInfo.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += DealDateInfo.DisplayType.ADAPTER.encodedSizeWithTag(11, dealDateInfo.getDate_display_type());
        }
        return dealDateInfo.getIs_default_selected() ? ProtoAdapter.BOOL.encodedSizeWithTag(12, Boolean.valueOf(dealDateInfo.getIs_default_selected())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DealDateInfo dealDateInfo = (DealDateInfo) obj;
        List listM256redactElements = Internal.m256redactElements(dealDateInfo.getSlot_groups(), SlotGroup.ADAPTER);
        Styles slot_styles = dealDateInfo.getSlot_styles();
        return DealDateInfo.a(dealDateInfo, listM256redactElements, slot_styles != null ? Styles.ADAPTER.redact(slot_styles) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DealDateInfo dealDateInfo = (DealDateInfo) obj;
        reverseProtoWriter.writeBytes(dealDateInfo.unknownFields());
        if (dealDateInfo.getIs_default_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 12, Boolean.valueOf(dealDateInfo.getIs_default_selected()));
        }
        if (!Intrinsics.e(dealDateInfo.getDate_display_type(), DealDateInfo.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE)) {
            DealDateInfo.DisplayType.ADAPTER.encodeWithTag(reverseProtoWriter, 11, dealDateInfo.getDate_display_type());
        }
        if (!Intrinsics.e(dealDateInfo.getMonth(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, dealDateInfo.getMonth());
        }
        if (dealDateInfo.getSlot_styles() != null) {
            Styles.ADAPTER.encodeWithTag(reverseProtoWriter, 9, dealDateInfo.getSlot_styles());
        }
        if (!Intrinsics.e(dealDateInfo.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, dealDateInfo.getSubtext());
        }
        if (!Intrinsics.e(dealDateInfo.getTime_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, dealDateInfo.getTime_string());
        }
        SlotGroup.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, dealDateInfo.getSlot_groups());
        if (dealDateInfo.getTime() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 5, Long.valueOf(dealDateInfo.getTime()));
        }
        if (!Intrinsics.e(dealDateInfo.getInventory_sold_out(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, dealDateInfo.getInventory_sold_out());
        }
        if (dealDateInfo.getAvailable_inventory_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(dealDateInfo.getAvailable_inventory_count()));
        }
        if (!Intrinsics.e(dealDateInfo.getDate(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dealDateInfo.getDate());
        }
        if (Intrinsics.e(dealDateInfo.getDay(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, dealDateInfo.getDay());
    }
}
