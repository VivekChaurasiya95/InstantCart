package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        int iIntValue = 0;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LastActiveOrder(strDecode, strDecode5, strDecode2, strDecode3, iIntValue, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LastActiveOrder lastActiveOrder = (LastActiveOrder) obj;
        if (!Intrinsics.e(lastActiveOrder.getOrder_job_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, lastActiveOrder.getOrder_job_id());
        }
        if (!Intrinsics.e(lastActiveOrder.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, lastActiveOrder.getTitle());
        }
        if (!Intrinsics.e(lastActiveOrder.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, lastActiveOrder.getSubtitle());
        }
        if (!Intrinsics.e(lastActiveOrder.getOrder_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, lastActiveOrder.getOrder_type());
        }
        if (lastActiveOrder.getEta_in_minutes() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(lastActiveOrder.getEta_in_minutes()));
        }
        if (!Intrinsics.e(lastActiveOrder.getOrder_job_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, lastActiveOrder.getOrder_job_status());
        }
        protoWriter.writeBytes(lastActiveOrder.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LastActiveOrder lastActiveOrder = (LastActiveOrder) obj;
        int iE = lastActiveOrder.unknownFields().e();
        if (!Intrinsics.e(lastActiveOrder.getOrder_job_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, lastActiveOrder.getOrder_job_id());
        }
        if (!Intrinsics.e(lastActiveOrder.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, lastActiveOrder.getTitle());
        }
        if (!Intrinsics.e(lastActiveOrder.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, lastActiveOrder.getSubtitle());
        }
        if (!Intrinsics.e(lastActiveOrder.getOrder_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, lastActiveOrder.getOrder_type());
        }
        if (lastActiveOrder.getEta_in_minutes() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(lastActiveOrder.getEta_in_minutes()));
        }
        return !Intrinsics.e(lastActiveOrder.getOrder_job_status(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, lastActiveOrder.getOrder_job_status()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return LastActiveOrder.a((LastActiveOrder) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LastActiveOrder lastActiveOrder = (LastActiveOrder) obj;
        reverseProtoWriter.writeBytes(lastActiveOrder.unknownFields());
        if (!Intrinsics.e(lastActiveOrder.getOrder_job_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, lastActiveOrder.getOrder_job_status());
        }
        if (lastActiveOrder.getEta_in_minutes() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(lastActiveOrder.getEta_in_minutes()));
        }
        if (!Intrinsics.e(lastActiveOrder.getOrder_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, lastActiveOrder.getOrder_type());
        }
        if (!Intrinsics.e(lastActiveOrder.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, lastActiveOrder.getSubtitle());
        }
        if (!Intrinsics.e(lastActiveOrder.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, lastActiveOrder.getTitle());
        }
        if (Intrinsics.e(lastActiveOrder.getOrder_job_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, lastActiveOrder.getOrder_job_id());
    }
}
