package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        GenerateBillState generateBillStateDecode = GenerateBillState.GENERATE_BILL_STATE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GetBillPayload(generateBillStateDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    generateBillStateDecode = GenerateBillState.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GetBillPayload getBillPayload = (GetBillPayload) obj;
        if (!Intrinsics.e(getBillPayload.getState(), GenerateBillState.GENERATE_BILL_STATE_INVALID.INSTANCE)) {
            GenerateBillState.ADAPTER.encodeWithTag(protoWriter, 1, getBillPayload.getState());
        }
        if (!Intrinsics.e(getBillPayload.getParent_order_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, getBillPayload.getParent_order_id());
        }
        protoWriter.writeBytes(getBillPayload.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GetBillPayload getBillPayload = (GetBillPayload) obj;
        int iE = getBillPayload.unknownFields().e();
        if (!Intrinsics.e(getBillPayload.getState(), GenerateBillState.GENERATE_BILL_STATE_INVALID.INSTANCE)) {
            iE += GenerateBillState.ADAPTER.encodedSizeWithTag(1, getBillPayload.getState());
        }
        return !Intrinsics.e(getBillPayload.getParent_order_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, getBillPayload.getParent_order_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return GetBillPayload.a((GetBillPayload) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GetBillPayload getBillPayload = (GetBillPayload) obj;
        reverseProtoWriter.writeBytes(getBillPayload.unknownFields());
        if (!Intrinsics.e(getBillPayload.getParent_order_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, getBillPayload.getParent_order_id());
        }
        if (Intrinsics.e(getBillPayload.getState(), GenerateBillState.GENERATE_BILL_STATE_INVALID.INSTANCE)) {
            return;
        }
        GenerateBillState.ADAPTER.encodeWithTag(reverseProtoWriter, 1, getBillPayload.getState());
    }
}
