package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        FooterInfo footerInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BillingDetails(strDecode, arrayList, footerInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(LineItem.ADAPTER.decode(protoReader));
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                footerInfoDecode = FooterInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BillingDetails billingDetails = (BillingDetails) obj;
        if (!Intrinsics.e(billingDetails.getTotal_bill_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, billingDetails.getTotal_bill_text());
        }
        LineItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, billingDetails.getLine_items());
        if (billingDetails.getFooter_info() != null) {
            FooterInfo.ADAPTER.encodeWithTag(protoWriter, 3, billingDetails.getFooter_info());
        }
        protoWriter.writeBytes(billingDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BillingDetails billingDetails = (BillingDetails) obj;
        int iE = billingDetails.unknownFields().e();
        if (!Intrinsics.e(billingDetails.getTotal_bill_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, billingDetails.getTotal_bill_text());
        }
        int iEncodedSizeWithTag = LineItem.ADAPTER.asRepeated().encodedSizeWithTag(2, billingDetails.getLine_items()) + iE;
        return billingDetails.getFooter_info() != null ? FooterInfo.ADAPTER.encodedSizeWithTag(3, billingDetails.getFooter_info()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BillingDetails billingDetails = (BillingDetails) obj;
        List listM256redactElements = Internal.m256redactElements(billingDetails.getLine_items(), LineItem.ADAPTER);
        FooterInfo footer_info = billingDetails.getFooter_info();
        return BillingDetails.a(billingDetails, listM256redactElements, footer_info != null ? FooterInfo.ADAPTER.redact(footer_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BillingDetails billingDetails = (BillingDetails) obj;
        reverseProtoWriter.writeBytes(billingDetails.unknownFields());
        if (billingDetails.getFooter_info() != null) {
            FooterInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, billingDetails.getFooter_info());
        }
        LineItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, billingDetails.getLine_items());
        if (Intrinsics.e(billingDetails.getTotal_bill_text(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, billingDetails.getTotal_bill_text());
    }
}
