package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class o0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        Cta ctaDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.OfferCallout(strDecode, strDecode4, strDecode2, strDecode3, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.OfferCallout offerCallout = (Variation.OfferCallout) obj;
        if (!Intrinsics.e(offerCallout.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerCallout.getText());
        }
        if (!Intrinsics.e(offerCallout.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerCallout.getSub_text());
        }
        if (!Intrinsics.e(offerCallout.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offerCallout.getText_color());
        }
        if (!Intrinsics.e(offerCallout.getSub_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, offerCallout.getSub_text_color());
        }
        if (offerCallout.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, offerCallout.getCta());
        }
        protoWriter.writeBytes(offerCallout.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.OfferCallout offerCallout = (Variation.OfferCallout) obj;
        int iE = offerCallout.unknownFields().e();
        if (!Intrinsics.e(offerCallout.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offerCallout.getText());
        }
        if (!Intrinsics.e(offerCallout.getSub_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, offerCallout.getSub_text());
        }
        if (!Intrinsics.e(offerCallout.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, offerCallout.getText_color());
        }
        if (!Intrinsics.e(offerCallout.getSub_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, offerCallout.getSub_text_color());
        }
        return offerCallout.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(5, offerCallout.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Variation.OfferCallout offerCallout = (Variation.OfferCallout) obj;
        Cta cta = offerCallout.getCta();
        return Variation.OfferCallout.a(offerCallout, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.OfferCallout offerCallout = (Variation.OfferCallout) obj;
        reverseProtoWriter.writeBytes(offerCallout.unknownFields());
        if (offerCallout.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, offerCallout.getCta());
        }
        if (!Intrinsics.e(offerCallout.getSub_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, offerCallout.getSub_text_color());
        }
        if (!Intrinsics.e(offerCallout.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, offerCallout.getText_color());
        }
        if (!Intrinsics.e(offerCallout.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, offerCallout.getSub_text());
        }
        if (Intrinsics.e(offerCallout.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offerCallout.getText());
    }
}
