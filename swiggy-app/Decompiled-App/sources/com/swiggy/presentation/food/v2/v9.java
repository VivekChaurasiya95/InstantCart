package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantAttributes(strDecode, strDecode2, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(RestaurantAttributeDescription.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantAttributes restaurantAttributes = (RestaurantAttributes) obj;
        if (!Intrinsics.e(restaurantAttributes.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restaurantAttributes.getType());
        }
        if (!Intrinsics.e(restaurantAttributes.getIcon_img(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restaurantAttributes.getIcon_img());
        }
        RestaurantAttributeDescription.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, restaurantAttributes.getAttribute_description());
        protoWriter.writeBytes(restaurantAttributes.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantAttributes restaurantAttributes = (RestaurantAttributes) obj;
        int iE = restaurantAttributes.unknownFields().e();
        if (!Intrinsics.e(restaurantAttributes.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restaurantAttributes.getType());
        }
        if (!Intrinsics.e(restaurantAttributes.getIcon_img(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, restaurantAttributes.getIcon_img());
        }
        return RestaurantAttributeDescription.ADAPTER.asRepeated().encodedSizeWithTag(3, restaurantAttributes.getAttribute_description()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RestaurantAttributes restaurantAttributes = (RestaurantAttributes) obj;
        return RestaurantAttributes.a(restaurantAttributes, Internal.m256redactElements(restaurantAttributes.getAttribute_description(), RestaurantAttributeDescription.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantAttributes restaurantAttributes = (RestaurantAttributes) obj;
        reverseProtoWriter.writeBytes(restaurantAttributes.unknownFields());
        RestaurantAttributeDescription.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, restaurantAttributes.getAttribute_description());
        if (!Intrinsics.e(restaurantAttributes.getIcon_img(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, restaurantAttributes.getIcon_img());
        }
        if (Intrinsics.e(restaurantAttributes.getType(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, restaurantAttributes.getType());
    }
}
