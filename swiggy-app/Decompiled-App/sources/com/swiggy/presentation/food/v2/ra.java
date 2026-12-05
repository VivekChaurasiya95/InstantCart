package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ra extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantSlugs(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantSlugs restaurantSlugs = (RestaurantSlugs) obj;
        if (!Intrinsics.e(restaurantSlugs.getRestaurant(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restaurantSlugs.getRestaurant());
        }
        if (!Intrinsics.e(restaurantSlugs.getCity(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restaurantSlugs.getCity());
        }
        protoWriter.writeBytes(restaurantSlugs.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantSlugs restaurantSlugs = (RestaurantSlugs) obj;
        int iE = restaurantSlugs.unknownFields().e();
        if (!Intrinsics.e(restaurantSlugs.getRestaurant(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restaurantSlugs.getRestaurant());
        }
        return !Intrinsics.e(restaurantSlugs.getCity(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, restaurantSlugs.getCity()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RestaurantSlugs.a((RestaurantSlugs) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantSlugs restaurantSlugs = (RestaurantSlugs) obj;
        reverseProtoWriter.writeBytes(restaurantSlugs.unknownFields());
        if (!Intrinsics.e(restaurantSlugs.getCity(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, restaurantSlugs.getCity());
        }
        if (Intrinsics.e(restaurantSlugs.getRestaurant(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, restaurantSlugs.getRestaurant());
    }
}
