package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        Cta ctaDecode = null;
        int iIntValue = 0;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GroupCart(strDecode, strDecode5, strDecode6, strDecode2, strDecode3, ctaDecode, iIntValue, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GroupCart groupCart = (GroupCart) obj;
        if (!Intrinsics.e(groupCart.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, groupCart.getTitle());
        }
        if (!Intrinsics.e(groupCart.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, groupCart.getSubtitle());
        }
        if (!Intrinsics.e(groupCart.getRestaurant_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, groupCart.getRestaurant_image());
        }
        if (!Intrinsics.e(groupCart.getRestaurant_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, groupCart.getRestaurant_id());
        }
        if (!Intrinsics.e(groupCart.getGroup_cart_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, groupCart.getGroup_cart_id());
        }
        if (groupCart.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 6, groupCart.getCta());
        }
        if (groupCart.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(groupCart.getStatus_code()));
        }
        if (!Intrinsics.e(groupCart.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, groupCart.getStatus_message());
        }
        protoWriter.writeBytes(groupCart.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GroupCart groupCart = (GroupCart) obj;
        int iE = groupCart.unknownFields().e();
        if (!Intrinsics.e(groupCart.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, groupCart.getTitle());
        }
        if (!Intrinsics.e(groupCart.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, groupCart.getSubtitle());
        }
        if (!Intrinsics.e(groupCart.getRestaurant_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, groupCart.getRestaurant_image());
        }
        if (!Intrinsics.e(groupCart.getRestaurant_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, groupCart.getRestaurant_id());
        }
        if (!Intrinsics.e(groupCart.getGroup_cart_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, groupCart.getGroup_cart_id());
        }
        if (groupCart.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(6, groupCart.getCta());
        }
        if (groupCart.getStatus_code() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(groupCart.getStatus_code()));
        }
        return !Intrinsics.e(groupCart.getStatus_message(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(8, groupCart.getStatus_message()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GroupCart groupCart = (GroupCart) obj;
        Cta cta = groupCart.getCta();
        return GroupCart.a(groupCart, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GroupCart groupCart = (GroupCart) obj;
        reverseProtoWriter.writeBytes(groupCart.unknownFields());
        if (!Intrinsics.e(groupCart.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, groupCart.getStatus_message());
        }
        if (groupCart.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(groupCart.getStatus_code()));
        }
        if (groupCart.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 6, groupCart.getCta());
        }
        if (!Intrinsics.e(groupCart.getGroup_cart_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, groupCart.getGroup_cart_id());
        }
        if (!Intrinsics.e(groupCart.getRestaurant_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, groupCart.getRestaurant_id());
        }
        if (!Intrinsics.e(groupCart.getRestaurant_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, groupCart.getRestaurant_image());
        }
        if (!Intrinsics.e(groupCart.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, groupCart.getSubtitle());
        }
        if (Intrinsics.e(groupCart.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, groupCart.getTitle());
    }
}
