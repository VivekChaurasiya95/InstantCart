package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantBadges(arrayList, arrayList2, arrayList3, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(RestaurantImageBadge.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                arrayList2.add(RestaurantTextBadge.ADAPTER.decode(protoReader));
            } else if (iNextTag == 3) {
                arrayList3.add(RestaurantTextBadge.ADAPTER.decode(protoReader));
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantBadges restaurantBadges = (RestaurantBadges) obj;
        RestaurantImageBadge.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, restaurantBadges.getImage_badges());
        ProtoAdapter<RestaurantTextBadge> protoAdapter = RestaurantTextBadge.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, restaurantBadges.getText_badges());
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, restaurantBadges.getText_extended_badges());
        if (restaurantBadges.getFlip_duration_in_milli_seconds() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(restaurantBadges.getFlip_duration_in_milli_seconds()));
        }
        protoWriter.writeBytes(restaurantBadges.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantBadges restaurantBadges = (RestaurantBadges) obj;
        int iEncodedSizeWithTag = RestaurantImageBadge.ADAPTER.asRepeated().encodedSizeWithTag(1, restaurantBadges.getImage_badges()) + restaurantBadges.unknownFields().e();
        ProtoAdapter<RestaurantTextBadge> protoAdapter = RestaurantTextBadge.ADAPTER;
        int iEncodedSizeWithTag2 = protoAdapter.asRepeated().encodedSizeWithTag(3, restaurantBadges.getText_extended_badges()) + protoAdapter.asRepeated().encodedSizeWithTag(2, restaurantBadges.getText_badges()) + iEncodedSizeWithTag;
        return restaurantBadges.getFlip_duration_in_milli_seconds() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(restaurantBadges.getFlip_duration_in_milli_seconds())) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RestaurantBadges restaurantBadges = (RestaurantBadges) obj;
        List listM256redactElements = Internal.m256redactElements(restaurantBadges.getImage_badges(), RestaurantImageBadge.ADAPTER);
        List<RestaurantTextBadge> text_badges = restaurantBadges.getText_badges();
        ProtoAdapter<RestaurantTextBadge> protoAdapter = RestaurantTextBadge.ADAPTER;
        return RestaurantBadges.a(restaurantBadges, listM256redactElements, Internal.m256redactElements(text_badges, protoAdapter), Internal.m256redactElements(restaurantBadges.getText_extended_badges(), protoAdapter), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantBadges restaurantBadges = (RestaurantBadges) obj;
        reverseProtoWriter.writeBytes(restaurantBadges.unknownFields());
        if (restaurantBadges.getFlip_duration_in_milli_seconds() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(restaurantBadges.getFlip_duration_in_milli_seconds()));
        }
        ProtoAdapter<RestaurantTextBadge> protoAdapter = RestaurantTextBadge.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 3, restaurantBadges.getText_extended_badges());
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 2, restaurantBadges.getText_badges());
        RestaurantImageBadge.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, restaurantBadges.getImage_badges());
    }
}
