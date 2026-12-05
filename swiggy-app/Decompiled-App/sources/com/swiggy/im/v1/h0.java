package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Analytics analyticsDecode = null;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DynamicCard(arrayList, analyticsDecode, itemStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(DynamicCardItem.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DynamicCard dynamicCard = (DynamicCard) obj;
        DynamicCardItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, dynamicCard.getCards());
        if (dynamicCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 2, dynamicCard.getAnalytics());
        }
        if (dynamicCard.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 3, dynamicCard.getItem_style());
        }
        protoWriter.writeBytes(dynamicCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DynamicCard dynamicCard = (DynamicCard) obj;
        int iEncodedSizeWithTag = DynamicCardItem.ADAPTER.asRepeated().encodedSizeWithTag(1, dynamicCard.getCards()) + dynamicCard.unknownFields().e();
        if (dynamicCard.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(2, dynamicCard.getAnalytics());
        }
        return dynamicCard.getItem_style() != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(3, dynamicCard.getItem_style()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DynamicCard dynamicCard = (DynamicCard) obj;
        List listM256redactElements = Internal.m256redactElements(dynamicCard.getCards(), DynamicCardItem.ADAPTER);
        Analytics analytics = dynamicCard.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        ImageInfoLayoutCard.ItemStyle item_style = dynamicCard.getItem_style();
        return new DynamicCard(listM256redactElements, analyticsRedact, item_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(item_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DynamicCard dynamicCard = (DynamicCard) obj;
        reverseProtoWriter.writeBytes(dynamicCard.unknownFields());
        if (dynamicCard.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dynamicCard.getItem_style());
        }
        if (dynamicCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 2, dynamicCard.getAnalytics());
        }
        DynamicCardItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, dynamicCard.getCards());
    }
}
