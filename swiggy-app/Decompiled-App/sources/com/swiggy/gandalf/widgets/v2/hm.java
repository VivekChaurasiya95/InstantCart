package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class hm extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        String strDecode7 = strDecode6;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StatusCard.BodyMessage(strDecode, strDecode7, strDecode2, strDecode3, strDecode4, strDecode5, ctaDecode, analyticsDecode, strDecode6, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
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
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 9:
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
        StatusCard.BodyMessage bodyMessage = (StatusCard.BodyMessage) obj;
        if (!Intrinsics.e(bodyMessage.getBody(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, bodyMessage.getBody());
        }
        if (!Intrinsics.e(bodyMessage.getHighlight_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, bodyMessage.getHighlight_pre_string());
        }
        if (!Intrinsics.e(bodyMessage.getHighlight_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, bodyMessage.getHighlight_post_string());
        }
        if (!Intrinsics.e(bodyMessage.getHighlighted_text_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, bodyMessage.getHighlighted_text_colour());
        }
        if (!Intrinsics.e(bodyMessage.getNormal_text_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, bodyMessage.getNormal_text_colour());
        }
        if (!Intrinsics.e(bodyMessage.getEnd_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, bodyMessage.getEnd_image_id());
        }
        if (bodyMessage.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 7, bodyMessage.getCta());
        }
        if (bodyMessage.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 8, bodyMessage.getAnalytics());
        }
        if (!Intrinsics.e(bodyMessage.getStart_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, bodyMessage.getStart_image_id());
        }
        protoWriter.writeBytes(bodyMessage.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StatusCard.BodyMessage bodyMessage = (StatusCard.BodyMessage) obj;
        int iE = bodyMessage.unknownFields().e();
        if (!Intrinsics.e(bodyMessage.getBody(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, bodyMessage.getBody());
        }
        if (!Intrinsics.e(bodyMessage.getHighlight_pre_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, bodyMessage.getHighlight_pre_string());
        }
        if (!Intrinsics.e(bodyMessage.getHighlight_post_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, bodyMessage.getHighlight_post_string());
        }
        if (!Intrinsics.e(bodyMessage.getHighlighted_text_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, bodyMessage.getHighlighted_text_colour());
        }
        if (!Intrinsics.e(bodyMessage.getNormal_text_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, bodyMessage.getNormal_text_colour());
        }
        if (!Intrinsics.e(bodyMessage.getEnd_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, bodyMessage.getEnd_image_id());
        }
        if (bodyMessage.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(7, bodyMessage.getCta());
        }
        if (bodyMessage.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(8, bodyMessage.getAnalytics());
        }
        return !Intrinsics.e(bodyMessage.getStart_image_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(9, bodyMessage.getStart_image_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StatusCard.BodyMessage bodyMessage = (StatusCard.BodyMessage) obj;
        Cta cta = bodyMessage.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = bodyMessage.getAnalytics();
        return StatusCard.BodyMessage.a(bodyMessage, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StatusCard.BodyMessage bodyMessage = (StatusCard.BodyMessage) obj;
        reverseProtoWriter.writeBytes(bodyMessage.unknownFields());
        if (!Intrinsics.e(bodyMessage.getStart_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, bodyMessage.getStart_image_id());
        }
        if (bodyMessage.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 8, bodyMessage.getAnalytics());
        }
        if (bodyMessage.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 7, bodyMessage.getCta());
        }
        if (!Intrinsics.e(bodyMessage.getEnd_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, bodyMessage.getEnd_image_id());
        }
        if (!Intrinsics.e(bodyMessage.getNormal_text_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, bodyMessage.getNormal_text_colour());
        }
        if (!Intrinsics.e(bodyMessage.getHighlighted_text_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, bodyMessage.getHighlighted_text_colour());
        }
        if (!Intrinsics.e(bodyMessage.getHighlight_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, bodyMessage.getHighlight_post_string());
        }
        if (!Intrinsics.e(bodyMessage.getHighlight_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, bodyMessage.getHighlight_pre_string());
        }
        if (Intrinsics.e(bodyMessage.getBody(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, bodyMessage.getBody());
    }
}
