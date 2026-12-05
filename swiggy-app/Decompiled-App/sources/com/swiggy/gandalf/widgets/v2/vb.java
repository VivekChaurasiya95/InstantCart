package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class vb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Inventory(iIntValue, iIntValue2, zBooleanValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 3) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Inventory inventory = (Inventory) obj;
        if (inventory.getTotal() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(inventory.getTotal()));
        }
        if (inventory.getRemaining() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(inventory.getRemaining()));
        }
        if (inventory.getIn_stock()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(inventory.getIn_stock()));
        }
        if (!Intrinsics.e(inventory.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, inventory.getMessage());
        }
        protoWriter.writeBytes(inventory.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Inventory inventory = (Inventory) obj;
        int iE = inventory.unknownFields().e();
        if (inventory.getTotal() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(inventory.getTotal()));
        }
        if (inventory.getRemaining() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(inventory.getRemaining()));
        }
        if (inventory.getIn_stock()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(inventory.getIn_stock()));
        }
        return !Intrinsics.e(inventory.getMessage(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, inventory.getMessage()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Inventory.a((Inventory) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Inventory inventory = (Inventory) obj;
        reverseProtoWriter.writeBytes(inventory.unknownFields());
        if (!Intrinsics.e(inventory.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, inventory.getMessage());
        }
        if (inventory.getIn_stock()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(inventory.getIn_stock()));
        }
        if (inventory.getRemaining() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(inventory.getRemaining()));
        }
        if (inventory.getTotal() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(inventory.getTotal()));
        }
    }
}
