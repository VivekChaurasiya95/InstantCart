package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Quantity(iIntValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        Quantity quantity = (Quantity) obj;
        if (quantity.getValue_() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(quantity.getValue_()));
        }
        if (!Intrinsics.e(quantity.getUnit(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, quantity.getUnit());
        }
        protoWriter.writeBytes(quantity.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Quantity quantity = (Quantity) obj;
        int iE = quantity.unknownFields().e();
        if (quantity.getValue_() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(quantity.getValue_()));
        }
        return !Intrinsics.e(quantity.getUnit(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, quantity.getUnit()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Quantity.a((Quantity) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Quantity quantity = (Quantity) obj;
        reverseProtoWriter.writeBytes(quantity.unknownFields());
        if (!Intrinsics.e(quantity.getUnit(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, quantity.getUnit());
        }
        if (quantity.getValue_() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(quantity.getValue_()));
        }
    }
}
