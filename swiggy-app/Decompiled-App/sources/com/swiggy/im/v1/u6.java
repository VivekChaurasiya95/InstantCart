package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Variation.OfferCallout.OfferCalloutType.OFFER_CALLOUT_TYPE_INVALID offer_callout_type_invalid = Variation.OfferCallout.OfferCalloutType.OFFER_CALLOUT_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        Cta ctaDecode = null;
        Variation.OfferCallout.OfferCalloutType offerCalloutTypeDecode = offer_callout_type_invalid;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.OfferCallout(strDecode6, strDecode, strDecode2, strDecode3, ctaDecode, strDecode4, offerCalloutTypeDecode, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    try {
                        offerCalloutTypeDecode = Variation.OfferCallout.OfferCalloutType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 8:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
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
        if (!Intrinsics.e(offerCallout.getBackground_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, offerCallout.getBackground_image_id());
        }
        if (!Intrinsics.e(offerCallout.getType(), Variation.OfferCallout.OfferCalloutType.OFFER_CALLOUT_TYPE_INVALID.INSTANCE)) {
            Variation.OfferCallout.OfferCalloutType.ADAPTER.encodeWithTag(protoWriter, 7, offerCallout.getType());
        }
        if (!Intrinsics.e(offerCallout.getOffer_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, offerCallout.getOffer_id());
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
        if (offerCallout.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, offerCallout.getCta());
        }
        if (!Intrinsics.e(offerCallout.getBackground_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, offerCallout.getBackground_image_id());
        }
        if (!Intrinsics.e(offerCallout.getType(), Variation.OfferCallout.OfferCalloutType.OFFER_CALLOUT_TYPE_INVALID.INSTANCE)) {
            iE += Variation.OfferCallout.OfferCalloutType.ADAPTER.encodedSizeWithTag(7, offerCallout.getType());
        }
        return !Intrinsics.e(offerCallout.getOffer_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(8, offerCallout.getOffer_id()) + iE : iE;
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
        if (!Intrinsics.e(offerCallout.getOffer_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, offerCallout.getOffer_id());
        }
        if (!Intrinsics.e(offerCallout.getType(), Variation.OfferCallout.OfferCalloutType.OFFER_CALLOUT_TYPE_INVALID.INSTANCE)) {
            Variation.OfferCallout.OfferCalloutType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, offerCallout.getType());
        }
        if (!Intrinsics.e(offerCallout.getBackground_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, offerCallout.getBackground_image_id());
        }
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
