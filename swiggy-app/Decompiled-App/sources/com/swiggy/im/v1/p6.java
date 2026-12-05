package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.Inventory(zBooleanValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        Variation.Inventory inventory = (Variation.Inventory) obj;
        if (inventory.getIn_stock()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(inventory.getIn_stock()));
        }
        if (!Intrinsics.e(inventory.getLow_stock_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, inventory.getLow_stock_text());
        }
        protoWriter.writeBytes(inventory.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.Inventory inventory = (Variation.Inventory) obj;
        int iE = inventory.unknownFields().e();
        if (inventory.getIn_stock()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(inventory.getIn_stock()));
        }
        return !Intrinsics.e(inventory.getLow_stock_text(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, inventory.getLow_stock_text()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Variation.Inventory.a((Variation.Inventory) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.Inventory inventory = (Variation.Inventory) obj;
        reverseProtoWriter.writeBytes(inventory.unknownFields());
        if (!Intrinsics.e(inventory.getLow_stock_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, inventory.getLow_stock_text());
        }
        if (inventory.getIn_stock()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(inventory.getIn_stock()));
        }
    }
}
