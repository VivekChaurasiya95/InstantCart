package com.swiggy.assure.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        StealDealStatus stealDealStatusDecode = StealDealStatus.STEAL_DEAL_STATUS_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        StealDealComm stealDealCommDecode = null;
        StealDealComm stealDealCommDecode2 = null;
        while (true) {
            String str = strDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new StealDealInfo(str, stealDealStatusDecode, stealDealCommDecode, stealDealCommDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag != 1) {
                    if (iNextTag == 2) {
                        try {
                            stealDealStatusDecode = StealDealStatus.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                    } else if (iNextTag == 3) {
                        stealDealCommDecode = StealDealComm.ADAPTER.decode(protoReader);
                    } else if (iNextTag != 4) {
                        protoReader.readUnknownField(iNextTag);
                    } else {
                        stealDealCommDecode2 = StealDealComm.ADAPTER.decode(protoReader);
                    }
                }
            }
            strDecode = ProtoAdapter.STRING.decode(protoReader);
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StealDealInfo stealDealInfo = (StealDealInfo) obj;
        if (!Intrinsics.e(stealDealInfo.getOffer_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, stealDealInfo.getOffer_id());
        }
        if (!Intrinsics.e(stealDealInfo.getStatus(), StealDealStatus.STEAL_DEAL_STATUS_INVALID.INSTANCE)) {
            StealDealStatus.ADAPTER.encodeWithTag(protoWriter, 2, stealDealInfo.getStatus());
        }
        if (stealDealInfo.getDisabled_toast_msg() != null) {
            StealDealComm.ADAPTER.encodeWithTag(protoWriter, 3, stealDealInfo.getDisabled_toast_msg());
        }
        if (stealDealInfo.getStatus_comm() != null) {
            StealDealComm.ADAPTER.encodeWithTag(protoWriter, 4, stealDealInfo.getStatus_comm());
        }
        protoWriter.writeBytes(stealDealInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StealDealInfo stealDealInfo = (StealDealInfo) obj;
        int iE = stealDealInfo.unknownFields().e();
        if (!Intrinsics.e(stealDealInfo.getOffer_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, stealDealInfo.getOffer_id());
        }
        if (!Intrinsics.e(stealDealInfo.getStatus(), StealDealStatus.STEAL_DEAL_STATUS_INVALID.INSTANCE)) {
            iE += StealDealStatus.ADAPTER.encodedSizeWithTag(2, stealDealInfo.getStatus());
        }
        if (stealDealInfo.getDisabled_toast_msg() != null) {
            iE += StealDealComm.ADAPTER.encodedSizeWithTag(3, stealDealInfo.getDisabled_toast_msg());
        }
        return stealDealInfo.getStatus_comm() != null ? StealDealComm.ADAPTER.encodedSizeWithTag(4, stealDealInfo.getStatus_comm()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StealDealInfo stealDealInfo = (StealDealInfo) obj;
        StealDealComm disabled_toast_msg = stealDealInfo.getDisabled_toast_msg();
        StealDealComm stealDealCommRedact = disabled_toast_msg != null ? StealDealComm.ADAPTER.redact(disabled_toast_msg) : null;
        StealDealComm status_comm = stealDealInfo.getStatus_comm();
        return StealDealInfo.a(stealDealInfo, stealDealCommRedact, status_comm != null ? StealDealComm.ADAPTER.redact(status_comm) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StealDealInfo stealDealInfo = (StealDealInfo) obj;
        reverseProtoWriter.writeBytes(stealDealInfo.unknownFields());
        if (stealDealInfo.getStatus_comm() != null) {
            StealDealComm.ADAPTER.encodeWithTag(reverseProtoWriter, 4, stealDealInfo.getStatus_comm());
        }
        if (stealDealInfo.getDisabled_toast_msg() != null) {
            StealDealComm.ADAPTER.encodeWithTag(reverseProtoWriter, 3, stealDealInfo.getDisabled_toast_msg());
        }
        if (!Intrinsics.e(stealDealInfo.getStatus(), StealDealStatus.STEAL_DEAL_STATUS_INVALID.INSTANCE)) {
            StealDealStatus.ADAPTER.encodeWithTag(reverseProtoWriter, 2, stealDealInfo.getStatus());
        }
        if (Intrinsics.e(stealDealInfo.getOffer_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, stealDealInfo.getOffer_id());
    }
}
