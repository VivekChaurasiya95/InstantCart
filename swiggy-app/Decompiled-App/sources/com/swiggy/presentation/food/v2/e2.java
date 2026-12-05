package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Deal.Rule.Inventory inventoryDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Deal.Rule(inventoryDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                inventoryDecode = Deal.Rule.Inventory.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Deal.Rule rule = (Deal.Rule) obj;
        if (rule.getInventory_rule() != null) {
            Deal.Rule.Inventory.ADAPTER.encodeWithTag(protoWriter, 1, rule.getInventory_rule());
        }
        protoWriter.writeBytes(rule.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Deal.Rule rule = (Deal.Rule) obj;
        int iE = rule.unknownFields().e();
        return rule.getInventory_rule() != null ? Deal.Rule.Inventory.ADAPTER.encodedSizeWithTag(1, rule.getInventory_rule()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Deal.Rule.Inventory inventory_rule = ((Deal.Rule) obj).getInventory_rule();
        return new Deal.Rule(inventory_rule != null ? Deal.Rule.Inventory.ADAPTER.redact(inventory_rule) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Deal.Rule rule = (Deal.Rule) obj;
        reverseProtoWriter.writeBytes(rule.unknownFields());
        if (rule.getInventory_rule() != null) {
            Deal.Rule.Inventory.ADAPTER.encodeWithTag(reverseProtoWriter, 1, rule.getInventory_rule());
        }
    }
}
