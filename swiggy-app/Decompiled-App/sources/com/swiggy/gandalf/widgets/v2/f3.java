package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CartAllowedQuantity(iIntValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        CartAllowedQuantity cartAllowedQuantity = (CartAllowedQuantity) obj;
        if (cartAllowedQuantity.getTotal() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(cartAllowedQuantity.getTotal()));
        }
        if (!Intrinsics.e(cartAllowedQuantity.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, cartAllowedQuantity.getMessage());
        }
        protoWriter.writeBytes(cartAllowedQuantity.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CartAllowedQuantity cartAllowedQuantity = (CartAllowedQuantity) obj;
        int iE = cartAllowedQuantity.unknownFields().e();
        if (cartAllowedQuantity.getTotal() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(cartAllowedQuantity.getTotal()));
        }
        return !Intrinsics.e(cartAllowedQuantity.getMessage(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, cartAllowedQuantity.getMessage()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CartAllowedQuantity.a((CartAllowedQuantity) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CartAllowedQuantity cartAllowedQuantity = (CartAllowedQuantity) obj;
        reverseProtoWriter.writeBytes(cartAllowedQuantity.unknownFields());
        if (!Intrinsics.e(cartAllowedQuantity.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, cartAllowedQuantity.getMessage());
        }
        if (cartAllowedQuantity.getTotal() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(cartAllowedQuantity.getTotal()));
        }
    }
}
