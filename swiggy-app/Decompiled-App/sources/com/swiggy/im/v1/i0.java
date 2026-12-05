package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        ItemCollectionCard itemCollectionCardDecode = null;
        MediaInfoLayoutCard mediaInfoLayoutCardDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DynamicCardItem(itemCollectionCardDecode, mediaInfoLayoutCardDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                itemCollectionCardDecode = ItemCollectionCard.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                mediaInfoLayoutCardDecode = MediaInfoLayoutCard.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DynamicCardItem dynamicCardItem = (DynamicCardItem) obj;
        ItemCollectionCard.ADAPTER.encodeWithTag(protoWriter, 1, dynamicCardItem.getItem_collection_card());
        MediaInfoLayoutCard.ADAPTER.encodeWithTag(protoWriter, 2, dynamicCardItem.getMedia_info_layout_card());
        protoWriter.writeBytes(dynamicCardItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DynamicCardItem dynamicCardItem = (DynamicCardItem) obj;
        return MediaInfoLayoutCard.ADAPTER.encodedSizeWithTag(2, dynamicCardItem.getMedia_info_layout_card()) + ItemCollectionCard.ADAPTER.encodedSizeWithTag(1, dynamicCardItem.getItem_collection_card()) + dynamicCardItem.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DynamicCardItem dynamicCardItem = (DynamicCardItem) obj;
        ItemCollectionCard item_collection_card = dynamicCardItem.getItem_collection_card();
        ItemCollectionCard itemCollectionCardRedact = item_collection_card != null ? ItemCollectionCard.ADAPTER.redact(item_collection_card) : null;
        MediaInfoLayoutCard media_info_layout_card = dynamicCardItem.getMedia_info_layout_card();
        return new DynamicCardItem(itemCollectionCardRedact, media_info_layout_card != null ? MediaInfoLayoutCard.ADAPTER.redact(media_info_layout_card) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DynamicCardItem dynamicCardItem = (DynamicCardItem) obj;
        reverseProtoWriter.writeBytes(dynamicCardItem.unknownFields());
        MediaInfoLayoutCard.ADAPTER.encodeWithTag(reverseProtoWriter, 2, dynamicCardItem.getMedia_info_layout_card());
        ItemCollectionCard.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dynamicCardItem.getItem_collection_card());
    }
}
