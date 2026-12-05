package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        DynamicValue dynamicValueDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DynamicInfoV2(strDecode, dynamicValueDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                dynamicValueDecode = DynamicValue.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DynamicInfoV2 dynamicInfoV2 = (DynamicInfoV2) obj;
        if (!Intrinsics.e(dynamicInfoV2.getKey(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dynamicInfoV2.getKey());
        }
        if (dynamicInfoV2.getDynamic_value() != null) {
            DynamicValue.ADAPTER.encodeWithTag(protoWriter, 2, dynamicInfoV2.getDynamic_value());
        }
        protoWriter.writeBytes(dynamicInfoV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DynamicInfoV2 dynamicInfoV2 = (DynamicInfoV2) obj;
        int iE = dynamicInfoV2.unknownFields().e();
        if (!Intrinsics.e(dynamicInfoV2.getKey(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dynamicInfoV2.getKey());
        }
        return dynamicInfoV2.getDynamic_value() != null ? DynamicValue.ADAPTER.encodedSizeWithTag(2, dynamicInfoV2.getDynamic_value()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DynamicInfoV2 dynamicInfoV2 = (DynamicInfoV2) obj;
        DynamicValue dynamic_value = dynamicInfoV2.getDynamic_value();
        return DynamicInfoV2.a(dynamicInfoV2, dynamic_value != null ? DynamicValue.ADAPTER.redact(dynamic_value) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DynamicInfoV2 dynamicInfoV2 = (DynamicInfoV2) obj;
        reverseProtoWriter.writeBytes(dynamicInfoV2.unknownFields());
        if (dynamicInfoV2.getDynamic_value() != null) {
            DynamicValue.ADAPTER.encodeWithTag(reverseProtoWriter, 2, dynamicInfoV2.getDynamic_value());
        }
        if (Intrinsics.e(dynamicInfoV2.getKey(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, dynamicInfoV2.getKey());
    }
}
