package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RnROrderItem(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode5 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RnROrderItem rnROrderItem = (RnROrderItem) obj;
        if (!Intrinsics.e(rnROrderItem.getItem_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, rnROrderItem.getItem_id());
        }
        if (!Intrinsics.e(rnROrderItem.getSpin_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, rnROrderItem.getSpin_id());
        }
        if (!Intrinsics.e(rnROrderItem.getProduct_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, rnROrderItem.getProduct_id());
        }
        if (!Intrinsics.e(rnROrderItem.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, rnROrderItem.getName());
        }
        if (!Intrinsics.e(rnROrderItem.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, rnROrderItem.getImage());
        }
        protoWriter.writeBytes(rnROrderItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RnROrderItem rnROrderItem = (RnROrderItem) obj;
        int iE = rnROrderItem.unknownFields().e();
        if (!Intrinsics.e(rnROrderItem.getItem_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, rnROrderItem.getItem_id());
        }
        if (!Intrinsics.e(rnROrderItem.getSpin_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, rnROrderItem.getSpin_id());
        }
        if (!Intrinsics.e(rnROrderItem.getProduct_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, rnROrderItem.getProduct_id());
        }
        if (!Intrinsics.e(rnROrderItem.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, rnROrderItem.getName());
        }
        return !Intrinsics.e(rnROrderItem.getImage(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, rnROrderItem.getImage()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RnROrderItem.a((RnROrderItem) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RnROrderItem rnROrderItem = (RnROrderItem) obj;
        reverseProtoWriter.writeBytes(rnROrderItem.unknownFields());
        if (!Intrinsics.e(rnROrderItem.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, rnROrderItem.getImage());
        }
        if (!Intrinsics.e(rnROrderItem.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, rnROrderItem.getName());
        }
        if (!Intrinsics.e(rnROrderItem.getProduct_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, rnROrderItem.getProduct_id());
        }
        if (!Intrinsics.e(rnROrderItem.getSpin_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, rnROrderItem.getSpin_id());
        }
        if (Intrinsics.e(rnROrderItem.getItem_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, rnROrderItem.getItem_id());
    }
}
