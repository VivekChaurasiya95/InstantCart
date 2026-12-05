package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.AdditionalInfo;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        InfoList infoListDecode = null;
        StyleInfo styleInfoDecode = null;
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        AdditionalInfo additionalInfoDecode = null;
        Analytics analyticsDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TimingsInfo(strDecode, strDecode4, infoListDecode, styleInfoDecode, textInfoDecode, textInfoDecode2, strDecode2, additionalInfoDecode, analyticsDecode, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    infoListDecode = InfoList.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    styleInfoDecode = StyleInfo.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    additionalInfoDecode = AdditionalInfo.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TimingsInfo timingsInfo = (TimingsInfo) obj;
        if (!Intrinsics.e(timingsInfo.getStatus(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, timingsInfo.getStatus());
        }
        if (!Intrinsics.e(timingsInfo.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, timingsInfo.getMessage());
        }
        if (timingsInfo.getOutlet_timing() != null) {
            InfoList.ADAPTER.encodeWithTag(protoWriter, 3, timingsInfo.getOutlet_timing());
        }
        if (timingsInfo.getStyle_info() != null) {
            StyleInfo.ADAPTER.encodeWithTag(protoWriter, 4, timingsInfo.getStyle_info());
        }
        if (timingsInfo.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 5, timingsInfo.getText());
        }
        if (timingsInfo.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 6, timingsInfo.getSubtext());
        }
        if (!Intrinsics.e(timingsInfo.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, timingsInfo.getIcon_url());
        }
        if (timingsInfo.getAdditional_info() != null) {
            AdditionalInfo.ADAPTER.encodeWithTag(protoWriter, 8, timingsInfo.getAdditional_info());
        }
        if (timingsInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 9, timingsInfo.getAnalytics());
        }
        if (!Intrinsics.e(timingsInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, timingsInfo.getTitle());
        }
        protoWriter.writeBytes(timingsInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TimingsInfo timingsInfo = (TimingsInfo) obj;
        int iE = timingsInfo.unknownFields().e();
        if (!Intrinsics.e(timingsInfo.getStatus(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, timingsInfo.getStatus());
        }
        if (!Intrinsics.e(timingsInfo.getMessage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, timingsInfo.getMessage());
        }
        if (timingsInfo.getOutlet_timing() != null) {
            iE += InfoList.ADAPTER.encodedSizeWithTag(3, timingsInfo.getOutlet_timing());
        }
        if (timingsInfo.getStyle_info() != null) {
            iE += StyleInfo.ADAPTER.encodedSizeWithTag(4, timingsInfo.getStyle_info());
        }
        if (timingsInfo.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(5, timingsInfo.getText());
        }
        if (timingsInfo.getSubtext() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(6, timingsInfo.getSubtext());
        }
        if (!Intrinsics.e(timingsInfo.getIcon_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, timingsInfo.getIcon_url());
        }
        if (timingsInfo.getAdditional_info() != null) {
            iE += AdditionalInfo.ADAPTER.encodedSizeWithTag(8, timingsInfo.getAdditional_info());
        }
        if (timingsInfo.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(9, timingsInfo.getAnalytics());
        }
        return !Intrinsics.e(timingsInfo.getTitle(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(10, timingsInfo.getTitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TimingsInfo timingsInfo = (TimingsInfo) obj;
        InfoList outlet_timing = timingsInfo.getOutlet_timing();
        InfoList infoListRedact = outlet_timing != null ? InfoList.ADAPTER.redact(outlet_timing) : null;
        StyleInfo style_info = timingsInfo.getStyle_info();
        StyleInfo styleInfoRedact = style_info != null ? StyleInfo.ADAPTER.redact(style_info) : null;
        TextInfo text = timingsInfo.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        TextInfo subtext = timingsInfo.getSubtext();
        TextInfo textInfoRedact2 = subtext != null ? TextInfo.ADAPTER.redact(subtext) : null;
        AdditionalInfo additional_info = timingsInfo.getAdditional_info();
        AdditionalInfo additionalInfoRedact = additional_info != null ? AdditionalInfo.ADAPTER.redact(additional_info) : null;
        Analytics analytics = timingsInfo.getAnalytics();
        return TimingsInfo.a(timingsInfo, infoListRedact, styleInfoRedact, textInfoRedact, textInfoRedact2, additionalInfoRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TimingsInfo timingsInfo = (TimingsInfo) obj;
        reverseProtoWriter.writeBytes(timingsInfo.unknownFields());
        if (!Intrinsics.e(timingsInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, timingsInfo.getTitle());
        }
        if (timingsInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 9, timingsInfo.getAnalytics());
        }
        if (timingsInfo.getAdditional_info() != null) {
            AdditionalInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 8, timingsInfo.getAdditional_info());
        }
        if (!Intrinsics.e(timingsInfo.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, timingsInfo.getIcon_url());
        }
        if (timingsInfo.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 6, timingsInfo.getSubtext());
        }
        if (timingsInfo.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 5, timingsInfo.getText());
        }
        if (timingsInfo.getStyle_info() != null) {
            StyleInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, timingsInfo.getStyle_info());
        }
        if (timingsInfo.getOutlet_timing() != null) {
            InfoList.ADAPTER.encodeWithTag(reverseProtoWriter, 3, timingsInfo.getOutlet_timing());
        }
        if (!Intrinsics.e(timingsInfo.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, timingsInfo.getMessage());
        }
        if (Intrinsics.e(timingsInfo.getStatus(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, timingsInfo.getStatus());
    }
}
