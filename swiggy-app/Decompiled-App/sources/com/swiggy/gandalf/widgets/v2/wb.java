package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class wb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        boolean zBooleanValue = false;
        int iIntValue = 0;
        int iIntValue2 = 0;
        TextInfo textInfoDecode2 = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InventoryDetails(textInfoDecode, strDecode3, strDecode, zBooleanValue, textInfoDecode2, iIntValue, iIntValue2, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 7:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 8:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InventoryDetails inventoryDetails = (InventoryDetails) obj;
        if (inventoryDetails.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, inventoryDetails.getTitle());
        }
        if (!Intrinsics.e(inventoryDetails.getDisplay_fee(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, inventoryDetails.getDisplay_fee());
        }
        if (!Intrinsics.e(inventoryDetails.getStrike_through_fee(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, inventoryDetails.getStrike_through_fee());
        }
        if (inventoryDetails.getIs_sold_out()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(inventoryDetails.getIs_sold_out()));
        }
        if (inventoryDetails.getSold_out_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 5, inventoryDetails.getSold_out_text());
        }
        if (inventoryDetails.getMin() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(inventoryDetails.getMin()));
        }
        if (inventoryDetails.getMax() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(inventoryDetails.getMax()));
        }
        if (!Intrinsics.e(inventoryDetails.getDiscount_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, inventoryDetails.getDiscount_text());
        }
        protoWriter.writeBytes(inventoryDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InventoryDetails inventoryDetails = (InventoryDetails) obj;
        int iE = inventoryDetails.unknownFields().e();
        if (inventoryDetails.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, inventoryDetails.getTitle());
        }
        if (!Intrinsics.e(inventoryDetails.getDisplay_fee(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, inventoryDetails.getDisplay_fee());
        }
        if (!Intrinsics.e(inventoryDetails.getStrike_through_fee(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, inventoryDetails.getStrike_through_fee());
        }
        if (inventoryDetails.getIs_sold_out()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(inventoryDetails.getIs_sold_out()));
        }
        if (inventoryDetails.getSold_out_text() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(5, inventoryDetails.getSold_out_text());
        }
        if (inventoryDetails.getMin() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(inventoryDetails.getMin()));
        }
        if (inventoryDetails.getMax() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(inventoryDetails.getMax()));
        }
        return !Intrinsics.e(inventoryDetails.getDiscount_text(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(8, inventoryDetails.getDiscount_text()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        InventoryDetails inventoryDetails = (InventoryDetails) obj;
        TextInfo title = inventoryDetails.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        TextInfo sold_out_text = inventoryDetails.getSold_out_text();
        return InventoryDetails.a(inventoryDetails, textInfoRedact, sold_out_text != null ? TextInfo.ADAPTER.redact(sold_out_text) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InventoryDetails inventoryDetails = (InventoryDetails) obj;
        reverseProtoWriter.writeBytes(inventoryDetails.unknownFields());
        if (!Intrinsics.e(inventoryDetails.getDiscount_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, inventoryDetails.getDiscount_text());
        }
        if (inventoryDetails.getMax() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(inventoryDetails.getMax()));
        }
        if (inventoryDetails.getMin() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(inventoryDetails.getMin()));
        }
        if (inventoryDetails.getSold_out_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 5, inventoryDetails.getSold_out_text());
        }
        if (inventoryDetails.getIs_sold_out()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(inventoryDetails.getIs_sold_out()));
        }
        if (!Intrinsics.e(inventoryDetails.getStrike_through_fee(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, inventoryDetails.getStrike_through_fee());
        }
        if (!Intrinsics.e(inventoryDetails.getDisplay_fee(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, inventoryDetails.getDisplay_fee());
        }
        if (inventoryDetails.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, inventoryDetails.getTitle());
        }
    }
}
