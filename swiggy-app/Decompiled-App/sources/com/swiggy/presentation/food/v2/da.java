package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class da extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantFooterInfo(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        RestaurantFooterInfo restaurantFooterInfo = (RestaurantFooterInfo) obj;
        if (!Intrinsics.e(restaurantFooterInfo.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restaurantFooterInfo.getIcon_id());
        }
        if (!Intrinsics.e(restaurantFooterInfo.getFooter_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restaurantFooterInfo.getFooter_text());
        }
        protoWriter.writeBytes(restaurantFooterInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantFooterInfo restaurantFooterInfo = (RestaurantFooterInfo) obj;
        int iE = restaurantFooterInfo.unknownFields().e();
        if (!Intrinsics.e(restaurantFooterInfo.getIcon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restaurantFooterInfo.getIcon_id());
        }
        return !Intrinsics.e(restaurantFooterInfo.getFooter_text(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, restaurantFooterInfo.getFooter_text()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RestaurantFooterInfo.a((RestaurantFooterInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantFooterInfo restaurantFooterInfo = (RestaurantFooterInfo) obj;
        reverseProtoWriter.writeBytes(restaurantFooterInfo.unknownFields());
        if (!Intrinsics.e(restaurantFooterInfo.getFooter_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, restaurantFooterInfo.getFooter_text());
        }
        if (Intrinsics.e(restaurantFooterInfo.getIcon_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, restaurantFooterInfo.getIcon_id());
    }
}
