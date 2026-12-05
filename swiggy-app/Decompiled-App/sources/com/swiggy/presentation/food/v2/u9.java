package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantAttributeDescription(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        RestaurantAttributeDescription restaurantAttributeDescription = (RestaurantAttributeDescription) obj;
        if (!Intrinsics.e(restaurantAttributeDescription.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restaurantAttributeDescription.getIcon());
        }
        if (!Intrinsics.e(restaurantAttributeDescription.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restaurantAttributeDescription.getTitle());
        }
        if (!Intrinsics.e(restaurantAttributeDescription.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, restaurantAttributeDescription.getText());
        }
        protoWriter.writeBytes(restaurantAttributeDescription.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantAttributeDescription restaurantAttributeDescription = (RestaurantAttributeDescription) obj;
        int iE = restaurantAttributeDescription.unknownFields().e();
        if (!Intrinsics.e(restaurantAttributeDescription.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restaurantAttributeDescription.getIcon());
        }
        if (!Intrinsics.e(restaurantAttributeDescription.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, restaurantAttributeDescription.getTitle());
        }
        return !Intrinsics.e(restaurantAttributeDescription.getText(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, restaurantAttributeDescription.getText()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RestaurantAttributeDescription.a((RestaurantAttributeDescription) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantAttributeDescription restaurantAttributeDescription = (RestaurantAttributeDescription) obj;
        reverseProtoWriter.writeBytes(restaurantAttributeDescription.unknownFields());
        if (!Intrinsics.e(restaurantAttributeDescription.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, restaurantAttributeDescription.getText());
        }
        if (!Intrinsics.e(restaurantAttributeDescription.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, restaurantAttributeDescription.getTitle());
        }
        if (Intrinsics.e(restaurantAttributeDescription.getIcon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, restaurantAttributeDescription.getIcon());
    }
}
