package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Fee(strDecode, iIntValue, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Fee fee = (Fee) obj;
        if (!Intrinsics.e(fee.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, fee.getName());
        }
        if (fee.getFee() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(fee.getFee()));
        }
        if (!Intrinsics.e(fee.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, fee.getMessage());
        }
        protoWriter.writeBytes(fee.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Fee fee = (Fee) obj;
        int iE = fee.unknownFields().e();
        if (!Intrinsics.e(fee.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, fee.getName());
        }
        if (fee.getFee() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(fee.getFee()));
        }
        return !Intrinsics.e(fee.getMessage(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, fee.getMessage()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Fee.a((Fee) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Fee fee = (Fee) obj;
        reverseProtoWriter.writeBytes(fee.unknownFields());
        if (!Intrinsics.e(fee.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, fee.getMessage());
        }
        if (fee.getFee() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(fee.getFee()));
        }
        if (Intrinsics.e(fee.getName(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, fee.getName());
    }
}
