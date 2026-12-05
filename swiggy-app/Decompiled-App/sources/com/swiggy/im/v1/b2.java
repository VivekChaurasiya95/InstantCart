package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        ItemPassDetails.ToastComms toastCommsDecode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        ItemPassDetails.ToastComms toastCommsDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemPassDetails(strDecode, iIntValue, iIntValue2, iIntValue3, toastCommsDecode, toastCommsDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 3:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 4:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 5:
                    toastCommsDecode = ItemPassDetails.ToastComms.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    toastCommsDecode2 = ItemPassDetails.ToastComms.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemPassDetails itemPassDetails = (ItemPassDetails) obj;
        if (!Intrinsics.e(itemPassDetails.getPass_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, itemPassDetails.getPass_id());
        }
        if (itemPassDetails.getValidity_in_days() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(itemPassDetails.getValidity_in_days()));
        }
        if (itemPassDetails.getMax_usage() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(itemPassDetails.getMax_usage()));
        }
        if (itemPassDetails.getMax_selectable_items() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(itemPassDetails.getMax_selectable_items()));
        }
        if (itemPassDetails.getMaximum_items_selected_comms() != null) {
            ItemPassDetails.ToastComms.ADAPTER.encodeWithTag(protoWriter, 5, itemPassDetails.getMaximum_items_selected_comms());
        }
        if (itemPassDetails.getDisabled_item_selected_comms() != null) {
            ItemPassDetails.ToastComms.ADAPTER.encodeWithTag(protoWriter, 6, itemPassDetails.getDisabled_item_selected_comms());
        }
        protoWriter.writeBytes(itemPassDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemPassDetails itemPassDetails = (ItemPassDetails) obj;
        int iE = itemPassDetails.unknownFields().e();
        if (!Intrinsics.e(itemPassDetails.getPass_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, itemPassDetails.getPass_id());
        }
        if (itemPassDetails.getValidity_in_days() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(itemPassDetails.getValidity_in_days()));
        }
        if (itemPassDetails.getMax_usage() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(itemPassDetails.getMax_usage()));
        }
        if (itemPassDetails.getMax_selectable_items() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(itemPassDetails.getMax_selectable_items()));
        }
        if (itemPassDetails.getMaximum_items_selected_comms() != null) {
            iE += ItemPassDetails.ToastComms.ADAPTER.encodedSizeWithTag(5, itemPassDetails.getMaximum_items_selected_comms());
        }
        return itemPassDetails.getDisabled_item_selected_comms() != null ? ItemPassDetails.ToastComms.ADAPTER.encodedSizeWithTag(6, itemPassDetails.getDisabled_item_selected_comms()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemPassDetails itemPassDetails = (ItemPassDetails) obj;
        ItemPassDetails.ToastComms maximum_items_selected_comms = itemPassDetails.getMaximum_items_selected_comms();
        ItemPassDetails.ToastComms toastCommsRedact = maximum_items_selected_comms != null ? ItemPassDetails.ToastComms.ADAPTER.redact(maximum_items_selected_comms) : null;
        ItemPassDetails.ToastComms disabled_item_selected_comms = itemPassDetails.getDisabled_item_selected_comms();
        return ItemPassDetails.a(itemPassDetails, toastCommsRedact, disabled_item_selected_comms != null ? ItemPassDetails.ToastComms.ADAPTER.redact(disabled_item_selected_comms) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemPassDetails itemPassDetails = (ItemPassDetails) obj;
        reverseProtoWriter.writeBytes(itemPassDetails.unknownFields());
        if (itemPassDetails.getDisabled_item_selected_comms() != null) {
            ItemPassDetails.ToastComms.ADAPTER.encodeWithTag(reverseProtoWriter, 6, itemPassDetails.getDisabled_item_selected_comms());
        }
        if (itemPassDetails.getMaximum_items_selected_comms() != null) {
            ItemPassDetails.ToastComms.ADAPTER.encodeWithTag(reverseProtoWriter, 5, itemPassDetails.getMaximum_items_selected_comms());
        }
        if (itemPassDetails.getMax_selectable_items() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(itemPassDetails.getMax_selectable_items()));
        }
        if (itemPassDetails.getMax_usage() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(itemPassDetails.getMax_usage()));
        }
        if (itemPassDetails.getValidity_in_days() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(itemPassDetails.getValidity_in_days()));
        }
        if (Intrinsics.e(itemPassDetails.getPass_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, itemPassDetails.getPass_id());
    }
}
