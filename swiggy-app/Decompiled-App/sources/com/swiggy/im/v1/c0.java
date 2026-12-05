package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Discount.InclusiveOfferTag(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Discount.InclusiveOfferTag inclusiveOfferTag = (Discount.InclusiveOfferTag) obj;
        if (!Intrinsics.e(inclusiveOfferTag.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, inclusiveOfferTag.getText());
        }
        if (!Intrinsics.e(inclusiveOfferTag.getAvail_msg(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, inclusiveOfferTag.getAvail_msg());
        }
        if (!Intrinsics.e(inclusiveOfferTag.getPrev_mov_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, inclusiveOfferTag.getPrev_mov_text());
        }
        if (!Intrinsics.e(inclusiveOfferTag.getPost_mov_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, inclusiveOfferTag.getPost_mov_text());
        }
        protoWriter.writeBytes(inclusiveOfferTag.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Discount.InclusiveOfferTag inclusiveOfferTag = (Discount.InclusiveOfferTag) obj;
        int iE = inclusiveOfferTag.unknownFields().e();
        if (!Intrinsics.e(inclusiveOfferTag.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, inclusiveOfferTag.getText());
        }
        if (!Intrinsics.e(inclusiveOfferTag.getAvail_msg(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, inclusiveOfferTag.getAvail_msg());
        }
        if (!Intrinsics.e(inclusiveOfferTag.getPrev_mov_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, inclusiveOfferTag.getPrev_mov_text());
        }
        return !Intrinsics.e(inclusiveOfferTag.getPost_mov_text(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, inclusiveOfferTag.getPost_mov_text()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Discount.InclusiveOfferTag.a((Discount.InclusiveOfferTag) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Discount.InclusiveOfferTag inclusiveOfferTag = (Discount.InclusiveOfferTag) obj;
        reverseProtoWriter.writeBytes(inclusiveOfferTag.unknownFields());
        if (!Intrinsics.e(inclusiveOfferTag.getPost_mov_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, inclusiveOfferTag.getPost_mov_text());
        }
        if (!Intrinsics.e(inclusiveOfferTag.getPrev_mov_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, inclusiveOfferTag.getPrev_mov_text());
        }
        if (!Intrinsics.e(inclusiveOfferTag.getAvail_msg(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, inclusiveOfferTag.getAvail_msg());
        }
        if (Intrinsics.e(inclusiveOfferTag.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, inclusiveOfferTag.getText());
    }
}
