package com.swiggy.discountgateway.discountshared.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        protoReader.getClass();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Faq(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        Faq faq = (Faq) obj;
        protoWriter.getClass();
        faq.getClass();
        if (!Intrinsics.e(faq.getQuestion(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, faq.getQuestion());
        }
        if (!Intrinsics.e(faq.getAnswer(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, faq.getAnswer());
        }
        protoWriter.writeBytes(faq.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Faq faq = (Faq) obj;
        faq.getClass();
        int iE = faq.unknownFields().e();
        if (!Intrinsics.e(faq.getQuestion(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, faq.getQuestion());
        }
        return !Intrinsics.e(faq.getAnswer(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, faq.getAnswer()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Faq faq = (Faq) obj;
        faq.getClass();
        return Faq.a(faq, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Faq faq = (Faq) obj;
        reverseProtoWriter.getClass();
        faq.getClass();
        reverseProtoWriter.writeBytes(faq.unknownFields());
        if (!Intrinsics.e(faq.getAnswer(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, faq.getAnswer());
        }
        if (Intrinsics.e(faq.getQuestion(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, faq.getQuestion());
    }
}
