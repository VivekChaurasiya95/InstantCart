package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class om extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        Analytics analyticsDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StatusCard.HeaderInfo(textInfoDecode, strDecode, strDecode2, strDecode3, ctaDecode, analyticsDecode, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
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
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StatusCard.HeaderInfo headerInfo = (StatusCard.HeaderInfo) obj;
        if (headerInfo.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, headerInfo.getText());
        }
        if (!Intrinsics.e(headerInfo.getStart_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, headerInfo.getStart_icon_id());
        }
        if (!Intrinsics.e(headerInfo.getEnd_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, headerInfo.getEnd_icon_id());
        }
        if (!Intrinsics.e(headerInfo.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, headerInfo.getBackground_color());
        }
        if (headerInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, headerInfo.getCta());
        }
        if (headerInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, headerInfo.getAnalytics());
        }
        if (!Intrinsics.e(headerInfo.getHeader_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, headerInfo.getHeader_icon_id());
        }
        protoWriter.writeBytes(headerInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StatusCard.HeaderInfo headerInfo = (StatusCard.HeaderInfo) obj;
        int iE = headerInfo.unknownFields().e();
        if (headerInfo.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, headerInfo.getText());
        }
        if (!Intrinsics.e(headerInfo.getStart_icon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, headerInfo.getStart_icon_id());
        }
        if (!Intrinsics.e(headerInfo.getEnd_icon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, headerInfo.getEnd_icon_id());
        }
        if (!Intrinsics.e(headerInfo.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, headerInfo.getBackground_color());
        }
        if (headerInfo.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, headerInfo.getCta());
        }
        if (headerInfo.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(6, headerInfo.getAnalytics());
        }
        return !Intrinsics.e(headerInfo.getHeader_icon_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, headerInfo.getHeader_icon_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StatusCard.HeaderInfo headerInfo = (StatusCard.HeaderInfo) obj;
        TextInfo text = headerInfo.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        Cta cta = headerInfo.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = headerInfo.getAnalytics();
        return StatusCard.HeaderInfo.a(headerInfo, textInfoRedact, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StatusCard.HeaderInfo headerInfo = (StatusCard.HeaderInfo) obj;
        reverseProtoWriter.writeBytes(headerInfo.unknownFields());
        if (!Intrinsics.e(headerInfo.getHeader_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, headerInfo.getHeader_icon_id());
        }
        if (headerInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, headerInfo.getAnalytics());
        }
        if (headerInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, headerInfo.getCta());
        }
        if (!Intrinsics.e(headerInfo.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, headerInfo.getBackground_color());
        }
        if (!Intrinsics.e(headerInfo.getEnd_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, headerInfo.getEnd_icon_id());
        }
        if (!Intrinsics.e(headerInfo.getStart_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, headerInfo.getStart_icon_id());
        }
        if (headerInfo.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, headerInfo.getText());
        }
    }
}
