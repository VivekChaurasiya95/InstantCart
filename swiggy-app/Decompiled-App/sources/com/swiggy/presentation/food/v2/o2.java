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
public final class o2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DineoutRestaurantInfo.Offers(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(DineoutRestaurantInfo.Offers.OfferInfo.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DineoutRestaurantInfo.Offers offers = (DineoutRestaurantInfo.Offers) obj;
        DineoutRestaurantInfo.Offers.OfferInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, offers.getOffer_list());
        protoWriter.writeBytes(offers.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DineoutRestaurantInfo.Offers offers = (DineoutRestaurantInfo.Offers) obj;
        return DineoutRestaurantInfo.Offers.OfferInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, offers.getOffer_list()) + offers.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new DineoutRestaurantInfo.Offers(Internal.m256redactElements(((DineoutRestaurantInfo.Offers) obj).getOffer_list(), DineoutRestaurantInfo.Offers.OfferInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DineoutRestaurantInfo.Offers offers = (DineoutRestaurantInfo.Offers) obj;
        reverseProtoWriter.writeBytes(offers.unknownFields());
        DineoutRestaurantInfo.Offers.OfferInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, offers.getOffer_list());
    }
}
