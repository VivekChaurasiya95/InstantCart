package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        StylizedText stylizedTextDecode = null;
        StylizedText stylizedTextDecode2 = null;
        boolean zBooleanValue = false;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ActionableInfoItem(strDecode, strDecode6, strDecode7, ctaDecode, strDecode2, zBooleanValue, analyticsDecode, strDecode3, strDecode4, strDecode5, stylizedTextDecode, stylizedTextDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 7:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 11:
                    stylizedTextDecode = StylizedText.ADAPTER.decode(protoReader);
                    break;
                case 12:
                    stylizedTextDecode2 = StylizedText.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ActionableInfoItem actionableInfoItem = (ActionableInfoItem) obj;
        if (!Intrinsics.e(actionableInfoItem.getStart_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, actionableInfoItem.getStart_image_id());
        }
        if (!Intrinsics.e(actionableInfoItem.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, actionableInfoItem.getText());
        }
        if (!Intrinsics.e(actionableInfoItem.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, actionableInfoItem.getSub_text());
        }
        if (actionableInfoItem.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, actionableInfoItem.getCta());
        }
        if (!Intrinsics.e(actionableInfoItem.getCta_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, actionableInfoItem.getCta_image_id());
        }
        if (actionableInfoItem.getShow_loader()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(actionableInfoItem.getShow_loader()));
        }
        if (actionableInfoItem.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 7, actionableInfoItem.getAnalytics());
        }
        if (!Intrinsics.e(actionableInfoItem.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, actionableInfoItem.getText_color());
        }
        if (!Intrinsics.e(actionableInfoItem.getEnd_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, actionableInfoItem.getEnd_image_id());
        }
        if (!Intrinsics.e(actionableInfoItem.getEnd_image_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, actionableInfoItem.getEnd_image_text());
        }
        if (actionableInfoItem.getStylized_text() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 11, actionableInfoItem.getStylized_text());
        }
        if (actionableInfoItem.getStylized_sub_text() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 12, actionableInfoItem.getStylized_sub_text());
        }
        protoWriter.writeBytes(actionableInfoItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ActionableInfoItem actionableInfoItem = (ActionableInfoItem) obj;
        int iE = actionableInfoItem.unknownFields().e();
        if (!Intrinsics.e(actionableInfoItem.getStart_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, actionableInfoItem.getStart_image_id());
        }
        if (!Intrinsics.e(actionableInfoItem.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, actionableInfoItem.getText());
        }
        if (!Intrinsics.e(actionableInfoItem.getSub_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, actionableInfoItem.getSub_text());
        }
        if (actionableInfoItem.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(4, actionableInfoItem.getCta());
        }
        if (!Intrinsics.e(actionableInfoItem.getCta_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, actionableInfoItem.getCta_image_id());
        }
        if (actionableInfoItem.getShow_loader()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(actionableInfoItem.getShow_loader()));
        }
        if (actionableInfoItem.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(7, actionableInfoItem.getAnalytics());
        }
        if (!Intrinsics.e(actionableInfoItem.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, actionableInfoItem.getText_color());
        }
        if (!Intrinsics.e(actionableInfoItem.getEnd_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, actionableInfoItem.getEnd_image_id());
        }
        if (!Intrinsics.e(actionableInfoItem.getEnd_image_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, actionableInfoItem.getEnd_image_text());
        }
        if (actionableInfoItem.getStylized_text() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(11, actionableInfoItem.getStylized_text());
        }
        return actionableInfoItem.getStylized_sub_text() != null ? StylizedText.ADAPTER.encodedSizeWithTag(12, actionableInfoItem.getStylized_sub_text()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ActionableInfoItem actionableInfoItem = (ActionableInfoItem) obj;
        Cta cta = actionableInfoItem.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = actionableInfoItem.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        StylizedText stylized_text = actionableInfoItem.getStylized_text();
        StylizedText stylizedTextRedact = stylized_text != null ? StylizedText.ADAPTER.redact(stylized_text) : null;
        StylizedText stylized_sub_text = actionableInfoItem.getStylized_sub_text();
        return ActionableInfoItem.a(actionableInfoItem, ctaRedact, analyticsRedact, stylizedTextRedact, stylized_sub_text != null ? StylizedText.ADAPTER.redact(stylized_sub_text) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ActionableInfoItem actionableInfoItem = (ActionableInfoItem) obj;
        reverseProtoWriter.writeBytes(actionableInfoItem.unknownFields());
        if (actionableInfoItem.getStylized_sub_text() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 12, actionableInfoItem.getStylized_sub_text());
        }
        if (actionableInfoItem.getStylized_text() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 11, actionableInfoItem.getStylized_text());
        }
        if (!Intrinsics.e(actionableInfoItem.getEnd_image_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, actionableInfoItem.getEnd_image_text());
        }
        if (!Intrinsics.e(actionableInfoItem.getEnd_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, actionableInfoItem.getEnd_image_id());
        }
        if (!Intrinsics.e(actionableInfoItem.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, actionableInfoItem.getText_color());
        }
        if (actionableInfoItem.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 7, actionableInfoItem.getAnalytics());
        }
        if (actionableInfoItem.getShow_loader()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(actionableInfoItem.getShow_loader()));
        }
        if (!Intrinsics.e(actionableInfoItem.getCta_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, actionableInfoItem.getCta_image_id());
        }
        if (actionableInfoItem.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, actionableInfoItem.getCta());
        }
        if (!Intrinsics.e(actionableInfoItem.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, actionableInfoItem.getSub_text());
        }
        if (!Intrinsics.e(actionableInfoItem.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, actionableInfoItem.getText());
        }
        if (Intrinsics.e(actionableInfoItem.getStart_image_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, actionableInfoItem.getStart_image_id());
    }
}
