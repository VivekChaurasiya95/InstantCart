package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Deal.Rule.Inventory(iIntValue, iIntValue2, strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Deal.Rule.Inventory inventory = (Deal.Rule.Inventory) obj;
        if (inventory.getMin_allowed() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(inventory.getMin_allowed()));
        }
        if (inventory.getMax_allowed() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(inventory.getMax_allowed()));
        }
        if (!Intrinsics.e(inventory.getMin_warning(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, inventory.getMin_warning());
        }
        if (!Intrinsics.e(inventory.getMax_warning(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, inventory.getMax_warning());
        }
        protoWriter.writeBytes(inventory.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Deal.Rule.Inventory inventory = (Deal.Rule.Inventory) obj;
        int iE = inventory.unknownFields().e();
        if (inventory.getMin_allowed() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(inventory.getMin_allowed()));
        }
        if (inventory.getMax_allowed() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(inventory.getMax_allowed()));
        }
        if (!Intrinsics.e(inventory.getMin_warning(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, inventory.getMin_warning());
        }
        return !Intrinsics.e(inventory.getMax_warning(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, inventory.getMax_warning()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Deal.Rule.Inventory.a((Deal.Rule.Inventory) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Deal.Rule.Inventory inventory = (Deal.Rule.Inventory) obj;
        reverseProtoWriter.writeBytes(inventory.unknownFields());
        if (!Intrinsics.e(inventory.getMax_warning(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, inventory.getMax_warning());
        }
        if (!Intrinsics.e(inventory.getMin_warning(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, inventory.getMin_warning());
        }
        if (inventory.getMax_allowed() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(inventory.getMax_allowed()));
        }
        if (inventory.getMin_allowed() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(inventory.getMin_allowed()));
        }
    }
}
