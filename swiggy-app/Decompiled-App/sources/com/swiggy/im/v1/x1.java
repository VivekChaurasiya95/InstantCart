package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
import com.swiggy.gandalf.widgets.v2.MediaConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Analytics analyticsDecode = null;
        MediaConfig mediaConfigDecode = null;
        Cta ctaDecode = null;
        BackgroundDetails backgroundDetailsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemCollectionWithBannerCard(arrayList, analyticsDecode, mediaConfigDecode, ctaDecode, backgroundDetailsDecode, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList.add(ItemWidget.ADAPTER.decode(protoReader));
                    break;
                case 2:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    mediaConfigDecode = MediaConfig.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    backgroundDetailsDecode = BackgroundDetails.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    arrayList2.add(DynamicInfoV2.ADAPTER.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemCollectionWithBannerCard itemCollectionWithBannerCard = (ItemCollectionWithBannerCard) obj;
        ItemWidget.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, itemCollectionWithBannerCard.getItem_widgets());
        if (itemCollectionWithBannerCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 2, itemCollectionWithBannerCard.getAnalytics());
        }
        if (itemCollectionWithBannerCard.getMedia_config() != null) {
            MediaConfig.ADAPTER.encodeWithTag(protoWriter, 3, itemCollectionWithBannerCard.getMedia_config());
        }
        if (itemCollectionWithBannerCard.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, itemCollectionWithBannerCard.getCta());
        }
        if (itemCollectionWithBannerCard.getBackground_details() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(protoWriter, 5, itemCollectionWithBannerCard.getBackground_details());
        }
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, itemCollectionWithBannerCard.getDynamic_info());
        protoWriter.writeBytes(itemCollectionWithBannerCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemCollectionWithBannerCard itemCollectionWithBannerCard = (ItemCollectionWithBannerCard) obj;
        int iEncodedSizeWithTag = ItemWidget.ADAPTER.asRepeated().encodedSizeWithTag(1, itemCollectionWithBannerCard.getItem_widgets()) + itemCollectionWithBannerCard.unknownFields().e();
        if (itemCollectionWithBannerCard.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(2, itemCollectionWithBannerCard.getAnalytics());
        }
        if (itemCollectionWithBannerCard.getMedia_config() != null) {
            iEncodedSizeWithTag += MediaConfig.ADAPTER.encodedSizeWithTag(3, itemCollectionWithBannerCard.getMedia_config());
        }
        if (itemCollectionWithBannerCard.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(4, itemCollectionWithBannerCard.getCta());
        }
        if (itemCollectionWithBannerCard.getBackground_details() != null) {
            iEncodedSizeWithTag += BackgroundDetails.ADAPTER.encodedSizeWithTag(5, itemCollectionWithBannerCard.getBackground_details());
        }
        return DynamicInfoV2.ADAPTER.asRepeated().encodedSizeWithTag(6, itemCollectionWithBannerCard.getDynamic_info()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemCollectionWithBannerCard itemCollectionWithBannerCard = (ItemCollectionWithBannerCard) obj;
        List listM256redactElements = Internal.m256redactElements(itemCollectionWithBannerCard.getItem_widgets(), ItemWidget.ADAPTER);
        Analytics analytics = itemCollectionWithBannerCard.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        MediaConfig media_config = itemCollectionWithBannerCard.getMedia_config();
        MediaConfig mediaConfigRedact = media_config != null ? MediaConfig.ADAPTER.redact(media_config) : null;
        Cta cta = itemCollectionWithBannerCard.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        BackgroundDetails background_details = itemCollectionWithBannerCard.getBackground_details();
        return new ItemCollectionWithBannerCard(listM256redactElements, analyticsRedact, mediaConfigRedact, ctaRedact, background_details != null ? BackgroundDetails.ADAPTER.redact(background_details) : null, Internal.m256redactElements(itemCollectionWithBannerCard.getDynamic_info(), DynamicInfoV2.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCollectionWithBannerCard itemCollectionWithBannerCard = (ItemCollectionWithBannerCard) obj;
        reverseProtoWriter.writeBytes(itemCollectionWithBannerCard.unknownFields());
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, itemCollectionWithBannerCard.getDynamic_info());
        if (itemCollectionWithBannerCard.getBackground_details() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 5, itemCollectionWithBannerCard.getBackground_details());
        }
        if (itemCollectionWithBannerCard.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, itemCollectionWithBannerCard.getCta());
        }
        if (itemCollectionWithBannerCard.getMedia_config() != null) {
            MediaConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 3, itemCollectionWithBannerCard.getMedia_config());
        }
        if (itemCollectionWithBannerCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 2, itemCollectionWithBannerCard.getAnalytics());
        }
        ItemWidget.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, itemCollectionWithBannerCard.getItem_widgets());
    }
}
