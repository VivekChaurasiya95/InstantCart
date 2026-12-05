package com.swiggy.assure.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class q0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Variation.OfferPanel.OfferType.OFFER_TYPE_INVALID offer_type_invalid = Variation.OfferPanel.OfferType.OFFER_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        Cta ctaDecode = null;
        Variation.OfferPanel.AdditionalInfo additionalInfoDecode = null;
        Variation.OfferPanel.OfferType offerTypeDecode = offer_type_invalid;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.OfferPanel(offerTypeDecode, strDecode5, strDecode, strDecode2, strDecode3, strDecode4, arrayList, ctaDecode, additionalInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    try {
                        offerTypeDecode = Variation.OfferPanel.OfferType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        strDecode5 = strDecode5;
                        offerTypeDecode = offerTypeDecode;
                    }
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    strDecode5 = strDecode5;
                    offerTypeDecode = offerTypeDecode;
                    break;
                case 8:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    additionalInfoDecode = Variation.OfferPanel.AdditionalInfo.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode5 = strDecode5;
                    offerTypeDecode = offerTypeDecode;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.OfferPanel offerPanel = (Variation.OfferPanel) obj;
        if (!Intrinsics.e(offerPanel.getType(), Variation.OfferPanel.OfferType.OFFER_TYPE_INVALID.INSTANCE)) {
            Variation.OfferPanel.OfferType.ADAPTER.encodeWithTag(protoWriter, 1, offerPanel.getType());
        }
        if (!Intrinsics.e(offerPanel.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerPanel.getText());
        }
        if (!Intrinsics.e(offerPanel.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offerPanel.getSub_text());
        }
        if (!Intrinsics.e(offerPanel.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, offerPanel.getText_color());
        }
        if (!Intrinsics.e(offerPanel.getSub_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, offerPanel.getSub_text_color());
        }
        if (!Intrinsics.e(offerPanel.getOffer_value(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, offerPanel.getOffer_value());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 7, offerPanel.getIcons());
        if (offerPanel.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 8, offerPanel.getCta());
        }
        if (offerPanel.getAdditional_info() != null) {
            Variation.OfferPanel.AdditionalInfo.ADAPTER.encodeWithTag(protoWriter, 9, offerPanel.getAdditional_info());
        }
        protoWriter.writeBytes(offerPanel.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.OfferPanel offerPanel = (Variation.OfferPanel) obj;
        int iE = offerPanel.unknownFields().e();
        if (!Intrinsics.e(offerPanel.getType(), Variation.OfferPanel.OfferType.OFFER_TYPE_INVALID.INSTANCE)) {
            iE += Variation.OfferPanel.OfferType.ADAPTER.encodedSizeWithTag(1, offerPanel.getType());
        }
        if (!Intrinsics.e(offerPanel.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, offerPanel.getText());
        }
        if (!Intrinsics.e(offerPanel.getSub_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, offerPanel.getSub_text());
        }
        if (!Intrinsics.e(offerPanel.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, offerPanel.getText_color());
        }
        if (!Intrinsics.e(offerPanel.getSub_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, offerPanel.getSub_text_color());
        }
        if (!Intrinsics.e(offerPanel.getOffer_value(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, offerPanel.getOffer_value());
        }
        int iEncodedSizeWithTag = ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(7, offerPanel.getIcons()) + iE;
        if (offerPanel.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(8, offerPanel.getCta());
        }
        return offerPanel.getAdditional_info() != null ? Variation.OfferPanel.AdditionalInfo.ADAPTER.encodedSizeWithTag(9, offerPanel.getAdditional_info()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Variation.OfferPanel offerPanel = (Variation.OfferPanel) obj;
        Cta cta = offerPanel.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Variation.OfferPanel.AdditionalInfo additional_info = offerPanel.getAdditional_info();
        return Variation.OfferPanel.a(offerPanel, ctaRedact, additional_info != null ? Variation.OfferPanel.AdditionalInfo.ADAPTER.redact(additional_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.OfferPanel offerPanel = (Variation.OfferPanel) obj;
        reverseProtoWriter.writeBytes(offerPanel.unknownFields());
        if (offerPanel.getAdditional_info() != null) {
            Variation.OfferPanel.AdditionalInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 9, offerPanel.getAdditional_info());
        }
        if (offerPanel.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 8, offerPanel.getCta());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 7, offerPanel.getIcons());
        if (!Intrinsics.e(offerPanel.getOffer_value(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 6, offerPanel.getOffer_value());
        }
        if (!Intrinsics.e(offerPanel.getSub_text_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, offerPanel.getSub_text_color());
        }
        if (!Intrinsics.e(offerPanel.getText_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, offerPanel.getText_color());
        }
        if (!Intrinsics.e(offerPanel.getSub_text(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, offerPanel.getSub_text());
        }
        if (!Intrinsics.e(offerPanel.getText(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, offerPanel.getText());
        }
        if (Intrinsics.e(offerPanel.getType(), Variation.OfferPanel.OfferType.OFFER_TYPE_INVALID.INSTANCE)) {
            return;
        }
        Variation.OfferPanel.OfferType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, offerPanel.getType());
    }
}
