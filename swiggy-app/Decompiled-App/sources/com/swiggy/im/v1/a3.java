package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MultiCollectionOfferCard(strDecode, strDecode2, arrayList, itemStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                arrayList.add(Item.ADAPTER.decode(protoReader));
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MultiCollectionOfferCard multiCollectionOfferCard = (MultiCollectionOfferCard) obj;
        if (!Intrinsics.e(multiCollectionOfferCard.getSurge_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, multiCollectionOfferCard.getSurge_icon_id());
        }
        if (!Intrinsics.e(multiCollectionOfferCard.getBackground_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, multiCollectionOfferCard.getBackground_image_id());
        }
        Item.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, multiCollectionOfferCard.getItems());
        if (multiCollectionOfferCard.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 4, multiCollectionOfferCard.getItem_style());
        }
        protoWriter.writeBytes(multiCollectionOfferCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MultiCollectionOfferCard multiCollectionOfferCard = (MultiCollectionOfferCard) obj;
        int iE = multiCollectionOfferCard.unknownFields().e();
        if (!Intrinsics.e(multiCollectionOfferCard.getSurge_icon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, multiCollectionOfferCard.getSurge_icon_id());
        }
        if (!Intrinsics.e(multiCollectionOfferCard.getBackground_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, multiCollectionOfferCard.getBackground_image_id());
        }
        int iEncodedSizeWithTag = Item.ADAPTER.asRepeated().encodedSizeWithTag(3, multiCollectionOfferCard.getItems()) + iE;
        return multiCollectionOfferCard.getItem_style() != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(4, multiCollectionOfferCard.getItem_style()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MultiCollectionOfferCard multiCollectionOfferCard = (MultiCollectionOfferCard) obj;
        List listM256redactElements = Internal.m256redactElements(multiCollectionOfferCard.getItems(), Item.ADAPTER);
        ImageInfoLayoutCard.ItemStyle item_style = multiCollectionOfferCard.getItem_style();
        return MultiCollectionOfferCard.a(multiCollectionOfferCard, listM256redactElements, item_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(item_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MultiCollectionOfferCard multiCollectionOfferCard = (MultiCollectionOfferCard) obj;
        reverseProtoWriter.writeBytes(multiCollectionOfferCard.unknownFields());
        if (multiCollectionOfferCard.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, multiCollectionOfferCard.getItem_style());
        }
        Item.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, multiCollectionOfferCard.getItems());
        if (!Intrinsics.e(multiCollectionOfferCard.getBackground_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, multiCollectionOfferCard.getBackground_image_id());
        }
        if (Intrinsics.e(multiCollectionOfferCard.getSurge_icon_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, multiCollectionOfferCard.getSurge_icon_id());
    }
}
