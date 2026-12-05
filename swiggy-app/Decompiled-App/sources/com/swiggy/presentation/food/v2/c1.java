package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CollectionThumbnail(strDecode, strDecode3, strDecode2, itemStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CollectionThumbnail collectionThumbnail = (CollectionThumbnail) obj;
        if (!Intrinsics.e(collectionThumbnail.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, collectionThumbnail.getTitle());
        }
        if (!Intrinsics.e(collectionThumbnail.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, collectionThumbnail.getSubtitle());
        }
        if (!Intrinsics.e(collectionThumbnail.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, collectionThumbnail.getImage_id());
        }
        if (collectionThumbnail.getImage_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 4, collectionThumbnail.getImage_style());
        }
        protoWriter.writeBytes(collectionThumbnail.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CollectionThumbnail collectionThumbnail = (CollectionThumbnail) obj;
        int iE = collectionThumbnail.unknownFields().e();
        if (!Intrinsics.e(collectionThumbnail.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, collectionThumbnail.getTitle());
        }
        if (!Intrinsics.e(collectionThumbnail.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, collectionThumbnail.getSubtitle());
        }
        if (!Intrinsics.e(collectionThumbnail.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, collectionThumbnail.getImage_id());
        }
        return collectionThumbnail.getImage_style() != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(4, collectionThumbnail.getImage_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CollectionThumbnail collectionThumbnail = (CollectionThumbnail) obj;
        ImageInfoLayoutCard.ItemStyle image_style = collectionThumbnail.getImage_style();
        return CollectionThumbnail.a(collectionThumbnail, image_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(image_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CollectionThumbnail collectionThumbnail = (CollectionThumbnail) obj;
        reverseProtoWriter.writeBytes(collectionThumbnail.unknownFields());
        if (collectionThumbnail.getImage_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, collectionThumbnail.getImage_style());
        }
        if (!Intrinsics.e(collectionThumbnail.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, collectionThumbnail.getImage_id());
        }
        if (!Intrinsics.e(collectionThumbnail.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, collectionThumbnail.getSubtitle());
        }
        if (Intrinsics.e(collectionThumbnail.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, collectionThumbnail.getTitle());
    }
}
