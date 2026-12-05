package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        ItemCollectionCard itemCollectionCardDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemDetail(itemCollectionCardDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                itemCollectionCardDecode = ItemCollectionCard.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemDetail itemDetail = (ItemDetail) obj;
        ItemCollectionCard.ADAPTER.encodeWithTag(protoWriter, 1, itemDetail.getItem_collection_card());
        protoWriter.writeBytes(itemDetail.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemDetail itemDetail = (ItemDetail) obj;
        return ItemCollectionCard.ADAPTER.encodedSizeWithTag(1, itemDetail.getItem_collection_card()) + itemDetail.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemCollectionCard item_collection_card = ((ItemDetail) obj).getItem_collection_card();
        return new ItemDetail(item_collection_card != null ? ItemCollectionCard.ADAPTER.redact(item_collection_card) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemDetail itemDetail = (ItemDetail) obj;
        reverseProtoWriter.writeBytes(itemDetail.unknownFields());
        ItemCollectionCard.ADAPTER.encodeWithTag(reverseProtoWriter, 1, itemDetail.getItem_collection_card());
    }
}
