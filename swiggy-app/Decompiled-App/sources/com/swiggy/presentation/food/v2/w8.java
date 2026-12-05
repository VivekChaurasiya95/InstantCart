package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        PreorderMeta.Delivery deliveryDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PreorderMeta(strDecode, deliveryDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                deliveryDecode = PreorderMeta.Delivery.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PreorderMeta preorderMeta = (PreorderMeta) obj;
        if (!Intrinsics.e(preorderMeta.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, preorderMeta.getType());
        }
        if (preorderMeta.getDelivery() != null) {
            PreorderMeta.Delivery.ADAPTER.encodeWithTag(protoWriter, 2, preorderMeta.getDelivery());
        }
        protoWriter.writeBytes(preorderMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PreorderMeta preorderMeta = (PreorderMeta) obj;
        int iE = preorderMeta.unknownFields().e();
        if (!Intrinsics.e(preorderMeta.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, preorderMeta.getType());
        }
        return preorderMeta.getDelivery() != null ? PreorderMeta.Delivery.ADAPTER.encodedSizeWithTag(2, preorderMeta.getDelivery()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PreorderMeta preorderMeta = (PreorderMeta) obj;
        PreorderMeta.Delivery delivery = preorderMeta.getDelivery();
        return PreorderMeta.a(preorderMeta, delivery != null ? PreorderMeta.Delivery.ADAPTER.redact(delivery) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PreorderMeta preorderMeta = (PreorderMeta) obj;
        reverseProtoWriter.writeBytes(preorderMeta.unknownFields());
        if (preorderMeta.getDelivery() != null) {
            PreorderMeta.Delivery.ADAPTER.encodeWithTag(reverseProtoWriter, 2, preorderMeta.getDelivery());
        }
        if (Intrinsics.e(preorderMeta.getType(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, preorderMeta.getType());
    }
}
