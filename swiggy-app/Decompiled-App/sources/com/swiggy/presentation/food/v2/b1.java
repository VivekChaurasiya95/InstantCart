package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        ImageInfoLayoutCard.ImageCardInfo imageCardInfoDecode = null;
        DiscoverCardLayout discoverCardLayoutDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CollectionDiscoverCard(arrayList, imageCardInfoDecode, discoverCardLayoutDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(CollectionDiscoverCard.CollectionCardInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                imageCardInfoDecode = ImageInfoLayoutCard.ImageCardInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                discoverCardLayoutDecode = DiscoverCardLayout.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CollectionDiscoverCard collectionDiscoverCard = (CollectionDiscoverCard) obj;
        CollectionDiscoverCard.CollectionCardInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, collectionDiscoverCard.getCards());
        if (collectionDiscoverCard.getView_more() != null) {
            ImageInfoLayoutCard.ImageCardInfo.ADAPTER.encodeWithTag(protoWriter, 2, collectionDiscoverCard.getView_more());
        }
        if (collectionDiscoverCard.getLayout() != null) {
            DiscoverCardLayout.ADAPTER.encodeWithTag(protoWriter, 3, collectionDiscoverCard.getLayout());
        }
        protoWriter.writeBytes(collectionDiscoverCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CollectionDiscoverCard collectionDiscoverCard = (CollectionDiscoverCard) obj;
        int iEncodedSizeWithTag = CollectionDiscoverCard.CollectionCardInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, collectionDiscoverCard.getCards()) + collectionDiscoverCard.unknownFields().e();
        if (collectionDiscoverCard.getView_more() != null) {
            iEncodedSizeWithTag += ImageInfoLayoutCard.ImageCardInfo.ADAPTER.encodedSizeWithTag(2, collectionDiscoverCard.getView_more());
        }
        return collectionDiscoverCard.getLayout() != null ? DiscoverCardLayout.ADAPTER.encodedSizeWithTag(3, collectionDiscoverCard.getLayout()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CollectionDiscoverCard collectionDiscoverCard = (CollectionDiscoverCard) obj;
        List listM256redactElements = Internal.m256redactElements(collectionDiscoverCard.getCards(), CollectionDiscoverCard.CollectionCardInfo.ADAPTER);
        ImageInfoLayoutCard.ImageCardInfo view_more = collectionDiscoverCard.getView_more();
        ImageInfoLayoutCard.ImageCardInfo imageCardInfoRedact = view_more != null ? ImageInfoLayoutCard.ImageCardInfo.ADAPTER.redact(view_more) : null;
        DiscoverCardLayout layout = collectionDiscoverCard.getLayout();
        return new CollectionDiscoverCard(listM256redactElements, imageCardInfoRedact, layout != null ? DiscoverCardLayout.ADAPTER.redact(layout) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CollectionDiscoverCard collectionDiscoverCard = (CollectionDiscoverCard) obj;
        reverseProtoWriter.writeBytes(collectionDiscoverCard.unknownFields());
        if (collectionDiscoverCard.getLayout() != null) {
            DiscoverCardLayout.ADAPTER.encodeWithTag(reverseProtoWriter, 3, collectionDiscoverCard.getLayout());
        }
        if (collectionDiscoverCard.getView_more() != null) {
            ImageInfoLayoutCard.ImageCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, collectionDiscoverCard.getView_more());
        }
        CollectionDiscoverCard.CollectionCardInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, collectionDiscoverCard.getCards());
    }
}
