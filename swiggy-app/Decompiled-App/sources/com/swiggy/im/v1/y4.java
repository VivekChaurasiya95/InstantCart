package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
import com.swiggy.gandalf.widgets.v2.MediaConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        MediaConfig mediaConfigDecode = null;
        Analytics analyticsDecode = null;
        BorderStyle borderStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedItemCollectionWithBannerCard(mediaConfigDecode, arrayList, analyticsDecode, borderStyleDecode, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                mediaConfigDecode = MediaConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(StackedItemCollectionWithBannerCard.Tab.ADAPTER.decode(protoReader));
            } else if (iNextTag == 3) {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                borderStyleDecode = BorderStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList2.add(DynamicInfoV2.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedItemCollectionWithBannerCard stackedItemCollectionWithBannerCard = (StackedItemCollectionWithBannerCard) obj;
        if (stackedItemCollectionWithBannerCard.getMedia_config() != null) {
            MediaConfig.ADAPTER.encodeWithTag(protoWriter, 1, stackedItemCollectionWithBannerCard.getMedia_config());
        }
        StackedItemCollectionWithBannerCard.Tab.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, stackedItemCollectionWithBannerCard.getTabs());
        if (stackedItemCollectionWithBannerCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 3, stackedItemCollectionWithBannerCard.getAnalytics());
        }
        if (stackedItemCollectionWithBannerCard.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(protoWriter, 4, stackedItemCollectionWithBannerCard.getBorder_style());
        }
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, stackedItemCollectionWithBannerCard.getDynamic_info());
        protoWriter.writeBytes(stackedItemCollectionWithBannerCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedItemCollectionWithBannerCard stackedItemCollectionWithBannerCard = (StackedItemCollectionWithBannerCard) obj;
        int iE = stackedItemCollectionWithBannerCard.unknownFields().e();
        if (stackedItemCollectionWithBannerCard.getMedia_config() != null) {
            iE += MediaConfig.ADAPTER.encodedSizeWithTag(1, stackedItemCollectionWithBannerCard.getMedia_config());
        }
        int iEncodedSizeWithTag = StackedItemCollectionWithBannerCard.Tab.ADAPTER.asRepeated().encodedSizeWithTag(2, stackedItemCollectionWithBannerCard.getTabs()) + iE;
        if (stackedItemCollectionWithBannerCard.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(3, stackedItemCollectionWithBannerCard.getAnalytics());
        }
        if (stackedItemCollectionWithBannerCard.getBorder_style() != null) {
            iEncodedSizeWithTag += BorderStyle.ADAPTER.encodedSizeWithTag(4, stackedItemCollectionWithBannerCard.getBorder_style());
        }
        return DynamicInfoV2.ADAPTER.asRepeated().encodedSizeWithTag(5, stackedItemCollectionWithBannerCard.getDynamic_info()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedItemCollectionWithBannerCard stackedItemCollectionWithBannerCard = (StackedItemCollectionWithBannerCard) obj;
        MediaConfig media_config = stackedItemCollectionWithBannerCard.getMedia_config();
        MediaConfig mediaConfigRedact = media_config != null ? MediaConfig.ADAPTER.redact(media_config) : null;
        List listM256redactElements = Internal.m256redactElements(stackedItemCollectionWithBannerCard.getTabs(), StackedItemCollectionWithBannerCard.Tab.ADAPTER);
        Analytics analytics = stackedItemCollectionWithBannerCard.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        BorderStyle border_style = stackedItemCollectionWithBannerCard.getBorder_style();
        return new StackedItemCollectionWithBannerCard(mediaConfigRedact, listM256redactElements, analyticsRedact, border_style != null ? BorderStyle.ADAPTER.redact(border_style) : null, Internal.m256redactElements(stackedItemCollectionWithBannerCard.getDynamic_info(), DynamicInfoV2.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedItemCollectionWithBannerCard stackedItemCollectionWithBannerCard = (StackedItemCollectionWithBannerCard) obj;
        reverseProtoWriter.writeBytes(stackedItemCollectionWithBannerCard.unknownFields());
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, stackedItemCollectionWithBannerCard.getDynamic_info());
        if (stackedItemCollectionWithBannerCard.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, stackedItemCollectionWithBannerCard.getBorder_style());
        }
        if (stackedItemCollectionWithBannerCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 3, stackedItemCollectionWithBannerCard.getAnalytics());
        }
        StackedItemCollectionWithBannerCard.Tab.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, stackedItemCollectionWithBannerCard.getTabs());
        if (stackedItemCollectionWithBannerCard.getMedia_config() != null) {
            MediaConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 1, stackedItemCollectionWithBannerCard.getMedia_config());
        }
    }
}
