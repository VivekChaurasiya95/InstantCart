package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class sa extends ProtoAdapter {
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
                return new RestaurantTakeawayInfo(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        RestaurantTakeawayInfo restaurantTakeawayInfo = (RestaurantTakeawayInfo) obj;
        if (!Intrinsics.e(restaurantTakeawayInfo.getPrep_time_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restaurantTakeawayInfo.getPrep_time_string());
        }
        if (!Intrinsics.e(restaurantTakeawayInfo.getDistance_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restaurantTakeawayInfo.getDistance_string());
        }
        if (!Intrinsics.e(restaurantTakeawayInfo.getPrep_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, restaurantTakeawayInfo.getPrep_time());
        }
        if (!Intrinsics.e(restaurantTakeawayInfo.getDistance(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, restaurantTakeawayInfo.getDistance());
        }
        protoWriter.writeBytes(restaurantTakeawayInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantTakeawayInfo restaurantTakeawayInfo = (RestaurantTakeawayInfo) obj;
        int iE = restaurantTakeawayInfo.unknownFields().e();
        if (!Intrinsics.e(restaurantTakeawayInfo.getPrep_time_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restaurantTakeawayInfo.getPrep_time_string());
        }
        if (!Intrinsics.e(restaurantTakeawayInfo.getDistance_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, restaurantTakeawayInfo.getDistance_string());
        }
        if (!Intrinsics.e(restaurantTakeawayInfo.getPrep_time(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, restaurantTakeawayInfo.getPrep_time());
        }
        return !Intrinsics.e(restaurantTakeawayInfo.getDistance(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, restaurantTakeawayInfo.getDistance()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RestaurantTakeawayInfo.a((RestaurantTakeawayInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantTakeawayInfo restaurantTakeawayInfo = (RestaurantTakeawayInfo) obj;
        reverseProtoWriter.writeBytes(restaurantTakeawayInfo.unknownFields());
        if (!Intrinsics.e(restaurantTakeawayInfo.getDistance(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, restaurantTakeawayInfo.getDistance());
        }
        if (!Intrinsics.e(restaurantTakeawayInfo.getPrep_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, restaurantTakeawayInfo.getPrep_time());
        }
        if (!Intrinsics.e(restaurantTakeawayInfo.getDistance_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, restaurantTakeawayInfo.getDistance_string());
        }
        if (Intrinsics.e(restaurantTakeawayInfo.getPrep_time_string(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, restaurantTakeawayInfo.getPrep_time_string());
    }
}
