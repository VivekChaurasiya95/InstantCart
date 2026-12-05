package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class jg extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferTermsAndConditions(textInfoDecode, arrayList, strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(TextInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferTermsAndConditions offerTermsAndConditions = (OfferTermsAndConditions) obj;
        if (offerTermsAndConditions.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, offerTermsAndConditions.getTitle());
        }
        TextInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, offerTermsAndConditions.getTexts());
        if (!Intrinsics.e(offerTermsAndConditions.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offerTermsAndConditions.getDescription());
        }
        if (!Intrinsics.e(offerTermsAndConditions.getImg_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, offerTermsAndConditions.getImg_url());
        }
        protoWriter.writeBytes(offerTermsAndConditions.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferTermsAndConditions offerTermsAndConditions = (OfferTermsAndConditions) obj;
        int iE = offerTermsAndConditions.unknownFields().e();
        if (offerTermsAndConditions.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, offerTermsAndConditions.getTitle());
        }
        int iEncodedSizeWithTag = TextInfo.ADAPTER.asRepeated().encodedSizeWithTag(2, offerTermsAndConditions.getTexts()) + iE;
        if (!Intrinsics.e(offerTermsAndConditions.getDescription(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, offerTermsAndConditions.getDescription());
        }
        return !Intrinsics.e(offerTermsAndConditions.getImg_url(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, offerTermsAndConditions.getImg_url()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OfferTermsAndConditions offerTermsAndConditions = (OfferTermsAndConditions) obj;
        TextInfo title = offerTermsAndConditions.getTitle();
        return OfferTermsAndConditions.a(offerTermsAndConditions, title != null ? TextInfo.ADAPTER.redact(title) : null, Internal.m256redactElements(offerTermsAndConditions.getTexts(), TextInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferTermsAndConditions offerTermsAndConditions = (OfferTermsAndConditions) obj;
        reverseProtoWriter.writeBytes(offerTermsAndConditions.unknownFields());
        if (!Intrinsics.e(offerTermsAndConditions.getImg_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, offerTermsAndConditions.getImg_url());
        }
        if (!Intrinsics.e(offerTermsAndConditions.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, offerTermsAndConditions.getDescription());
        }
        ProtoAdapter<TextInfo> protoAdapter = TextInfo.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 2, offerTermsAndConditions.getTexts());
        if (offerTermsAndConditions.getTitle() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 1, offerTermsAndConditions.getTitle());
        }
    }
}
