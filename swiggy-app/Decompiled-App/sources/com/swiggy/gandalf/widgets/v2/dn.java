package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class dn extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        String strDecode8 = strDecode7;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StylizedText(strDecode, strDecode8, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, ctaDecode, analyticsDecode, strDecode7, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StylizedText stylizedText = (StylizedText) obj;
        if (!Intrinsics.e(stylizedText.getBody(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, stylizedText.getBody());
        }
        if (!Intrinsics.e(stylizedText.getHighlight_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, stylizedText.getHighlight_pre_string());
        }
        if (!Intrinsics.e(stylizedText.getHighlight_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, stylizedText.getHighlight_post_string());
        }
        if (!Intrinsics.e(stylizedText.getHighlighted_text_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, stylizedText.getHighlighted_text_colour());
        }
        if (!Intrinsics.e(stylizedText.getNormal_text_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, stylizedText.getNormal_text_colour());
        }
        if (!Intrinsics.e(stylizedText.getStart_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, stylizedText.getStart_image_id());
        }
        if (!Intrinsics.e(stylizedText.getEnd_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, stylizedText.getEnd_image_id());
        }
        if (stylizedText.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 8, stylizedText.getCta());
        }
        if (stylizedText.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 9, stylizedText.getAnalytics());
        }
        if (!Intrinsics.e(stylizedText.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, stylizedText.getBackground_color());
        }
        protoWriter.writeBytes(stylizedText.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StylizedText stylizedText = (StylizedText) obj;
        int iE = stylizedText.unknownFields().e();
        if (!Intrinsics.e(stylizedText.getBody(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, stylizedText.getBody());
        }
        if (!Intrinsics.e(stylizedText.getHighlight_pre_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, stylizedText.getHighlight_pre_string());
        }
        if (!Intrinsics.e(stylizedText.getHighlight_post_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, stylizedText.getHighlight_post_string());
        }
        if (!Intrinsics.e(stylizedText.getHighlighted_text_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, stylizedText.getHighlighted_text_colour());
        }
        if (!Intrinsics.e(stylizedText.getNormal_text_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, stylizedText.getNormal_text_colour());
        }
        if (!Intrinsics.e(stylizedText.getStart_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, stylizedText.getStart_image_id());
        }
        if (!Intrinsics.e(stylizedText.getEnd_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, stylizedText.getEnd_image_id());
        }
        if (stylizedText.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(8, stylizedText.getCta());
        }
        if (stylizedText.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(9, stylizedText.getAnalytics());
        }
        return !Intrinsics.e(stylizedText.getBackground_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(10, stylizedText.getBackground_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StylizedText stylizedText = (StylizedText) obj;
        Cta cta = stylizedText.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = stylizedText.getAnalytics();
        return StylizedText.a(stylizedText, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StylizedText stylizedText = (StylizedText) obj;
        reverseProtoWriter.writeBytes(stylizedText.unknownFields());
        if (!Intrinsics.e(stylizedText.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, stylizedText.getBackground_color());
        }
        if (stylizedText.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 9, stylizedText.getAnalytics());
        }
        if (stylizedText.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 8, stylizedText.getCta());
        }
        if (!Intrinsics.e(stylizedText.getEnd_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, stylizedText.getEnd_image_id());
        }
        if (!Intrinsics.e(stylizedText.getStart_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, stylizedText.getStart_image_id());
        }
        if (!Intrinsics.e(stylizedText.getNormal_text_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, stylizedText.getNormal_text_colour());
        }
        if (!Intrinsics.e(stylizedText.getHighlighted_text_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, stylizedText.getHighlighted_text_colour());
        }
        if (!Intrinsics.e(stylizedText.getHighlight_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, stylizedText.getHighlight_post_string());
        }
        if (!Intrinsics.e(stylizedText.getHighlight_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, stylizedText.getHighlight_pre_string());
        }
        if (Intrinsics.e(stylizedText.getBody(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, stylizedText.getBody());
    }
}
