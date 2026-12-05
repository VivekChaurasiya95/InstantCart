package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m0 extends ProtoAdapter {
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
                return new Bytes.Offer(strDecode, strDecode4, strDecode2, strDecode3, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        Bytes.Offer offer = (Bytes.Offer) obj;
        if (!Intrinsics.e(offer.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offer.getId());
        }
        if (!Intrinsics.e(offer.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offer.getText());
        }
        if (!Intrinsics.e(offer.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offer.getImage_id());
        }
        if (!Intrinsics.e(offer.getDeal_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, offer.getDeal_category());
        }
        if (offer.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, offer.getCta());
        }
        protoWriter.writeBytes(offer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Bytes.Offer offer = (Bytes.Offer) obj;
        int iE = offer.unknownFields().e();
        if (!Intrinsics.e(offer.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offer.getId());
        }
        if (!Intrinsics.e(offer.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, offer.getText());
        }
        if (!Intrinsics.e(offer.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, offer.getImage_id());
        }
        if (!Intrinsics.e(offer.getDeal_category(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, offer.getDeal_category());
        }
        return offer.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(5, offer.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Bytes.Offer offer = (Bytes.Offer) obj;
        Cta cta = offer.getCta();
        return Bytes.Offer.a(offer, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Bytes.Offer offer = (Bytes.Offer) obj;
        reverseProtoWriter.writeBytes(offer.unknownFields());
        if (offer.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, offer.getCta());
        }
        if (!Intrinsics.e(offer.getDeal_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, offer.getDeal_category());
        }
        if (!Intrinsics.e(offer.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, offer.getImage_id());
        }
        if (!Intrinsics.e(offer.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, offer.getText());
        }
        if (Intrinsics.e(offer.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offer.getId());
    }
}
