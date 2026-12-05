package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        RestaurantMeta restaurantMetaDecode = null;
        SouchalayaMeta souchalayaMetaDecode = null;
        HotelMeta hotelMetaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EntityMeta(restaurantMetaDecode, souchalayaMetaDecode, hotelMetaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                restaurantMetaDecode = RestaurantMeta.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                souchalayaMetaDecode = SouchalayaMeta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                hotelMetaDecode = HotelMeta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EntityMeta entityMeta = (EntityMeta) obj;
        RestaurantMeta.ADAPTER.encodeWithTag(protoWriter, 1, entityMeta.getRestaurant_meta());
        SouchalayaMeta.ADAPTER.encodeWithTag(protoWriter, 2, entityMeta.getSouchalaya_meta());
        HotelMeta.ADAPTER.encodeWithTag(protoWriter, 3, entityMeta.getHotel_meta());
        protoWriter.writeBytes(entityMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EntityMeta entityMeta = (EntityMeta) obj;
        return HotelMeta.ADAPTER.encodedSizeWithTag(3, entityMeta.getHotel_meta()) + SouchalayaMeta.ADAPTER.encodedSizeWithTag(2, entityMeta.getSouchalaya_meta()) + RestaurantMeta.ADAPTER.encodedSizeWithTag(1, entityMeta.getRestaurant_meta()) + entityMeta.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        EntityMeta entityMeta = (EntityMeta) obj;
        RestaurantMeta restaurant_meta = entityMeta.getRestaurant_meta();
        RestaurantMeta restaurantMetaRedact = restaurant_meta != null ? RestaurantMeta.ADAPTER.redact(restaurant_meta) : null;
        SouchalayaMeta souchalaya_meta = entityMeta.getSouchalaya_meta();
        SouchalayaMeta souchalayaMetaRedact = souchalaya_meta != null ? SouchalayaMeta.ADAPTER.redact(souchalaya_meta) : null;
        HotelMeta hotel_meta = entityMeta.getHotel_meta();
        return new EntityMeta(restaurantMetaRedact, souchalayaMetaRedact, hotel_meta != null ? HotelMeta.ADAPTER.redact(hotel_meta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EntityMeta entityMeta = (EntityMeta) obj;
        reverseProtoWriter.writeBytes(entityMeta.unknownFields());
        HotelMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, entityMeta.getHotel_meta());
        SouchalayaMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, entityMeta.getSouchalaya_meta());
        RestaurantMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, entityMeta.getRestaurant_meta());
    }
}
