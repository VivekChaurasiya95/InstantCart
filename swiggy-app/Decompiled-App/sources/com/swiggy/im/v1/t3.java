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
public final class t3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        PreBookDetailsCard.Background backgroundDecode = null;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PreBookDetailsCard(backgroundDecode, arrayList, itemStyleDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                backgroundDecode = PreBookDetailsCard.Background.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(Item.ADAPTER.decode(protoReader));
            } else if (iNextTag == 3) {
                itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PreBookDetailsCard preBookDetailsCard = (PreBookDetailsCard) obj;
        if (preBookDetailsCard.getBackground() != null) {
            PreBookDetailsCard.Background.ADAPTER.encodeWithTag(protoWriter, 1, preBookDetailsCard.getBackground());
        }
        Item.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, preBookDetailsCard.getItems());
        if (preBookDetailsCard.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 3, preBookDetailsCard.getItem_style());
        }
        if (preBookDetailsCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 4, preBookDetailsCard.getAnalytics());
        }
        protoWriter.writeBytes(preBookDetailsCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PreBookDetailsCard preBookDetailsCard = (PreBookDetailsCard) obj;
        int iE = preBookDetailsCard.unknownFields().e();
        if (preBookDetailsCard.getBackground() != null) {
            iE += PreBookDetailsCard.Background.ADAPTER.encodedSizeWithTag(1, preBookDetailsCard.getBackground());
        }
        int iEncodedSizeWithTag = Item.ADAPTER.asRepeated().encodedSizeWithTag(2, preBookDetailsCard.getItems()) + iE;
        if (preBookDetailsCard.getItem_style() != null) {
            iEncodedSizeWithTag += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(3, preBookDetailsCard.getItem_style());
        }
        return preBookDetailsCard.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(4, preBookDetailsCard.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PreBookDetailsCard preBookDetailsCard = (PreBookDetailsCard) obj;
        PreBookDetailsCard.Background background = preBookDetailsCard.getBackground();
        PreBookDetailsCard.Background backgroundRedact = background != null ? PreBookDetailsCard.Background.ADAPTER.redact(background) : null;
        List listM256redactElements = Internal.m256redactElements(preBookDetailsCard.getItems(), Item.ADAPTER);
        ImageInfoLayoutCard.ItemStyle item_style = preBookDetailsCard.getItem_style();
        ImageInfoLayoutCard.ItemStyle itemStyleRedact = item_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(item_style) : null;
        Analytics analytics = preBookDetailsCard.getAnalytics();
        return new PreBookDetailsCard(backgroundRedact, listM256redactElements, itemStyleRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PreBookDetailsCard preBookDetailsCard = (PreBookDetailsCard) obj;
        reverseProtoWriter.writeBytes(preBookDetailsCard.unknownFields());
        if (preBookDetailsCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 4, preBookDetailsCard.getAnalytics());
        }
        if (preBookDetailsCard.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, preBookDetailsCard.getItem_style());
        }
        Item.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, preBookDetailsCard.getItems());
        if (preBookDetailsCard.getBackground() != null) {
            PreBookDetailsCard.Background.ADAPTER.encodeWithTag(reverseProtoWriter, 1, preBookDetailsCard.getBackground());
        }
    }
}
