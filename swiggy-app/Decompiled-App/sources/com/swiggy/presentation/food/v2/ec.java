package com.swiggy.presentation.food.v2;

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
public final class ec extends ProtoAdapter {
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
                return new StackedWidgetOfferInfo(arrayList, textChartDecode, ctaDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(StackedWidgetOffer.ADAPTER.decode(protoReader));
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
        StackedWidgetOfferInfo stackedWidgetOfferInfo = (StackedWidgetOfferInfo) obj;
        StackedWidgetOffer.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, stackedWidgetOfferInfo.getOffers());
        if (stackedWidgetOfferInfo.getTerm_n_condition() != null) {
            TextChart.ADAPTER.encodeWithTag(protoWriter, 2, stackedWidgetOfferInfo.getTerm_n_condition());
        }
        if (stackedWidgetOfferInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, stackedWidgetOfferInfo.getCta());
        }
        if (!Intrinsics.e(stackedWidgetOfferInfo.getTheme_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, stackedWidgetOfferInfo.getTheme_color());
        }
        protoWriter.writeBytes(stackedWidgetOfferInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidgetOfferInfo stackedWidgetOfferInfo = (StackedWidgetOfferInfo) obj;
        int iEncodedSizeWithTag = StackedWidgetOffer.ADAPTER.asRepeated().encodedSizeWithTag(1, stackedWidgetOfferInfo.getOffers()) + stackedWidgetOfferInfo.unknownFields().e();
        if (stackedWidgetOfferInfo.getTerm_n_condition() != null) {
            iEncodedSizeWithTag += TextChart.ADAPTER.encodedSizeWithTag(2, stackedWidgetOfferInfo.getTerm_n_condition());
        }
        if (stackedWidgetOfferInfo.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(3, stackedWidgetOfferInfo.getCta());
        }
        return !Intrinsics.e(stackedWidgetOfferInfo.getTheme_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, stackedWidgetOfferInfo.getTheme_color()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidgetOfferInfo stackedWidgetOfferInfo = (StackedWidgetOfferInfo) obj;
        List listM256redactElements = Internal.m256redactElements(stackedWidgetOfferInfo.getOffers(), StackedWidgetOffer.ADAPTER);
        TextChart term_n_condition = stackedWidgetOfferInfo.getTerm_n_condition();
        TextChart textChartRedact = term_n_condition != null ? TextChart.ADAPTER.redact(term_n_condition) : null;
        Cta cta = stackedWidgetOfferInfo.getCta();
        return StackedWidgetOfferInfo.a(stackedWidgetOfferInfo, listM256redactElements, textChartRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidgetOfferInfo stackedWidgetOfferInfo = (StackedWidgetOfferInfo) obj;
        reverseProtoWriter.writeBytes(stackedWidgetOfferInfo.unknownFields());
        if (!Intrinsics.e(stackedWidgetOfferInfo.getTheme_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, stackedWidgetOfferInfo.getTheme_color());
        }
        if (stackedWidgetOfferInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, stackedWidgetOfferInfo.getCta());
        }
        if (stackedWidgetOfferInfo.getTerm_n_condition() != null) {
            TextChart.ADAPTER.encodeWithTag(reverseProtoWriter, 2, stackedWidgetOfferInfo.getTerm_n_condition());
        }
        StackedWidgetOffer.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, stackedWidgetOfferInfo.getOffers());
    }
}
