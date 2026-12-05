package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.ExploreMoreCard;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        DineoutRestaurant dineoutRestaurantDecode = null;
        ContentBanner contentBannerDecode = null;
        ExploreMoreCard exploreMoreCardDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DynamicContent(dineoutRestaurantDecode, contentBannerDecode, exploreMoreCardDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dineoutRestaurantDecode = DineoutRestaurant.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                contentBannerDecode = ContentBanner.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                exploreMoreCardDecode = ExploreMoreCard.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DynamicContent dynamicContent = (DynamicContent) obj;
        DineoutRestaurant.ADAPTER.encodeWithTag(protoWriter, 1, dynamicContent.getEntity());
        ContentBanner.ADAPTER.encodeWithTag(protoWriter, 2, dynamicContent.getBanner());
        ExploreMoreCard.ADAPTER.encodeWithTag(protoWriter, 3, dynamicContent.getExplore_more_card());
        protoWriter.writeBytes(dynamicContent.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DynamicContent dynamicContent = (DynamicContent) obj;
        return ExploreMoreCard.ADAPTER.encodedSizeWithTag(3, dynamicContent.getExplore_more_card()) + ContentBanner.ADAPTER.encodedSizeWithTag(2, dynamicContent.getBanner()) + DineoutRestaurant.ADAPTER.encodedSizeWithTag(1, dynamicContent.getEntity()) + dynamicContent.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DynamicContent dynamicContent = (DynamicContent) obj;
        DineoutRestaurant entity = dynamicContent.getEntity();
        DineoutRestaurant dineoutRestaurantRedact = entity != null ? DineoutRestaurant.ADAPTER.redact(entity) : null;
        ContentBanner banner = dynamicContent.getBanner();
        ContentBanner contentBannerRedact = banner != null ? ContentBanner.ADAPTER.redact(banner) : null;
        ExploreMoreCard explore_more_card = dynamicContent.getExplore_more_card();
        return new DynamicContent(dineoutRestaurantRedact, contentBannerRedact, explore_more_card != null ? ExploreMoreCard.ADAPTER.redact(explore_more_card) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DynamicContent dynamicContent = (DynamicContent) obj;
        reverseProtoWriter.writeBytes(dynamicContent.unknownFields());
        ExploreMoreCard.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dynamicContent.getExplore_more_card());
        ContentBanner.ADAPTER.encodeWithTag(reverseProtoWriter, 2, dynamicContent.getBanner());
        DineoutRestaurant.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dynamicContent.getEntity());
    }
}
