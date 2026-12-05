package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        RestaurantClosedMeta restaurantClosedMetaDecode = null;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantAvailability(strDecode, strDecode6, strDecode7, strDecode2, strDecode3, strDecode4, strDecode5, zBooleanValue, zBooleanValue2, restaurantClosedMetaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 9:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 10:
                    restaurantClosedMetaDecode = RestaurantClosedMeta.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantAvailability restaurantAvailability = (RestaurantAvailability) obj;
        if (!Intrinsics.e(restaurantAvailability.getNext_close_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restaurantAvailability.getNext_close_message());
        }
        if (!Intrinsics.e(restaurantAvailability.getNext_open_time_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restaurantAvailability.getNext_open_time_message());
        }
        if (!Intrinsics.e(restaurantAvailability.getNext_open_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, restaurantAvailability.getNext_open_message());
        }
        if (!Intrinsics.e(restaurantAvailability.getNext_close_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, restaurantAvailability.getNext_close_time());
        }
        if (!Intrinsics.e(restaurantAvailability.getNext_open_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, restaurantAvailability.getNext_open_time());
        }
        if (!Intrinsics.e(restaurantAvailability.getClosed_reason(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, restaurantAvailability.getClosed_reason());
        }
        if (!Intrinsics.e(restaurantAvailability.getClose_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, restaurantAvailability.getClose_message());
        }
        if (restaurantAvailability.getVisibility()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(restaurantAvailability.getVisibility()));
        }
        if (restaurantAvailability.getOpened()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, Boolean.valueOf(restaurantAvailability.getOpened()));
        }
        if (restaurantAvailability.getRestaurant_closed_meta() != null) {
            RestaurantClosedMeta.ADAPTER.encodeWithTag(protoWriter, 10, restaurantAvailability.getRestaurant_closed_meta());
        }
        protoWriter.writeBytes(restaurantAvailability.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantAvailability restaurantAvailability = (RestaurantAvailability) obj;
        int iE = restaurantAvailability.unknownFields().e();
        if (!Intrinsics.e(restaurantAvailability.getNext_close_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restaurantAvailability.getNext_close_message());
        }
        if (!Intrinsics.e(restaurantAvailability.getNext_open_time_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, restaurantAvailability.getNext_open_time_message());
        }
        if (!Intrinsics.e(restaurantAvailability.getNext_open_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, restaurantAvailability.getNext_open_message());
        }
        if (!Intrinsics.e(restaurantAvailability.getNext_close_time(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, restaurantAvailability.getNext_close_time());
        }
        if (!Intrinsics.e(restaurantAvailability.getNext_open_time(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, restaurantAvailability.getNext_open_time());
        }
        if (!Intrinsics.e(restaurantAvailability.getClosed_reason(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, restaurantAvailability.getClosed_reason());
        }
        if (!Intrinsics.e(restaurantAvailability.getClose_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, restaurantAvailability.getClose_message());
        }
        if (restaurantAvailability.getVisibility()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(restaurantAvailability.getVisibility()));
        }
        if (restaurantAvailability.getOpened()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(9, Boolean.valueOf(restaurantAvailability.getOpened()));
        }
        return restaurantAvailability.getRestaurant_closed_meta() != null ? RestaurantClosedMeta.ADAPTER.encodedSizeWithTag(10, restaurantAvailability.getRestaurant_closed_meta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RestaurantAvailability restaurantAvailability = (RestaurantAvailability) obj;
        RestaurantClosedMeta restaurant_closed_meta = restaurantAvailability.getRestaurant_closed_meta();
        return RestaurantAvailability.a(restaurantAvailability, restaurant_closed_meta != null ? RestaurantClosedMeta.ADAPTER.redact(restaurant_closed_meta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantAvailability restaurantAvailability = (RestaurantAvailability) obj;
        reverseProtoWriter.writeBytes(restaurantAvailability.unknownFields());
        if (restaurantAvailability.getRestaurant_closed_meta() != null) {
            RestaurantClosedMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 10, restaurantAvailability.getRestaurant_closed_meta());
        }
        if (restaurantAvailability.getOpened()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 9, Boolean.valueOf(restaurantAvailability.getOpened()));
        }
        if (restaurantAvailability.getVisibility()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(restaurantAvailability.getVisibility()));
        }
        if (!Intrinsics.e(restaurantAvailability.getClose_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, restaurantAvailability.getClose_message());
        }
        if (!Intrinsics.e(restaurantAvailability.getClosed_reason(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, restaurantAvailability.getClosed_reason());
        }
        if (!Intrinsics.e(restaurantAvailability.getNext_open_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, restaurantAvailability.getNext_open_time());
        }
        if (!Intrinsics.e(restaurantAvailability.getNext_close_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, restaurantAvailability.getNext_close_time());
        }
        if (!Intrinsics.e(restaurantAvailability.getNext_open_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, restaurantAvailability.getNext_open_message());
        }
        if (!Intrinsics.e(restaurantAvailability.getNext_open_time_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, restaurantAvailability.getNext_open_time_message());
        }
        if (Intrinsics.e(restaurantAvailability.getNext_close_message(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, restaurantAvailability.getNext_close_message());
    }
}
