package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        SlaModeType slaModeTypeDecode = SlaModeType.SLA_MODE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SlaMode(strDecode, slaModeTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    slaModeTypeDecode = SlaModeType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SlaMode slaMode = (SlaMode) obj;
        if (!Intrinsics.e(slaMode.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, slaMode.getIcon());
        }
        if (!Intrinsics.e(slaMode.getType(), SlaModeType.SLA_MODE_TYPE_INVALID.INSTANCE)) {
            SlaModeType.ADAPTER.encodeWithTag(protoWriter, 2, slaMode.getType());
        }
        protoWriter.writeBytes(slaMode.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SlaMode slaMode = (SlaMode) obj;
        int iE = slaMode.unknownFields().e();
        if (!Intrinsics.e(slaMode.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, slaMode.getIcon());
        }
        return !Intrinsics.e(slaMode.getType(), SlaModeType.SLA_MODE_TYPE_INVALID.INSTANCE) ? SlaModeType.ADAPTER.encodedSizeWithTag(2, slaMode.getType()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return SlaMode.a((SlaMode) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SlaMode slaMode = (SlaMode) obj;
        reverseProtoWriter.writeBytes(slaMode.unknownFields());
        if (!Intrinsics.e(slaMode.getType(), SlaModeType.SLA_MODE_TYPE_INVALID.INSTANCE)) {
            SlaModeType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, slaMode.getType());
        }
        if (Intrinsics.e(slaMode.getIcon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, slaMode.getIcon());
    }
}
