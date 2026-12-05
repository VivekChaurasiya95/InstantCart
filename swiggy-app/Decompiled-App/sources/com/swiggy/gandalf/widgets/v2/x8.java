package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x8 extends ProtoAdapter {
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
                return new GlobalAutoSuggestNudge(strDecode, strDecode8, strDecode2, strDecode3, strDecode4, ctaDecode, analyticsDecode, strDecode5, strDecode6, strDecode7, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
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
        GlobalAutoSuggestNudge globalAutoSuggestNudge = (GlobalAutoSuggestNudge) obj;
        if (!Intrinsics.e(globalAutoSuggestNudge.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, globalAutoSuggestNudge.getTitle());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, globalAutoSuggestNudge.getSubtitle());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, globalAutoSuggestNudge.getImage_id());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, globalAutoSuggestNudge.getText_color());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getGradient_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, globalAutoSuggestNudge.getGradient_color());
        }
        if (globalAutoSuggestNudge.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 6, globalAutoSuggestNudge.getCta());
        }
        if (globalAutoSuggestNudge.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 7, globalAutoSuggestNudge.getAnalytics());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getCategory(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, globalAutoSuggestNudge.getCategory());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getCategory_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, globalAutoSuggestNudge.getCategory_icon_id());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getCategory_icon_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, globalAutoSuggestNudge.getCategory_icon_text());
        }
        protoWriter.writeBytes(globalAutoSuggestNudge.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GlobalAutoSuggestNudge globalAutoSuggestNudge = (GlobalAutoSuggestNudge) obj;
        int iE = globalAutoSuggestNudge.unknownFields().e();
        if (!Intrinsics.e(globalAutoSuggestNudge.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, globalAutoSuggestNudge.getTitle());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, globalAutoSuggestNudge.getSubtitle());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, globalAutoSuggestNudge.getImage_id());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, globalAutoSuggestNudge.getText_color());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getGradient_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, globalAutoSuggestNudge.getGradient_color());
        }
        if (globalAutoSuggestNudge.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(6, globalAutoSuggestNudge.getCta());
        }
        if (globalAutoSuggestNudge.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(7, globalAutoSuggestNudge.getAnalytics());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getCategory(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, globalAutoSuggestNudge.getCategory());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getCategory_icon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, globalAutoSuggestNudge.getCategory_icon_id());
        }
        return !Intrinsics.e(globalAutoSuggestNudge.getCategory_icon_text(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(10, globalAutoSuggestNudge.getCategory_icon_text()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GlobalAutoSuggestNudge globalAutoSuggestNudge = (GlobalAutoSuggestNudge) obj;
        Cta cta = globalAutoSuggestNudge.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = globalAutoSuggestNudge.getAnalytics();
        return GlobalAutoSuggestNudge.a(globalAutoSuggestNudge, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GlobalAutoSuggestNudge globalAutoSuggestNudge = (GlobalAutoSuggestNudge) obj;
        reverseProtoWriter.writeBytes(globalAutoSuggestNudge.unknownFields());
        if (!Intrinsics.e(globalAutoSuggestNudge.getCategory_icon_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, globalAutoSuggestNudge.getCategory_icon_text());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getCategory_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, globalAutoSuggestNudge.getCategory_icon_id());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getCategory(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, globalAutoSuggestNudge.getCategory());
        }
        if (globalAutoSuggestNudge.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 7, globalAutoSuggestNudge.getAnalytics());
        }
        if (globalAutoSuggestNudge.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 6, globalAutoSuggestNudge.getCta());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getGradient_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, globalAutoSuggestNudge.getGradient_color());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, globalAutoSuggestNudge.getText_color());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, globalAutoSuggestNudge.getImage_id());
        }
        if (!Intrinsics.e(globalAutoSuggestNudge.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, globalAutoSuggestNudge.getSubtitle());
        }
        if (Intrinsics.e(globalAutoSuggestNudge.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, globalAutoSuggestNudge.getTitle());
    }
}
