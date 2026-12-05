package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        DishInfo dishInfoDecode = null;
        RestaurantInfo restaurantInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Bytes.MetaInfo(dishInfoDecode, restaurantInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dishInfoDecode = DishInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                restaurantInfoDecode = RestaurantInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Bytes.MetaInfo metaInfo = (Bytes.MetaInfo) obj;
        if (metaInfo.getMenu_item() != null) {
            DishInfo.ADAPTER.encodeWithTag(protoWriter, 1, metaInfo.getMenu_item());
        }
        if (metaInfo.getRestaurant() != null) {
            RestaurantInfo.ADAPTER.encodeWithTag(protoWriter, 2, metaInfo.getRestaurant());
        }
        protoWriter.writeBytes(metaInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Bytes.MetaInfo metaInfo = (Bytes.MetaInfo) obj;
        int iE = metaInfo.unknownFields().e();
        if (metaInfo.getMenu_item() != null) {
            iE += DishInfo.ADAPTER.encodedSizeWithTag(1, metaInfo.getMenu_item());
        }
        return metaInfo.getRestaurant() != null ? RestaurantInfo.ADAPTER.encodedSizeWithTag(2, metaInfo.getRestaurant()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Bytes.MetaInfo metaInfo = (Bytes.MetaInfo) obj;
        DishInfo menu_item = metaInfo.getMenu_item();
        DishInfo dishInfoRedact = menu_item != null ? DishInfo.ADAPTER.redact(menu_item) : null;
        RestaurantInfo restaurant = metaInfo.getRestaurant();
        return new Bytes.MetaInfo(dishInfoRedact, restaurant != null ? RestaurantInfo.ADAPTER.redact(restaurant) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Bytes.MetaInfo metaInfo = (Bytes.MetaInfo) obj;
        reverseProtoWriter.writeBytes(metaInfo.unknownFields());
        if (metaInfo.getRestaurant() != null) {
            RestaurantInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, metaInfo.getRestaurant());
        }
        if (metaInfo.getMenu_item() != null) {
            DishInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, metaInfo.getMenu_item());
        }
    }
}
