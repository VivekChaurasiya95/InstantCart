package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FrequencyCapping(zBooleanValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FrequencyCapping frequencyCapping = (FrequencyCapping) obj;
        if (frequencyCapping.getCapping_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(frequencyCapping.getCapping_enabled()));
        }
        if (!Intrinsics.e(frequencyCapping.getCapping_mode(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, frequencyCapping.getCapping_mode());
        }
        protoWriter.writeBytes(frequencyCapping.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FrequencyCapping frequencyCapping = (FrequencyCapping) obj;
        int iE = frequencyCapping.unknownFields().e();
        if (frequencyCapping.getCapping_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(frequencyCapping.getCapping_enabled()));
        }
        return !Intrinsics.e(frequencyCapping.getCapping_mode(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, frequencyCapping.getCapping_mode()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return FrequencyCapping.a((FrequencyCapping) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FrequencyCapping frequencyCapping = (FrequencyCapping) obj;
        reverseProtoWriter.writeBytes(frequencyCapping.unknownFields());
        if (!Intrinsics.e(frequencyCapping.getCapping_mode(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, frequencyCapping.getCapping_mode());
        }
        if (frequencyCapping.getCapping_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(frequencyCapping.getCapping_enabled()));
        }
    }
}
