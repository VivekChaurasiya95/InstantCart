package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.locationplatform.addresscorrectionservice.v1.AddressCorrectionStep;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AddressMeta(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    AddressCorrectionStep.ADAPTER.tryDecode(protoReader, arrayList);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AddressMeta addressMeta = (AddressMeta) obj;
        AddressCorrectionStep.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, addressMeta.getNext_correction_steps());
        protoWriter.writeBytes(addressMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AddressMeta addressMeta = (AddressMeta) obj;
        return AddressCorrectionStep.ADAPTER.asRepeated().encodedSizeWithTag(1, addressMeta.getNext_correction_steps()) + addressMeta.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AddressMeta.a((AddressMeta) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AddressMeta addressMeta = (AddressMeta) obj;
        reverseProtoWriter.writeBytes(addressMeta.unknownFields());
        AddressCorrectionStep.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, addressMeta.getNext_correction_steps());
    }
}
