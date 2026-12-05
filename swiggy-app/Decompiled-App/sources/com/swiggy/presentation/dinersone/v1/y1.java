package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.TextChart;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        TextChart textChartDecode = null;
        String strDecode = "";
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferInfo(arrayList, textChartDecode, ctaDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Offer.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                textChartDecode = TextChart.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferInfo offerInfo = (OfferInfo) obj;
        Offer.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, offerInfo.getOffers());
        if (offerInfo.getTerm_n_condition() != null) {
            TextChart.ADAPTER.encodeWithTag(protoWriter, 2, offerInfo.getTerm_n_condition());
        }
        if (offerInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, offerInfo.getCta());
        }
        if (!Intrinsics.e(offerInfo.getTheme_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, offerInfo.getTheme_color());
        }
        protoWriter.writeBytes(offerInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferInfo offerInfo = (OfferInfo) obj;
        int iEncodedSizeWithTag = Offer.ADAPTER.asRepeated().encodedSizeWithTag(1, offerInfo.getOffers()) + offerInfo.unknownFields().e();
        if (offerInfo.getTerm_n_condition() != null) {
            iEncodedSizeWithTag += TextChart.ADAPTER.encodedSizeWithTag(2, offerInfo.getTerm_n_condition());
        }
        if (offerInfo.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(3, offerInfo.getCta());
        }
        return !Intrinsics.e(offerInfo.getTheme_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, offerInfo.getTheme_color()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OfferInfo offerInfo = (OfferInfo) obj;
        List listM256redactElements = Internal.m256redactElements(offerInfo.getOffers(), Offer.ADAPTER);
        TextChart term_n_condition = offerInfo.getTerm_n_condition();
        TextChart textChartRedact = term_n_condition != null ? TextChart.ADAPTER.redact(term_n_condition) : null;
        Cta cta = offerInfo.getCta();
        return OfferInfo.a(offerInfo, listM256redactElements, textChartRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferInfo offerInfo = (OfferInfo) obj;
        reverseProtoWriter.writeBytes(offerInfo.unknownFields());
        if (!Intrinsics.e(offerInfo.getTheme_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, offerInfo.getTheme_color());
        }
        if (offerInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, offerInfo.getCta());
        }
        if (offerInfo.getTerm_n_condition() != null) {
            TextChart.ADAPTER.encodeWithTag(reverseProtoWriter, 2, offerInfo.getTerm_n_condition());
        }
        Offer.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, offerInfo.getOffers());
    }
}
