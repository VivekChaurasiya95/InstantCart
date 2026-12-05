package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        PollingConfig pollingConfigDecode = null;
        GenerateBillPendingStateConfig generateBillPendingStateConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GenerateBillFlowConfig(pollingConfigDecode, generateBillPendingStateConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                pollingConfigDecode = PollingConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                generateBillPendingStateConfigDecode = GenerateBillPendingStateConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GenerateBillFlowConfig generateBillFlowConfig = (GenerateBillFlowConfig) obj;
        if (generateBillFlowConfig.getBill_polling_config() != null) {
            PollingConfig.ADAPTER.encodeWithTag(protoWriter, 1, generateBillFlowConfig.getBill_polling_config());
        }
        if (generateBillFlowConfig.getPending_state_config() != null) {
            GenerateBillPendingStateConfig.ADAPTER.encodeWithTag(protoWriter, 2, generateBillFlowConfig.getPending_state_config());
        }
        protoWriter.writeBytes(generateBillFlowConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GenerateBillFlowConfig generateBillFlowConfig = (GenerateBillFlowConfig) obj;
        int iE = generateBillFlowConfig.unknownFields().e();
        if (generateBillFlowConfig.getBill_polling_config() != null) {
            iE += PollingConfig.ADAPTER.encodedSizeWithTag(1, generateBillFlowConfig.getBill_polling_config());
        }
        return generateBillFlowConfig.getPending_state_config() != null ? GenerateBillPendingStateConfig.ADAPTER.encodedSizeWithTag(2, generateBillFlowConfig.getPending_state_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GenerateBillFlowConfig generateBillFlowConfig = (GenerateBillFlowConfig) obj;
        PollingConfig bill_polling_config = generateBillFlowConfig.getBill_polling_config();
        PollingConfig pollingConfigRedact = bill_polling_config != null ? PollingConfig.ADAPTER.redact(bill_polling_config) : null;
        GenerateBillPendingStateConfig pending_state_config = generateBillFlowConfig.getPending_state_config();
        return new GenerateBillFlowConfig(pollingConfigRedact, pending_state_config != null ? GenerateBillPendingStateConfig.ADAPTER.redact(pending_state_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GenerateBillFlowConfig generateBillFlowConfig = (GenerateBillFlowConfig) obj;
        reverseProtoWriter.writeBytes(generateBillFlowConfig.unknownFields());
        if (generateBillFlowConfig.getPending_state_config() != null) {
            GenerateBillPendingStateConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 2, generateBillFlowConfig.getPending_state_config());
        }
        if (generateBillFlowConfig.getBill_polling_config() != null) {
            PollingConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 1, generateBillFlowConfig.getBill_polling_config());
        }
    }
}
