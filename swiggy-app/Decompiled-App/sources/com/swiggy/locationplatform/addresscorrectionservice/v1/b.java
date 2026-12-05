package com.swiggy.locationplatform.addresscorrectionservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        InaccuracyType inaccuracyTypeDecode = InaccuracyType.INACCURACY_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AddressFieldAccuracy(iIntValue, iIntValue2, strDecode, inaccuracyTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                try {
                    inaccuracyTypeDecode = InaccuracyType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AddressFieldAccuracy addressFieldAccuracy = (AddressFieldAccuracy) obj;
        if (addressFieldAccuracy.getAccuracy() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(addressFieldAccuracy.getAccuracy()));
        }
        if (addressFieldAccuracy.getConfidence() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(addressFieldAccuracy.getConfidence()));
        }
        if (!Intrinsics.e(addressFieldAccuracy.getField_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, addressFieldAccuracy.getField_());
        }
        if (!Intrinsics.e(addressFieldAccuracy.getType(), InaccuracyType.INACCURACY_TYPE_INVALID.INSTANCE)) {
            InaccuracyType.ADAPTER.encodeWithTag(protoWriter, 4, addressFieldAccuracy.getType());
        }
        protoWriter.writeBytes(addressFieldAccuracy.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AddressFieldAccuracy addressFieldAccuracy = (AddressFieldAccuracy) obj;
        int iE = addressFieldAccuracy.unknownFields().e();
        if (addressFieldAccuracy.getAccuracy() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(addressFieldAccuracy.getAccuracy()));
        }
        if (addressFieldAccuracy.getConfidence() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(addressFieldAccuracy.getConfidence()));
        }
        if (!Intrinsics.e(addressFieldAccuracy.getField_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, addressFieldAccuracy.getField_());
        }
        return !Intrinsics.e(addressFieldAccuracy.getType(), InaccuracyType.INACCURACY_TYPE_INVALID.INSTANCE) ? InaccuracyType.ADAPTER.encodedSizeWithTag(4, addressFieldAccuracy.getType()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AddressFieldAccuracy.a((AddressFieldAccuracy) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AddressFieldAccuracy addressFieldAccuracy = (AddressFieldAccuracy) obj;
        reverseProtoWriter.writeBytes(addressFieldAccuracy.unknownFields());
        if (!Intrinsics.e(addressFieldAccuracy.getType(), InaccuracyType.INACCURACY_TYPE_INVALID.INSTANCE)) {
            InaccuracyType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, addressFieldAccuracy.getType());
        }
        if (!Intrinsics.e(addressFieldAccuracy.getField_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, addressFieldAccuracy.getField_());
        }
        if (addressFieldAccuracy.getConfidence() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(addressFieldAccuracy.getConfidence()));
        }
        if (addressFieldAccuracy.getAccuracy() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(addressFieldAccuracy.getAccuracy()));
        }
    }
}
