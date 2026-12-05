package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.PageOffset;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Layout layoutDecode = null;
        MediaInfoLayoutCard.ItemStyle itemStyleDecode = null;
        PageOffset pageOffsetDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ClusterCardContainer(strDecode, layoutDecode, itemStyleDecode, pageOffsetDecode, arrayList, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    layoutDecode = Layout.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    itemStyleDecode = MediaInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    pageOffsetDecode = PageOffset.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    arrayList.add(Card.ADAPTER.decode(protoReader));
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ClusterCardContainer clusterCardContainer = (ClusterCardContainer) obj;
        if (!Intrinsics.e(clusterCardContainer.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, clusterCardContainer.getId());
        }
        if (clusterCardContainer.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 2, clusterCardContainer.getLayout());
        }
        if (clusterCardContainer.getItem_style() != null) {
            MediaInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 3, clusterCardContainer.getItem_style());
        }
        if (clusterCardContainer.getNext_offset() != null) {
            PageOffset.ADAPTER.encodeWithTag(protoWriter, 4, clusterCardContainer.getNext_offset());
        }
        Card.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, clusterCardContainer.getCards());
        if (clusterCardContainer.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, clusterCardContainer.getAnalytics());
        }
        protoWriter.writeBytes(clusterCardContainer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ClusterCardContainer clusterCardContainer = (ClusterCardContainer) obj;
        int iE = clusterCardContainer.unknownFields().e();
        if (!Intrinsics.e(clusterCardContainer.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, clusterCardContainer.getId());
        }
        if (clusterCardContainer.getLayout() != null) {
            iE += Layout.ADAPTER.encodedSizeWithTag(2, clusterCardContainer.getLayout());
        }
        if (clusterCardContainer.getItem_style() != null) {
            iE += MediaInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(3, clusterCardContainer.getItem_style());
        }
        if (clusterCardContainer.getNext_offset() != null) {
            iE += PageOffset.ADAPTER.encodedSizeWithTag(4, clusterCardContainer.getNext_offset());
        }
        int iEncodedSizeWithTag = Card.ADAPTER.asRepeated().encodedSizeWithTag(5, clusterCardContainer.getCards()) + iE;
        return clusterCardContainer.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(6, clusterCardContainer.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ClusterCardContainer clusterCardContainer = (ClusterCardContainer) obj;
        Layout layout = clusterCardContainer.getLayout();
        Layout layoutRedact = layout != null ? Layout.ADAPTER.redact(layout) : null;
        MediaInfoLayoutCard.ItemStyle item_style = clusterCardContainer.getItem_style();
        MediaInfoLayoutCard.ItemStyle itemStyleRedact = item_style != null ? MediaInfoLayoutCard.ItemStyle.ADAPTER.redact(item_style) : null;
        PageOffset next_offset = clusterCardContainer.getNext_offset();
        PageOffset pageOffsetRedact = next_offset != null ? PageOffset.ADAPTER.redact(next_offset) : null;
        List listM256redactElements = Internal.m256redactElements(clusterCardContainer.getCards(), Card.ADAPTER);
        Analytics analytics = clusterCardContainer.getAnalytics();
        return ClusterCardContainer.a(clusterCardContainer, layoutRedact, itemStyleRedact, pageOffsetRedact, listM256redactElements, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ClusterCardContainer clusterCardContainer = (ClusterCardContainer) obj;
        reverseProtoWriter.writeBytes(clusterCardContainer.unknownFields());
        if (clusterCardContainer.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, clusterCardContainer.getAnalytics());
        }
        Card.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, clusterCardContainer.getCards());
        if (clusterCardContainer.getNext_offset() != null) {
            PageOffset.ADAPTER.encodeWithTag(reverseProtoWriter, 4, clusterCardContainer.getNext_offset());
        }
        if (clusterCardContainer.getItem_style() != null) {
            MediaInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, clusterCardContainer.getItem_style());
        }
        if (clusterCardContainer.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 2, clusterCardContainer.getLayout());
        }
        if (Intrinsics.e(clusterCardContainer.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, clusterCardContainer.getId());
    }
}
