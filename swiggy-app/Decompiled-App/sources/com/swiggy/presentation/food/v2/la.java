package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class la extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantOfferPresentationInfo(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(OfferPresentationInfo.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantOfferPresentationInfo restaurantOfferPresentationInfo = (RestaurantOfferPresentationInfo) obj;
        OfferPresentationInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, restaurantOfferPresentationInfo.getOffer_presentation_info());
        protoWriter.writeBytes(restaurantOfferPresentationInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantOfferPresentationInfo restaurantOfferPresentationInfo = (RestaurantOfferPresentationInfo) obj;
        return OfferPresentationInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, restaurantOfferPresentationInfo.getOffer_presentation_info()) + restaurantOfferPresentationInfo.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new RestaurantOfferPresentationInfo(Internal.m256redactElements(((RestaurantOfferPresentationInfo) obj).getOffer_presentation_info(), OfferPresentationInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantOfferPresentationInfo restaurantOfferPresentationInfo = (RestaurantOfferPresentationInfo) obj;
        reverseProtoWriter.writeBytes(restaurantOfferPresentationInfo.unknownFields());
        OfferPresentationInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, restaurantOfferPresentationInfo.getOffer_presentation_info());
    }
}
