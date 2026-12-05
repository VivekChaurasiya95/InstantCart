package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Cta ctaDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Faq(strDecode, strDecode2, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Faq faq = (Faq) obj;
        if (!Intrinsics.e(faq.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, faq.getText());
        }
        if (!Intrinsics.e(faq.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, faq.getSub_text());
        }
        if (faq.getHyper_link() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, faq.getHyper_link());
        }
        protoWriter.writeBytes(faq.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Faq faq = (Faq) obj;
        int iE = faq.unknownFields().e();
        if (!Intrinsics.e(faq.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, faq.getText());
        }
        if (!Intrinsics.e(faq.getSub_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, faq.getSub_text());
        }
        return faq.getHyper_link() != null ? Cta.ADAPTER.encodedSizeWithTag(3, faq.getHyper_link()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Faq faq = (Faq) obj;
        Cta hyper_link = faq.getHyper_link();
        return Faq.a(faq, hyper_link != null ? Cta.ADAPTER.redact(hyper_link) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Faq faq = (Faq) obj;
        reverseProtoWriter.writeBytes(faq.unknownFields());
        if (faq.getHyper_link() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, faq.getHyper_link());
        }
        if (!Intrinsics.e(faq.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, faq.getSub_text());
        }
        if (Intrinsics.e(faq.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, faq.getText());
    }
}
