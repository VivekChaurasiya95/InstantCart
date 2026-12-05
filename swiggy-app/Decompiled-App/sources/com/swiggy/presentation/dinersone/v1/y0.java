package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        EntityType entityTypeDecode = EntityType.ENTITY_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        RestaurantType restaurantTypeDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EntityShortInfo.EntityTypeInfo(entityTypeDecode, restaurantTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    entityTypeDecode = EntityType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    restaurantTypeDecode = RestaurantType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EntityShortInfo.EntityTypeInfo entityTypeInfo = (EntityShortInfo.EntityTypeInfo) obj;
        if (!Intrinsics.e(entityTypeInfo.getType(), EntityType.ENTITY_TYPE_INVALID.INSTANCE)) {
            EntityType.ADAPTER.encodeWithTag(protoWriter, 1, entityTypeInfo.getType());
        }
        RestaurantType.ADAPTER.encodeWithTag(protoWriter, 2, entityTypeInfo.getRestaurant_type());
        protoWriter.writeBytes(entityTypeInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EntityShortInfo.EntityTypeInfo entityTypeInfo = (EntityShortInfo.EntityTypeInfo) obj;
        int iE = entityTypeInfo.unknownFields().e();
        if (!Intrinsics.e(entityTypeInfo.getType(), EntityType.ENTITY_TYPE_INVALID.INSTANCE)) {
            iE += EntityType.ADAPTER.encodedSizeWithTag(1, entityTypeInfo.getType());
        }
        return RestaurantType.ADAPTER.encodedSizeWithTag(2, entityTypeInfo.getRestaurant_type()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return EntityShortInfo.EntityTypeInfo.a((EntityShortInfo.EntityTypeInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EntityShortInfo.EntityTypeInfo entityTypeInfo = (EntityShortInfo.EntityTypeInfo) obj;
        reverseProtoWriter.writeBytes(entityTypeInfo.unknownFields());
        RestaurantType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, entityTypeInfo.getRestaurant_type());
        if (Intrinsics.e(entityTypeInfo.getType(), EntityType.ENTITY_TYPE_INVALID.INSTANCE)) {
            return;
        }
        EntityType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, entityTypeInfo.getType());
    }
}
