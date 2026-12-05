package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class e0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.CartAllowedQuantity(iIntValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.CartAllowedQuantity cartAllowedQuantity = (Variation.CartAllowedQuantity) obj;
        if (cartAllowedQuantity.getAllowed_quantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(cartAllowedQuantity.getAllowed_quantity()));
        }
        if (!Intrinsics.e(cartAllowedQuantity.getQuantity_limit_breached_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, cartAllowedQuantity.getQuantity_limit_breached_message());
        }
        protoWriter.writeBytes(cartAllowedQuantity.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.CartAllowedQuantity cartAllowedQuantity = (Variation.CartAllowedQuantity) obj;
        int iE = cartAllowedQuantity.unknownFields().e();
        if (cartAllowedQuantity.getAllowed_quantity() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(cartAllowedQuantity.getAllowed_quantity()));
        }
        return !Intrinsics.e(cartAllowedQuantity.getQuantity_limit_breached_message(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, cartAllowedQuantity.getQuantity_limit_breached_message()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Variation.CartAllowedQuantity.a((Variation.CartAllowedQuantity) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.CartAllowedQuantity cartAllowedQuantity = (Variation.CartAllowedQuantity) obj;
        reverseProtoWriter.writeBytes(cartAllowedQuantity.unknownFields());
        if (!Intrinsics.e(cartAllowedQuantity.getQuantity_limit_breached_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, cartAllowedQuantity.getQuantity_limit_breached_message());
        }
        if (cartAllowedQuantity.getAllowed_quantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(cartAllowedQuantity.getAllowed_quantity()));
        }
    }
}
