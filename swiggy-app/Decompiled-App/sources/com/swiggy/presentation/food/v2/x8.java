package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        long jLongValue = 0;
        long jLongValue2 = 0;
        long jLongValue3 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PreorderMeta.Delivery(strDecode, jLongValue, jLongValue2, jLongValue3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag == 3) {
                jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                jLongValue3 = ProtoAdapter.INT64.decode(protoReader).longValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PreorderMeta.Delivery delivery = (PreorderMeta.Delivery) obj;
        if (!Intrinsics.e(delivery.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, delivery.getTitle());
        }
        if (delivery.getStart_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(delivery.getStart_time()));
        }
        if (delivery.getEnd_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, Long.valueOf(delivery.getEnd_time()));
        }
        if (delivery.getOffset_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, Long.valueOf(delivery.getOffset_time()));
        }
        protoWriter.writeBytes(delivery.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PreorderMeta.Delivery delivery = (PreorderMeta.Delivery) obj;
        int iE = delivery.unknownFields().e();
        if (!Intrinsics.e(delivery.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, delivery.getTitle());
        }
        if (delivery.getStart_time() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(delivery.getStart_time()));
        }
        if (delivery.getEnd_time() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(3, Long.valueOf(delivery.getEnd_time()));
        }
        return delivery.getOffset_time() != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(4, Long.valueOf(delivery.getOffset_time())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return PreorderMeta.Delivery.a((PreorderMeta.Delivery) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PreorderMeta.Delivery delivery = (PreorderMeta.Delivery) obj;
        reverseProtoWriter.writeBytes(delivery.unknownFields());
        if (delivery.getOffset_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 4, Long.valueOf(delivery.getOffset_time()));
        }
        if (delivery.getEnd_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 3, Long.valueOf(delivery.getEnd_time()));
        }
        if (delivery.getStart_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(delivery.getStart_time()));
        }
        if (Intrinsics.e(delivery.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, delivery.getTitle());
    }
}
