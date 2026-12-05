package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ja extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantLabel(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        RestaurantLabel restaurantLabel = (RestaurantLabel) obj;
        if (!Intrinsics.e(restaurantLabel.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restaurantLabel.getTitle());
        }
        if (!Intrinsics.e(restaurantLabel.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restaurantLabel.getMessage());
        }
        protoWriter.writeBytes(restaurantLabel.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantLabel restaurantLabel = (RestaurantLabel) obj;
        int iE = restaurantLabel.unknownFields().e();
        if (!Intrinsics.e(restaurantLabel.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restaurantLabel.getTitle());
        }
        return !Intrinsics.e(restaurantLabel.getMessage(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, restaurantLabel.getMessage()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RestaurantLabel.a((RestaurantLabel) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantLabel restaurantLabel = (RestaurantLabel) obj;
        reverseProtoWriter.writeBytes(restaurantLabel.unknownFields());
        if (!Intrinsics.e(restaurantLabel.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, restaurantLabel.getMessage());
        }
        if (Intrinsics.e(restaurantLabel.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, restaurantLabel.getTitle());
    }
}
