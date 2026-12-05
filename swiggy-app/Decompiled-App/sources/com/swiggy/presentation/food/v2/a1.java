package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        CollectionThumbnail collectionThumbnailDecode = null;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CollectionDiscoverCard.CollectionCardInfo(arrayList, collectionThumbnailDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(DiscoverCardEntity.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                collectionThumbnailDecode = CollectionThumbnail.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CollectionDiscoverCard.CollectionCardInfo collectionCardInfo = (CollectionDiscoverCard.CollectionCardInfo) obj;
        DiscoverCardEntity.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, collectionCardInfo.getEntities());
        if (collectionCardInfo.getThumbnail() != null) {
            CollectionThumbnail.ADAPTER.encodeWithTag(protoWriter, 2, collectionCardInfo.getThumbnail());
        }
        if (!Intrinsics.e(collectionCardInfo.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, collectionCardInfo.getCollection_id());
        }
        protoWriter.writeBytes(collectionCardInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CollectionDiscoverCard.CollectionCardInfo collectionCardInfo = (CollectionDiscoverCard.CollectionCardInfo) obj;
        int iEncodedSizeWithTag = DiscoverCardEntity.ADAPTER.asRepeated().encodedSizeWithTag(1, collectionCardInfo.getEntities()) + collectionCardInfo.unknownFields().e();
        if (collectionCardInfo.getThumbnail() != null) {
            iEncodedSizeWithTag += CollectionThumbnail.ADAPTER.encodedSizeWithTag(2, collectionCardInfo.getThumbnail());
        }
        return !Intrinsics.e(collectionCardInfo.getCollection_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, collectionCardInfo.getCollection_id()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CollectionDiscoverCard.CollectionCardInfo collectionCardInfo = (CollectionDiscoverCard.CollectionCardInfo) obj;
        List listM256redactElements = Internal.m256redactElements(collectionCardInfo.getEntities(), DiscoverCardEntity.ADAPTER);
        CollectionThumbnail thumbnail = collectionCardInfo.getThumbnail();
        return CollectionDiscoverCard.CollectionCardInfo.a(collectionCardInfo, listM256redactElements, thumbnail != null ? CollectionThumbnail.ADAPTER.redact(thumbnail) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CollectionDiscoverCard.CollectionCardInfo collectionCardInfo = (CollectionDiscoverCard.CollectionCardInfo) obj;
        reverseProtoWriter.writeBytes(collectionCardInfo.unknownFields());
        if (!Intrinsics.e(collectionCardInfo.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, collectionCardInfo.getCollection_id());
        }
        if (collectionCardInfo.getThumbnail() != null) {
            CollectionThumbnail.ADAPTER.encodeWithTag(reverseProtoWriter, 2, collectionCardInfo.getThumbnail());
        }
        DiscoverCardEntity.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, collectionCardInfo.getEntities());
    }
}
