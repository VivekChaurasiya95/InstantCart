package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class db extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        RestaurantInfo restaurantInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SiblingOutletInfo(restaurantInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                restaurantInfoDecode = RestaurantInfo.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SiblingOutletInfo siblingOutletInfo = (SiblingOutletInfo) obj;
        if (siblingOutletInfo.getSibling_outlet() != null) {
            RestaurantInfo.ADAPTER.encodeWithTag(protoWriter, 1, siblingOutletInfo.getSibling_outlet());
        }
        protoWriter.writeBytes(siblingOutletInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SiblingOutletInfo siblingOutletInfo = (SiblingOutletInfo) obj;
        int iE = siblingOutletInfo.unknownFields().e();
        return siblingOutletInfo.getSibling_outlet() != null ? RestaurantInfo.ADAPTER.encodedSizeWithTag(1, siblingOutletInfo.getSibling_outlet()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RestaurantInfo sibling_outlet = ((SiblingOutletInfo) obj).getSibling_outlet();
        return new SiblingOutletInfo(sibling_outlet != null ? RestaurantInfo.ADAPTER.redact(sibling_outlet) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SiblingOutletInfo siblingOutletInfo = (SiblingOutletInfo) obj;
        reverseProtoWriter.writeBytes(siblingOutletInfo.unknownFields());
        if (siblingOutletInfo.getSibling_outlet() != null) {
            RestaurantInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, siblingOutletInfo.getSibling_outlet());
        }
    }
}
