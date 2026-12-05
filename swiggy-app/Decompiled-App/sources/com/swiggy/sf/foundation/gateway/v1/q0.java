package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReturnPollInfo(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReturnPollInfo returnPollInfo = (ReturnPollInfo) obj;
        if (!Intrinsics.e(returnPollInfo.getParent_order_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, returnPollInfo.getParent_order_id());
        }
        if (!Intrinsics.e(returnPollInfo.getReturn_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, returnPollInfo.getReturn_id());
        }
        protoWriter.writeBytes(returnPollInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReturnPollInfo returnPollInfo = (ReturnPollInfo) obj;
        int iE = returnPollInfo.unknownFields().e();
        if (!Intrinsics.e(returnPollInfo.getParent_order_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, returnPollInfo.getParent_order_id());
        }
        return !Intrinsics.e(returnPollInfo.getReturn_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, returnPollInfo.getReturn_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ReturnPollInfo.a((ReturnPollInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReturnPollInfo returnPollInfo = (ReturnPollInfo) obj;
        reverseProtoWriter.writeBytes(returnPollInfo.unknownFields());
        if (!Intrinsics.e(returnPollInfo.getReturn_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, returnPollInfo.getReturn_id());
        }
        if (Intrinsics.e(returnPollInfo.getParent_order_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, returnPollInfo.getParent_order_id());
    }
}
