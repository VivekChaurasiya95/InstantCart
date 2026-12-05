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
public final class w0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BenefitTrackerWidget(arrayList, strDecode, arrayList2, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(CategoryBenefitTracker.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                arrayList2.add(ProtoAdapter.STRING.decode(protoReader));
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BenefitTrackerWidget benefitTrackerWidget = (BenefitTrackerWidget) obj;
        CategoryBenefitTracker.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, benefitTrackerWidget.getCategory_benefit_tracker());
        if (!Intrinsics.e(benefitTrackerWidget.getBg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, benefitTrackerWidget.getBg_color());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, benefitTrackerWidget.getNotes());
        if (!Intrinsics.e(benefitTrackerWidget.getNotes_bg_color(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 4, benefitTrackerWidget.getNotes_bg_color());
        }
        protoWriter.writeBytes(benefitTrackerWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BenefitTrackerWidget benefitTrackerWidget = (BenefitTrackerWidget) obj;
        int iEncodedSizeWithTag = CategoryBenefitTracker.ADAPTER.asRepeated().encodedSizeWithTag(1, benefitTrackerWidget.getCategory_benefit_tracker()) + benefitTrackerWidget.unknownFields().e();
        if (!Intrinsics.e(benefitTrackerWidget.getBg_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(2, benefitTrackerWidget.getBg_color());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag2 = protoAdapter.asRepeated().encodedSizeWithTag(3, benefitTrackerWidget.getNotes()) + iEncodedSizeWithTag;
        return !Intrinsics.e(benefitTrackerWidget.getNotes_bg_color(), "") ? protoAdapter.encodedSizeWithTag(4, benefitTrackerWidget.getNotes_bg_color()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BenefitTrackerWidget benefitTrackerWidget = (BenefitTrackerWidget) obj;
        return BenefitTrackerWidget.a(benefitTrackerWidget, Internal.m256redactElements(benefitTrackerWidget.getCategory_benefit_tracker(), CategoryBenefitTracker.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BenefitTrackerWidget benefitTrackerWidget = (BenefitTrackerWidget) obj;
        reverseProtoWriter.writeBytes(benefitTrackerWidget.unknownFields());
        if (!Intrinsics.e(benefitTrackerWidget.getNotes_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, benefitTrackerWidget.getNotes_bg_color());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 3, benefitTrackerWidget.getNotes());
        if (!Intrinsics.e(benefitTrackerWidget.getBg_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, benefitTrackerWidget.getBg_color());
        }
        CategoryBenefitTracker.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, benefitTrackerWidget.getCategory_benefit_tracker());
    }
}
