package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Restaurant restaurantDecode = null;
        Dish dishDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DiscoverCardEntity(restaurantDecode, dishDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                restaurantDecode = Restaurant.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                dishDecode = Dish.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DiscoverCardEntity discoverCardEntity = (DiscoverCardEntity) obj;
        Restaurant.ADAPTER.encodeWithTag(protoWriter, 1, discoverCardEntity.getRestaurant());
        Dish.ADAPTER.encodeWithTag(protoWriter, 2, discoverCardEntity.getDish());
        protoWriter.writeBytes(discoverCardEntity.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DiscoverCardEntity discoverCardEntity = (DiscoverCardEntity) obj;
        return Dish.ADAPTER.encodedSizeWithTag(2, discoverCardEntity.getDish()) + Restaurant.ADAPTER.encodedSizeWithTag(1, discoverCardEntity.getRestaurant()) + discoverCardEntity.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DiscoverCardEntity discoverCardEntity = (DiscoverCardEntity) obj;
        Restaurant restaurant = discoverCardEntity.getRestaurant();
        Restaurant restaurantRedact = restaurant != null ? Restaurant.ADAPTER.redact(restaurant) : null;
        Dish dish = discoverCardEntity.getDish();
        return new DiscoverCardEntity(restaurantRedact, dish != null ? Dish.ADAPTER.redact(dish) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DiscoverCardEntity discoverCardEntity = (DiscoverCardEntity) obj;
        reverseProtoWriter.writeBytes(discoverCardEntity.unknownFields());
        Dish.ADAPTER.encodeWithTag(reverseProtoWriter, 2, discoverCardEntity.getDish());
        Restaurant.ADAPTER.encodeWithTag(reverseProtoWriter, 1, discoverCardEntity.getRestaurant());
    }
}
