package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantClosedMeta(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        RestaurantClosedMeta restaurantClosedMeta = (RestaurantClosedMeta) obj;
        if (!Intrinsics.e(restaurantClosedMeta.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restaurantClosedMeta.getTitle());
        }
        if (!Intrinsics.e(restaurantClosedMeta.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restaurantClosedMeta.getSubtitle());
        }
        protoWriter.writeBytes(restaurantClosedMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantClosedMeta restaurantClosedMeta = (RestaurantClosedMeta) obj;
        int iE = restaurantClosedMeta.unknownFields().e();
        if (!Intrinsics.e(restaurantClosedMeta.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restaurantClosedMeta.getTitle());
        }
        return !Intrinsics.e(restaurantClosedMeta.getSubtitle(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, restaurantClosedMeta.getSubtitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RestaurantClosedMeta.a((RestaurantClosedMeta) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantClosedMeta restaurantClosedMeta = (RestaurantClosedMeta) obj;
        reverseProtoWriter.writeBytes(restaurantClosedMeta.unknownFields());
        if (!Intrinsics.e(restaurantClosedMeta.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, restaurantClosedMeta.getSubtitle());
        }
        if (Intrinsics.e(restaurantClosedMeta.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, restaurantClosedMeta.getTitle());
    }
}
