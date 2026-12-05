package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StealDealComm(strDecode, strDecode2, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StealDealComm stealDealComm = (StealDealComm) obj;
        if (!Intrinsics.e(stealDealComm.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, stealDealComm.getIcon_id());
        }
        if (!Intrinsics.e(stealDealComm.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, stealDealComm.getText());
        }
        if (stealDealComm.getProgress_bar_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(stealDealComm.getProgress_bar_value()));
        }
        protoWriter.writeBytes(stealDealComm.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StealDealComm stealDealComm = (StealDealComm) obj;
        int iE = stealDealComm.unknownFields().e();
        if (!Intrinsics.e(stealDealComm.getIcon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, stealDealComm.getIcon_id());
        }
        if (!Intrinsics.e(stealDealComm.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, stealDealComm.getText());
        }
        return stealDealComm.getProgress_bar_value() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(stealDealComm.getProgress_bar_value())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return StealDealComm.a((StealDealComm) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StealDealComm stealDealComm = (StealDealComm) obj;
        reverseProtoWriter.writeBytes(stealDealComm.unknownFields());
        if (stealDealComm.getProgress_bar_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(stealDealComm.getProgress_bar_value()));
        }
        if (!Intrinsics.e(stealDealComm.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, stealDealComm.getText());
        }
        if (Intrinsics.e(stealDealComm.getIcon_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, stealDealComm.getIcon_id());
    }
}
