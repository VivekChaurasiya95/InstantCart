package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ea extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantImageBadge(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        RestaurantImageBadge restaurantImageBadge = (RestaurantImageBadge) obj;
        if (!Intrinsics.e(restaurantImageBadge.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restaurantImageBadge.getImage_id());
        }
        if (!Intrinsics.e(restaurantImageBadge.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restaurantImageBadge.getDescription());
        }
        protoWriter.writeBytes(restaurantImageBadge.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantImageBadge restaurantImageBadge = (RestaurantImageBadge) obj;
        int iE = restaurantImageBadge.unknownFields().e();
        if (!Intrinsics.e(restaurantImageBadge.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restaurantImageBadge.getImage_id());
        }
        return !Intrinsics.e(restaurantImageBadge.getDescription(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, restaurantImageBadge.getDescription()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RestaurantImageBadge.a((RestaurantImageBadge) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantImageBadge restaurantImageBadge = (RestaurantImageBadge) obj;
        reverseProtoWriter.writeBytes(restaurantImageBadge.unknownFields());
        if (!Intrinsics.e(restaurantImageBadge.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, restaurantImageBadge.getDescription());
        }
        if (Intrinsics.e(restaurantImageBadge.getImage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, restaurantImageBadge.getImage_id());
    }
}
