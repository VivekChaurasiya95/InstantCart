package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class w0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.Price.OfferApplied.OfferHighlight(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        Variation.Price.OfferApplied.OfferHighlight offerHighlight = (Variation.Price.OfferApplied.OfferHighlight) obj;
        if (!Intrinsics.e(offerHighlight.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerHighlight.getText());
        }
        if (!Intrinsics.e(offerHighlight.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerHighlight.getText_color());
        }
        protoWriter.writeBytes(offerHighlight.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.Price.OfferApplied.OfferHighlight offerHighlight = (Variation.Price.OfferApplied.OfferHighlight) obj;
        int iE = offerHighlight.unknownFields().e();
        if (!Intrinsics.e(offerHighlight.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offerHighlight.getText());
        }
        return !Intrinsics.e(offerHighlight.getText_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, offerHighlight.getText_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Variation.Price.OfferApplied.OfferHighlight.a((Variation.Price.OfferApplied.OfferHighlight) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.Price.OfferApplied.OfferHighlight offerHighlight = (Variation.Price.OfferApplied.OfferHighlight) obj;
        reverseProtoWriter.writeBytes(offerHighlight.unknownFields());
        if (!Intrinsics.e(offerHighlight.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, offerHighlight.getText_color());
        }
        if (Intrinsics.e(offerHighlight.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offerHighlight.getText());
    }
}
