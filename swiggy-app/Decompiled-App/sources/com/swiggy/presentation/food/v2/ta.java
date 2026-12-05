package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ta extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantTextBadge(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantTextBadge restaurantTextBadge = (RestaurantTextBadge) obj;
        if (!Intrinsics.e(restaurantTextBadge.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restaurantTextBadge.getIcon_id());
        }
        if (!Intrinsics.e(restaurantTextBadge.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restaurantTextBadge.getDescription());
        }
        if (!Intrinsics.e(restaurantTextBadge.getShort_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, restaurantTextBadge.getShort_description());
        }
        if (!Intrinsics.e(restaurantTextBadge.getFont_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, restaurantTextBadge.getFont_color());
        }
        protoWriter.writeBytes(restaurantTextBadge.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantTextBadge restaurantTextBadge = (RestaurantTextBadge) obj;
        int iE = restaurantTextBadge.unknownFields().e();
        if (!Intrinsics.e(restaurantTextBadge.getIcon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restaurantTextBadge.getIcon_id());
        }
        if (!Intrinsics.e(restaurantTextBadge.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, restaurantTextBadge.getDescription());
        }
        if (!Intrinsics.e(restaurantTextBadge.getShort_description(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, restaurantTextBadge.getShort_description());
        }
        return !Intrinsics.e(restaurantTextBadge.getFont_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, restaurantTextBadge.getFont_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RestaurantTextBadge.a((RestaurantTextBadge) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantTextBadge restaurantTextBadge = (RestaurantTextBadge) obj;
        reverseProtoWriter.writeBytes(restaurantTextBadge.unknownFields());
        if (!Intrinsics.e(restaurantTextBadge.getFont_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, restaurantTextBadge.getFont_color());
        }
        if (!Intrinsics.e(restaurantTextBadge.getShort_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, restaurantTextBadge.getShort_description());
        }
        if (!Intrinsics.e(restaurantTextBadge.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, restaurantTextBadge.getDescription());
        }
        if (Intrinsics.e(restaurantTextBadge.getIcon_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, restaurantTextBadge.getIcon_id());
    }
}
