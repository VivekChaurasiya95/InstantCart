package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReelsCollectionCard(itemStyleDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(ReelsCollectionCard.VideoItem.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReelsCollectionCard reelsCollectionCard = (ReelsCollectionCard) obj;
        if (reelsCollectionCard.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 1, reelsCollectionCard.getItem_style());
        }
        ReelsCollectionCard.VideoItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, reelsCollectionCard.getVideo_items());
        protoWriter.writeBytes(reelsCollectionCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReelsCollectionCard reelsCollectionCard = (ReelsCollectionCard) obj;
        int iE = reelsCollectionCard.unknownFields().e();
        if (reelsCollectionCard.getItem_style() != null) {
            iE += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(1, reelsCollectionCard.getItem_style());
        }
        return ReelsCollectionCard.VideoItem.ADAPTER.asRepeated().encodedSizeWithTag(2, reelsCollectionCard.getVideo_items()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReelsCollectionCard reelsCollectionCard = (ReelsCollectionCard) obj;
        ImageInfoLayoutCard.ItemStyle item_style = reelsCollectionCard.getItem_style();
        return new ReelsCollectionCard(item_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(item_style) : null, Internal.m256redactElements(reelsCollectionCard.getVideo_items(), ReelsCollectionCard.VideoItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReelsCollectionCard reelsCollectionCard = (ReelsCollectionCard) obj;
        reverseProtoWriter.writeBytes(reelsCollectionCard.unknownFields());
        ReelsCollectionCard.VideoItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, reelsCollectionCard.getVideo_items());
        if (reelsCollectionCard.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 1, reelsCollectionCard.getItem_style());
        }
    }
}
