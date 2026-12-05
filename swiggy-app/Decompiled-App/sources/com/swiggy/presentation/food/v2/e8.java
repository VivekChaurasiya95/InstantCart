package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        int iIntValue = 0;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferTag(strDecode, strDecode5, strDecode2, strDecode3, strDecode4, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferTag offerTag = (OfferTag) obj;
        if (!Intrinsics.e(offerTag.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerTag.getTitle());
        }
        if (!Intrinsics.e(offerTag.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerTag.getSub_title());
        }
        if (!Intrinsics.e(offerTag.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offerTag.getText_color());
        }
        if (!Intrinsics.e(offerTag.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, offerTag.getBackground_color());
        }
        if (!Intrinsics.e(offerTag.getMatch_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, offerTag.getMatch_text());
        }
        if (offerTag.getFilter_index() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(offerTag.getFilter_index()));
        }
        protoWriter.writeBytes(offerTag.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferTag offerTag = (OfferTag) obj;
        int iE = offerTag.unknownFields().e();
        if (!Intrinsics.e(offerTag.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offerTag.getTitle());
        }
        if (!Intrinsics.e(offerTag.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, offerTag.getSub_title());
        }
        if (!Intrinsics.e(offerTag.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, offerTag.getText_color());
        }
        if (!Intrinsics.e(offerTag.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, offerTag.getBackground_color());
        }
        if (!Intrinsics.e(offerTag.getMatch_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, offerTag.getMatch_text());
        }
        return offerTag.getFilter_index() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(offerTag.getFilter_index())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return OfferTag.a((OfferTag) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferTag offerTag = (OfferTag) obj;
        reverseProtoWriter.writeBytes(offerTag.unknownFields());
        if (offerTag.getFilter_index() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(offerTag.getFilter_index()));
        }
        if (!Intrinsics.e(offerTag.getMatch_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, offerTag.getMatch_text());
        }
        if (!Intrinsics.e(offerTag.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, offerTag.getBackground_color());
        }
        if (!Intrinsics.e(offerTag.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, offerTag.getText_color());
        }
        if (!Intrinsics.e(offerTag.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, offerTag.getSub_title());
        }
        if (Intrinsics.e(offerTag.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offerTag.getTitle());
    }
}
