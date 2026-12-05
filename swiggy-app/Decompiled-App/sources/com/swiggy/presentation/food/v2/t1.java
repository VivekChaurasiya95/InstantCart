package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        CrossSellPerItem crossSellPerItemDecode = null;
        CrossSellConstraints crossSellConstraintsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CrossSellTable(crossSellPerItemDecode, crossSellConstraintsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                crossSellPerItemDecode = CrossSellPerItem.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                crossSellConstraintsDecode = CrossSellConstraints.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CrossSellTable crossSellTable = (CrossSellTable) obj;
        if (crossSellTable.getCross_sell_per_item() != null) {
            CrossSellPerItem.ADAPTER.encodeWithTag(protoWriter, 1, crossSellTable.getCross_sell_per_item());
        }
        if (crossSellTable.getCross_sell_constraints() != null) {
            CrossSellConstraints.ADAPTER.encodeWithTag(protoWriter, 2, crossSellTable.getCross_sell_constraints());
        }
        protoWriter.writeBytes(crossSellTable.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CrossSellTable crossSellTable = (CrossSellTable) obj;
        int iE = crossSellTable.unknownFields().e();
        if (crossSellTable.getCross_sell_per_item() != null) {
            iE += CrossSellPerItem.ADAPTER.encodedSizeWithTag(1, crossSellTable.getCross_sell_per_item());
        }
        return crossSellTable.getCross_sell_constraints() != null ? CrossSellConstraints.ADAPTER.encodedSizeWithTag(2, crossSellTable.getCross_sell_constraints()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CrossSellTable crossSellTable = (CrossSellTable) obj;
        CrossSellPerItem cross_sell_per_item = crossSellTable.getCross_sell_per_item();
        CrossSellPerItem crossSellPerItemRedact = cross_sell_per_item != null ? CrossSellPerItem.ADAPTER.redact(cross_sell_per_item) : null;
        CrossSellConstraints cross_sell_constraints = crossSellTable.getCross_sell_constraints();
        return new CrossSellTable(crossSellPerItemRedact, cross_sell_constraints != null ? CrossSellConstraints.ADAPTER.redact(cross_sell_constraints) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CrossSellTable crossSellTable = (CrossSellTable) obj;
        reverseProtoWriter.writeBytes(crossSellTable.unknownFields());
        if (crossSellTable.getCross_sell_constraints() != null) {
            CrossSellConstraints.ADAPTER.encodeWithTag(reverseProtoWriter, 2, crossSellTable.getCross_sell_constraints());
        }
        if (crossSellTable.getCross_sell_per_item() != null) {
            CrossSellPerItem.ADAPTER.encodeWithTag(reverseProtoWriter, 1, crossSellTable.getCross_sell_per_item());
        }
    }
}
