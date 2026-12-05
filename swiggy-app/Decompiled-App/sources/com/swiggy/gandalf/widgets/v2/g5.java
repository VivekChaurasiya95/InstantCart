package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g5 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0024. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        Cta.CtaMeta ctaMetaDecode = null;
        AnyMessage anyMessageDecode = null;
        TooltipInfo tooltipInfoDecode = null;
        Analytics analyticsDecode = null;
        boolean zBooleanValue = false;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode8;
            if (iNextTag == -1) {
                return new Cta(str, str2, strDecode9, ctaMetaDecode, strDecode2, strDecode3, anyMessageDecode, strDecode4, tooltipInfoDecode, strDecode5, analyticsDecode, strDecode6, strDecode7, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    break;
                case 2:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 3:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 4:
                    ctaMetaDecode = Cta.CtaMeta.ADAPTER.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 7:
                    anyMessageDecode = AnyMessage.ADAPTER.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 9:
                    tooltipInfoDecode = TooltipInfo.ADAPTER.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 10:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 11:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 12:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 13:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 14:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode8 = str2;
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Cta cta = (Cta) obj;
        if (!Intrinsics.e(cta.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, cta.getLink());
        }
        if (!Intrinsics.e(cta.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, cta.getText());
        }
        if (!Intrinsics.e(cta.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, cta.getType());
        }
        if (cta.getMeta_info() != null) {
            Cta.CtaMeta.ADAPTER.encodeWithTag(protoWriter, 4, cta.getMeta_info());
        }
        if (!Intrinsics.e(cta.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, cta.getSubtext());
        }
        if (!Intrinsics.e(cta.getDisabled_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, cta.getDisabled_text());
        }
        if (cta.getAdditional_info() != null) {
            AnyMessage.ADAPTER.encodeWithTag(protoWriter, 7, cta.getAdditional_info());
        }
        if (!Intrinsics.e(cta.getStrikethrough_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, cta.getStrikethrough_text());
        }
        if (cta.getTooltip() != null) {
            TooltipInfo.ADAPTER.encodeWithTag(protoWriter, 9, cta.getTooltip());
        }
        if (!Intrinsics.e(cta.getDls_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, cta.getDls_type());
        }
        if (cta.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 11, cta.getAnalytics());
        }
        if (!Intrinsics.e(cta.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, cta.getCreative_id());
        }
        if (!Intrinsics.e(cta.getVariant(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, cta.getVariant());
        }
        if (cta.getShow_text()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 14, Boolean.valueOf(cta.getShow_text()));
        }
        protoWriter.writeBytes(cta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Cta cta = (Cta) obj;
        int iE = cta.unknownFields().e();
        if (!Intrinsics.e(cta.getLink(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, cta.getLink());
        }
        if (!Intrinsics.e(cta.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, cta.getText());
        }
        if (!Intrinsics.e(cta.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, cta.getType());
        }
        if (cta.getMeta_info() != null) {
            iE += Cta.CtaMeta.ADAPTER.encodedSizeWithTag(4, cta.getMeta_info());
        }
        if (!Intrinsics.e(cta.getSubtext(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, cta.getSubtext());
        }
        if (!Intrinsics.e(cta.getDisabled_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, cta.getDisabled_text());
        }
        if (cta.getAdditional_info() != null) {
            iE += AnyMessage.ADAPTER.encodedSizeWithTag(7, cta.getAdditional_info());
        }
        if (!Intrinsics.e(cta.getStrikethrough_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, cta.getStrikethrough_text());
        }
        if (cta.getTooltip() != null) {
            iE += TooltipInfo.ADAPTER.encodedSizeWithTag(9, cta.getTooltip());
        }
        if (!Intrinsics.e(cta.getDls_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, cta.getDls_type());
        }
        if (cta.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(11, cta.getAnalytics());
        }
        if (!Intrinsics.e(cta.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, cta.getCreative_id());
        }
        if (!Intrinsics.e(cta.getVariant(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, cta.getVariant());
        }
        return cta.getShow_text() ? ProtoAdapter.BOOL.encodedSizeWithTag(14, Boolean.valueOf(cta.getShow_text())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Cta cta = (Cta) obj;
        Cta.CtaMeta meta_info = cta.getMeta_info();
        Cta.CtaMeta ctaMetaRedact = meta_info != null ? Cta.CtaMeta.ADAPTER.redact(meta_info) : null;
        AnyMessage additional_info = cta.getAdditional_info();
        AnyMessage anyMessageRedact = additional_info != null ? AnyMessage.ADAPTER.redact(additional_info) : null;
        TooltipInfo tooltip = cta.getTooltip();
        TooltipInfo tooltipInfoRedact = tooltip != null ? TooltipInfo.ADAPTER.redact(tooltip) : null;
        Analytics analytics = cta.getAnalytics();
        return Cta.a(cta, ctaMetaRedact, anyMessageRedact, tooltipInfoRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Cta cta = (Cta) obj;
        reverseProtoWriter.writeBytes(cta.unknownFields());
        if (cta.getShow_text()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 14, Boolean.valueOf(cta.getShow_text()));
        }
        if (!Intrinsics.e(cta.getVariant(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, cta.getVariant());
        }
        if (!Intrinsics.e(cta.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, cta.getCreative_id());
        }
        if (cta.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 11, cta.getAnalytics());
        }
        if (!Intrinsics.e(cta.getDls_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, cta.getDls_type());
        }
        if (cta.getTooltip() != null) {
            TooltipInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 9, cta.getTooltip());
        }
        if (!Intrinsics.e(cta.getStrikethrough_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, cta.getStrikethrough_text());
        }
        if (cta.getAdditional_info() != null) {
            AnyMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 7, cta.getAdditional_info());
        }
        if (!Intrinsics.e(cta.getDisabled_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, cta.getDisabled_text());
        }
        if (!Intrinsics.e(cta.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, cta.getSubtext());
        }
        if (cta.getMeta_info() != null) {
            Cta.CtaMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, cta.getMeta_info());
        }
        if (!Intrinsics.e(cta.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, cta.getType());
        }
        if (!Intrinsics.e(cta.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, cta.getText());
        }
        if (Intrinsics.e(cta.getLink(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, cta.getLink());
    }
}
