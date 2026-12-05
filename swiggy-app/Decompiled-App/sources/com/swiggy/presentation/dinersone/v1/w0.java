package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        EntityShortInfo.RestaurantEntityAttributes restaurantEntityAttributesDecode = null;
        EntityShortInfo.EventEntityAttributes eventEntityAttributesDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EntityShortInfo.EntityAttributes(restaurantEntityAttributesDecode, eventEntityAttributesDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                restaurantEntityAttributesDecode = EntityShortInfo.RestaurantEntityAttributes.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                eventEntityAttributesDecode = EntityShortInfo.EventEntityAttributes.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EntityShortInfo.EntityAttributes entityAttributes = (EntityShortInfo.EntityAttributes) obj;
        EntityShortInfo.RestaurantEntityAttributes.ADAPTER.encodeWithTag(protoWriter, 1, entityAttributes.getRestaurant_entity_attributes());
        EntityShortInfo.EventEntityAttributes.ADAPTER.encodeWithTag(protoWriter, 2, entityAttributes.getEvent_entity_attributes());
        protoWriter.writeBytes(entityAttributes.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EntityShortInfo.EntityAttributes entityAttributes = (EntityShortInfo.EntityAttributes) obj;
        return EntityShortInfo.EventEntityAttributes.ADAPTER.encodedSizeWithTag(2, entityAttributes.getEvent_entity_attributes()) + EntityShortInfo.RestaurantEntityAttributes.ADAPTER.encodedSizeWithTag(1, entityAttributes.getRestaurant_entity_attributes()) + entityAttributes.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        EntityShortInfo.EntityAttributes entityAttributes = (EntityShortInfo.EntityAttributes) obj;
        EntityShortInfo.RestaurantEntityAttributes restaurant_entity_attributes = entityAttributes.getRestaurant_entity_attributes();
        EntityShortInfo.RestaurantEntityAttributes restaurantEntityAttributesRedact = restaurant_entity_attributes != null ? EntityShortInfo.RestaurantEntityAttributes.ADAPTER.redact(restaurant_entity_attributes) : null;
        EntityShortInfo.EventEntityAttributes event_entity_attributes = entityAttributes.getEvent_entity_attributes();
        return new EntityShortInfo.EntityAttributes(restaurantEntityAttributesRedact, event_entity_attributes != null ? EntityShortInfo.EventEntityAttributes.ADAPTER.redact(event_entity_attributes) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EntityShortInfo.EntityAttributes entityAttributes = (EntityShortInfo.EntityAttributes) obj;
        reverseProtoWriter.writeBytes(entityAttributes.unknownFields());
        EntityShortInfo.EventEntityAttributes.ADAPTER.encodeWithTag(reverseProtoWriter, 2, entityAttributes.getEvent_entity_attributes());
        EntityShortInfo.RestaurantEntityAttributes.ADAPTER.encodeWithTag(reverseProtoWriter, 1, entityAttributes.getRestaurant_entity_attributes());
    }
}
