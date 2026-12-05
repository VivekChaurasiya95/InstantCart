package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BillInput.Validation(iIntValue, iIntValue2, strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BillInput.Validation validation = (BillInput.Validation) obj;
        if (validation.getMin_allowed() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(validation.getMin_allowed()));
        }
        if (validation.getMax_allowed() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(validation.getMax_allowed()));
        }
        if (!Intrinsics.e(validation.getMin_validation_info(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, validation.getMin_validation_info());
        }
        if (!Intrinsics.e(validation.getMax_validation_info(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, validation.getMax_validation_info());
        }
        protoWriter.writeBytes(validation.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BillInput.Validation validation = (BillInput.Validation) obj;
        int iE = validation.unknownFields().e();
        if (validation.getMin_allowed() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(validation.getMin_allowed()));
        }
        if (validation.getMax_allowed() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(validation.getMax_allowed()));
        }
        if (!Intrinsics.e(validation.getMin_validation_info(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, validation.getMin_validation_info());
        }
        return !Intrinsics.e(validation.getMax_validation_info(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, validation.getMax_validation_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return BillInput.Validation.a((BillInput.Validation) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BillInput.Validation validation = (BillInput.Validation) obj;
        reverseProtoWriter.writeBytes(validation.unknownFields());
        if (!Intrinsics.e(validation.getMax_validation_info(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, validation.getMax_validation_info());
        }
        if (!Intrinsics.e(validation.getMin_validation_info(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, validation.getMin_validation_info());
        }
        if (validation.getMax_allowed() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(validation.getMax_allowed()));
        }
        if (validation.getMin_allowed() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(validation.getMin_allowed()));
        }
    }
}
