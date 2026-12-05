package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Dish dishDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EnrichedItem(dishDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dishDecode = Dish.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EnrichedItem enrichedItem = (EnrichedItem) obj;
        if (enrichedItem.getDish() != null) {
            Dish.ADAPTER.encodeWithTag(protoWriter, 1, enrichedItem.getDish());
        }
        protoWriter.writeBytes(enrichedItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EnrichedItem enrichedItem = (EnrichedItem) obj;
        int iE = enrichedItem.unknownFields().e();
        return enrichedItem.getDish() != null ? Dish.ADAPTER.encodedSizeWithTag(1, enrichedItem.getDish()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Dish dish = ((EnrichedItem) obj).getDish();
        return new EnrichedItem(dish != null ? Dish.ADAPTER.redact(dish) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EnrichedItem enrichedItem = (EnrichedItem) obj;
        reverseProtoWriter.writeBytes(enrichedItem.unknownFields());
        if (enrichedItem.getDish() != null) {
            Dish.ADAPTER.encodeWithTag(reverseProtoWriter, 1, enrichedItem.getDish());
        }
    }
}
