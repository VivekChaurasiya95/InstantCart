package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Discount.Nudge.CTA(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        Discount.Nudge.CTA cta = (Discount.Nudge.CTA) obj;
        if (!Intrinsics.e(cta.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, cta.getText());
        }
        if (!Intrinsics.e(cta.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, cta.getLink());
        }
        protoWriter.writeBytes(cta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Discount.Nudge.CTA cta = (Discount.Nudge.CTA) obj;
        int iE = cta.unknownFields().e();
        if (!Intrinsics.e(cta.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, cta.getText());
        }
        return !Intrinsics.e(cta.getLink(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, cta.getLink()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Discount.Nudge.CTA.a((Discount.Nudge.CTA) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Discount.Nudge.CTA cta = (Discount.Nudge.CTA) obj;
        reverseProtoWriter.writeBytes(cta.unknownFields());
        if (!Intrinsics.e(cta.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, cta.getLink());
        }
        if (Intrinsics.e(cta.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, cta.getText());
    }
}
