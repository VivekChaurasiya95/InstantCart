package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GenerateBillPendingStateConfig(iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GenerateBillPendingStateConfig generateBillPendingStateConfig = (GenerateBillPendingStateConfig) obj;
        if (generateBillPendingStateConfig.getTaking_longer_state_after_seconds() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(generateBillPendingStateConfig.getTaking_longer_state_after_seconds()));
        }
        protoWriter.writeBytes(generateBillPendingStateConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GenerateBillPendingStateConfig generateBillPendingStateConfig = (GenerateBillPendingStateConfig) obj;
        int iE = generateBillPendingStateConfig.unknownFields().e();
        return generateBillPendingStateConfig.getTaking_longer_state_after_seconds() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(generateBillPendingStateConfig.getTaking_longer_state_after_seconds())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return GenerateBillPendingStateConfig.a((GenerateBillPendingStateConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GenerateBillPendingStateConfig generateBillPendingStateConfig = (GenerateBillPendingStateConfig) obj;
        reverseProtoWriter.writeBytes(generateBillPendingStateConfig.unknownFields());
        if (generateBillPendingStateConfig.getTaking_longer_state_after_seconds() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(generateBillPendingStateConfig.getTaking_longer_state_after_seconds()));
        }
    }
}
