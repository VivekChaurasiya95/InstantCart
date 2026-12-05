package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DynamicSla(arrayList, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(SlaInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DynamicSla dynamicSla = (DynamicSla) obj;
        SlaInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, dynamicSla.getSla_list());
        if (dynamicSla.getFlip_duration_in_milli_seconds() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(dynamicSla.getFlip_duration_in_milli_seconds()));
        }
        protoWriter.writeBytes(dynamicSla.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DynamicSla dynamicSla = (DynamicSla) obj;
        int iEncodedSizeWithTag = SlaInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, dynamicSla.getSla_list()) + dynamicSla.unknownFields().e();
        return dynamicSla.getFlip_duration_in_milli_seconds() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(dynamicSla.getFlip_duration_in_milli_seconds())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DynamicSla dynamicSla = (DynamicSla) obj;
        return DynamicSla.a(dynamicSla, Internal.m256redactElements(dynamicSla.getSla_list(), SlaInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DynamicSla dynamicSla = (DynamicSla) obj;
        reverseProtoWriter.writeBytes(dynamicSla.unknownFields());
        if (dynamicSla.getFlip_duration_in_milli_seconds() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(dynamicSla.getFlip_duration_in_milli_seconds()));
        }
        SlaInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, dynamicSla.getSla_list());
    }
}
