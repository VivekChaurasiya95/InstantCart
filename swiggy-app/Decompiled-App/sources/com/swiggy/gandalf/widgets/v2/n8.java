package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        FrequencyCapping frequencyCappingDecode = null;
        int iIntValue = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FrequencyCappingInfo(iIntValue, strDecode, strDecode2, frequencyCappingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FrequencyCappingInfo frequencyCappingInfo = (FrequencyCappingInfo) obj;
        if (frequencyCappingInfo.getCount() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(frequencyCappingInfo.getCount()));
        }
        if (!Intrinsics.e(frequencyCappingInfo.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, frequencyCappingInfo.getEntity_id());
        }
        if (!Intrinsics.e(frequencyCappingInfo.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, frequencyCappingInfo.getEntity_type());
        }
        if (frequencyCappingInfo.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 4, frequencyCappingInfo.getFrequency_capping());
        }
        protoWriter.writeBytes(frequencyCappingInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FrequencyCappingInfo frequencyCappingInfo = (FrequencyCappingInfo) obj;
        int iE = frequencyCappingInfo.unknownFields().e();
        if (frequencyCappingInfo.getCount() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(frequencyCappingInfo.getCount()));
        }
        if (!Intrinsics.e(frequencyCappingInfo.getEntity_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, frequencyCappingInfo.getEntity_id());
        }
        if (!Intrinsics.e(frequencyCappingInfo.getEntity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, frequencyCappingInfo.getEntity_type());
        }
        return frequencyCappingInfo.getFrequency_capping() != null ? FrequencyCapping.ADAPTER.encodedSizeWithTag(4, frequencyCappingInfo.getFrequency_capping()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FrequencyCappingInfo frequencyCappingInfo = (FrequencyCappingInfo) obj;
        FrequencyCapping frequency_capping = frequencyCappingInfo.getFrequency_capping();
        return FrequencyCappingInfo.a(frequencyCappingInfo, frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FrequencyCappingInfo frequencyCappingInfo = (FrequencyCappingInfo) obj;
        reverseProtoWriter.writeBytes(frequencyCappingInfo.unknownFields());
        if (frequencyCappingInfo.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 4, frequencyCappingInfo.getFrequency_capping());
        }
        if (!Intrinsics.e(frequencyCappingInfo.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, frequencyCappingInfo.getEntity_type());
        }
        if (!Intrinsics.e(frequencyCappingInfo.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, frequencyCappingInfo.getEntity_id());
        }
        if (frequencyCappingInfo.getCount() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(frequencyCappingInfo.getCount()));
        }
    }
}
