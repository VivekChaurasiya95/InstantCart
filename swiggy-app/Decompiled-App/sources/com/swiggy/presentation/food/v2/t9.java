package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantAddress(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantAddress restaurantAddress = (RestaurantAddress) obj;
        if (!Intrinsics.e(restaurantAddress.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restaurantAddress.getName());
        }
        if (!Intrinsics.e(restaurantAddress.getArea(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restaurantAddress.getArea());
        }
        if (!Intrinsics.e(restaurantAddress.getComplete_address(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, restaurantAddress.getComplete_address());
        }
        protoWriter.writeBytes(restaurantAddress.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantAddress restaurantAddress = (RestaurantAddress) obj;
        int iE = restaurantAddress.unknownFields().e();
        if (!Intrinsics.e(restaurantAddress.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restaurantAddress.getName());
        }
        if (!Intrinsics.e(restaurantAddress.getArea(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, restaurantAddress.getArea());
        }
        return !Intrinsics.e(restaurantAddress.getComplete_address(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, restaurantAddress.getComplete_address()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RestaurantAddress.a((RestaurantAddress) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantAddress restaurantAddress = (RestaurantAddress) obj;
        reverseProtoWriter.writeBytes(restaurantAddress.unknownFields());
        if (!Intrinsics.e(restaurantAddress.getComplete_address(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, restaurantAddress.getComplete_address());
        }
        if (!Intrinsics.e(restaurantAddress.getArea(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, restaurantAddress.getArea());
        }
        if (Intrinsics.e(restaurantAddress.getName(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, restaurantAddress.getName());
    }
}
