package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.RichText;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        RichText richTextDecode = null;
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        boolean zBooleanValue = false;
        RichText richTextDecode2 = null;
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SlotInfo(iIntValue, iIntValue2, richTextDecode, strDecode, fFloatValue, fFloatValue2, fFloatValue3, strDecode2, richTextDecode2, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 2:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 3:
                    richTextDecode = RichText.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 6:
                    fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 7:
                    fFloatValue3 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 8:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    richTextDecode2 = RichText.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SlotInfo slotInfo = (SlotInfo) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (slotInfo.getSlot_id() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(slotInfo.getSlot_id()));
        }
        if (slotInfo.getAvailable_inventory_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(slotInfo.getAvailable_inventory_count()));
        }
        if (slotInfo.getGender_ratio_detail() != null) {
            RichText.ADAPTER.encodeWithTag(protoWriter, 3, slotInfo.getGender_ratio_detail());
        }
        if (!Intrinsics.e(slotInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, slotInfo.getTitle());
        }
        if (!Float.valueOf(slotInfo.getBooking_price()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, Float.valueOf(slotInfo.getBooking_price()));
        }
        if (!Float.valueOf(slotInfo.getFlash_booking_price()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, Float.valueOf(slotInfo.getFlash_booking_price()));
        }
        if (!Float.valueOf(slotInfo.getDiscount_percentage()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 7, Float.valueOf(slotInfo.getDiscount_percentage()));
        }
        if (!Intrinsics.e(slotInfo.getDisplay_fee(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, slotInfo.getDisplay_fee());
        }
        if (slotInfo.getSubtitle() != null) {
            RichText.ADAPTER.encodeWithTag(protoWriter, 9, slotInfo.getSubtitle());
        }
        if (slotInfo.getShow_inventory()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(slotInfo.getShow_inventory()));
        }
        protoWriter.writeBytes(slotInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SlotInfo slotInfo = (SlotInfo) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int iE = slotInfo.unknownFields().e();
        if (slotInfo.getSlot_id() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(slotInfo.getSlot_id()));
        }
        if (slotInfo.getAvailable_inventory_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(slotInfo.getAvailable_inventory_count()));
        }
        if (slotInfo.getGender_ratio_detail() != null) {
            iE += RichText.ADAPTER.encodedSizeWithTag(3, slotInfo.getGender_ratio_detail());
        }
        if (!Intrinsics.e(slotInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, slotInfo.getTitle());
        }
        if (!Float.valueOf(slotInfo.getBooking_price()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(5, Float.valueOf(slotInfo.getBooking_price()));
        }
        if (!Float.valueOf(slotInfo.getFlash_booking_price()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(6, Float.valueOf(slotInfo.getFlash_booking_price()));
        }
        if (!Float.valueOf(slotInfo.getDiscount_percentage()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(7, Float.valueOf(slotInfo.getDiscount_percentage()));
        }
        if (!Intrinsics.e(slotInfo.getDisplay_fee(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, slotInfo.getDisplay_fee());
        }
        if (slotInfo.getSubtitle() != null) {
            iE += RichText.ADAPTER.encodedSizeWithTag(9, slotInfo.getSubtitle());
        }
        return slotInfo.getShow_inventory() ? ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(slotInfo.getShow_inventory())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SlotInfo slotInfo = (SlotInfo) obj;
        RichText gender_ratio_detail = slotInfo.getGender_ratio_detail();
        RichText richTextRedact = gender_ratio_detail != null ? RichText.ADAPTER.redact(gender_ratio_detail) : null;
        RichText subtitle = slotInfo.getSubtitle();
        return SlotInfo.a(slotInfo, richTextRedact, subtitle != null ? RichText.ADAPTER.redact(subtitle) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SlotInfo slotInfo = (SlotInfo) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        reverseProtoWriter.writeBytes(slotInfo.unknownFields());
        if (slotInfo.getShow_inventory()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 10, Boolean.valueOf(slotInfo.getShow_inventory()));
        }
        if (slotInfo.getSubtitle() != null) {
            RichText.ADAPTER.encodeWithTag(reverseProtoWriter, 9, slotInfo.getSubtitle());
        }
        if (!Intrinsics.e(slotInfo.getDisplay_fee(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, slotInfo.getDisplay_fee());
        }
        if (!Float.valueOf(slotInfo.getDiscount_percentage()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 7, Float.valueOf(slotInfo.getDiscount_percentage()));
        }
        if (!Float.valueOf(slotInfo.getFlash_booking_price()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 6, Float.valueOf(slotInfo.getFlash_booking_price()));
        }
        if (!Float.valueOf(slotInfo.getBooking_price()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 5, Float.valueOf(slotInfo.getBooking_price()));
        }
        if (!Intrinsics.e(slotInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, slotInfo.getTitle());
        }
        if (slotInfo.getGender_ratio_detail() != null) {
            RichText.ADAPTER.encodeWithTag(reverseProtoWriter, 3, slotInfo.getGender_ratio_detail());
        }
        if (slotInfo.getAvailable_inventory_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(slotInfo.getAvailable_inventory_count()));
        }
        if (slotInfo.getSlot_id() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(slotInfo.getSlot_id()));
        }
    }
}
