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
public final class zn extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        MessageBar messageBarDecode = null;
        Cta ctaDecode = null;
        MessageBar messageBarDecode2 = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        Cta ctaDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SwiggyOnePlanPurchaseWidget(messageBarDecode, strDecode, strDecode2, strDecode3, ctaDecode2, ctaDecode, messageBarDecode2, strDecode4, strDecode5, arrayList, strDecode6, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    messageBarDecode = MessageBar.ADAPTER.decode(protoReader);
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
                    ctaDecode2 = Cta.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    messageBarDecode2 = MessageBar.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    arrayList.add(PlanDetails.ADAPTER.decode(protoReader));
                    break;
                case 11:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SwiggyOnePlanPurchaseWidget swiggyOnePlanPurchaseWidget = (SwiggyOnePlanPurchaseWidget) obj;
        if (swiggyOnePlanPurchaseWidget.getHeader_() != null) {
            MessageBar.ADAPTER.encodeWithTag(protoWriter, 1, swiggyOnePlanPurchaseWidget.getHeader_());
        }
        if (!Intrinsics.e(swiggyOnePlanPurchaseWidget.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, swiggyOnePlanPurchaseWidget.getImage_id());
        }
        if (!Intrinsics.e(swiggyOnePlanPurchaseWidget.getAspect_ratio(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, swiggyOnePlanPurchaseWidget.getAspect_ratio());
        }
        if (!Intrinsics.e(swiggyOnePlanPurchaseWidget.getBg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, swiggyOnePlanPurchaseWidget.getBg_color());
        }
        if (swiggyOnePlanPurchaseWidget.getSecondary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, swiggyOnePlanPurchaseWidget.getSecondary_cta());
        }
        if (swiggyOnePlanPurchaseWidget.getPrimary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 6, swiggyOnePlanPurchaseWidget.getPrimary_cta());
        }
        if (swiggyOnePlanPurchaseWidget.getFooter() != null) {
            MessageBar.ADAPTER.encodeWithTag(protoWriter, 7, swiggyOnePlanPurchaseWidget.getFooter());
        }
        if (!Intrinsics.e(swiggyOnePlanPurchaseWidget.getFooter_separator_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, swiggyOnePlanPurchaseWidget.getFooter_separator_color());
        }
        if (!Intrinsics.e(swiggyOnePlanPurchaseWidget.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, swiggyOnePlanPurchaseWidget.getBanner_id());
        }
        PlanDetails.ADAPTER.asRepeated().encodeWithTag(protoWriter, 10, swiggyOnePlanPurchaseWidget.getPlan_details());
        if (!Intrinsics.e(swiggyOnePlanPurchaseWidget.getBorder_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, swiggyOnePlanPurchaseWidget.getBorder_color());
        }
        protoWriter.writeBytes(swiggyOnePlanPurchaseWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SwiggyOnePlanPurchaseWidget swiggyOnePlanPurchaseWidget = (SwiggyOnePlanPurchaseWidget) obj;
        int iE = swiggyOnePlanPurchaseWidget.unknownFields().e();
        if (swiggyOnePlanPurchaseWidget.getHeader_() != null) {
            iE += MessageBar.ADAPTER.encodedSizeWithTag(1, swiggyOnePlanPurchaseWidget.getHeader_());
        }
        if (!Intrinsics.e(swiggyOnePlanPurchaseWidget.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, swiggyOnePlanPurchaseWidget.getImage_id());
        }
        if (!Intrinsics.e(swiggyOnePlanPurchaseWidget.getAspect_ratio(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, swiggyOnePlanPurchaseWidget.getAspect_ratio());
        }
        if (!Intrinsics.e(swiggyOnePlanPurchaseWidget.getBg_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, swiggyOnePlanPurchaseWidget.getBg_color());
        }
        if (swiggyOnePlanPurchaseWidget.getSecondary_cta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, swiggyOnePlanPurchaseWidget.getSecondary_cta());
        }
        if (swiggyOnePlanPurchaseWidget.getPrimary_cta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(6, swiggyOnePlanPurchaseWidget.getPrimary_cta());
        }
        if (swiggyOnePlanPurchaseWidget.getFooter() != null) {
            iE += MessageBar.ADAPTER.encodedSizeWithTag(7, swiggyOnePlanPurchaseWidget.getFooter());
        }
        if (!Intrinsics.e(swiggyOnePlanPurchaseWidget.getFooter_separator_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, swiggyOnePlanPurchaseWidget.getFooter_separator_color());
        }
        if (!Intrinsics.e(swiggyOnePlanPurchaseWidget.getBanner_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, swiggyOnePlanPurchaseWidget.getBanner_id());
        }
        int iEncodedSizeWithTag = PlanDetails.ADAPTER.asRepeated().encodedSizeWithTag(10, swiggyOnePlanPurchaseWidget.getPlan_details()) + iE;
        return !Intrinsics.e(swiggyOnePlanPurchaseWidget.getBorder_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(11, swiggyOnePlanPurchaseWidget.getBorder_color()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SwiggyOnePlanPurchaseWidget swiggyOnePlanPurchaseWidget = (SwiggyOnePlanPurchaseWidget) obj;
        MessageBar header_ = swiggyOnePlanPurchaseWidget.getHeader_();
        MessageBar messageBarRedact = header_ != null ? MessageBar.ADAPTER.redact(header_) : null;
        Cta secondary_cta = swiggyOnePlanPurchaseWidget.getSecondary_cta();
        Cta ctaRedact = secondary_cta != null ? Cta.ADAPTER.redact(secondary_cta) : null;
        Cta primary_cta = swiggyOnePlanPurchaseWidget.getPrimary_cta();
        Cta ctaRedact2 = primary_cta != null ? Cta.ADAPTER.redact(primary_cta) : null;
        MessageBar footer = swiggyOnePlanPurchaseWidget.getFooter();
        return SwiggyOnePlanPurchaseWidget.a(swiggyOnePlanPurchaseWidget, messageBarRedact, ctaRedact, ctaRedact2, footer != null ? MessageBar.ADAPTER.redact(footer) : null, Internal.m256redactElements(swiggyOnePlanPurchaseWidget.getPlan_details(), PlanDetails.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SwiggyOnePlanPurchaseWidget swiggyOnePlanPurchaseWidget = (SwiggyOnePlanPurchaseWidget) obj;
        reverseProtoWriter.writeBytes(swiggyOnePlanPurchaseWidget.unknownFields());
        if (!Intrinsics.e(swiggyOnePlanPurchaseWidget.getBorder_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, swiggyOnePlanPurchaseWidget.getBorder_color());
        }
        PlanDetails.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 10, swiggyOnePlanPurchaseWidget.getPlan_details());
        if (!Intrinsics.e(swiggyOnePlanPurchaseWidget.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, swiggyOnePlanPurchaseWidget.getBanner_id());
        }
        if (!Intrinsics.e(swiggyOnePlanPurchaseWidget.getFooter_separator_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, swiggyOnePlanPurchaseWidget.getFooter_separator_color());
        }
        if (swiggyOnePlanPurchaseWidget.getFooter() != null) {
            MessageBar.ADAPTER.encodeWithTag(reverseProtoWriter, 7, swiggyOnePlanPurchaseWidget.getFooter());
        }
        if (swiggyOnePlanPurchaseWidget.getPrimary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 6, swiggyOnePlanPurchaseWidget.getPrimary_cta());
        }
        if (swiggyOnePlanPurchaseWidget.getSecondary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, swiggyOnePlanPurchaseWidget.getSecondary_cta());
        }
        if (!Intrinsics.e(swiggyOnePlanPurchaseWidget.getBg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, swiggyOnePlanPurchaseWidget.getBg_color());
        }
        if (!Intrinsics.e(swiggyOnePlanPurchaseWidget.getAspect_ratio(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, swiggyOnePlanPurchaseWidget.getAspect_ratio());
        }
        if (!Intrinsics.e(swiggyOnePlanPurchaseWidget.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, swiggyOnePlanPurchaseWidget.getImage_id());
        }
        if (swiggyOnePlanPurchaseWidget.getHeader_() != null) {
            MessageBar.ADAPTER.encodeWithTag(reverseProtoWriter, 1, swiggyOnePlanPurchaseWidget.getHeader_());
        }
    }
}
